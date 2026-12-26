/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block.properties;

import java.util.Collection;

public interface IProperty {
    public Collection getAllowedValues();

    public String getName();

    public String getName(Comparable var1);

    public Class getValueClass();
}

