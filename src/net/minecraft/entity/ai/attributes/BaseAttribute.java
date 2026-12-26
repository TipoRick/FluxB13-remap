/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai.attributes;

import net.minecraft.entity.ai.attributes.IAttribute;

public abstract class BaseAttribute
implements IAttribute {
    private boolean shouldWatch;
    private final IAttribute field_180373_a;
    private final double defaultValue;
    private final String unlocalizedName;

    public boolean equals(Object a) {
        BaseAttribute a2;
        if (a instanceof IAttribute && a2.unlocalizedName.equals(((IAttribute)a).getAttributeUnlocalizedName())) {
            return true;
        }
        return false;
    }

    @Override
    public IAttribute func_180372_d() {
        BaseAttribute a;
        return a.field_180373_a;
    }

    @Override
    public boolean getShouldWatch() {
        BaseAttribute a;
        return a.shouldWatch;
    }

    @Override
    public double getDefaultValue() {
        BaseAttribute a;
        return a.defaultValue;
    }

    @Override
    public String getAttributeUnlocalizedName() {
        BaseAttribute a;
        return a.unlocalizedName;
    }

    /*
     * WARNING - void declaration
     */
    public BaseAttribute(IAttribute iAttribute, String string, double d) {
        void a;
        void a2;
        void a3;
        BaseAttribute a4;
        BaseAttribute baseAttribute = a4;
        a4.field_180373_a = a3;
        baseAttribute.unlocalizedName = a2;
        baseAttribute.defaultValue = a;
        if (string == null) {
            throw new IllegalArgumentException("Name cannot be null!");
        }
    }

    public int hashCode() {
        BaseAttribute a;
        return a.unlocalizedName.hashCode();
    }

    public BaseAttribute setShouldWatch(boolean a) {
        BaseAttribute a2;
        a2.shouldWatch = a;
        return a2;
    }
}

