/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.IStringSerializable;

public final class BlockDoublePlant$EnumPlantType
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockDoublePlant$EnumPlantType SUNFLOWER;
    public static final /* enum */ BlockDoublePlant$EnumPlantType SYRINGA;
    public static final /* enum */ BlockDoublePlant$EnumPlantType GRASS;
    public static final /* enum */ BlockDoublePlant$EnumPlantType FERN;
    private static final BlockDoublePlant$EnumPlantType[] META_LOOKUP;
    private final String name;
    private final String unlocalizedName;
    public static final /* enum */ BlockDoublePlant$EnumPlantType ROSE;
    private static final BlockDoublePlant$EnumPlantType[] $VALUES;
    private final int meta;
    public static final /* enum */ BlockDoublePlant$EnumPlantType PAEONIA;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockDoublePlant$EnumPlantType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockDoublePlant$EnumPlantType a3;
        BlockDoublePlant$EnumPlantType blockDoublePlant$EnumPlantType = a3;
        a3.meta = a2;
        blockDoublePlant$EnumPlantType.name = a;
        blockDoublePlant$EnumPlantType.unlocalizedName = var5_3;
    }

    public static BlockDoublePlant$EnumPlantType byMetadata(int a) {
        if (a < 0 || a >= $VALUES.length) {
            a = 0;
        }
        return $VALUES[a];
    }

    static {
        int n;
        ROSE = new BlockDoublePlant$EnumPlantType("SUNFLOWER", 0, 0, "sunflower");
        GRASS = new BlockDoublePlant$EnumPlantType("SYRINGA", 1, 1, "syringa");
        PAEONIA = new BlockDoublePlant$EnumPlantType("GRASS", 2, 2, "double_grass", "grass");
        SUNFLOWER = new BlockDoublePlant$EnumPlantType("FERN", 3, 3, "double_fern", "fern");
        SYRINGA = new BlockDoublePlant$EnumPlantType("ROSE", 4, 4, "double_rose", "rose");
        FERN = new BlockDoublePlant$EnumPlantType("PAEONIA", 5, 5, "paeonia");
        BlockDoublePlant$EnumPlantType[] blockDoublePlant$EnumPlantTypeArray = new BlockDoublePlant$EnumPlantType[6];
        blockDoublePlant$EnumPlantTypeArray[0] = ROSE;
        blockDoublePlant$EnumPlantTypeArray[1] = GRASS;
        blockDoublePlant$EnumPlantTypeArray[2] = PAEONIA;
        blockDoublePlant$EnumPlantTypeArray[3] = SUNFLOWER;
        blockDoublePlant$EnumPlantTypeArray[4] = SYRINGA;
        blockDoublePlant$EnumPlantTypeArray[5] = FERN;
        META_LOOKUP = blockDoublePlant$EnumPlantTypeArray;
        $VALUES = new BlockDoublePlant$EnumPlantType[BlockDoublePlant$EnumPlantType.values().length];
        BlockDoublePlant$EnumPlantType[] blockDoublePlant$EnumPlantTypeArray2 = BlockDoublePlant$EnumPlantType.values();
        int n2 = blockDoublePlant$EnumPlantTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockDoublePlant$EnumPlantType a;
            BlockDoublePlant$EnumPlantType.$VALUES[a.getMeta()] = a = blockDoublePlant$EnumPlantTypeArray2[n];
            n3 = ++n;
        }
    }

    public String toString() {
        BlockDoublePlant$EnumPlantType a;
        return a.name;
    }

    public static BlockDoublePlant$EnumPlantType valueOf(String a) {
        return Enum.valueOf(BlockDoublePlant$EnumPlantType.class, a);
    }

    @Override
    public String getName() {
        BlockDoublePlant$EnumPlantType a;
        return a.unlocalizedName;
    }

    public static BlockDoublePlant$EnumPlantType[] values() {
        return (BlockDoublePlant$EnumPlantType[])META_LOOKUP.clone();
    }

    public String getUnlocalizedName() {
        BlockDoublePlant$EnumPlantType a;
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    private BlockDoublePlant$EnumPlantType() {
        void a;
        void var2_-1;
        void var1_-1;
        BlockDoublePlant$EnumPlantType a2;
        void a3;
        void v0 = a3;
        a2((String)var1_-1, (int)var2_-1, (int)a, (String)v0, (String)v0);
    }

    public int getMeta() {
        BlockDoublePlant$EnumPlantType a;
        return a.meta;
    }
}

