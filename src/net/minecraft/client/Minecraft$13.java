/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;

public class Minecraft$13
implements Callable {
    public final Minecraft field_90053_a;

    public Minecraft$13(Minecraft a) {
        Minecraft$13 a2;
        a2.field_90053_a = a;
    }

    public String call() throws Exception {
        Minecraft$13 a;
        return a.field_90053_a.currentScreen.getClass().getCanonicalName();
    }
}

