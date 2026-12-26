/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.server.management;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class LowerStringMap
implements Map {
    private final Map internalMap = Maps.newLinkedHashMap();

    @Override
    public int size() {
        LowerStringMap a;
        return a.internalMap.size();
    }

    @Override
    public boolean containsValue(Object a) {
        LowerStringMap a2;
        return a2.internalMap.containsKey(a);
    }

    public LowerStringMap() {
        LowerStringMap a;
    }

    public Object put(String a, Object a2) {
        LowerStringMap a3;
        return a3.internalMap.put(a.toLowerCase(), a2);
    }

    public Object remove(Object a) {
        LowerStringMap a2;
        return a2.internalMap.remove(a.toString().toLowerCase());
    }

    public Object get(Object a) {
        LowerStringMap a2;
        return a2.internalMap.get(a.toString().toLowerCase());
    }

    public Collection values() {
        LowerStringMap a;
        return a.internalMap.values();
    }

    public void putAll(Map a) {
        Iterator iterator;
        Iterator iterator2 = iterator = a.entrySet().iterator();
        while (iterator2.hasNext()) {
            LowerStringMap a2;
            Map.Entry a3 = iterator.next();
            a2.put((String)a3.getKey(), a3.getValue());
            iterator2 = iterator;
        }
    }

    public Set entrySet() {
        LowerStringMap a;
        return a.internalMap.entrySet();
    }

    @Override
    public boolean containsKey(Object a) {
        LowerStringMap a2;
        return a2.internalMap.containsKey(a.toString().toLowerCase());
    }

    @Override
    public boolean isEmpty() {
        LowerStringMap a;
        return a.internalMap.isEmpty();
    }

    @Override
    public void clear() {
        LowerStringMap a;
        a.internalMap.clear();
    }

    public Set keySet() {
        LowerStringMap a;
        return a.internalMap.keySet();
    }

    public static String method3297(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3;
        int cfr_ignored_0 = 4 << 4 ^ 1;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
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
}

