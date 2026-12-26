/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Queues
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelFuture
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.SimpleChannelInboundHandler
 *  io.netty.channel.epoll.Epoll
 *  io.netty.channel.epoll.EpollSocketChannel
 *  io.netty.channel.local.LocalChannel
 *  io.netty.channel.local.LocalServerChannel
 *  io.netty.channel.socket.nio.NioSocketChannel
 *  io.netty.handler.timeout.TimeoutException
 *  io.netty.util.AttributeKey
 *  io.netty.util.concurrent.GenericFutureListener
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
package net.minecraft.network;

import com.google.common.collect.Queues;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.timeout.TimeoutException;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.SecretKey;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.INetHandler;
import net.minecraft.network.NettyCompressionDecoder;
import net.minecraft.network.NettyCompressionEncoder;
import net.minecraft.network.NettyEncryptingDecoder;
import net.minecraft.network.NettyEncryptingEncoder;
import net.minecraft.network.NetworkManager$1;
import net.minecraft.network.NetworkManager$2;
import net.minecraft.network.NetworkManager$3;
import net.minecraft.network.NetworkManager$4;
import net.minecraft.network.NetworkManager$5;
import net.minecraft.network.NetworkManager$6;
import net.minecraft.network.NetworkManager$InboundHandlerTuplePacketListener;
import net.minecraft.network.Packet;
import net.minecraft.network.ThreadQuickExitException;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.CryptManager;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.LazyLoadBase;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.PacketReceiveEvent;
import today.flux.event.PacketSendEvent;

public class NetworkManager
extends SimpleChannelInboundHandler {
    private final ReentrantReadWriteLock field_181680_j;
    public static final LazyLoadBase CLIENT_NIO_EVENTLOOP;
    public static final AttributeKey attrKeyConnectionState;
    private boolean isEncrypted;
    private SocketAddress socketAddress;
    private INetHandler packetListener;
    private IChatComponent terminationReason;
    public static final LazyLoadBase field_181125_e;
    private Channel channel;
    private final EnumPacketDirection direction;
    public static final LazyLoadBase CLIENT_LOCAL_EVENTLOOP;
    private boolean disconnected;
    public static final Marker logMarkerNetwork;
    public static final Marker logMarkerPackets;
    private final Queue outboundPacketsQueue;
    private static final Logger logger;

    public static NetworkManager provideLocalClient(SocketAddress a) {
        NetworkManager a2 = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
        ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)CLIENT_NIO_EVENTLOOP.load())).handler((ChannelHandler)new NetworkManager$6(a2))).channel(LocalChannel.class)).connect(a).syncUninterruptibly();
        return a2;
    }

    public boolean isLocalChannel() {
        NetworkManager a;
        if (a.channel instanceof LocalChannel || a.channel instanceof LocalServerChannel) {
            return true;
        }
        return false;
    }

    public static void flushOutboundQueue() {
        logger = LogManager.getLogger();
        logMarkerNetwork = MarkerManager.getMarker((String)"NETWORK");
        logMarkerPackets = MarkerManager.getMarker((String)"NETWORK_PACKETS", (Marker)logMarkerNetwork);
        attrKeyConnectionState = AttributeKey.valueOf((String)"protocol");
        field_181125_e = new NetworkManager$1();
        CLIENT_LOCAL_EVENTLOOP = new NetworkManager$2();
        CLIENT_NIO_EVENTLOOP = new NetworkManager$3();
    }

    public boolean getIsencrypted() {
        NetworkManager a;
        if (a.channel != null && a.channel.isOpen()) {
            return true;
        }
        return false;
    }

    public void exceptionCaught(ChannelHandlerContext a, Throwable a2) throws Exception {
        NetworkManager networkManager;
        NetworkManager a3;
        ChatComponentTranslation a4;
        if (a2 instanceof TimeoutException) {
            a4 = new ChatComponentTranslation("disconnect.timeout", new Object[0]);
            networkManager = a3;
        } else {
            Object[] objectArray = new Object[1];
            objectArray[0] = new StringBuilder().insert(0, "Internal Exception: ").append(a2).toString();
            a4 = new ChatComponentTranslation("disconnect.genericReason", objectArray);
            networkManager = a3;
        }
        networkManager.closeChannel(a4);
    }

    public static NetworkManager func_181124_a(InetAddress a, int a2, boolean a3) {
        LazyLoadBase a4;
        Class<NioSocketChannel> a5;
        NetworkManager a6 = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
        if (Epoll.isAvailable() && a3) {
            a5 = EpollSocketChannel.class;
            a4 = CLIENT_LOCAL_EVENTLOOP;
        } else {
            a5 = NioSocketChannel.class;
            a4 = field_181125_e;
        }
        ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)a4.load())).handler((ChannelHandler)new NetworkManager$5(a6))).channel(a5)).connect(a, a2).syncUninterruptibly();
        return a6;
    }

    public void setNetHandler(INetHandler a) {
        NetworkManager a2;
        Validate.notNull((Object)a, (String)"packetListener", (Object[])new Object[0]);
        Object[] objectArray = new Object[2];
        objectArray[0] = a2;
        objectArray[1] = a;
        logger.debug("Set listener of {} to {}", objectArray);
        a2.packetListener = a;
    }

    public boolean isChannelOpen() {
        NetworkManager a;
        return a.disconnected;
    }

    public void enableEncryption(SecretKey a) {
        NetworkManager a2;
        a2.disconnected = true;
        a2.channel.pipeline().addBefore("splitter", "decrypt", (ChannelHandler)new NettyEncryptingDecoder(CryptManager.createNetCipherInstance(2, a)));
        a2.channel.pipeline().addBefore("prepender", "encrypt", (ChannelHandler)new NettyEncryptingEncoder(CryptManager.createNetCipherInstance(1, a)));
    }

    public void processReceivedPackets() {
        NetworkManager a;
        if (a.channel != null && !a.channel.isOpen()) {
            if (!a.isEncrypted) {
                a.isEncrypted = true;
                if (a.getExitMessage() != null) {
                    a.getNetHandler().onDisconnect(a.getExitMessage());
                    return;
                }
                if (a.getNetHandler() != null) {
                    a.getNetHandler().onDisconnect(new ChatComponentText("Disconnected"));
                    return;
                }
            } else {
                logger.warn("handleDisconnection() called twice");
            }
        }
    }

    public void setConnectionState(EnumConnectionState a) {
        NetworkManager a2;
        NetworkManager networkManager = a2;
        networkManager.channel.attr(attrKeyConnectionState).set((Object)a);
        networkManager.channel.config().setAutoRead(true);
        logger.debug("Enabled auto read");
    }

    public void setCompressionTreshold(int a) {
        NetworkManager a2;
        if (a >= 0) {
            NetworkManager networkManager;
            if (a2.channel.pipeline().get("decompress") instanceof NettyCompressionDecoder) {
                ((NettyCompressionDecoder)a2.channel.pipeline().get("decompress"))(a);
                networkManager = a2;
            } else {
                NettyCompressionDecoder nettyCompressionDecoder;
                NetworkManager networkManager2 = a2;
                networkManager = networkManager2;
                ChannelPipeline channelPipeline = networkManager2.channel.pipeline();
                nettyCompressionDecoder.setCompressionTreshold(a);
                channelPipeline.addBefore("decoder", "decompress", (ChannelHandler)nettyCompressionDecoder);
            }
            if (networkManager.channel.pipeline().get("compress") instanceof NettyCompressionEncoder) {
                ((NettyCompressionEncoder)a2.channel.pipeline().get("decompress")).setCompressionTreshold(a);
                return;
            }
            a2.channel.pipeline().addBefore("encoder", "compress", (ChannelHandler)new NettyCompressionEncoder(a));
            return;
        }
        if (a2.channel.pipeline().get("decompress") instanceof NettyCompressionDecoder) {
            a2.channel.pipeline().remove("decompress");
        }
        if (a2.channel.pipeline().get("compress") instanceof NettyCompressionEncoder) {
            a2.channel.pipeline().remove("compress");
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        NetworkManager a;
        a.closeChannel(new ChatComponentTranslation("disconnect.endOfStream", new Object[0]));
    }

    public void channelRead0(ChannelHandlerContext a, Packet a2) throws Exception {
        NetworkManager a3;
        if (a3.channel.isOpen()) {
            PacketReceiveEvent a4 = new PacketReceiveEvent(a2);
            SafeRepresenter$RepresentEnum.method238(a4);
            if (a4.isCancelled()) {
                return;
            }
            try {
                a4.getPacket().processPacket(a3.packetListener);
                return;
            }
            catch (ThreadQuickExitException threadQuickExitException) {
                // empty catch block
            }
        }
    }

    public INetHandler getNetHandler() {
        NetworkManager a;
        return a.packetListener;
    }

    public void disableAutoRead() {
        NetworkManager a;
        NetworkManager networkManager = a;
        networkManager.<clinit>();
        if (networkManager.packetListener instanceof ITickable) {
            ((ITickable)((Object)a.packetListener)).tick();
        }
        a.channel.flush();
    }

    private void dispatchPacket(Packet a, GenericFutureListener[] a2) {
        NetworkManager a3;
        PacketSendEvent packetSendEvent = new PacketSendEvent(a);
        SafeRepresenter$RepresentEnum.method238(packetSendEvent);
        if (packetSendEvent.isCancelled()) {
            return;
        }
        EnumConnectionState a4 = EnumConnectionState.getFromPacket(a);
        EnumConnectionState a5 = (EnumConnectionState)((Object)a3.channel.attr(attrKeyConnectionState).get());
        if (a5 != a4) {
            logger.debug("Disabled auto read");
            a3.channel.config().setAutoRead(false);
        }
        if (a3.channel.eventLoop().inEventLoop()) {
            if (a4 != a5) {
                a3.setConnectionState(a4);
            }
            ChannelFuture a6 = a3.channel.writeAndFlush((Object)a);
            if (a2 != null) {
                a6.addListeners(a2);
            }
            a6.addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
            return;
        }
        a3.channel.eventLoop().execute((Runnable)new NetworkManager$4(a3, a4, a5, a, a2));
    }

    public NetworkManager(EnumPacketDirection enumPacketDirection) {
        NetworkManager a;
        NetworkManager networkManager = a;
        networkManager.outboundPacketsQueue = Queues.newConcurrentLinkedQueue();
        NetworkManager networkManager2 = a;
        networkManager.field_181680_j = new ReentrantReadWriteLock();
        networkManager.direction = enumPacketDirection;
    }

    public void sendPacket(Packet a) {
        NetworkManager a2;
        if (a2.getIsencrypted()) {
            NetworkManager networkManager = a2;
            networkManager.<clinit>();
            networkManager.dispatchPacket(a, null);
            return;
        }
        a2.field_181680_j.writeLock().lock();
        try {
            a2.outboundPacketsQueue.add(new NetworkManager$InboundHandlerTuplePacketListener(a, null));
            return;
        }
        finally {
            a2.field_181680_j.writeLock().unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void sendPacket(Packet a, GenericFutureListener a2, GenericFutureListener ... a3) {
        NetworkManager a4;
        if (a4.getIsencrypted()) {
            NetworkManager networkManager = a4;
            networkManager.<clinit>();
            networkManager.dispatchPacket(a, (GenericFutureListener[])ArrayUtils.add((Object[])a3, (int)0, (Object)a2));
            return;
        }
        a4.field_181680_j.writeLock().lock();
        try {
            a4.outboundPacketsQueue.add(new NetworkManager$InboundHandlerTuplePacketListener(a, (GenericFutureListener[])ArrayUtils.add((Object[])a3, (int)0, (Object)a2)));
            return;
        }
        finally {
            a4.field_181680_j.writeLock().unlock();
        }
    }

    public boolean hasNoChannel() {
        NetworkManager a;
        if (a.channel == null) {
            return true;
        }
        return false;
    }

    public IChatComponent getExitMessage() {
        NetworkManager a;
        return a.terminationReason;
    }

    public SocketAddress getRemoteAddress() {
        NetworkManager a;
        return a.socketAddress;
    }

    public static Channel access$000(NetworkManager a) {
        return a.channel;
    }

    public void closeChannel(IChatComponent a) {
        NetworkManager a2;
        if (a2.channel.isOpen()) {
            a2.channel.close().awaitUninterruptibly();
            a2.terminationReason = a;
        }
    }

    public void checkDisconnected() {
        NetworkManager a;
        a.channel.config().setAutoRead(false);
    }

    public void channelActive(ChannelHandlerContext a) throws Exception {
        NetworkManager a2;
        NetworkManager networkManager = a2;
        NetworkManager networkManager2 = a2;
        super.channelActive(a);
        networkManager.channel = a.channel();
        networkManager.socketAddress = networkManager2.channel.remoteAddress();
        try {
            a2.setConnectionState(EnumConnectionState.STATUS);
            return;
        }
        catch (Throwable a3) {
            logger.fatal((Object)a3);
            return;
        }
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

