/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockStairs$EnumShape
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockStairs$EnumShape STRAIGHT;
    public static final /* enum */ BlockStairs$EnumShape INNER_LEFT;
    public static final /* enum */ BlockStairs$EnumShape INNER_RIGHT;
    private final String name;
    public static final /* enum */ BlockStairs$EnumShape OUTER_LEFT;
    public static final /* enum */ BlockStairs$EnumShape OUTER_RIGHT;
    private static final BlockStairs$EnumShape[] $VALUES;

    static {
        OUTER_LEFT = new BlockStairs$EnumShape("STRAIGHT", 0, "straight");
        STRAIGHT = new BlockStairs$EnumShape("INNER_LEFT", 1, "inner_left");
        INNER_RIGHT = new BlockStairs$EnumShape("INNER_RIGHT", 2, "inner_right");
        OUTER_RIGHT = new BlockStairs$EnumShape("OUTER_LEFT", 3, "outer_left");
        INNER_LEFT = new BlockStairs$EnumShape("OUTER_RIGHT", 4, "outer_right");
        BlockStairs$EnumShape[] blockStairs$EnumShapeArray = new BlockStairs$EnumShape[5];
        blockStairs$EnumShapeArray[0] = OUTER_LEFT;
        blockStairs$EnumShapeArray[1] = STRAIGHT;
        blockStairs$EnumShapeArray[2] = INNER_RIGHT;
        blockStairs$EnumShapeArray[3] = OUTER_RIGHT;
        blockStairs$EnumShapeArray[4] = INNER_LEFT;
        $VALUES = blockStairs$EnumShapeArray;
    }

    public static BlockStairs$EnumShape[] values() {
        return (BlockStairs$EnumShape[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStairs$EnumShape() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockStairs$EnumShape a;
        a.name = var3_2;
    }

    @Override
    public String getName() {
        BlockStairs$EnumShape a;
        return a.name;
    }

    public String toString() {
        BlockStairs$EnumShape a;
        return a.name;
    }

    public static BlockStairs$EnumShape valueOf(String a) {
        return Enum.valueOf(BlockStairs$EnumShape.class, a);
    }
}

