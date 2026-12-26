/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 */
package net.minecraft.client.network;

import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.multiplayer.ServerData$ServerResourceMode;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetHandlerPlayClient$3;
import net.minecraft.client.network.NetHandlerPlayClient$3$1$1;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.client.C19PacketResourcePackStatus$Action;

public class NetHandlerPlayClient$3$1
implements GuiYesNoCallback {
    public final NetHandlerPlayClient$3 field_175395_a;

    public NetHandlerPlayClient$3$1(NetHandlerPlayClient$3 a) {
        NetHandlerPlayClient$3$1 a2;
        a2.field_175395_a = a;
    }

    @Override
    public void confirmClicked(boolean bl, int n) {
        NetHandlerPlayClient$3$1 netHandlerPlayClient$3$1;
        NetHandlerPlayClient$3$1 a;
        NetHandlerPlayClient.access$102(a.field_175395_a.field_178899_c, Minecraft.getMinecraft());
        if (bl) {
            if (NetHandlerPlayClient.access$100(a.field_175395_a.field_178899_c).getCurrentServerData() != null) {
                NetHandlerPlayClient.access$100(a.field_175395_a.field_178899_c).getCurrentServerData().setResourceMode(ServerData$ServerResourceMode.DISABLED);
            }
            NetHandlerPlayClient$3$1 netHandlerPlayClient$3$12 = a;
            netHandlerPlayClient$3$1 = netHandlerPlayClient$3$12;
            NetHandlerPlayClient.access$000(netHandlerPlayClient$3$12.field_175395_a.field_178899_c).sendPacket(new C19PacketResourcePackStatus(a.field_175395_a.field_178900_a, C19PacketResourcePackStatus$Action.SUCCESSFULLY_LOADED));
            Futures.addCallback((ListenableFuture)NetHandlerPlayClient.access$100(netHandlerPlayClient$3$12.field_175395_a.field_178899_c).getResourcePackRepository().downloadResourcePack(a.field_175395_a.field_178898_b, a.field_175395_a.field_178900_a), (FutureCallback)new NetHandlerPlayClient$3$1$1(a));
        } else {
            if (NetHandlerPlayClient.access$100(a.field_175395_a.field_178899_c).getCurrentServerData() != null) {
                NetHandlerPlayClient.access$100(a.field_175395_a.field_178899_c).getCurrentServerData().setResourceMode(ServerData$ServerResourceMode.PROMPT);
            }
            NetHandlerPlayClient$3$1 netHandlerPlayClient$3$13 = a;
            netHandlerPlayClient$3$1 = netHandlerPlayClient$3$13;
            NetHandlerPlayClient.access$000(netHandlerPlayClient$3$13.field_175395_a.field_178899_c).sendPacket(new C19PacketResourcePackStatus(a.field_175395_a.field_178900_a, C19PacketResourcePackStatus$Action.SUCCESSFULLY_LOADED));
            NetHandlerPlayClient.access$000(netHandlerPlayClient$3$13.field_175395_a.field_178899_c).sendPacket(new C19PacketResourcePackStatus(a.field_175395_a.field_178900_a, C19PacketResourcePackStatus$Action.ACCEPTED));
        }
        ServerList.func_147414_b(NetHandlerPlayClient.access$100(netHandlerPlayClient$3$1.field_175395_a.field_178899_c).getCurrentServerData());
        NetHandlerPlayClient.access$100(a.field_175395_a.field_178899_c).displayGuiScreen(null);
    }
}

