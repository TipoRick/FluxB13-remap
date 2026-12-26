/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.IntHashMap$Entry;

public class IntHashMap {
    private transient int count;
    private final float growFactor = 0.75f;
    private transient IntHashMap$Entry[] slots = new IntHashMap$Entry[16];
    private int threshold;

    public IntHashMap() {
        IntHashMap a;
        IntHashMap intHashMap = a;
        intHashMap.threshold = 12;
        intHashMap.growFactor = 0.75f;
    }

    public Object lookup(int a) {
        IntHashMap a2;
        IntHashMap$Entry a3;
        int a4 = IntHashMap.computeHash(a);
        IntHashMap$Entry intHashMap$Entry = a3 = a2.slots[IntHashMap.getSlotIndex(a4, a2.slots.length)];
        while (intHashMap$Entry != null) {
            if (a3.slotHash == a) {
                return a3.valueEntry;
            }
            intHashMap$Entry = a3.nextEntry;
        }
        return null;
    }

    public boolean containsItem(int a) {
        IntHashMap a2;
        if (a2.removeEntry(a) != null) {
            return true;
        }
        return false;
    }

    private void copyTo(IntHashMap$Entry[] a) {
        int a2;
        IntHashMap a3;
        IntHashMap$Entry[] a4 = a3.slots;
        int a5 = a.length;
        int n = a2 = 0;
        while (n < a4.length) {
            IntHashMap$Entry a6 = a4[a2];
            if (a6 != null) {
                IntHashMap$Entry a7;
                a4[a2] = null;
                do {
                    IntHashMap$Entry intHashMap$Entry = a6;
                    a7 = intHashMap$Entry.nextEntry;
                    int a8 = IntHashMap.getSlotIndex(intHashMap$Entry.hashEntry, a5);
                    intHashMap$Entry.nextEntry = a[a8];
                    a[a8] = a6;
                } while ((a6 = a7) != null);
            }
            n = ++a2;
        }
    }

    public static String method2899(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 2 << 1;
        int n5 = 4 << 4 ^ (3 << 2 ^ 1);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public void clearMap() {
        int a;
        IntHashMap a2;
        IntHashMap$Entry[] a3 = a2.slots;
        int n = a = 0;
        while (n < a3.length) {
            a3[a++] = null;
            n = a;
        }
        a2.count = 0;
    }

    private static int getSlotIndex(int a, int a2) {
        return a & a2 - 1;
    }

    public final IntHashMap$Entry lookupEntry(int a) {
        IntHashMap$Entry a2;
        IntHashMap$Entry a3;
        IntHashMap a4;
        int a5 = IntHashMap.getSlotIndex(IntHashMap.computeHash(a), a4.slots.length);
        IntHashMap$Entry intHashMap$Entry = a3 = (a2 = a4.slots[a5]);
        while (intHashMap$Entry != null) {
            IntHashMap$Entry intHashMap$Entry2 = a3;
            IntHashMap$Entry a6 = intHashMap$Entry2.nextEntry;
            if (intHashMap$Entry2.slotHash == a) {
                --a4.count;
                if (a2 == a3) {
                    a4.slots[a5] = a6;
                    return a3;
                }
                a2.nextEntry = a6;
                return a3;
            }
            a2 = a3;
            intHashMap$Entry = a6;
        }
        return a3;
    }

    public Object removeObject(int a) {
        IntHashMap a2;
        IntHashMap$Entry a3 = a2.lookupEntry(a);
        if (a3 == null) {
            return null;
        }
        return a3.valueEntry;
    }

    private void insert(int a, int a2, Object a3, int a4) {
        IntHashMap a5;
        IntHashMap intHashMap = a5;
        IntHashMap$Entry a6 = intHashMap.slots[a4];
        intHashMap.slots[a4] = new IntHashMap$Entry(a, a2, a3, a6);
        int n = intHashMap.count;
        intHashMap.count = n + 1;
        if (n >= a5.threshold) {
            IntHashMap intHashMap2 = a5;
            intHashMap2.grow(2 * intHashMap2.slots.length);
        }
    }

    private static int computeHash(int a) {
        int n = a;
        a = n ^ n >>> 20 ^ a >>> 12;
        return a ^ a >>> 7 ^ a >>> 4;
    }

    public void addKey(int a, Object a2) {
        IntHashMap$Entry a3;
        IntHashMap a4;
        int a5 = IntHashMap.computeHash(a);
        int a6 = IntHashMap.getSlotIndex(a5, a4.slots.length);
        IntHashMap$Entry intHashMap$Entry = a3 = a4.slots[a6];
        while (intHashMap$Entry != null) {
            if (a3.slotHash == a) {
                a3.valueEntry = a2;
                return;
            }
            intHashMap$Entry = a3.nextEntry;
        }
        a4.insert(a5, a, a2, a6);
    }

    public static int access$000(int a) {
        return IntHashMap.computeHash(a);
    }

    public final IntHashMap$Entry removeEntry(int a) {
        IntHashMap a2;
        IntHashMap$Entry a3;
        int a4 = IntHashMap.computeHash(a);
        IntHashMap$Entry intHashMap$Entry = a3 = a2.slots[IntHashMap.getSlotIndex(a4, a2.slots.length)];
        while (intHashMap$Entry != null) {
            if (a3.slotHash == a) {
                return a3;
            }
            intHashMap$Entry = a3.nextEntry;
        }
        return null;
    }

    private void grow(int a) {
        IntHashMap a2;
        if (a2.slots.length == 0x40000000) {
            a2.threshold = Integer.MAX_VALUE;
            return;
        }
        IntHashMap$Entry[] intHashMap$EntryArray = new IntHashMap$Entry[a];
        a2.copyTo(intHashMap$EntryArray);
        a2.slots = intHashMap$EntryArray;
        a2.getClass();
        a2.threshold = (int)((float)a * 0.75f);
    }
}

