/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.tileentity.TileEntityDispenser;

public class TileEntityDropper
extends TileEntityDispenser {
    public TileEntityDropper() {
        TileEntityDropper a;
    }

    @Override
    public String getName() {
        TileEntityDropper a;
        if (a.hasCustomName()) {
            return a.customName;
        }
        return "container.dropper";
    }

    @Override
    public String getGuiID() {
        return "minecraft:dropper";
    }
}

