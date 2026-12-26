/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public final class Class1797
extends Enum {
    public static final /* enum */ Class1797 class1797 = new Class1797("BOOTS", 0);
    private static final Class1797[] array;
    public static final /* enum */ Class1797 class17972;
    public static final /* enum */ Class1797 class17973;
    public static final /* enum */ Class1797 class17974;

    static {
        class17972 = new Class1797("LEGGINGS", 1);
        class17973 = new Class1797("CHEST_PLATE", 2);
        class17974 = new Class1797("HELMET", 3);
        Class1797[] class1797Array = new Class1797[4];
        class1797Array[0] = class1797;
        class1797Array[1] = class17972;
        class1797Array[2] = class17973;
        class1797Array[3] = class17974;
        array = class1797Array;
    }

    public static Class1797 method2416(String a) {
        return Enum.valueOf(Class1797.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Class1797() {
        void var2_-1;
        void var1_-1;
        Class1797 a;
    }

    public static Class1797[] method2417() {
        return (Class1797[])array.clone();
    }
}

