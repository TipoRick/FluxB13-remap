/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.introspector;

public abstract class Property
implements Comparable {
    private final String name;
    private final Class type;

    public Class getType() {
        Property a;
        return a.type;
    }

    public String getName() {
        Property a;
        return a.name;
    }

    public String toString() {
        Property a;
        return new StringBuilder().insert(0, a.getName()).append(" of ").append(a.getType()).toString();
    }

    public static String method1115(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 3 << 1;
        int cfr_ignored_0 = 2 << 3 ^ 1;
        int n4 = n2;
        int n5 = 3 << 3 ^ 3;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public Property(String string, Class clazz) {
        void a;
        Property a2;
        Property property = a2;
        property.name = a;
        property.type = clazz;
    }

    public boolean isWritable() {
        return true;
    }

    public boolean isReadable() {
        return true;
    }

    public int hashCode() {
        Property a;
        return a.name.hashCode() + a.type.hashCode();
    }

    public abstract Class[] getActualTypeArguments();

    public boolean equals(Object a) {
        if (a instanceof Property) {
            Property a2;
            Property a3 = (Property)a;
            if (a2.name.equals(a3.getName()) && a2.type.equals(a3.getType())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int compareTo(Property a) {
        Property a2;
        return a2.name.compareTo(a.name);
    }

    public abstract Object get(Object var1);

    public abstract void set(Object var1, Object var2) throws Exception;
}

