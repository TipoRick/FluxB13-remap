/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockSilverfish$EnumType$1;
import net.minecraft.block.BlockSilverfish$EnumType$2;
import net.minecraft.block.BlockSilverfish$EnumType$3;
import net.minecraft.block.BlockSilverfish$EnumType$4;
import net.minecraft.block.BlockSilverfish$EnumType$5;
import net.minecraft.block.BlockSilverfish$EnumType$6;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.play.server.S38PacketPlayerListItem$1;
import net.minecraft.util.IStringSerializable;

public abstract class BlockSilverfish$EnumType
extends Enum
implements IStringSerializable {
    private final String name;
    private static final BlockSilverfish$EnumType[] META_LOOKUP;
    private static final BlockSilverfish$EnumType[] $VALUES;
    public static final /* enum */ BlockSilverfish$EnumType STONE;
    public static final /* enum */ BlockSilverfish$EnumType COBBLESTONE;
    public static final /* enum */ BlockSilverfish$EnumType STONEBRICK;
    private final int meta;
    public static final /* enum */ BlockSilverfish$EnumType MOSSY_STONEBRICK;
    private final String unlocalizedName;
    public static final /* enum */ BlockSilverfish$EnumType CRACKED_STONEBRICK;
    public static final /* enum */ BlockSilverfish$EnumType CHISELED_STONEBRICK;

    public static BlockSilverfish$EnumType valueOf(String a) {
        return Enum.valueOf(BlockSilverfish$EnumType.class, a);
    }

    @Override
    public String getName() {
        BlockSilverfish$EnumType a;
        return a.unlocalizedName;
    }

    public abstract IBlockState getModelBlock();

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public BlockSilverfish$EnumType(String a3, S38PacketPlayerListItem$1 a4) {
        a6((String)a, (int)a2, (int)a3, (String)((Object)a4), (String)a5);
        void a5;
        BlockSilverfish$EnumType a6;
    }

    public static BlockSilverfish$EnumType[] values() {
        return (BlockSilverfish$EnumType[])META_LOOKUP.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public BlockSilverfish$EnumType(S38PacketPlayerListItem$1 a3) {
        a5((String)a, (int)a2, (int)a3, (String)a4);
        void a4;
        BlockSilverfish$EnumType a5;
    }

    public static BlockSilverfish$EnumType forModelBlock(IBlockState a) {
        int n;
        BlockSilverfish$EnumType[] blockSilverfish$EnumTypeArray = BlockSilverfish$EnumType.values();
        int n2 = blockSilverfish$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockSilverfish$EnumType a2 = blockSilverfish$EnumTypeArray[n];
            if (a == a2.getModelBlock()) {
                return a2;
            }
            n3 = ++n;
        }
        return CHISELED_STONEBRICK;
    }

    public int getMetadata() {
        BlockSilverfish$EnumType a;
        return a.meta;
    }

    public String getUnlocalizedName() {
        BlockSilverfish$EnumType a;
        return a.name;
    }

    static {
        int n;
        CHISELED_STONEBRICK = new BlockSilverfish$EnumType$1(0, "stone");
        STONE = new BlockSilverfish$EnumType$2(1, "cobblestone", "cobble");
        STONEBRICK = new BlockSilverfish$EnumType$4(2, "stone_brick", "brick");
        CRACKED_STONEBRICK = new BlockSilverfish$EnumType$6(3, "mossy_brick", "mossybrick");
        COBBLESTONE = new BlockSilverfish$EnumType$5(4, "cracked_brick", "crackedbrick");
        MOSSY_STONEBRICK = new BlockSilverfish$EnumType$3(5, "chiseled_brick", "chiseledbrick");
        BlockSilverfish$EnumType[] blockSilverfish$EnumTypeArray = new BlockSilverfish$EnumType[6];
        blockSilverfish$EnumTypeArray[0] = CHISELED_STONEBRICK;
        blockSilverfish$EnumTypeArray[1] = STONE;
        blockSilverfish$EnumTypeArray[2] = STONEBRICK;
        blockSilverfish$EnumTypeArray[3] = CRACKED_STONEBRICK;
        blockSilverfish$EnumTypeArray[4] = COBBLESTONE;
        blockSilverfish$EnumTypeArray[5] = MOSSY_STONEBRICK;
        META_LOOKUP = blockSilverfish$EnumTypeArray;
        $VALUES = new BlockSilverfish$EnumType[BlockSilverfish$EnumType.values().length];
        BlockSilverfish$EnumType[] blockSilverfish$EnumTypeArray2 = BlockSilverfish$EnumType.values();
        int n2 = blockSilverfish$EnumTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            BlockSilverfish$EnumType a;
            BlockSilverfish$EnumType.$VALUES[a.getMetadata()] = a = blockSilverfish$EnumTypeArray2[n];
            n3 = ++n;
        }
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockSilverfish$EnumType(String string) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        BlockSilverfish$EnumType a3;
        BlockSilverfish$EnumType blockSilverfish$EnumType = a3;
        a3.meta = a2;
        blockSilverfish$EnumType.name = a;
        blockSilverfish$EnumType.unlocalizedName = var5_3;
    }

    /*
     * WARNING - void declaration
     */
    private BlockSilverfish$EnumType() {
        void a;
        void var2_-1;
        void var1_-1;
        BlockSilverfish$EnumType a2;
        void a3;
        void v0 = a3;
        a2((String)var1_-1, (int)var2_-1, (int)a, (String)v0, (String)v0);
    }

    public static BlockSilverfish$EnumType byMetadata(int a) {
        if (a < 0 || a >= $VALUES.length) {
            a = 0;
        }
        return $VALUES[a];
    }

    public String toString() {
        BlockSilverfish$EnumType a;
        return a.name;
    }
}

