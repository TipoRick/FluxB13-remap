/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import net.minecraft.client.Minecraft;

public class Minecraft$8
implements Runnable {
    public final Minecraft field_152128_a;

    @Override
    public void run() {
        Minecraft$8 a;
        a.field_152128_a.updateDisplayMode();
    }

    public Minecraft$8(Minecraft a) {
        Minecraft$8 a2;
        a2.field_152128_a = a;
    }
}

