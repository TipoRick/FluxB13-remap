/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;

public class Minecraft$16
implements Callable {
    public final Minecraft field_79002_a;

    public Minecraft$16(Minecraft a) {
        Minecraft$16 a2;
        a2.field_79002_a = a;
    }

    public String call() {
        return new StringBuilder().insert(0, GL11.glGetString((int)7937)).append(" GL version ").append(GL11.glGetString((int)7938)).append(", ").append(GL11.glGetString((int)7936)).toString();
    }
}

