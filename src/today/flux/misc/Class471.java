/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.misc.Class1305;

public class Class471 {
    public long longValue;
    public long longValue2;

    private void method243() {
        Class471 a;
        Class471 class471 = a;
        class471.longValue2 = 0L;
        class471.longValue = 0L;
    }

    public void method244() {
        Class471 a;
        if (Class1305.flag && a.longValue == 0L) {
            a.longValue = System.nanoTime();
        }
    }

    public void method245() {
        Class471 a;
        if (Class1305.flag && a.longValue != 0L) {
            a.longValue2 += System.nanoTime() - a.longValue;
            a.longValue = 0L;
        }
    }

    public static void method246(Class471 a) {
        a.method243();
    }

    public Class471() {
        Class471 a;
        Class471 class471 = a;
        class471.longValue = 0L;
        class471.longValue2 = 0L;
    }
}

