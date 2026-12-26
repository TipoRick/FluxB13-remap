/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockFlowerPot$EnumFlowerType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockFlowerPot$EnumFlowerType EMPTY;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType POPPY;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType BLUE_ORCHID;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType ALLIUM;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType HOUSTONIA;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType RED_TULIP;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType ORANGE_TULIP;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType WHITE_TULIP;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType PINK_TULIP;
    private final String name;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType OXEYE_DAISY;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType DANDELION;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType OAK_SAPLING;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType SPRUCE_SAPLING;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType BIRCH_SAPLING;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType JUNGLE_SAPLING;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType ACACIA_SAPLING;
    private static final BlockFlowerPot$EnumFlowerType[] $VALUES;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType DARK_OAK_SAPLING;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType MUSHROOM_RED;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType MUSHROOM_BROWN;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType DEAD_BUSH;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType FERN;
    public static final /* enum */ BlockFlowerPot$EnumFlowerType CACTUS;

    public static BlockFlowerPot$EnumFlowerType[] values() {
        return (BlockFlowerPot$EnumFlowerType[])$VALUES.clone();
    }

    public String toString() {
        BlockFlowerPot$EnumFlowerType a;
        return a.name;
    }

    @Override
    public String getName() {
        BlockFlowerPot$EnumFlowerType a;
        return a.name;
    }

    public static BlockFlowerPot$EnumFlowerType valueOf(String a) {
        return Enum.valueOf(BlockFlowerPot$EnumFlowerType.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockFlowerPot$EnumFlowerType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockFlowerPot$EnumFlowerType a;
        a.name = var3_2;
    }

    static {
        PINK_TULIP = new BlockFlowerPot$EnumFlowerType("EMPTY", 0, "empty");
        WHITE_TULIP = new BlockFlowerPot$EnumFlowerType("POPPY", 1, "rose");
        MUSHROOM_BROWN = new BlockFlowerPot$EnumFlowerType("BLUE_ORCHID", 2, "blue_orchid");
        DEAD_BUSH = new BlockFlowerPot$EnumFlowerType("ALLIUM", 3, "allium");
        OXEYE_DAISY = new BlockFlowerPot$EnumFlowerType("HOUSTONIA", 4, "houstonia");
        BIRCH_SAPLING = new BlockFlowerPot$EnumFlowerType("RED_TULIP", 5, "red_tulip");
        SPRUCE_SAPLING = new BlockFlowerPot$EnumFlowerType("ORANGE_TULIP", 6, "orange_tulip");
        POPPY = new BlockFlowerPot$EnumFlowerType("WHITE_TULIP", 7, "white_tulip");
        FERN = new BlockFlowerPot$EnumFlowerType("PINK_TULIP", 8, "pink_tulip");
        MUSHROOM_RED = new BlockFlowerPot$EnumFlowerType("OXEYE_DAISY", 9, "oxeye_daisy");
        ACACIA_SAPLING = new BlockFlowerPot$EnumFlowerType("DANDELION", 10, "dandelion");
        JUNGLE_SAPLING = new BlockFlowerPot$EnumFlowerType("OAK_SAPLING", 11, "oak_sapling");
        DANDELION = new BlockFlowerPot$EnumFlowerType("SPRUCE_SAPLING", 12, "spruce_sapling");
        RED_TULIP = new BlockFlowerPot$EnumFlowerType("BIRCH_SAPLING", 13, "birch_sapling");
        ALLIUM = new BlockFlowerPot$EnumFlowerType("JUNGLE_SAPLING", 14, "jungle_sapling");
        ORANGE_TULIP = new BlockFlowerPot$EnumFlowerType("ACACIA_SAPLING", 15, "acacia_sapling");
        CACTUS = new BlockFlowerPot$EnumFlowerType("DARK_OAK_SAPLING", 16, "dark_oak_sapling");
        BLUE_ORCHID = new BlockFlowerPot$EnumFlowerType("MUSHROOM_RED", 17, "mushroom_red");
        DARK_OAK_SAPLING = new BlockFlowerPot$EnumFlowerType("MUSHROOM_BROWN", 18, "mushroom_brown");
        OAK_SAPLING = new BlockFlowerPot$EnumFlowerType("DEAD_BUSH", 19, "dead_bush");
        HOUSTONIA = new BlockFlowerPot$EnumFlowerType("FERN", 20, "fern");
        EMPTY = new BlockFlowerPot$EnumFlowerType("CACTUS", 21, "cactus");
        BlockFlowerPot$EnumFlowerType[] blockFlowerPot$EnumFlowerTypeArray = new BlockFlowerPot$EnumFlowerType[22];
        blockFlowerPot$EnumFlowerTypeArray[0] = PINK_TULIP;
        blockFlowerPot$EnumFlowerTypeArray[1] = WHITE_TULIP;
        blockFlowerPot$EnumFlowerTypeArray[2] = MUSHROOM_BROWN;
        blockFlowerPot$EnumFlowerTypeArray[3] = DEAD_BUSH;
        blockFlowerPot$EnumFlowerTypeArray[4] = OXEYE_DAISY;
        blockFlowerPot$EnumFlowerTypeArray[5] = BIRCH_SAPLING;
        blockFlowerPot$EnumFlowerTypeArray[6] = SPRUCE_SAPLING;
        blockFlowerPot$EnumFlowerTypeArray[7] = POPPY;
        blockFlowerPot$EnumFlowerTypeArray[8] = FERN;
        blockFlowerPot$EnumFlowerTypeArray[9] = MUSHROOM_RED;
        blockFlowerPot$EnumFlowerTypeArray[10] = ACACIA_SAPLING;
        blockFlowerPot$EnumFlowerTypeArray[11] = JUNGLE_SAPLING;
        blockFlowerPot$EnumFlowerTypeArray[12] = DANDELION;
        blockFlowerPot$EnumFlowerTypeArray[13] = RED_TULIP;
        blockFlowerPot$EnumFlowerTypeArray[14] = ALLIUM;
        blockFlowerPot$EnumFlowerTypeArray[15] = ORANGE_TULIP;
        blockFlowerPot$EnumFlowerTypeArray[16] = CACTUS;
        blockFlowerPot$EnumFlowerTypeArray[17] = BLUE_ORCHID;
        blockFlowerPot$EnumFlowerTypeArray[18] = DARK_OAK_SAPLING;
        blockFlowerPot$EnumFlowerTypeArray[19] = OAK_SAPLING;
        blockFlowerPot$EnumFlowerTypeArray[20] = HOUSTONIA;
        blockFlowerPot$EnumFlowerTypeArray[21] = EMPTY;
        $VALUES = blockFlowerPot$EnumFlowerTypeArray;
    }
}

