/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.concurrent.GenericFutureListener
 */
package net.minecraft.network;

import io.netty.util.concurrent.GenericFutureListener;
import net.minecraft.network.Packet;

public class NetworkManager$InboundHandlerTuplePacketListener {
    private final GenericFutureListener[] futureListeners;
    private final Packet packet;

    public static Packet access$100(NetworkManager$InboundHandlerTuplePacketListener a) {
        return a.packet;
    }

    /*
     * WARNING - void declaration
     */
    public NetworkManager$InboundHandlerTuplePacketListener(Packet packet, GenericFutureListener ... genericFutureListenerArray) {
        void a;
        NetworkManager$InboundHandlerTuplePacketListener a2;
        NetworkManager$InboundHandlerTuplePacketListener networkManager$InboundHandlerTuplePacketListener = a2;
        networkManager$InboundHandlerTuplePacketListener.packet = a;
        networkManager$InboundHandlerTuplePacketListener.futureListeners = genericFutureListenerArray;
    }

    public static GenericFutureListener[] access$200(NetworkManager$InboundHandlerTuplePacketListener a) {
        return a.futureListeners;
    }
}

