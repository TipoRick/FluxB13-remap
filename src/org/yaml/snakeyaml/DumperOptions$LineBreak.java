/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

public final class DumperOptions$LineBreak
extends Enum {
    private String lineBreak;
    public static final /* enum */ DumperOptions$LineBreak WIN;
    private static final DumperOptions$LineBreak[] $VALUES;
    public static final /* enum */ DumperOptions$LineBreak MAC;
    public static final /* enum */ DumperOptions$LineBreak UNIX;

    public String getString() {
        DumperOptions$LineBreak a;
        return a.lineBreak;
    }

    public String toString() {
        DumperOptions$LineBreak a;
        return new StringBuilder().insert(0, "Line break: ").append(a.name()).toString();
    }

    static {
        MAC = new DumperOptions$LineBreak("WIN", 0, "\r\n");
        UNIX = new DumperOptions$LineBreak("MAC", 1, "\r");
        WIN = new DumperOptions$LineBreak("UNIX", 2, "\n");
        DumperOptions$LineBreak[] dumperOptions$LineBreakArray = new DumperOptions$LineBreak[3];
        dumperOptions$LineBreakArray[0] = MAC;
        dumperOptions$LineBreakArray[1] = UNIX;
        dumperOptions$LineBreakArray[2] = WIN;
        $VALUES = dumperOptions$LineBreakArray;
    }

    public static DumperOptions$LineBreak getPlatformLineBreak() {
        int a;
        String a2 = System.getProperty("line.separator");
        DumperOptions$LineBreak[] a3 = DumperOptions$LineBreak.values();
        int a4 = a3.length;
        int n = a = 0;
        while (n < a4) {
            DumperOptions$LineBreak a5 = a3[a];
            if (a5.lineBreak.equals(a2)) {
                return a5;
            }
            n = ++a;
        }
        return WIN;
    }

    public static DumperOptions$LineBreak valueOf(String a) {
        return Enum.valueOf(DumperOptions$LineBreak.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DumperOptions$LineBreak() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        DumperOptions$LineBreak a;
        a.lineBreak = var3_2;
    }

    public static DumperOptions$LineBreak[] values() {
        return (DumperOptions$LineBreak[])$VALUES.clone();
    }
}

