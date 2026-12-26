/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Sets
 */
package net.minecraft.block.properties;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyInteger
extends PropertyHelper {
    private final ImmutableSet allowedValues;

    /*
     * WARNING - void declaration
     */
    public PropertyInteger(String string, int n, int n2) {
        super((String)a4, Integer.class);
        void a;
        void a2;
        void a3;
        void a4;
        PropertyInteger a5;
        if (n < 0) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Min value of ").append((String)a4).append(" must be 0 or greater").toString());
        }
        if (a3 <= a2) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Max value of ").append((String)a4).append(" must be greater than min (").append((int)a2).append(")").toString());
        }
        HashSet a6 = Sets.newHashSet();
        void v0 = a = a2;
        while (v0 <= a3) {
            a6.add((int)a++);
            v0 = a;
        }
        a5.allowedValues = ImmutableSet.copyOf((Collection)a6);
    }

    public String getName(Integer a) {
        return a.toString();
    }

    @Override
    public int hashCode() {
        PropertyInteger a;
        int a2 = super.hashCode();
        a2 = 31 * a2 + a.allowedValues.hashCode();
        return a2;
    }

    public static PropertyInteger create(String a, int a2, int a3) {
        return new PropertyInteger(a, a2, a3);
    }

    @Override
    public boolean equals(Object a) {
        PropertyInteger a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            if (!super.equals(a)) {
                return false;
            }
            PropertyInteger a3 = (PropertyInteger)a;
            return a2.allowedValues.equals((Object)a3.allowedValues);
        }
        return false;
    }

    @Override
    public Collection getAllowedValues() {
        PropertyInteger a;
        return a.allowedValues;
    }
}

