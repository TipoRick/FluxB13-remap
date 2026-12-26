/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;

public class Minecraft$18
implements Callable {
    public final Minecraft field_82887_a;

    public Minecraft$18(Minecraft a) {
        Minecraft$18 a2;
        a2.field_82887_a = a;
    }

    public String call() {
        Minecraft$18 a;
        if (a.field_82887_a.gameSettings.anaglyph) {
            return "Yes";
        }
        return "No";
    }
}

