/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 */
package net.minecraft.util;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.IObjectIntIterable;

public class ObjectIntIdentityMap
implements IObjectIntIterable {
    private final IdentityHashMap identityMap;
    private final List objectList;

    public ObjectIntIdentityMap() {
        ObjectIntIdentityMap a;
        ObjectIntIdentityMap objectIntIdentityMap = a;
        this.identityMap = new IdentityHashMap(512);
        objectIntIdentityMap.objectList = Lists.newArrayList();
    }

    public void put(Object a, int a2) {
        ObjectIntIdentityMap a3;
        ObjectIntIdentityMap objectIntIdentityMap = a3;
        ObjectIntIdentityMap objectIntIdentityMap2 = objectIntIdentityMap;
        objectIntIdentityMap.identityMap.put(a, a2);
        while (objectIntIdentityMap2.objectList.size() <= a2) {
            ObjectIntIdentityMap objectIntIdentityMap3 = a3;
            objectIntIdentityMap2 = objectIntIdentityMap3;
            objectIntIdentityMap3.objectList.add(null);
        }
        a3.objectList.set(a2, a);
    }

    public List getObjectList() {
        ObjectIntIdentityMap a;
        return a.objectList;
    }

    public int get(Object a) {
        ObjectIntIdentityMap a2;
        Integer a3 = (Integer)a2.identityMap.get(a);
        if (a3 == null) {
            return -1;
        }
        return a3;
    }

    public final Object getByValue(int a) {
        ObjectIntIdentityMap a2;
        if (a >= 0 && a < a2.objectList.size()) {
            return a2.objectList.get(a);
        }
        return null;
    }

    public Iterator iterator() {
        ObjectIntIdentityMap a;
        return Iterators.filter(a.objectList.iterator(), (Predicate)Predicates.notNull());
    }
}

