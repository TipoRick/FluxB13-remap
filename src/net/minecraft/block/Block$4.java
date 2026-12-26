/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block$SoundType;

public final class Block$4
extends Block$SoundType {
    public Block$4(String a, float a2, float a3) {
        super(a, a2, a3);
        Block$4 a4;
    }

    @Override
    public String getBreakSound() {
        return "mob.slime.small";
    }

    @Override
    public String getPlaceSound() {
        return "mob.slime.big";
    }

    @Override
    public String getStepSound() {
        return "mob.slime.big";
    }
}

