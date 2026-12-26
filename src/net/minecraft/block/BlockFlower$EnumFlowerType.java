/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Collections2
 *  com.google.common.collect.Lists
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import net.minecraft.block.BlockFlower$EnumFlowerColor;
import net.minecraft.block.BlockFlower$EnumFlowerType$1;
import net.minecraft.util.IStringSerializable;

public final class BlockFlower$EnumFlowerType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockFlower$EnumFlowerType DANDELION;
    private final String name;
    private static final BlockFlower$EnumFlowerType[][] TYPES_FOR_BLOCK;
    public static final /* enum */ BlockFlower$EnumFlowerType POPPY;
    public static final /* enum */ BlockFlower$EnumFlowerType BLUE_ORCHID;
    private final BlockFlower$EnumFlowerColor blockType;
    private final int meta;
    public static final /* enum */ BlockFlower$EnumFlowerType ALLIUM;
    public static final /* enum */ BlockFlower$EnumFlowerType HOUSTONIA;
    public static final /* enum */ BlockFlower$EnumFlowerType RED_TULIP;
    public static final /* enum */ BlockFlower$EnumFlowerType ORANGE_TULIP;
    public static final /* enum */ BlockFlower$EnumFlowerType WHITE_TULIP;
    private static final BlockFlower$EnumFlowerType[] $VALUES;
    public static final /* enum */ BlockFlower$EnumFlowerType PINK_TULIP;
    private final String unlocalizedName;
    public static final /* enum */ BlockFlower$EnumFlowerType OXEYE_DAISY;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockFlower$EnumFlowerType(String a) {
        void a2;
        void var2_-1;
        void var1_-1;
        BlockFlower$EnumFlowerType a3;
        void a4;
        void v0 = a4;
        a3((String)var1_-1, (int)var2_-1, (BlockFlower$EnumFlowerColor)((Object)a), (int)a2, (String)v0, (String)v0);
    }

    public static BlockFlower$EnumFlowerType[] getTypes(BlockFlower$EnumFlowerColor a) {
        return TYPES_FOR_BLOCK[a.ordinal()];
    }

    public static BlockFlower$EnumFlowerType valueOf(String a) {
        return Enum.valueOf(BlockFlower$EnumFlowerType.class, a);
    }

    public BlockFlower$EnumFlowerColor getBlockType() {
        BlockFlower$EnumFlowerType a;
        return a.blockType;
    }

    public int getMeta() {
        BlockFlower$EnumFlowerType a;
        return a.meta;
    }

    static {
        int n;
        ALLIUM = new BlockFlower$EnumFlowerType("DANDELION", 0, BlockFlower$EnumFlowerColor.RED, 0, "dandelion");
        BLUE_ORCHID = new BlockFlower$EnumFlowerType("POPPY", 1, BlockFlower$EnumFlowerColor.YELLOW, 0, "poppy");
        DANDELION = new BlockFlower$EnumFlowerType("BLUE_ORCHID", 2, BlockFlower$EnumFlowerColor.YELLOW, 1, "blue_orchid", "blueOrchid");
        WHITE_TULIP = new BlockFlower$EnumFlowerType("ALLIUM", 3, BlockFlower$EnumFlowerColor.YELLOW, 2, "allium");
        POPPY = new BlockFlower$EnumFlowerType("HOUSTONIA", 4, BlockFlower$EnumFlowerColor.YELLOW, 3, "houstonia");
        PINK_TULIP = new BlockFlower$EnumFlowerType("RED_TULIP", 5, BlockFlower$EnumFlowerColor.YELLOW, 4, "red_tulip", "tulipRed");
        HOUSTONIA = new BlockFlower$EnumFlowerType("ORANGE_TULIP", 6, BlockFlower$EnumFlowerColor.YELLOW, 5, "orange_tulip", "tulipOrange");
        ORANGE_TULIP = new BlockFlower$EnumFlowerType("WHITE_TULIP", 7, BlockFlower$EnumFlowerColor.YELLOW, 6, "white_tulip", "tulipWhite");
        OXEYE_DAISY = new BlockFlower$EnumFlowerType("PINK_TULIP", 8, BlockFlower$EnumFlowerColor.YELLOW, 7, "pink_tulip", "tulipPink");
        RED_TULIP = new BlockFlower$EnumFlowerType("OXEYE_DAISY", 9, BlockFlower$EnumFlowerColor.YELLOW, 8, "oxeye_daisy", "oxeyeDaisy");
        BlockFlower$EnumFlowerType[] blockFlower$EnumFlowerTypeArray = new BlockFlower$EnumFlowerType[10];
        blockFlower$EnumFlowerTypeArray[0] = ALLIUM;
        blockFlower$EnumFlowerTypeArray[1] = BLUE_ORCHID;
        blockFlower$EnumFlowerTypeArray[2] = DANDELION;
        blockFlower$EnumFlowerTypeArray[3] = WHITE_TULIP;
        blockFlower$EnumFlowerTypeArray[4] = POPPY;
        blockFlower$EnumFlowerTypeArray[5] = PINK_TULIP;
        blockFlower$EnumFlowerTypeArray[6] = HOUSTONIA;
        blockFlower$EnumFlowerTypeArray[7] = ORANGE_TULIP;
        blockFlower$EnumFlowerTypeArray[8] = OXEYE_DAISY;
        blockFlower$EnumFlowerTypeArray[9] = RED_TULIP;
        $VALUES = blockFlower$EnumFlowerTypeArray;
        TYPES_FOR_BLOCK = new BlockFlower$EnumFlowerType[BlockFlower$EnumFlowerColor.values().length][];
        BlockFlower$EnumFlowerColor[] blockFlower$EnumFlowerColorArray = BlockFlower$EnumFlowerColor.values();
        int n2 = blockFlower$EnumFlowerColorArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Collection a;
            BlockFlower$EnumFlowerColor a2 = blockFlower$EnumFlowerColorArray[n];
            Collection collection = a = Collections2.filter((Collection)Lists.newArrayList((Object[])BlockFlower$EnumFlowerType.values()), (Predicate)new BlockFlower$EnumFlowerType$1(a2));
            BlockFlower$EnumFlowerType.TYPES_FOR_BLOCK[a2.ordinal()] = collection.toArray(new BlockFlower$EnumFlowerType[collection.size()]);
            n3 = ++n;
        }
    }

    @Override
    public String getName() {
        BlockFlower$EnumFlowerType a;
        return a.name;
    }

    public String toString() {
        BlockFlower$EnumFlowerType a;
        return a.name;
    }

    public String getUnlocalizedName() {
        BlockFlower$EnumFlowerType a;
        return a.unlocalizedName;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockFlower$EnumFlowerType(String string, String string2) {
        void var6_4;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        BlockFlower$EnumFlowerType a4;
        BlockFlower$EnumFlowerType blockFlower$EnumFlowerType = a4;
        BlockFlower$EnumFlowerType blockFlower$EnumFlowerType2 = a4;
        blockFlower$EnumFlowerType2.blockType = a3;
        blockFlower$EnumFlowerType2.meta = a2;
        blockFlower$EnumFlowerType.name = a;
        blockFlower$EnumFlowerType.unlocalizedName = var6_4;
    }

    public static BlockFlower$EnumFlowerType[] values() {
        return (BlockFlower$EnumFlowerType[])$VALUES.clone();
    }

    public static BlockFlower$EnumFlowerType getType(BlockFlower$EnumFlowerColor a, int a2) {
        BlockFlower$EnumFlowerType[] a3 = TYPES_FOR_BLOCK[a.ordinal()];
        if (a2 < 0 || a2 >= a3.length) {
            a2 = 0;
        }
        return a3[a2];
    }
}

