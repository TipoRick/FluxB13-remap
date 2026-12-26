/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public final class Class840
extends Enum {
    public static final /* enum */ Class840 class840;
    public static final /* enum */ Class840 class8402;
    private static final Class840[] array;
    public static final /* enum */ Class840 class8403;

    public static Class840[] method2262() {
        return (Class840[])array.clone();
    }

    static {
        class8402 = new Class840("FastAlts", 0);
        class840 = new Class840("ZarGen", 1);
        class8403 = new Class840("AltGen", 2);
        Class840[] class840Array = new Class840[3];
        class840Array[0] = class8402;
        class840Array[1] = class840;
        class840Array[2] = class8403;
        array = class840Array;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Class840() {
        void var2_-1;
        void var1_-1;
        Class840 a;
    }

    public static Class840 method2263(String a) {
        return Enum.valueOf(Class840.class, a);
    }
}

