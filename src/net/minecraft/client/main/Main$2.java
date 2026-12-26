/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.main;

import net.minecraft.client.Minecraft;

public final class Main$2
extends Thread {
    @Override
    public void run() {
        Minecraft.checkWindowResize();
    }

    public Main$2(String a) {
        super(a);
        Main$2 a2;
    }
}

