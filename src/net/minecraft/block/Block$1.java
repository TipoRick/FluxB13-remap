/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block$SoundType;

public final class Block$1
extends Block$SoundType {
    @Override
    public String getBreakSound() {
        return "step.stone";
    }

    public Block$1(String a, float a2, float a3) {
        super(a, a2, a3);
        Block$1 a4;
    }

    @Override
    public String getPlaceSound() {
        return "dig.glass";
    }
}

