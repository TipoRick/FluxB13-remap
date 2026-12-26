/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;

public class Minecraft$5
implements Callable {
    public final Minecraft field_142056_a;

    public Minecraft$5(Minecraft a) {
        Minecraft$5 a2;
        a2.field_142056_a = a;
    }

    public String call() throws Exception {
        Minecraft$5 a;
        return Minecraft.access$100(a.field_142056_a).getCurrentLanguage().toString();
    }
}

