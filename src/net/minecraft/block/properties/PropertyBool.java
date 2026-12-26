/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package net.minecraft.block.properties;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyBool
extends PropertyHelper {
    private final ImmutableSet allowedValues = ImmutableSet.of((Object)true, (Object)false);

    public static PropertyBool create(String a) {
        return new PropertyBool(a);
    }

    /*
     * WARNING - void declaration
     */
    public PropertyBool(String string) {
        super((String)a, Boolean.class);
        void a;
        PropertyBool a2;
    }

    public String getName(Boolean a) {
        return a.toString();
    }

    @Override
    public Collection getAllowedValues() {
        PropertyBool a;
        return a.allowedValues;
    }
}

