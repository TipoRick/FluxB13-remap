/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.FutureCallback
 */
package net.minecraft.client.network;

import com.google.common.util.concurrent.FutureCallback;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.client.C19PacketResourcePackStatus$Action;

public class NetHandlerPlayClient$1
implements FutureCallback {
    public final String field_146300_a;
    public final NetHandlerPlayClient field_146299_f;

    public void onSuccess(Object a) {
        NetHandlerPlayClient$1 a2;
        NetHandlerPlayClient.access$000(a2.field_146299_f).sendPacket(new C19PacketResourcePackStatus(a2.field_146300_a, C19PacketResourcePackStatus$Action.ACCEPTED));
    }

    public void onFailure(Throwable a) {
        NetHandlerPlayClient$1 a2;
        NetHandlerPlayClient.access$000(a2.field_146299_f).sendPacket(new C19PacketResourcePackStatus(a2.field_146300_a, C19PacketResourcePackStatus$Action.FAILED_DOWNLOAD));
    }

    /*
     * WARNING - void declaration
     */
    public NetHandlerPlayClient$1(NetHandlerPlayClient netHandlerPlayClient, String string) {
        NetHandlerPlayClient$1 a;
        void a2;
        a.field_146299_f = a2;
        a.field_146300_a = string;
    }
}

