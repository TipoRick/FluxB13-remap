/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai.attributes;

import java.util.Collection;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;

public interface IAttributeInstance {
    public boolean hasModifier(AttributeModifier var1);

    public void setBaseValue(double var1);

    public IAttribute getAttribute();

    public double getBaseValue();

    public Collection getModifiersByOperation(int var1);

    public Collection func_111122_c();

    public void removeAllModifiers();

    public AttributeModifier getModifier(UUID var1);

    public double getAttributeValue();

    public void applyModifier(AttributeModifier var1);

    public void removeModifier(AttributeModifier var1);
}

