/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;

public class Minecraft$17
implements Callable {
    public final Minecraft field_74500_a;

    public Minecraft$17(Minecraft a) {
        Minecraft$17 a2;
        a2.field_74500_a = a;
    }

    public String call() {
        return OpenGlHelper.getCpu();
    }
}

