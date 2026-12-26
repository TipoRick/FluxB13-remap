/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.util.EnumFacing;

public final class BlockModelRenderer$VertexTranslations
extends Enum {
    private static final BlockModelRenderer$VertexTranslations[] VALUES;
    public static final /* enum */ BlockModelRenderer$VertexTranslations DOWN;
    private static final BlockModelRenderer$VertexTranslations[] $VALUES;
    public static final /* enum */ BlockModelRenderer$VertexTranslations UP;
    private final int field_178191_g;
    public static final /* enum */ BlockModelRenderer$VertexTranslations NORTH;
    private final int field_178200_h;
    private static final BlockModelRenderer$VertexTranslations[] array;
    public static final /* enum */ BlockModelRenderer$VertexTranslations SOUTH;
    private final int field_178201_i;
    public static final /* enum */ BlockModelRenderer$VertexTranslations WEST;
    private final int field_178198_j;
    public static final /* enum */ BlockModelRenderer$VertexTranslations EAST;

    public static BlockModelRenderer$VertexTranslations getVertexTranslations(EnumFacing a) {
        return array[a.getFrontOffsetY()];
    }

    public static BlockModelRenderer$VertexTranslations[] values() {
        return (BlockModelRenderer$VertexTranslations[])VALUES.clone();
    }

    public static int access$200(BlockModelRenderer$VertexTranslations a) {
        return a.field_178201_i;
    }

    public static int access$300(BlockModelRenderer$VertexTranslations a) {
        return a.field_178191_g;
    }

    public static BlockModelRenderer$VertexTranslations valueOf(String a) {
        return Enum.valueOf(BlockModelRenderer$VertexTranslations.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockModelRenderer$VertexTranslations(int n, int n2, int n3, int n4) {
        void var8_6;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        BlockModelRenderer$VertexTranslations a4;
        BlockModelRenderer$VertexTranslations blockModelRenderer$VertexTranslations = a4;
        BlockModelRenderer$VertexTranslations blockModelRenderer$VertexTranslations2 = a4;
        blockModelRenderer$VertexTranslations2.field_178191_g = a3;
        blockModelRenderer$VertexTranslations2.field_178201_i = a2;
        blockModelRenderer$VertexTranslations.field_178198_j = a;
        blockModelRenderer$VertexTranslations.field_178200_h = var8_6;
    }

    public static int access$400(BlockModelRenderer$VertexTranslations a) {
        return a.field_178200_h;
    }

    static {
        UP = new BlockModelRenderer$VertexTranslations("DOWN", 0, "DOWN", 0, 0, 1, 2, 3);
        NORTH = new BlockModelRenderer$VertexTranslations("UP", 1, "UP", 1, 2, 3, 0, 1);
        WEST = new BlockModelRenderer$VertexTranslations("NORTH", 2, "NORTH", 2, 3, 0, 1, 2);
        EAST = new BlockModelRenderer$VertexTranslations("SOUTH", 3, "SOUTH", 3, 0, 1, 2, 3);
        SOUTH = new BlockModelRenderer$VertexTranslations("WEST", 4, "WEST", 4, 3, 0, 1, 2);
        DOWN = new BlockModelRenderer$VertexTranslations("EAST", 5, "EAST", 5, 1, 2, 3, 0);
        BlockModelRenderer$VertexTranslations[] blockModelRenderer$VertexTranslationsArray = new BlockModelRenderer$VertexTranslations[6];
        blockModelRenderer$VertexTranslationsArray[0] = UP;
        blockModelRenderer$VertexTranslationsArray[1] = NORTH;
        blockModelRenderer$VertexTranslationsArray[2] = WEST;
        blockModelRenderer$VertexTranslationsArray[3] = EAST;
        blockModelRenderer$VertexTranslationsArray[4] = SOUTH;
        blockModelRenderer$VertexTranslationsArray[5] = DOWN;
        VALUES = blockModelRenderer$VertexTranslationsArray;
        array = new BlockModelRenderer$VertexTranslations[6];
        BlockModelRenderer$VertexTranslations[] blockModelRenderer$VertexTranslationsArray2 = new BlockModelRenderer$VertexTranslations[6];
        blockModelRenderer$VertexTranslationsArray2[0] = UP;
        blockModelRenderer$VertexTranslationsArray2[1] = NORTH;
        blockModelRenderer$VertexTranslationsArray2[2] = WEST;
        blockModelRenderer$VertexTranslationsArray2[3] = EAST;
        blockModelRenderer$VertexTranslationsArray2[4] = SOUTH;
        blockModelRenderer$VertexTranslationsArray2[5] = DOWN;
        $VALUES = blockModelRenderer$VertexTranslationsArray2;
        BlockModelRenderer$VertexTranslations.array[EnumFacing.SOUTH.getFrontOffsetY()] = UP;
        BlockModelRenderer$VertexTranslations.array[EnumFacing.DOWN.getFrontOffsetY()] = NORTH;
        BlockModelRenderer$VertexTranslations.array[EnumFacing.WEST.getFrontOffsetY()] = WEST;
        BlockModelRenderer$VertexTranslations.array[EnumFacing.NORTH.getFrontOffsetY()] = EAST;
        BlockModelRenderer$VertexTranslations.array[EnumFacing.UP.getFrontOffsetY()] = SOUTH;
        BlockModelRenderer$VertexTranslations.array[EnumFacing.EAST.getFrontOffsetY()] = DOWN;
    }

    public static int access$500(BlockModelRenderer$VertexTranslations a) {
        return a.field_178198_j;
    }
}

