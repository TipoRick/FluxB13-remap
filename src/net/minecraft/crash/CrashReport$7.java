/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;

public class CrashReport$7
implements Callable {
    public final Minecraft mc;

    public CrashReport$7(Minecraft a) {
        CrashReport$7 a2;
        a2.mc = a;
    }

    public String call() {
        return OpenGlHelper.getLogText();
    }
}

