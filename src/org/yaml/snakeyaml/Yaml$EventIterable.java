/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;
import net.minecraft.world.gen.layer.IntCache;

public class Yaml$EventIterable
implements Callable {
    public final CrashReport crashReport;

    public Yaml$EventIterable(CrashReport a) {
        Yaml$EventIterable a2;
        a2.crashReport = a;
    }

    public Object method2338() throws Exception {
        return IntCache.getCacheSizes();
    }
}

