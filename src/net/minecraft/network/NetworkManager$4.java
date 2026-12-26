/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelFuture
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.util.concurrent.GenericFutureListener
 */
package net.minecraft.network;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.GenericFutureListener;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;

public class NetworkManager$4
implements Runnable {
    public final EnumConnectionState field_181130_a;
    public final Packet field_181132_c;
    public final GenericFutureListener[] field_181133_d;
    public final NetworkManager field_181134_e;
    public final EnumConnectionState field_181131_b;

    /*
     * WARNING - void declaration
     */
    public NetworkManager$4(NetworkManager networkManager, EnumConnectionState enumConnectionState, EnumConnectionState enumConnectionState2, Packet packet, GenericFutureListener[] genericFutureListenerArray) {
        void a;
        NetworkManager$4 a2;
        NetworkManager$4 networkManager$4 = a2;
        a2.field_181134_e = a;
        networkManager$4.field_181130_a = enumConnectionState;
        networkManager$4.field_181131_b = enumConnectionState2;
        a2.field_181132_c = packet;
        a2.field_181133_d = genericFutureListenerArray;
    }

    @Override
    public void run() {
        NetworkManager$4 a;
        NetworkManager$4 networkManager$4 = a;
        if (networkManager$4.field_181130_a != networkManager$4.field_181131_b) {
            NetworkManager$4 networkManager$42 = a;
            networkManager$42.field_181134_e.setConnectionState(networkManager$42.field_181130_a);
        }
        NetworkManager$4 networkManager$43 = a;
        ChannelFuture a2 = NetworkManager.access$000(networkManager$43.field_181134_e).writeAndFlush((Object)a.field_181132_c);
        if (networkManager$43.field_181133_d != null) {
            a2.addListeners(a.field_181133_d);
        }
        a2.addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
}

