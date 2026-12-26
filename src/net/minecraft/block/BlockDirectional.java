/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.util.EnumFacing$Plane;

public abstract class BlockDirectional
extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing$Plane.VERTICAL);

    public BlockDirectional(Material a) {
        super(a);
        BlockDirectional a2;
    }

    public BlockDirectional(Material a, MapColor a2) {
        super(a, a2);
        BlockDirectional a3;
    }
}

