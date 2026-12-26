/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block$SoundType;

public final class Block$3
extends Block$SoundType {
    public Block$3(String a, float a2, float a3) {
        super(a, a2, a3);
        Block$3 a4;
    }

    @Override
    public String getBreakSound() {
        return "dig.stone";
    }

    @Override
    public String getPlaceSound() {
        return "random.anvil_land";
    }
}

