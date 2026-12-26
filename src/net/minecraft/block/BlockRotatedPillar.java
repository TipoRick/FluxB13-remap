/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.EnumFacing$Axis;

public abstract class BlockRotatedPillar
extends Block {
    public static final PropertyEnum AXIS = PropertyEnum.create("axis", EnumFacing$Axis.class);

    public BlockRotatedPillar(Material a, MapColor a2) {
        super(a, a2);
        BlockRotatedPillar a3;
    }

    public BlockRotatedPillar(Material a) {
        BlockRotatedPillar a2;
        Material material = a;
        super(material, material.getMaterialMapColor());
    }
}

