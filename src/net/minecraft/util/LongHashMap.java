/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.LongHashMap$Entry;

public class LongHashMap {
    private int numHashElements;
    private int mask;
    private final float percentUseable = 0.75f;
    private volatile transient int capacity;
    private transient int modCount;
    private transient LongHashMap$Entry[] hashArray = new LongHashMap$Entry[4096];

    public final LongHashMap$Entry getEntry(long a) {
        LongHashMap$Entry a2;
        LongHashMap$Entry a3;
        LongHashMap a4;
        int a5 = LongHashMap.getHashIndex(LongHashMap.getHashedKey(a), a4.mask);
        LongHashMap$Entry longHashMap$Entry = a3 = (a2 = a4.hashArray[a5]);
        while (longHashMap$Entry != null) {
            LongHashMap$Entry longHashMap$Entry2 = a3;
            LongHashMap$Entry a6 = longHashMap$Entry2.nextEntry;
            if (longHashMap$Entry2.key == a) {
                LongHashMap longHashMap = a4;
                ++longHashMap.capacity;
                --longHashMap.modCount;
                if (a2 == a3) {
                    a4.hashArray[a5] = a6;
                    return a3;
                }
                a2.nextEntry = a6;
                return a3;
            }
            a2 = a3;
            longHashMap$Entry = a6;
        }
        return a3;
    }

    public boolean containsItem(long a) {
        LongHashMap a2;
        if (a2.removeKey(a) != null) {
            return true;
        }
        return false;
    }

    private static int getHashedKey(long a) {
        long l = a;
        return (int)(l ^ l >>> 27);
    }

    private void copyHashTableTo(LongHashMap$Entry[] a) {
        int a2;
        LongHashMap a3;
        LongHashMap$Entry[] a4 = a3.hashArray;
        int a5 = a.length;
        int n = a2 = 0;
        while (n < a4.length) {
            LongHashMap$Entry a6 = a4[a2];
            if (a6 != null) {
                LongHashMap$Entry a7;
                a4[a2] = null;
                do {
                    LongHashMap$Entry longHashMap$Entry = a6;
                    a7 = longHashMap$Entry.nextEntry;
                    int a8 = LongHashMap.getHashIndex(longHashMap$Entry.hash, a5 - 1);
                    longHashMap$Entry.nextEntry = a[a8];
                    a[a8] = a6;
                } while ((a6 = a7) != null);
            }
            n = ++a2;
        }
    }

    public void add(long a, Object a2) {
        LongHashMap$Entry a3;
        LongHashMap a4;
        int a5 = LongHashMap.getHashedKey(a);
        int a6 = LongHashMap.getHashIndex(a5, a4.mask);
        LongHashMap$Entry longHashMap$Entry = a3 = a4.hashArray[a6];
        while (longHashMap$Entry != null) {
            if (a3.key == a) {
                a3.value = a2;
                return;
            }
            longHashMap$Entry = a3.nextEntry;
        }
        ++a4.capacity;
        a4.createKey(a5, a, a2, a6);
    }

    public int getNumHashElements() {
        LongHashMap a;
        return a.modCount;
    }

    private void createKey(int a, long a2, Object a3, int a4) {
        LongHashMap a5;
        LongHashMap longHashMap = a5;
        LongHashMap$Entry a6 = longHashMap.hashArray[a4];
        longHashMap.hashArray[a4] = new LongHashMap$Entry(a, a2, a3, a6);
        int n = longHashMap.modCount;
        longHashMap.modCount = n + 1;
        if (n >= a5.numHashElements) {
            LongHashMap longHashMap2 = a5;
            longHashMap2.resizeTable(2 * longHashMap2.hashArray.length);
        }
    }

    public Object getValueByKey(long a) {
        LongHashMap a2;
        LongHashMap$Entry a3 = a2.getEntry(a);
        if (a3 == null) {
            return null;
        }
        return a3.value;
    }

    private static int getHashIndex(int a, int a2) {
        return a & a2;
    }

    public static String method1918(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 1;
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

    private void resizeTable(int a) {
        LongHashMap a2;
        if (a2.hashArray.length == 0x40000000) {
            a2.numHashElements = Integer.MAX_VALUE;
            return;
        }
        LongHashMap$Entry[] a3 = new LongHashMap$Entry[a];
        LongHashMap longHashMap = a2;
        LongHashMap longHashMap2 = a2;
        longHashMap2.copyHashTableTo(a3);
        longHashMap.hashArray = a3;
        longHashMap.mask = longHashMap2.hashArray.length - 1;
        float a4 = a;
        a2.getClass();
        a2.numHashElements = (int)(a4 * 0.75f);
    }

    public LongHashMap() {
        LongHashMap a;
        LongHashMap longHashMap = a;
        a.numHashElements = 3072;
        longHashMap.percentUseable = 0.75f;
        longHashMap.mask = a.hashArray.length - 1;
    }

    private static int hash(int a) {
        int n = a;
        a = n ^ n >>> 20 ^ a >>> 12;
        return a ^ a >>> 7 ^ a >>> 4;
    }

    public double method1919() {
        LongHashMap a;
        int a2;
        int a3 = 0;
        int n = a2 = 0;
        while (n < a.hashArray.length) {
            if (a.hashArray[a2] != null) {
                ++a3;
            }
            n = ++a2;
        }
        return 1.0 * (double)a3 / (double)a.modCount;
    }

    public static int access$000(long a) {
        return LongHashMap.getHashedKey(a);
    }

    public Object remove(long a) {
        LongHashMap a2;
        LongHashMap$Entry a3;
        int a4 = LongHashMap.getHashedKey(a);
        LongHashMap$Entry longHashMap$Entry = a3 = a2.hashArray[LongHashMap.getHashIndex(a4, a2.mask)];
        while (longHashMap$Entry != null) {
            if (a3.key == a) {
                return a3.value;
            }
            longHashMap$Entry = a3.nextEntry;
        }
        return null;
    }

    public final LongHashMap$Entry removeKey(long a) {
        LongHashMap a2;
        LongHashMap$Entry a3;
        int a4 = LongHashMap.getHashedKey(a);
        LongHashMap$Entry longHashMap$Entry = a3 = a2.hashArray[LongHashMap.getHashIndex(a4, a2.mask)];
        while (longHashMap$Entry != null) {
            if (a3.key == a) {
                return a3;
            }
            longHashMap$Entry = a3.nextEntry;
        }
        return null;
    }
}

