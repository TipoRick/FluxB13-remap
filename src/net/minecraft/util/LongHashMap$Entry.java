/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.LongHashMap;

public class LongHashMap$Entry {
    public Object value;
    public final long key;
    public final int hash;
    public LongHashMap$Entry nextEntry;

    public final String toString() {
        LongHashMap$Entry a;
        return a.getKey() + "=" + a.getValue();
    }

    public final boolean equals(Object a) {
        Object a2;
        Object a3;
        Long a4;
        LongHashMap$Entry a5;
        if (!(a instanceof LongHashMap$Entry)) {
            return false;
        }
        LongHashMap$Entry a6 = (LongHashMap$Entry)a;
        Long a7 = a5.getKey();
        if ((a7 == (a4 = Long.valueOf(a6.getKey())) || a7 != null && a7.equals(a4)) && ((a3 = a5.getValue()) == (a2 = a6.getValue()) || a3 != null && a3.equals(a2))) {
            return true;
        }
        return false;
    }

    public final Object getValue() {
        LongHashMap$Entry a;
        return a.value;
    }

    /*
     * WARNING - void declaration
     */
    public LongHashMap$Entry(int n, long l, Object object, LongHashMap$Entry longHashMap$Entry) {
        void a;
        void a2;
        void a3;
        LongHashMap$Entry a4;
        LongHashMap$Entry longHashMap$Entry2 = a4;
        LongHashMap$Entry longHashMap$Entry3 = a4;
        longHashMap$Entry3.value = a3;
        longHashMap$Entry3.nextEntry = a2;
        longHashMap$Entry2.key = a;
        longHashMap$Entry2.hash = n;
    }

    public final int hashCode() {
        LongHashMap$Entry a;
        return LongHashMap.access$000(a.key);
    }

    public final long getKey() {
        LongHashMap$Entry a;
        return a.key;
    }
}

