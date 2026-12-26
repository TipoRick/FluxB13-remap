/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 */
package today.flux.misc;

import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.util.BlockPos;
import net.minecraft.util.LongHashMap;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.NextTickListEntry;

public class Class1749
extends TreeSet {
    private int intValue;
    private int intValue2;
    private int intValue3;
    private int intValue4;
    private static final int intValue5 = Integer.MIN_VALUE;
    private LongHashMap longHashMap;

    public boolean method1790(Object a) {
        Class1749 a2;
        if (!(a instanceof NextTickListEntry)) {
            return false;
        }
        NextTickListEntry a3 = (NextTickListEntry)a;
        Set a4 = a2.method1794(a3, false);
        if (a4 == null) {
            return false;
        }
        return a4.contains(a3);
    }

    public static String method1791(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ (2 ^ 5) << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = 5 << 4 ^ 4 << 1;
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

    public boolean method1792(Object a) {
        boolean a2;
        Class1749 a3;
        if (!(a instanceof NextTickListEntry)) {
            return false;
        }
        NextTickListEntry a4 = (NextTickListEntry)a;
        Set a5 = a3.method1794(a4, false);
        if (a5 == null) {
            return false;
        }
        boolean a6 = a5.remove(a4);
        if (a6 != (a2 = super.remove(a4))) {
            throw new IllegalStateException(new StringBuilder().insert(0, "Added: ").append(a6).append(", addedParent: ").append(a2).toString());
        }
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public void method1793(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        Class1749 a5;
        Class1749 class1749 = a5;
        Class1749 class17492 = a5;
        class17492.intValue4 = Math.min((int)a4, (int)a3);
        class17492.intValue3 = Math.min((int)a2, (int)a);
        class1749.intValue2 = Math.max((int)a4, (int)a3);
        class1749.intValue = Math.max(n2, (int)a);
    }

    private Set method1794(NextTickListEntry a, boolean a2) {
        Class1749 a3;
        BlockPos a4;
        if (a == null) {
            return null;
        }
        BlockPos blockPos = a4 = a.position;
        int a5 = blockPos.getY() >> 4;
        int a6 = blockPos.getZ() >> 4;
        return a3.method1796(a5, a6, a2);
    }

    public boolean method1795(Object a) {
        boolean a2;
        Class1749 a3;
        if (!(a instanceof NextTickListEntry)) {
            return false;
        }
        NextTickListEntry a4 = (NextTickListEntry)a;
        if (a4 == null) {
            return false;
        }
        boolean a5 = a3.method1794(a4, true).add(a4);
        if (a5 != (a2 = super.add(a))) {
            throw new IllegalStateException(new StringBuilder().insert(0, "Added: ").append(a5).append(", addedParent: ").append(a2).toString());
        }
        return a2;
    }

    public Class1749(Set set) {
        Iterator iterator;
        Class1749 a;
        Class1749 class1749 = a;
        Class1749 class17492 = a;
        Class1749 class17493 = a;
        class17493.longHashMap = new LongHashMap();
        class17492.intValue4 = Integer.MIN_VALUE;
        class17492.intValue3 = Integer.MIN_VALUE;
        class1749.intValue2 = Integer.MIN_VALUE;
        class1749.intValue = Integer.MIN_VALUE;
        Iterator iterator2 = iterator = set.iterator();
        while (iterator2.hasNext()) {
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            Object a2 = iterator3.next();
            a.method1795(a2);
        }
    }

    private Set method1796(int a, int a2, boolean a3) {
        Class1749 a4;
        long a5 = ChunkCoordIntPair.chunkXZ2Int(a, a2);
        HashSet a6 = (HashSet)a4.longHashMap.remove(a5);
        if (a6 == null && a3) {
            a6 = new HashSet();
            a4.longHashMap.add(a5, a6);
        }
        return a6;
    }

    public void method1797() {
        Class1749 a;
        Class1749 class1749 = a;
        Class1749 class17492 = a;
        class17492.intValue4 = Integer.MIN_VALUE;
        class17492.intValue3 = Integer.MIN_VALUE;
        class1749.intValue2 = Integer.MIN_VALUE;
        class1749.intValue = Integer.MIN_VALUE;
    }

    public Iterator method1798() {
        int a;
        Class1749 a2;
        if (a2.intValue4 == Integer.MIN_VALUE) {
            return super.iterator();
        }
        if (a2.size() <= 0) {
            return Iterators.emptyIterator();
        }
        Class1749 class1749 = a2;
        int a3 = class1749.intValue4 >> 4;
        int a4 = class1749.intValue3 >> 4;
        int a5 = class1749.intValue2 >> 4;
        int a6 = class1749.intValue >> 4;
        ArrayList a7 = new ArrayList();
        int n = a = a3;
        while (n <= a5) {
            int n2 = a4;
            while (n2 <= a6) {
                int a8;
                Set a9 = a2.method1796(a, a8, false);
                if (a9 != null) {
                    a7.add(a9.iterator());
                }
                n2 = ++a8;
            }
            n = ++a;
        }
        if (a7.size() <= 0) {
            return Iterators.emptyIterator();
        }
        if (a7.size() == 1) {
            return (Iterator)a7.get(0);
        }
        return Iterators.concat(a7.iterator());
    }
}

