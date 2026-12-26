/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai.attributes;

public interface IAttribute {
    public double getDefaultValue();

    public String getAttributeUnlocalizedName();

    public double clampValue(double var1);

    public boolean getShouldWatch();

    public IAttribute func_180372_d();
}

