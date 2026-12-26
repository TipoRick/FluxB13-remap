/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 */
package net.minecraft.util;

import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.ClassInheritanceMultiMap;

public class ClassInheritanceMultiMap$1
implements Iterable {
    public final ClassInheritanceMultiMap field_180210_b;
    public final Class field_180211_a;

    public Iterator iterator() {
        ClassInheritanceMultiMap$1 a;
        ClassInheritanceMultiMap$1 classInheritanceMultiMap$1 = a;
        List a2 = (List)ClassInheritanceMultiMap.access$000(a.field_180210_b).get(classInheritanceMultiMap$1.field_180210_b.func_181157_b(classInheritanceMultiMap$1.field_180211_a));
        if (a2 == null) {
            return Iterators.emptyIterator();
        }
        return Iterators.filter(a2.iterator(), (Class)a.field_180211_a);
    }

    /*
     * WARNING - void declaration
     */
    public ClassInheritanceMultiMap$1(ClassInheritanceMultiMap classInheritanceMultiMap, Class clazz) {
        ClassInheritanceMultiMap$1 a;
        void a2;
        a.field_180210_b = a2;
        a.field_180211_a = clazz;
    }
}

