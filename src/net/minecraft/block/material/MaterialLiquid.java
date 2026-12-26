/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block.material;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class MaterialLiquid
extends Material {
    public MaterialLiquid(MapColor a) {
        MaterialLiquid a2;
        MaterialLiquid materialLiquid = a2;
        super(a);
        materialLiquid.setBurning();
        a2.setReplaceable();
    }

    @Override
    public boolean isLiquid() {
        return true;
    }

    @Override
    public boolean blocksMovement() {
        return false;
    }

    @Override
    public boolean isSolid() {
        return false;
    }
}

