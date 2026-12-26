/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai.attributes;

import net.minecraft.entity.ai.attributes.BaseAttribute;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.util.MathHelper;

public class RangedAttribute
extends BaseAttribute {
    private final double minimumValue;
    private String description;
    private final double maximumValue;

    /*
     * WARNING - void declaration
     */
    public RangedAttribute(IAttribute iAttribute, String string, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        RangedAttribute a6;
        RangedAttribute rangedAttribute = a6;
        super((IAttribute)a5, (String)a4, (double)a3);
        rangedAttribute.maximumValue = a2;
        rangedAttribute.minimumValue = a;
        if (d2 > a) {
            throw new IllegalArgumentException("Minimum value cannot be bigger than maximum value!");
        }
        if (a3 < a2) {
            throw new IllegalArgumentException("Default value cannot be lower than minimum value!");
        }
        if (a3 > a) {
            throw new IllegalArgumentException("Default value cannot be bigger than maximum value!");
        }
    }

    public RangedAttribute setDescription(String a) {
        RangedAttribute a2;
        a2.description = a;
        return a2;
    }

    public String getDescription() {
        RangedAttribute a;
        return a.description;
    }

    @Override
    public double clampValue(double a) {
        RangedAttribute a2;
        a = MathHelper.func_181160_c(a, a2.maximumValue, a2.minimumValue);
        return a;
    }
}

