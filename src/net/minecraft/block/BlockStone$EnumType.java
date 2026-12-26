/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.IStringSerializable;

public final class BlockStone$EnumType
extends Enum
implements IStringSerializable {
    private final MapColor field_181073_l;
    public static final /* enum */ BlockStone$EnumType STONE;
    public static final /* enum */ BlockStone$EnumType GRANITE;
    public static final /* enum */ BlockStone$EnumType GRANITE_SMOOTH;
    private final String name;
    public static final /* enum */ BlockStone$EnumType DIORITE;
    public static final /* enum */ BlockStone$EnumType DIORITE_SMOOTH;
    private final String unlocalizedName;
    private final int meta;
    public static final /* enum */ BlockStone$EnumType ANDESITE;
    private static final BlockStone$EnumType[] META_LOOKUP;
    private static final BlockStone$EnumType[] $VALUES;
    public static final /* enum */ BlockStone$EnumType ANDESITE_SMOOTH;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStone$EnumType(String string, String string2) {
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        BlockStone$EnumType a4;
        BlockStone$EnumType blockStone$EnumType = a4;
        BlockStone$EnumType blockStone$EnumType2 = a4;
        blockStone$EnumType2.meta = a3;
        blockStone$EnumType2.unlocalizedName = a2;
        blockStone$EnumType.name = a;
        blockStone$EnumType.field_181073_l = string2;
    }

    public String toString() {
        BlockStone$EnumType a;
        return a.unlocalizedName;
    }

    static {
        int n;
        STONE = new BlockStone$EnumType("STONE", 0, 0, MapColor.stoneColor, "stone");
        GRANITE_SMOOTH = new BlockStone$EnumType("GRANITE", 1, 1, MapColor.cyanColor, "granite");
        ANDESITE = new BlockStone$EnumType("GRANITE_SMOOTH", 2, 2, MapColor.cyanColor, "smooth_granite", "graniteSmooth");
        GRANITE = new BlockStone$EnumType("DIORITE", 3, 3, MapColor.limeColor, "diorite");
        ANDESITE_SMOOTH = new BlockStone$EnumType("DIORITE_SMOOTH", 4, 4, MapColor.limeColor, "smooth_diorite", "dioriteSmooth");
        DIORITE = new BlockStone$EnumType("ANDESITE", 5, 5, MapColor.stoneColor, "andesite");
        DIORITE_SMOOTH = new BlockStone$EnumType("ANDESITE_SMOOTH", 6, 6, MapColor.stoneColor, "smooth_andesite", "andesiteSmooth");
        BlockStone$EnumType[] blockStone$EnumTypeArray = new BlockStone$EnumType[7];
        blockStone$EnumTypeArray[0] = STONE;
        blockStone$EnumTypeArray[1] = GRANITE_SMOOTH;
        blockStone$EnumTypeArray[2] = ANDESITE;
        blockStone$EnumTypeArray[3] = GRANITE;
        blockStone$EnumTypeArray[4] = ANDESITE_SMOOTH;
        blockStone$EnumTypeArray[5] = DIORITE;
        blockStone$EnumTypeArray[6] = DIORITE_SMOOTH;
        $VALUES = blockStone$EnumTypeArray;
        META_LOOKUP = new BlockStone$EnumType[BlockStone$EnumType.values().length];
        BlockStone$EnumType[] blockStone$EnumTypeArray2 = BlockStone$EnumType.values();
        int n2 = blockStone$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockStone$EnumType a;
            BlockStone$EnumType.META_LOOKUP[a.getMetadata()] = a = blockStone$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    @Override
    public String getName() {
        BlockStone$EnumType a;
        return a.name;
    }

    public static BlockStone$EnumType[] values() {
        return (BlockStone$EnumType[])$VALUES.clone();
    }

    public int getMetadata() {
        BlockStone$EnumType a;
        return a.meta;
    }

    public static BlockStone$EnumType valueOf(String a) {
        return Enum.valueOf(BlockStone$EnumType.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStone$EnumType(String a) {
        void a2;
        void var2_-1;
        void var1_-1;
        BlockStone$EnumType a3;
        void a4;
        void v0 = a4;
        a3((String)var1_-1, (int)var2_-1, (int)a, (MapColor)a2, (String)v0, (String)v0);
    }

    public MapColor func_181072_c() {
        BlockStone$EnumType a;
        return a.field_181073_l;
    }

    public String getUnlocalizedName() {
        BlockStone$EnumType a;
        return a.unlocalizedName;
    }

    public static BlockStone$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }
}

