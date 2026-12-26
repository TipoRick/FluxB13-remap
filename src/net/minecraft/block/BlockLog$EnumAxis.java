/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.util.IStringSerializable;

public final class BlockLog$EnumAxis
extends Enum
implements IStringSerializable {
    public static final /* enum */ BlockLog$EnumAxis X = new BlockLog$EnumAxis("X", 0, "x");
    private static final BlockLog$EnumAxis[] $VALUES;
    public static final /* enum */ BlockLog$EnumAxis Y;
    public static final /* enum */ BlockLog$EnumAxis Z;
    public static final /* enum */ BlockLog$EnumAxis NONE;
    private final String name;

    public static BlockLog$EnumAxis[] values() {
        return (BlockLog$EnumAxis[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockLog$EnumAxis() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        BlockLog$EnumAxis a;
        a.name = var3_2;
    }

    public static BlockLog$EnumAxis valueOf(String a) {
        return Enum.valueOf(BlockLog$EnumAxis.class, a);
    }

    static {
        Z = new BlockLog$EnumAxis("Y", 1, "y");
        NONE = new BlockLog$EnumAxis("Z", 2, "z");
        Y = new BlockLog$EnumAxis("NONE", 3, "none");
        BlockLog$EnumAxis[] blockLog$EnumAxisArray = new BlockLog$EnumAxis[4];
        blockLog$EnumAxisArray[0] = X;
        blockLog$EnumAxisArray[1] = Z;
        blockLog$EnumAxisArray[2] = NONE;
        blockLog$EnumAxisArray[3] = Y;
        $VALUES = blockLog$EnumAxisArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static BlockLog$EnumAxis fromFacingAxis(EnumFacing$Axis a) {
        switch (a) {
            case Y: {
                return X;
            }
            case Z: {
                return Z;
            }
            case X: {
                return NONE;
            }
        }
        return Y;
    }

    public String toString() {
        BlockLog$EnumAxis a;
        return a.name;
    }

    @Override
    public String getName() {
        BlockLog$EnumAxis a;
        return a.name;
    }
}

