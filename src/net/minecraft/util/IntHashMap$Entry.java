/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.IntHashMap;

public class IntHashMap$Entry {
    public final int hashEntry;
    public Object valueEntry;
    public IntHashMap$Entry nextEntry;
    public final int slotHash;

    public final String toString() {
        IntHashMap$Entry a;
        return a.hashCode() + "=" + a.getValue();
    }

    /*
     * WARNING - void declaration
     */
    public IntHashMap$Entry(int n, int n2, Object object, IntHashMap$Entry intHashMap$Entry) {
        void a;
        void a2;
        void a3;
        IntHashMap$Entry a4;
        IntHashMap$Entry intHashMap$Entry2 = a4;
        IntHashMap$Entry intHashMap$Entry3 = a4;
        intHashMap$Entry3.valueEntry = a3;
        intHashMap$Entry3.nextEntry = a2;
        intHashMap$Entry2.slotHash = a;
        intHashMap$Entry2.hashEntry = n;
    }

    public final Object getValue() {
        IntHashMap$Entry a;
        return a.valueEntry;
    }

    public final int getHash() {
        IntHashMap$Entry a;
        return IntHashMap.access$000(a.slotHash);
    }

    public final boolean equals(Object a) {
        Object a2;
        Object a3;
        Integer a4;
        IntHashMap$Entry a5;
        if (!(a instanceof IntHashMap$Entry)) {
            return false;
        }
        IntHashMap$Entry a6 = (IntHashMap$Entry)a;
        Integer a7 = a5.hashCode();
        if ((a7 == (a4 = Integer.valueOf(a6.hashCode())) || a7 != null && ((Object)a7).equals(a4)) && ((a3 = a5.getValue()) == (a2 = a6.getValue()) || a3 != null && a3.equals(a2))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        IntHashMap$Entry a;
        return a.slotHash;
    }
}

