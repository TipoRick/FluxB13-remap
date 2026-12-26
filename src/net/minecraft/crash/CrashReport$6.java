/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

import java.lang.management.ManagementFactory;
import java.util.List;
import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;

public class CrashReport$6
implements Callable {
    public final CrashReport field_71488_a;

    public CrashReport$6(CrashReport a) {
        CrashReport$6 a2;
        a2.field_71488_a = a;
    }

    public String call() throws Exception {
        List<String> a = ManagementFactory.getRuntimeMXBean().getInputArguments();
        int a2 = 0;
        StringBuilder a3 = new StringBuilder();
        for (String a4 : a) {
            if (!a4.startsWith("-X")) continue;
            if (a2++ > 0) {
                a3.append(" ");
            }
            a3.append((Object)a4);
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a2;
        objectArray[1] = a3.toString();
        return String.format("%d total; %s", objectArray);
    }
}

