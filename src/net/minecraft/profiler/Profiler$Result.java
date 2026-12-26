/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.profiler;

public final class Profiler$Result
implements Comparable {
    public String field_76331_c;
    public double field_76332_a;
    public double field_76330_b;

    /*
     * WARNING - void declaration
     */
    public Profiler$Result(String string, double d, double d2) {
        void a;
        void a2;
        Profiler$Result a3;
        Profiler$Result profiler$Result = a3;
        a3.field_76331_c = a2;
        profiler$Result.field_76330_b = a;
        profiler$Result.field_76332_a = d2;
    }

    public int compareTo(Profiler$Result a) {
        Profiler$Result a2;
        if (a.field_76330_b < a2.field_76330_b) {
            return -1;
        }
        if (a.field_76330_b > a2.field_76330_b) {
            return 1;
        }
        return a.field_76331_c.compareTo(a2.field_76331_c);
    }

    public int compareTo(Object a) {
        Profiler$Result a2;
        return a2.compareTo((Profiler$Result)a);
    }

    public int func_76329_a() {
        Profiler$Result a;
        return (a.field_76331_c.hashCode() & 0xAAAAAA) + 0x444444;
    }
}

