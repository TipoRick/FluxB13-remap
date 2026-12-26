/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.IStringSerializable;

public final class BlockStoneSlab$EnumType
extends Enum
implements IStringSerializable {
    private final int meta;
    public static final /* enum */ BlockStoneSlab$EnumType STONE;
    public static final /* enum */ BlockStoneSlab$EnumType SAND;
    private final MapColor field_181075_k;
    public static final /* enum */ BlockStoneSlab$EnumType WOOD;
    public static final /* enum */ BlockStoneSlab$EnumType COBBLESTONE;
    public static final /* enum */ BlockStoneSlab$EnumType BRICK;
    public static final /* enum */ BlockStoneSlab$EnumType SMOOTHBRICK;
    private static final BlockStoneSlab$EnumType[] META_LOOKUP;
    private static final BlockStoneSlab$EnumType[] $VALUES;
    public static final /* enum */ BlockStoneSlab$EnumType NETHERBRICK;
    private final String name;
    public static final /* enum */ BlockStoneSlab$EnumType QUARTZ;
    private final String unlocalizedName;

    public int getMetadata() {
        BlockStoneSlab$EnumType a;
        return a.meta;
    }

    public static BlockStoneSlab$EnumType valueOf(String a) {
        return Enum.valueOf(BlockStoneSlab$EnumType.class, a);
    }

    public MapColor func_181074_c() {
        BlockStoneSlab$EnumType a;
        return a.field_181075_k;
    }

    static {
        int n;
        SAND = new BlockStoneSlab$EnumType("STONE", 0, 0, MapColor.stoneColor, "stone");
        NETHERBRICK = new BlockStoneSlab$EnumType("SAND", 1, 1, MapColor.adobeColor, "sandstone", "sand");
        QUARTZ = new BlockStoneSlab$EnumType("WOOD", 2, 2, MapColor.blackColor, "wood_old", "wood");
        STONE = new BlockStoneSlab$EnumType("COBBLESTONE", 3, 3, MapColor.stoneColor, "cobblestone", "cobble");
        SMOOTHBRICK = new BlockStoneSlab$EnumType("BRICK", 4, 4, MapColor.snowColor, "brick");
        WOOD = new BlockStoneSlab$EnumType("SMOOTHBRICK", 5, 5, MapColor.stoneColor, "stone_brick", "smoothStoneBrick");
        COBBLESTONE = new BlockStoneSlab$EnumType("NETHERBRICK", 6, 6, MapColor.goldColor, "nether_brick", "netherBrick");
        BRICK = new BlockStoneSlab$EnumType("QUARTZ", 7, 7, MapColor.limeColor, "quartz");
        BlockStoneSlab$EnumType[] blockStoneSlab$EnumTypeArray = new BlockStoneSlab$EnumType[8];
        blockStoneSlab$EnumTypeArray[0] = SAND;
        blockStoneSlab$EnumTypeArray[1] = NETHERBRICK;
        blockStoneSlab$EnumTypeArray[2] = QUARTZ;
        blockStoneSlab$EnumTypeArray[3] = STONE;
        blockStoneSlab$EnumTypeArray[4] = SMOOTHBRICK;
        blockStoneSlab$EnumTypeArray[5] = WOOD;
        blockStoneSlab$EnumTypeArray[6] = COBBLESTONE;
        blockStoneSlab$EnumTypeArray[7] = BRICK;
        $VALUES = blockStoneSlab$EnumTypeArray;
        META_LOOKUP = new BlockStoneSlab$EnumType[BlockStoneSlab$EnumType.values().length];
        BlockStoneSlab$EnumType[] blockStoneSlab$EnumTypeArray2 = BlockStoneSlab$EnumType.values();
        int n2 = blockStoneSlab$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockStoneSlab$EnumType a;
            BlockStoneSlab$EnumType.META_LOOKUP[a.getMetadata()] = a = blockStoneSlab$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public static BlockStoneSlab$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStoneSlab$EnumType(String string, String string2) {
        void var6_4;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        BlockStoneSlab$EnumType a4;
        BlockStoneSlab$EnumType blockStoneSlab$EnumType = a4;
        BlockStoneSlab$EnumType blockStoneSlab$EnumType2 = a4;
        blockStoneSlab$EnumType2.meta = a3;
        blockStoneSlab$EnumType2.field_181075_k = a2;
        blockStoneSlab$EnumType.name = a;
        blockStoneSlab$EnumType.unlocalizedName = var6_4;
    }

    public String toString() {
        BlockStoneSlab$EnumType a;
        return a.name;
    }

    @Override
    public String getName() {
        BlockStoneSlab$EnumType a;
        return a.name;
    }

    public static BlockStoneSlab$EnumType[] values() {
        return (BlockStoneSlab$EnumType[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStoneSlab$EnumType(String a) {
        void a2;
        void var2_-1;
        void var1_-1;
        BlockStoneSlab$EnumType a3;
        void a4;
        void v0 = a4;
        a3((String)var1_-1, (int)var2_-1, (int)a, (MapColor)a2, (String)v0, (String)v0);
    }

    public String getUnlocalizedName() {
        BlockStoneSlab$EnumType a;
        return a.unlocalizedName;
    }
}

