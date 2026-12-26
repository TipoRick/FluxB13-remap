/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockFlower;
import net.minecraft.init.Blocks;

public final class BlockFlower$EnumFlowerColor
extends Enum {
    public static final /* enum */ BlockFlower$EnumFlowerColor YELLOW;
    public static final /* enum */ BlockFlower$EnumFlowerColor RED;
    private static final BlockFlower$EnumFlowerColor[] $VALUES;

    public static BlockFlower$EnumFlowerColor valueOf(String a) {
        return Enum.valueOf(BlockFlower$EnumFlowerColor.class, a);
    }

    public static BlockFlower$EnumFlowerColor[] values() {
        return (BlockFlower$EnumFlowerColor[])$VALUES.clone();
    }

    public BlockFlower getBlock() {
        BlockFlower$EnumFlowerColor a;
        if (a == RED) {
            return Blocks.yellow_flower;
        }
        return Blocks.red_flower;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockFlower$EnumFlowerColor() {
        void var2_-1;
        void var1_-1;
        BlockFlower$EnumFlowerColor a;
    }

    static {
        RED = new BlockFlower$EnumFlowerColor("YELLOW", 0);
        YELLOW = new BlockFlower$EnumFlowerColor("RED", 1);
        BlockFlower$EnumFlowerColor[] blockFlower$EnumFlowerColorArray = new BlockFlower$EnumFlowerColor[2];
        blockFlower$EnumFlowerColorArray[0] = RED;
        blockFlower$EnumFlowerColorArray[1] = YELLOW;
        $VALUES = blockFlower$EnumFlowerColorArray;
    }
}

