/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.FutureCallback
 */
package net.minecraft.client.network;

import com.google.common.util.concurrent.FutureCallback;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetHandlerPlayClient$3$1;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.client.C19PacketResourcePackStatus$Action;

public class NetHandlerPlayClient$3$1$1
implements FutureCallback {
    public final NetHandlerPlayClient$3$1 field_178886_a;

    public void onFailure(Throwable a) {
        NetHandlerPlayClient$3$1$1 a2;
        NetHandlerPlayClient.access$000(a2.field_178886_a.field_175395_a.field_178899_c).sendPacket(new C19PacketResourcePackStatus(a2.field_178886_a.field_175395_a.field_178900_a, C19PacketResourcePackStatus$Action.FAILED_DOWNLOAD));
    }

    public NetHandlerPlayClient$3$1$1(NetHandlerPlayClient$3$1 a) {
        NetHandlerPlayClient$3$1$1 a2;
        a2.field_178886_a = a;
    }

    public void onSuccess(Object a) {
        NetHandlerPlayClient$3$1$1 a2;
        NetHandlerPlayClient.access$000(a2.field_178886_a.field_175395_a.field_178899_c).sendPacket(new C19PacketResourcePackStatus(a2.field_178886_a.field_175395_a.field_178900_a, C19PacketResourcePackStatus$Action.ACCEPTED));
    }
}

