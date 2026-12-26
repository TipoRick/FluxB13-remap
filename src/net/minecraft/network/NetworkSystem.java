/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  io.netty.bootstrap.ServerBootstrap
 *  io.netty.channel.ChannelFuture
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.epoll.Epoll
 *  io.netty.channel.epoll.EpollServerSocketChannel
 *  io.netty.channel.local.LocalAddress
 *  io.netty.channel.local.LocalServerChannel
 *  io.netty.channel.socket.nio.NioServerSocketChannel
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.network;

import com.google.common.collect.Lists;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.local.LocalAddress;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.NetworkSystem$1;
import net.minecraft.network.NetworkSystem$2;
import net.minecraft.network.NetworkSystem$3;
import net.minecraft.network.NetworkSystem$4;
import net.minecraft.network.NetworkSystem$5;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.LazyLoadBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetworkSystem {
    public static final LazyLoadBase eventLoops;
    private static final Logger logger;
    private final List endpoints;
    public volatile boolean isAlive;
    private final List networkManagers;
    public static final LazyLoadBase field_181141_b;
    private final MinecraftServer mcServer;
    public static final LazyLoadBase SERVER_LOCAL_EVENTLOOP;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void addLanEndpoint(InetAddress a, int a2) throws IOException {
        NetworkSystem a3;
        List list = a3.endpoints;
        synchronized (list) {
            NetworkSystem networkSystem;
            LazyLoadBase a4;
            Class<NioServerSocketChannel> a5;
            if (Epoll.isAvailable() && a3.mcServer.i()) {
                a5 = EpollServerSocketChannel.class;
                a4 = SERVER_LOCAL_EVENTLOOP;
                logger.info("Using epoll channel type");
                networkSystem = a3;
            } else {
                a5 = NioServerSocketChannel.class;
                a4 = field_181141_b;
                logger.info("Using default channel type");
                networkSystem = a3;
            }
            networkSystem.endpoints.add(((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(a5)).childHandler((ChannelHandler)new NetworkSystem$4(a3)).group((EventLoopGroup)a4.load()).localAddress(a, a2)).bind().syncUninterruptibly());
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public NetworkSystem(MinecraftServer minecraftServer) {
        void a;
        NetworkSystem a2;
        NetworkSystem networkSystem = a2;
        a2.endpoints = Collections.synchronizedList(Lists.newArrayList());
        a2.networkManagers = Collections.synchronizedList(Lists.newArrayList());
        networkSystem.mcServer = a;
        networkSystem.isAlive = true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void terminateEndpoints() {
        NetworkSystem a;
        List list = a.networkManagers;
        synchronized (list) {
            Iterator a2 = a.networkManagers.iterator();
            while (a2.hasNext()) {
                NetworkManager a3 = (NetworkManager)((Object)a2.next());
                if (a3.hasNoChannel()) continue;
                if (!a3.getIsencrypted()) {
                    a2.remove();
                    a3.processReceivedPackets();
                    continue;
                }
                a3.disableAutoRead();
            }
            return;
        }
    }

    public MinecraftServer getServer() {
        NetworkSystem a;
        return a.mcServer;
    }

    public static MinecraftServer access$100(NetworkSystem a) {
        return a.mcServer;
    }

    public static List access$000(NetworkSystem a) {
        return a.networkManagers;
    }

    public static void networkTick() {
        logger = LogManager.getLogger();
        field_181141_b = new NetworkSystem$1();
        SERVER_LOCAL_EVENTLOOP = new NetworkSystem$2();
        eventLoops = new NetworkSystem$3();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public SocketAddress addLocalEndpoint() {
        ChannelFuture a;
        NetworkSystem a2;
        List list = a2.endpoints;
        synchronized (list) {
            a = ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(LocalServerChannel.class)).childHandler((ChannelHandler)new NetworkSystem$5(a2)).group((EventLoopGroup)field_181141_b.load()).localAddress((SocketAddress)LocalAddress.ANY)).bind().syncUninterruptibly();
            a2.endpoints.add(a);
        }
        return a.channel().localAddress();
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
}

