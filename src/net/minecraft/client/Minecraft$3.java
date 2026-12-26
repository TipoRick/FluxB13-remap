/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;

public class Minecraft$3
implements Callable {
    public final Minecraft field_90046_a;

    public Minecraft$3(Minecraft a) {
        Minecraft$3 a2;
        a2.field_90046_a = a;
    }

    public String call() throws Exception {
        return "Client (map_client.txt)";
    }
}

