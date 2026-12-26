/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public final class Class74
extends Enum {
    public static final /* enum */ Class74 class74 = new Class74("Category", 0);
    private static final Class74[] array;
    public static final /* enum */ Class74 class742;

    static {
        class742 = new Class74("Module", 1);
        Class74[] class74Array = new Class74[2];
        class74Array[0] = class74;
        class74Array[1] = class742;
        array = class74Array;
    }

    public static Class74 method2062(String a) {
        return Enum.valueOf(Class74.class, a);
    }

    public static Class74[] method2063() {
        return (Class74[])array.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Class74() {
        void var2_-1;
        void var1_-1;
        Class74 a;
    }
}

