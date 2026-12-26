/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Collections2
 *  com.google.common.collect.Lists
 */
package net.minecraft.block.properties;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.EnumFacing;

public class PropertyDirection
extends PropertyEnum {
    public static PropertyDirection create(String a, Predicate a2) {
        return PropertyDirection.create(a, Collections2.filter((Collection)Lists.newArrayList((Object[])EnumFacing.values()), (Predicate)a2));
    }

    public PropertyDirection(String a, Collection a2) {
        super(a, EnumFacing.class, a2);
        PropertyDirection a3;
    }

    public static PropertyDirection create(String a) {
        return PropertyDirection.create(a, Predicates.alwaysTrue());
    }

    public static PropertyDirection create(String a, Collection a2) {
        return new PropertyDirection(a, a2);
    }
}

