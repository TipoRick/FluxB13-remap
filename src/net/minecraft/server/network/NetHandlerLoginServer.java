/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.mojang.authlib.GameProfile
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.server.network;

import com.google.common.base.Charsets;
import com.mojang.authlib.GameProfile;
import java.security.PrivateKey;
import java.util.Arrays;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.SecretKey;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.login.INetHandlerLoginServer;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.NetHandlerLoginServer$2;
import net.minecraft.server.network.NetHandlerLoginServer$LoginState;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerLoginServer
implements INetHandlerLoginServer,
ITickable {
    private final MinecraftServer server;
    public final NetworkManager networkManager;
    private NetHandlerLoginServer$LoginState currentLoginState;
    private final byte[] verifyToken;
    private static final AtomicInteger AUTHENTICATOR_THREAD_ID;
    private EntityPlayerMP field_181025_l;
    private static final Logger logger;
    private SecretKey secretKey;
    private static final Random RANDOM;
    private GameProfile loginGameProfile;
    private int connectionTimer;
    private String serverId;

    /*
     * WARNING - void declaration
     */
    public NetHandlerLoginServer(MinecraftServer minecraftServer, NetworkManager networkManager) {
        void a;
        NetHandlerLoginServer a2;
        NetHandlerLoginServer netHandlerLoginServer = a2;
        NetHandlerLoginServer netHandlerLoginServer2 = a2;
        netHandlerLoginServer2.verifyToken = new byte[4];
        netHandlerLoginServer2.currentLoginState = NetHandlerLoginServer$LoginState.AUTHENTICATING;
        netHandlerLoginServer2.serverId = "";
        netHandlerLoginServer.server = a;
        netHandlerLoginServer.networkManager = networkManager;
        RANDOM.nextBytes(a2.verifyToken);
    }

    public static NetHandlerLoginServer$LoginState access$502(NetHandlerLoginServer a, NetHandlerLoginServer$LoginState a2) {
        a.currentLoginState = a2;
        return a.currentLoginState;
    }

    public String getConnectionInfo() {
        NetHandlerLoginServer a;
        if (a.loginGameProfile != null) {
            return new StringBuilder().insert(0, a.loginGameProfile.toString()).append(" (").append(a.networkManager.getRemoteAddress().toString()).append(")").toString();
        }
        return String.valueOf(a.networkManager.getRemoteAddress());
    }

    public static void update() {
        AUTHENTICATOR_THREAD_ID = new AtomicInteger(0);
        logger = LogManager.getLogger();
        RANDOM = new Random();
    }

    public static SecretKey access$300(NetHandlerLoginServer a) {
        return a.secretKey;
    }

    public static MinecraftServer access$000(NetHandlerLoginServer a) {
        return a.server;
    }

    public static String access$200(NetHandlerLoginServer a) {
        return a.serverId;
    }

    public void tryAcceptPlayer() {
        NetHandlerLoginServer netHandlerLoginServer;
        NetHandlerLoginServer a;
        if (a.currentLoginState == NetHandlerLoginServer$LoginState.KEY) {
            NetHandlerLoginServer netHandlerLoginServer2 = a;
            netHandlerLoginServer = netHandlerLoginServer2;
            netHandlerLoginServer2.<clinit>();
        } else {
            if (a.currentLoginState == NetHandlerLoginServer$LoginState.HELLO && a.server.ap().getPlayerByUUID(a.loginGameProfile.getId()) == null) {
                a.currentLoginState = NetHandlerLoginServer$LoginState.KEY;
                NetHandlerLoginServer netHandlerLoginServer3 = a;
                a.server.ap().initializeConnectionToPlayer(netHandlerLoginServer3.networkManager, netHandlerLoginServer3.field_181025_l);
                a.field_181025_l = null;
            }
            netHandlerLoginServer = a;
        }
        int n = netHandlerLoginServer.connectionTimer;
        netHandlerLoginServer.connectionTimer = n + 1;
        if (n == 600) {
            a.closeConnection("Took too long to log in");
        }
    }

    @Override
    public void processLoginStart(C00PacketLoginStart a) {
        NetHandlerLoginServer a2;
        Validate.validState((a2.currentLoginState == NetHandlerLoginServer$LoginState.AUTHENTICATING ? (char)'\u0001' : '\u0000') != '\u0000', (String)"Unexpected hello packet", (Object[])new Object[0]);
        a2.loginGameProfile = a.getProfile();
        if (a2.server.aJ() && !a2.networkManager.isLocalChannel()) {
            a2.currentLoginState = NetHandlerLoginServer$LoginState.DELAY_ACCEPT;
            NetHandlerLoginServer netHandlerLoginServer = a2;
            a2.networkManager.sendPacket(new S01PacketEncryptionRequest(netHandlerLoginServer.serverId, netHandlerLoginServer.server.Q().getPublic(), a2.verifyToken));
            return;
        }
        a2.currentLoginState = NetHandlerLoginServer$LoginState.KEY;
    }

    @Override
    public void processEncryptionResponse(C01PacketEncryptionResponse a) {
        NetHandlerLoginServer a2;
        Validate.validState((a2.currentLoginState == NetHandlerLoginServer$LoginState.DELAY_ACCEPT ? (char)'\u0001' : '\u0000') != '\u0000', (String)"Unexpected key packet", (Object[])new Object[0]);
        NetHandlerLoginServer netHandlerLoginServer = a2;
        PrivateKey a3 = netHandlerLoginServer.server.Q().getPrivate();
        if (!Arrays.equals(netHandlerLoginServer.verifyToken, a.getVerifyToken(a3))) {
            throw new IllegalStateException("Invalid nonce!");
        }
        a2.secretKey = a.getSecretKey(a3);
        a2.currentLoginState = NetHandlerLoginServer$LoginState.READY_TO_ACCEPT;
        a2.networkManager.enableEncryption(a2.secretKey);
        new NetHandlerLoginServer$2(a2, "User Authenticator #" + AUTHENTICATOR_THREAD_ID.incrementAndGet()).start();
    }

    public GameProfile getOfflineProfile(GameProfile a) {
        UUID a2 = UUID.nameUUIDFromBytes(new StringBuilder().insert(0, "OfflinePlayer:").append(a.getName()).toString().getBytes(Charsets.UTF_8));
        return new GameProfile(a2, a.getName());
    }

    public void closeConnection(String a) {
        try {
            NetHandlerLoginServer a2;
            logger.info(new StringBuilder().insert(0, "Disconnecting ").append(a2.getConnectionInfo()).append(": ").append(a).toString());
            ChatComponentText a3 = new ChatComponentText(a);
            NetHandlerLoginServer netHandlerLoginServer = a2;
            netHandlerLoginServer.networkManager.sendPacket(new S00PacketDisconnect(a3));
            netHandlerLoginServer.networkManager.closeChannel(a3);
            return;
        }
        catch (Exception a4) {
            logger.error("Error whilst disconnecting player", (Throwable)a4);
            return;
        }
    }

    @Override
    public void onDisconnect(IChatComponent a) {
        NetHandlerLoginServer a2;
        logger.info(new StringBuilder().insert(0, a2.getConnectionInfo()).append(" lost connection: ").append(a.getFormattedText()).toString());
    }

    public static GameProfile access$102(NetHandlerLoginServer a, GameProfile a2) {
        a.loginGameProfile = a2;
        return a.loginGameProfile;
    }

    public static Logger access$400() {
        return logger;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static GameProfile access$100(NetHandlerLoginServer a) {
        return a.loginGameProfile;
    }
}

