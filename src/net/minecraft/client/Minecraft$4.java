/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;

public class Minecraft$4
implements Callable {
    public final Minecraft field_90048_a;

    public Minecraft$4(Minecraft a) {
        Minecraft$4 a2;
        a2.field_90048_a = a;
    }

    public String call() throws Exception {
        Minecraft$4 a;
        StringBuilder a2 = new StringBuilder();
        for (Object a3 : a.field_90048_a.gameSettings.resourcePacks) {
            if (a2.length() > 0) {
                a2.append(", ");
            }
            a2.append(a3);
            if (!a.field_90048_a.gameSettings.incompatibleResourcePacks.contains(a3)) continue;
            a2.append(" (incompatible)");
        }
        return a2.toString();
    }
}

