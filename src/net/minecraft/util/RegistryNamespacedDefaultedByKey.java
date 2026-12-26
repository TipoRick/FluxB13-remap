/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.util;

import net.minecraft.util.RegistryNamespaced;
import org.apache.commons.lang3.Validate;

public class RegistryNamespacedDefaultedByKey
extends RegistryNamespaced {
    private Object defaultValueKey;
    private final Object defaultValue;

    @Override
    public void register(int a, Object a2, Object a3) {
        RegistryNamespacedDefaultedByKey a4;
        if (a4.defaultValue.equals(a2)) {
            a4.defaultValueKey = a3;
        }
        super.register(a, a2, a3);
    }

    public RegistryNamespacedDefaultedByKey(Object object) {
        RegistryNamespacedDefaultedByKey a;
        a.defaultValue = object;
    }

    @Override
    public Object getObjectById(int a) {
        RegistryNamespacedDefaultedByKey a2;
        Object a3 = super.getObjectById(a);
        if (a3 == null) {
            return a2.defaultValueKey;
        }
        return a3;
    }

    @Override
    public Object getObject(Object a) {
        RegistryNamespacedDefaultedByKey a2;
        Object a3 = super.getObject(a);
        if (a3 == null) {
            return a2.defaultValueKey;
        }
        return a3;
    }

    public void validateKey() {
        RegistryNamespacedDefaultedByKey a;
        Validate.notNull((Object)a.defaultValue);
    }
}

