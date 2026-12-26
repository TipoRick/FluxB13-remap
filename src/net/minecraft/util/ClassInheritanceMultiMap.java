/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.util.ClassInheritanceMultiMap$1;

public class ClassInheritanceMultiMap
extends AbstractSet {
    private final Map map = Maps.newHashMap();
    private final List field_181745_e;
    private static final Set field_181158_a = Sets.newHashSet();
    private final Set knownKeys = Sets.newIdentityHashSet();
    private final Class baseClass;

    /*
     * WARNING - void declaration
     */
    public ClassInheritanceMultiMap(Class clazz) {
        void a;
        ClassInheritanceMultiMap a2;
        a2.field_181745_e = Lists.newArrayList();
        a2.baseClass = clazz;
        a2.knownKeys.add(a);
        a2.map.put(a, a2.field_181745_e);
        Iterator iterator = field_181158_a.iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            Class a3 = (Class)iterator.next();
            iterator2 = iterator;
            a2.createLookup(a3);
        }
    }

    public Iterable getByClass(Class a) {
        ClassInheritanceMultiMap a2;
        return new ClassInheritanceMultiMap$1(a2, a);
    }

    @Override
    public boolean add(Object a) {
        ClassInheritanceMultiMap a2;
        for (Class a3 : a2.knownKeys) {
            if (!a3.isAssignableFrom(a.getClass())) continue;
            a2.func_181743_a(a, a3);
        }
        return true;
    }

    public static Map access$000(ClassInheritanceMultiMap a) {
        return a.map;
    }

    private void func_181743_a(Object a, Class a2) {
        ClassInheritanceMultiMap a3;
        List a4 = (List)a3.map.get(a2);
        if (a4 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            a3.map.put(a2, Lists.newArrayList((Object[])objectArray));
            return;
        }
        a4.add(a);
    }

    @Override
    public boolean remove(Object a) {
        ClassInheritanceMultiMap a2;
        Object a3 = a;
        boolean a4 = false;
        for (Class a5 : a2.knownKeys) {
            List a6;
            if (!a5.isAssignableFrom(a3.getClass()) || (a6 = (List)a2.map.get(a5)) == null || !a6.remove(a3)) continue;
            a4 = true;
        }
        return a4;
    }

    @Override
    public boolean contains(Object a) {
        ClassInheritanceMultiMap a2;
        return Iterators.contains(a2.getByClass(a.getClass()).iterator(), (Object)a);
    }

    public void createLookup(Class a) {
        ClassInheritanceMultiMap a2;
        field_181158_a.add(a);
        Iterator iterator = a2.field_181745_e.iterator();
        while (iterator.hasNext()) {
            Object a3 = iterator.next();
            if (!a.isAssignableFrom(a3.getClass())) continue;
            a2.func_181743_a(a3, a);
        }
        a2.knownKeys.add(a);
    }

    public Class func_181157_b(Class a) {
        ClassInheritanceMultiMap a2;
        if (a2.baseClass.isAssignableFrom(a)) {
            if (!a2.knownKeys.contains(a)) {
                a2.createLookup(a);
            }
            return a;
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, "Don't know how to search for ").append(a).toString());
    }

    @Override
    public Iterator iterator() {
        ClassInheritanceMultiMap a;
        if (a.field_181745_e.isEmpty()) {
            return Iterators.emptyIterator();
        }
        return Iterators.unmodifiableIterator(a.field_181745_e.iterator());
    }

    @Override
    public int size() {
        ClassInheritanceMultiMap a;
        return a.field_181745_e.size();
    }
}

