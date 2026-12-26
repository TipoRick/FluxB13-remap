/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationException
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.exceptions.InvalidCredentialsException
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  io.netty.util.concurrent.GenericFutureListener
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import io.netty.util.concurrent.GenericFutureListener;
import java.math.BigInteger;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerLoginClient$1;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.login.INetHandlerLoginClient;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.CryptManager;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerLoginClient
implements INetHandlerLoginClient {
    private final Minecraft mc;
    private final NetworkManager networkManager;
    private static final Logger logger = LogManager.getLogger();
    private GameProfile gameProfile;
    private final GuiScreen previousGuiScreen;

    @Override
    public void handleDisconnect(S00PacketDisconnect a) {
        NetHandlerLoginClient a2;
        a2.networkManager.closeChannel(a.func_149603_c());
    }

    private MinecraftSessionService getSessionService() {
        NetHandlerLoginClient a;
        return a.mc.getSessionService();
    }

    @Override
    public void handleLoginSuccess(S02PacketLoginSuccess a) {
        NetHandlerLoginClient a2;
        NetHandlerLoginClient netHandlerLoginClient = a2;
        netHandlerLoginClient.gameProfile = a.getProfile();
        netHandlerLoginClient.networkManager.setConnectionState(EnumConnectionState.HANDSHAKING);
        NetHandlerLoginClient netHandlerLoginClient2 = a2;
        NetHandlerLoginClient netHandlerLoginClient3 = a2;
        netHandlerLoginClient.networkManager.setNetHandler(new NetHandlerPlayClient(netHandlerLoginClient2.mc, netHandlerLoginClient2.previousGuiScreen, netHandlerLoginClient3.networkManager, netHandlerLoginClient3.gameProfile));
    }

    /*
     * WARNING - void declaration
     */
    public NetHandlerLoginClient(NetworkManager networkManager, Minecraft minecraft, GuiScreen guiScreen) {
        void a;
        void a2;
        NetHandlerLoginClient a3;
        NetHandlerLoginClient netHandlerLoginClient = a3;
        a3.networkManager = a2;
        netHandlerLoginClient.mc = a;
        netHandlerLoginClient.previousGuiScreen = guiScreen;
    }

    public static NetworkManager access$000(NetHandlerLoginClient a) {
        return a.networkManager;
    }

    @Override
    public void onDisconnect(IChatComponent a) {
        NetHandlerLoginClient a2;
        a2.mc.displayGuiScreen(new GuiDisconnected(a2.previousGuiScreen, "connect.failed", a));
    }

    @Override
    public void handleEncryptionRequest(S01PacketEncryptionRequest a) {
        NetHandlerLoginClient netHandlerLoginClient;
        NetHandlerLoginClient a2;
        SecretKey a3 = CryptManager.createNewSharedKey();
        S01PacketEncryptionRequest s01PacketEncryptionRequest = a;
        String a4 = s01PacketEncryptionRequest.getServerId();
        PublicKey a5 = s01PacketEncryptionRequest.getPublicKey();
        String a6 = new BigInteger(CryptManager.getServerIdHash(a4, a5, a3)).toString(16);
        if (a2.mc.getCurrentServerData() != null && a2.mc.getCurrentServerData().func_181041_d()) {
            try {
                a2.getSessionService().joinServer(a2.mc.getSession().getProfile(), a2.mc.getSession().getToken(), a6);
                netHandlerLoginClient = a2;
            }
            catch (AuthenticationException a7) {
                logger.warn("Couldn't connect to auth servers but will continue to join LAN");
                netHandlerLoginClient = a2;
            }
        } else {
            try {
                a2.getSessionService().joinServer(a2.mc.getSession().getProfile(), a2.mc.getSession().getToken(), a6);
                netHandlerLoginClient = a2;
            }
            catch (AuthenticationUnavailableException a8) {
                Object[] objectArray = new Object[1];
                objectArray[0] = new ChatComponentTranslation("disconnect.loginFailedInfo.serversUnavailable", new Object[0]);
                a2.networkManager.closeChannel(new ChatComponentTranslation("disconnect.loginFailedInfo", objectArray));
                return;
            }
            catch (InvalidCredentialsException a9) {
                Object[] objectArray = new Object[1];
                objectArray[0] = new ChatComponentTranslation("disconnect.loginFailedInfo.invalidSession", new Object[0]);
                a2.networkManager.closeChannel(new ChatComponentTranslation("disconnect.loginFailedInfo", objectArray));
                return;
            }
            catch (AuthenticationException a10) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a10.getMessage();
                a2.networkManager.closeChannel(new ChatComponentTranslation("disconnect.loginFailedInfo", objectArray));
                return;
            }
        }
        netHandlerLoginClient.networkManager.sendPacket(new C01PacketEncryptionResponse(a3, a5, a.getVerifyToken()), new NetHandlerLoginClient$1(a2, a3), new GenericFutureListener[0]);
    }

    @Override
    public void handleEnableCompression(S03PacketEnableCompression a) {
        NetHandlerLoginClient a2;
        if (!a2.networkManager.isLocalChannel()) {
            a2.networkManager.setCompressionTreshold(a.getCompressionTreshold());
        }
    }
}

