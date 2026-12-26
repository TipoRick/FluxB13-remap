/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import net.minecraft.client.Minecraft;

public class Minecraft$11
extends Thread {
    public final Minecraft field_74536_a;

    @Override
    public void run() {
        Minecraft$11 a;
        Minecraft$11 minecraft$11 = a;
        while (minecraft$11.field_74536_a.enableGLErrorChecking) {
            try {
                Thread.sleep(Integer.MAX_VALUE);
                minecraft$11 = a;
            }
            catch (InterruptedException interruptedException) {
                minecraft$11 = a;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public Minecraft$11(Minecraft minecraft, String string) {
        Minecraft$11 a;
        void a2;
        a.field_74536_a = a2;
        super(string);
    }
}

