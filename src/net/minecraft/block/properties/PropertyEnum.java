/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Collections2
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.block.properties;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.block.properties.PropertyHelper;
import net.minecraft.util.IStringSerializable;

public class PropertyEnum
extends PropertyHelper {
    private final Map nameToValue;
    private final ImmutableSet allowedValues;

    public static PropertyEnum create(String a, Class a2, Enum ... a3) {
        return PropertyEnum.create(a, a2, Lists.newArrayList((Object[])a3));
    }

    public static PropertyEnum create(String a, Class a2) {
        return PropertyEnum.create(a, a2, Predicates.alwaysTrue());
    }

    public PropertyEnum(String a, Class a2, Collection a3) {
        Iterator iterator;
        PropertyEnum a4;
        Collection collection = a3;
        super(a, a2);
        a4.nameToValue = Maps.newHashMap();
        a4.allowedValues = ImmutableSet.copyOf((Collection)collection);
        Iterator iterator2 = iterator = collection.iterator();
        while (iterator2.hasNext()) {
            Enum a5 = (Enum)iterator.next();
            String a6 = ((IStringSerializable)((Object)a5)).getName();
            if (a4.nameToValue.containsKey(a6)) {
                throw new IllegalArgumentException(new StringBuilder().insert(0, "Multiple values have the same name '").append(a6).append("'").toString());
            }
            a4.nameToValue.put(a6, a5);
            iterator2 = iterator;
        }
    }

    public static PropertyEnum create(String a, Class a2, Predicate a3) {
        Class clazz = a2;
        return PropertyEnum.create(a, clazz, Collections2.filter((Collection)Lists.newArrayList((Object[])clazz.getEnumConstants()), (Predicate)a3));
    }

    public String getName(Enum a) {
        return ((IStringSerializable)((Object)a)).getName();
    }

    @Override
    public Collection getAllowedValues() {
        PropertyEnum a;
        return a.allowedValues;
    }

    public static PropertyEnum create(String a, Class a2, Collection a3) {
        return new PropertyEnum(a, a2, a3);
    }
}

