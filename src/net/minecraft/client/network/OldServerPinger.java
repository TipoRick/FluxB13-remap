/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.socket.nio.NioSocketChannel
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.network;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelHandler;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.OldServerPinger$1;
import net.minecraft.client.network.OldServerPinger$2;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.util.ChatComponentText;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OldServerPinger {
    private static final Logger logger;
    private final List pingDestinations = Collections.synchronizedList(Lists.newArrayList());
    private static final Splitter PING_RESPONSE_SPLITTER;

    public static Logger access$000() {
        return logger;
    }

    public OldServerPinger() {
        OldServerPinger a;
    }

    private void ping(ServerData a) {
        OldServerPinger a2;
        ServerAddress a3 = ServerAddress.fromString(a.gameVersion);
        ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)NetworkManager.field_181125_e.load())).handler((ChannelHandler)new OldServerPinger$2(a2, a3, a))).channel(NioSocketChannel.class)).connect(a3.getIP(), a3.getPort());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void pingPendingNetworks() {
        OldServerPinger a;
        List list = a.pingDestinations;
        synchronized (list) {
            Iterator a2 = a.pingDestinations.iterator();
            while (a2.hasNext()) {
                NetworkManager a3 = (NetworkManager)((Object)a2.next());
                if (!a3.getIsencrypted()) continue;
                a2.remove();
                a3.closeChannel(new ChatComponentText("Cancelled"));
            }
            return;
        }
    }

    public static Splitter access$200() {
        return PING_RESPONSE_SPLITTER;
    }

    public static void clearPendingNetworks() {
        PING_RESPONSE_SPLITTER = Splitter.on((char)'\u0000').limit(6);
        logger = LogManager.getLogger();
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

    public void tryCompatibilityPing(ServerData a) throws UnknownHostException {
        OldServerPinger a2;
        ServerAddress a3 = ServerAddress.fromString(a.gameVersion);
        NetworkManager a4 = NetworkManager.func_181124_a(InetAddress.getByName(a3.getIP()), a3.getPort(), false);
        a2.pingDestinations.add(a4);
        ServerData serverData = a;
        serverData.populationInfo = "Pinging...";
        serverData.pingToServer = -1L;
        a.playerList = null;
        a4.setNetHandler(new OldServerPinger$1(a2, a4, a));
        try {
            NetworkManager networkManager = a4;
            networkManager.sendPacket(new C00Handshake(47, a3.getIP(), a3.getPort(), EnumConnectionState.PLAY));
            NetworkManager networkManager2 = a4;
            networkManager.sendPacket(new C00PacketServerQuery());
            return;
        }
        catch (Throwable a5) {
            logger.error((Object)a5);
            return;
        }
    }

    public static void access$100(OldServerPinger a, ServerData a2) {
        a.ping(a2);
    }
}

