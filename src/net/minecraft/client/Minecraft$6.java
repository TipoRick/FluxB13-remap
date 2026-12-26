/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;

public class Minecraft$6
implements Callable {
    public final Minecraft field_151425_a;

    public String call() throws Exception {
        Minecraft$6 a;
        if (a.field_151425_a.mcProfiler.profilingEnabled) {
            return a.field_151425_a.mcProfiler.getNameOfLastSection();
        }
        return "N/A (disabled)";
    }

    public Minecraft$6(Minecraft a) {
        Minecraft$6 a2;
        a2.field_151425_a = a;
    }
}

