/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

public final class EnumSkyBlock
extends Enum {
    private static final EnumSkyBlock[] $VALUES;
    public final int defaultLightValue;
    public static final /* enum */ EnumSkyBlock SKY;
    public static final /* enum */ EnumSkyBlock BLOCK;

    public static EnumSkyBlock[] values() {
        return (EnumSkyBlock[])$VALUES.clone();
    }

    public static EnumSkyBlock valueOf(String a) {
        return Enum.valueOf(EnumSkyBlock.class, a);
    }

    static {
        SKY = new EnumSkyBlock("SKY", 0, 15);
        BLOCK = new EnumSkyBlock("BLOCK", 1, 0);
        EnumSkyBlock[] enumSkyBlockArray = new EnumSkyBlock[2];
        enumSkyBlockArray[0] = SKY;
        enumSkyBlockArray[1] = BLOCK;
        $VALUES = enumSkyBlockArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumSkyBlock() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        EnumSkyBlock a;
        a.defaultLightValue = var3_2;
    }
}

