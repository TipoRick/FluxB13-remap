/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.IStringSerializable;

public final class BlockDirt$DirtType
extends Enum
implements IStringSerializable {
    private final String name;
    private final int metadata;
    private static final BlockDirt$DirtType[] METADATA_LOOKUP;
    private final MapColor field_181067_h;
    private static final BlockDirt$DirtType[] $VALUES;
    public static final /* enum */ BlockDirt$DirtType DIRT;
    public static final /* enum */ BlockDirt$DirtType COARSE_DIRT;
    public static final /* enum */ BlockDirt$DirtType PODZOL;
    private final String unlocalizedName;

    public int getMetadata() {
        BlockDirt$DirtType a;
        return a.metadata;
    }

    public static BlockDirt$DirtType[] values() {
        return (BlockDirt$DirtType[])$VALUES.clone();
    }

    public static BlockDirt$DirtType byMetadata(int a) {
        if (a < 0 || a >= METADATA_LOOKUP.length) {
            a = 0;
        }
        return METADATA_LOOKUP[a];
    }

    public MapColor func_181066_d() {
        BlockDirt$DirtType a;
        return a.field_181067_h;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockDirt$DirtType(MapColor a) {
        void a2;
        void var2_-1;
        void var1_-1;
        BlockDirt$DirtType a3;
        void a4;
        void v0 = a4;
        a3((String)var1_-1, (int)var2_-1, (int)a, (String)v0, (String)v0, (MapColor)a2);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockDirt$DirtType(String string, MapColor mapColor) {
        void var6_4;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        BlockDirt$DirtType a4;
        BlockDirt$DirtType blockDirt$DirtType = a4;
        BlockDirt$DirtType blockDirt$DirtType2 = a4;
        blockDirt$DirtType2.metadata = a3;
        blockDirt$DirtType2.name = a2;
        blockDirt$DirtType.unlocalizedName = a;
        blockDirt$DirtType.field_181067_h = var6_4;
    }

    public String getUnlocalizedName() {
        BlockDirt$DirtType a;
        return a.name;
    }

    public static BlockDirt$DirtType valueOf(String a) {
        return Enum.valueOf(BlockDirt$DirtType.class, a);
    }

    static {
        int n;
        PODZOL = new BlockDirt$DirtType("DIRT", 0, 0, "dirt", "default", MapColor.cyanColor);
        DIRT = new BlockDirt$DirtType("COARSE_DIRT", 1, 1, "coarse_dirt", "coarse", MapColor.cyanColor);
        COARSE_DIRT = new BlockDirt$DirtType("PODZOL", 2, 2, "podzol", MapColor.brownColor);
        BlockDirt$DirtType[] blockDirt$DirtTypeArray = new BlockDirt$DirtType[3];
        blockDirt$DirtTypeArray[0] = PODZOL;
        blockDirt$DirtTypeArray[1] = DIRT;
        blockDirt$DirtTypeArray[2] = COARSE_DIRT;
        $VALUES = blockDirt$DirtTypeArray;
        METADATA_LOOKUP = new BlockDirt$DirtType[BlockDirt$DirtType.values().length];
        BlockDirt$DirtType[] blockDirt$DirtTypeArray2 = BlockDirt$DirtType.values();
        int n2 = blockDirt$DirtTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockDirt$DirtType a;
            BlockDirt$DirtType.METADATA_LOOKUP[a.getMetadata()] = a = blockDirt$DirtTypeArray2[n];
            n3 = ++n;
        }
    }

    public String toString() {
        BlockDirt$DirtType a;
        return a.name;
    }

    @Override
    public String getName() {
        BlockDirt$DirtType a;
        return a.unlocalizedName;
    }
}

