/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.util.IStringSerializable;
import org.yaml.snakeyaml.events.ImplicitTuple;

public final class BlockStoneSlabNew$EnumType
extends Enum
implements IStringSerializable {
    private final String name;
    public static final /* enum */ BlockStoneSlabNew$EnumType RED_SANDSTONE;
    private static final BlockStoneSlabNew$EnumType[] META_LOOKUP;
    private final int meta;
    private static final BlockStoneSlabNew$EnumType[] $VALUES;
    private final MapColor field_181069_e;

    @Override
    public String getName() {
        BlockStoneSlabNew$EnumType a;
        return a.name;
    }

    public int getMetadata() {
        BlockStoneSlabNew$EnumType a;
        return a.meta;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockStoneSlabNew$EnumType(MapColor mapColor) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockStoneSlabNew$EnumType a3;
        BlockStoneSlabNew$EnumType blockStoneSlabNew$EnumType = a3;
        a3.meta = a2;
        blockStoneSlabNew$EnumType.name = a;
        blockStoneSlabNew$EnumType.field_181069_e = var5_3;
    }

    static {
        int n;
        RED_SANDSTONE = new BlockStoneSlabNew$EnumType("RED_SANDSTONE", 0, 0, ImplicitTuple.method711("WcAYVgKbVrJh@"), BlockSand$EnumType.SAND.getMapColor());
        BlockStoneSlabNew$EnumType[] blockStoneSlabNew$EnumTypeArray = new BlockStoneSlabNew$EnumType[1];
        blockStoneSlabNew$EnumTypeArray[0] = RED_SANDSTONE;
        $VALUES = blockStoneSlabNew$EnumTypeArray;
        META_LOOKUP = new BlockStoneSlabNew$EnumType[BlockStoneSlabNew$EnumType.values().length];
        BlockStoneSlabNew$EnumType[] blockStoneSlabNew$EnumTypeArray2 = BlockStoneSlabNew$EnumType.values();
        int n2 = blockStoneSlabNew$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockStoneSlabNew$EnumType a;
            BlockStoneSlabNew$EnumType.META_LOOKUP[a.getMetadata()] = a = blockStoneSlabNew$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    public static BlockStoneSlabNew$EnumType valueOf(String a) {
        return Enum.valueOf(BlockStoneSlabNew$EnumType.class, a);
    }

    public MapColor func_181068_c() {
        BlockStoneSlabNew$EnumType a;
        return a.field_181069_e;
    }

    public String toString() {
        BlockStoneSlabNew$EnumType a;
        return a.name;
    }

    public String getUnlocalizedName() {
        BlockStoneSlabNew$EnumType a;
        return a.name;
    }

    public static BlockStoneSlabNew$EnumType[] values() {
        return (BlockStoneSlabNew$EnumType[])$VALUES.clone();
    }

    public static BlockStoneSlabNew$EnumType byMetadata(int a) {
        if (a < 0 || a >= META_LOOKUP.length) {
            a = 0;
        }
        return META_LOOKUP[a];
    }
}

