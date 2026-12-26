/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

public final class DumperOptions$Version
extends Enum {
    public static final /* enum */ DumperOptions$Version V1_0;
    public static final /* enum */ DumperOptions$Version V1_1;
    private Integer[] version;
    private static final DumperOptions$Version[] $VALUES;

    static {
        Integer[] integerArray = new Integer[2];
        integerArray[0] = 1;
        integerArray[1] = 0;
        V1_1 = new DumperOptions$Version("V1_0", 0, integerArray);
        Integer[] integerArray2 = new Integer[2];
        integerArray2[0] = 1;
        integerArray2[1] = 1;
        V1_0 = new DumperOptions$Version("V1_1", 1, integerArray2);
        DumperOptions$Version[] dumperOptions$VersionArray = new DumperOptions$Version[2];
        dumperOptions$VersionArray[0] = V1_1;
        dumperOptions$VersionArray[1] = V1_0;
        $VALUES = dumperOptions$VersionArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DumperOptions$Version() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        DumperOptions$Version a;
        a.version = var3_2;
    }

    public static DumperOptions$Version[] values() {
        return (DumperOptions$Version[])$VALUES.clone();
    }

    public int major() {
        DumperOptions$Version a;
        return a.version[0];
    }

    public static DumperOptions$Version valueOf(String a) {
        return Enum.valueOf(DumperOptions$Version.class, a);
    }

    public String getRepresentation() {
        DumperOptions$Version a;
        return a.version[0] + "." + a.version[1];
    }

    public int minor() {
        DumperOptions$Version a;
        return a.version[1];
    }

    public String toString() {
        DumperOptions$Version a;
        return new StringBuilder().insert(0, "Version: ").append(a.getRepresentation()).toString();
    }
}

