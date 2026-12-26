/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.crash.CrashReport;

public class Minecraft$7
implements Callable {
    public final CrashReport crashReport;

    public Minecraft$7(CrashReport crashReport) {
        Minecraft$7 a;
        a.crashReport = crashReport;
    }

    public String call() {
        return OpenGlHelper.getCpu();
    }
}

