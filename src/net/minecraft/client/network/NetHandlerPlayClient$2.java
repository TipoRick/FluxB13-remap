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

public class NetHandlerPlayClient$2
implements FutureCallback {
    public final NetHandlerPlayClient field_178896_b;
    public final String field_178897_a;

    /*
     * WARNING - void declaration
     */
    public NetHandlerPlayClient$2(NetHandlerPlayClient netHandlerPlayClient, String string) {
        NetHandlerPlayClient$2 a;
        void a2;
        a.field_178896_b = a2;
        a.field_178897_a = string;
    }

    public void onSuccess(Object a) {
        NetHandlerPlayClient$2 a2;
        NetHandlerPlayClient.access$000(a2.field_178896_b).sendPacket(new C19PacketResourcePackStatus(a2.field_178897_a, C19PacketResourcePackStatus$Action.ACCEPTED));
    }

    public void onFailure(Throwable a) {
        NetHandlerPlayClient$2 a2;
        NetHandlerPlayClient.access$000(a2.field_178896_b).sendPacket(new C19PacketResourcePackStatus(a2.field_178897_a, C19PacketResourcePackStatus$Action.FAILED_DOWNLOAD));
    }
}

