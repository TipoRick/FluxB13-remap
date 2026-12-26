/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

public final class BlockPressurePlate$Sensitivity
extends Enum {
    public static final /* enum */ BlockPressurePlate$Sensitivity EVERYTHING = new BlockPressurePlate$Sensitivity("EVERYTHING", 0);
    private static final BlockPressurePlate$Sensitivity[] $VALUES;
    public static final /* enum */ BlockPressurePlate$Sensitivity MOBS;

    public static BlockPressurePlate$Sensitivity[] values() {
        return (BlockPressurePlate$Sensitivity[])$VALUES.clone();
    }

    public static BlockPressurePlate$Sensitivity valueOf(String a) {
        return Enum.valueOf(BlockPressurePlate$Sensitivity.class, a);
    }

    static {
        MOBS = new BlockPressurePlate$Sensitivity("MOBS", 1);
        BlockPressurePlate$Sensitivity[] blockPressurePlate$SensitivityArray = new BlockPressurePlate$Sensitivity[2];
        blockPressurePlate$SensitivityArray[0] = EVERYTHING;
        blockPressurePlate$SensitivityArray[1] = MOBS;
        $VALUES = blockPressurePlate$SensitivityArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlockPressurePlate$Sensitivity() {
        void var2_-1;
        void var1_-1;
        BlockPressurePlate$Sensitivity a;
    }
}

