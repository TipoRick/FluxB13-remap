/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.RegistrySimple;

public class RegistryDefaulted
extends RegistrySimple {
    private final Object defaultObject;

    public RegistryDefaulted(Object object) {
        RegistryDefaulted a;
        a.defaultObject = object;
    }

    @Override
    public Object getObject(Object a) {
        RegistryDefaulted a2;
        Object a3 = super.getObject(a);
        if (a3 == null) {
            return a2.defaultObject;
        }
        return a3;
    }
}

