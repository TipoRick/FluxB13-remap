/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;

public class Minecraft$12
implements Callable {
    public final Minecraft field_90055_a;

    public String call() throws Exception {
        Minecraft$12 a;
        return a.field_90055_a.currentScreen.getClass().getCanonicalName();
    }

    public Minecraft$12(Minecraft a) {
        Minecraft$12 a2;
        a2.field_90055_a = a;
    }
}

