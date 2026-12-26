/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.network;

import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetHandlerPlayClient$3$1;
import net.minecraft.client.resources.I18n;

public class NetHandlerPlayClient$3
implements Runnable {
    public final NetHandlerPlayClient field_178899_c;
    public final String field_178900_a;
    public final String field_178898_b;

    /*
     * WARNING - void declaration
     */
    public NetHandlerPlayClient$3(NetHandlerPlayClient netHandlerPlayClient, String string, String string2) {
        NetHandlerPlayClient$3 a;
        void a2;
        a.field_178899_c = a2;
        a.field_178900_a = string;
        a.field_178898_b = string2;
    }

    @Override
    public void run() {
        NetHandlerPlayClient$3 a;
        NetHandlerPlayClient.access$100(a.field_178899_c).displayGuiScreen(new GuiYesNo(new NetHandlerPlayClient$3$1(a), I18n.format("multiplayer.texturePrompt.line1", new Object[0]), I18n.format("multiplayer.texturePrompt.line2", new Object[0]), 0));
    }
}

