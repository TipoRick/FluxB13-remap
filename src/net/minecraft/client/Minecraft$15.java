/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.Sys
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;
import org.lwjgl.Sys;

public class Minecraft$15
implements Callable {
    public final Minecraft field_74503_a;

    public String call() {
        return Sys.getVersion();
    }

    public Minecraft$15(Minecraft a) {
        Minecraft$15 a2;
        a2.field_74503_a = a;
    }
}

