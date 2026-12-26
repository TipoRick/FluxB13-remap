/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public final class EnumWorldBlockLayer
extends Enum {
    private static final EnumWorldBlockLayer[] $VALUES;
    public static final /* enum */ EnumWorldBlockLayer SOLID;
    public static final /* enum */ EnumWorldBlockLayer CUTOUT_MIPPED;
    private final String layerName;
    public static final /* enum */ EnumWorldBlockLayer CUTOUT;
    public static final /* enum */ EnumWorldBlockLayer TRANSLUCENT;

    public static EnumWorldBlockLayer[] values() {
        return (EnumWorldBlockLayer[])$VALUES.clone();
    }

    public static EnumWorldBlockLayer valueOf(String a) {
        return Enum.valueOf(EnumWorldBlockLayer.class, a);
    }

    static {
        CUTOUT = new EnumWorldBlockLayer("SOLID", 0, "Solid");
        CUTOUT_MIPPED = new EnumWorldBlockLayer("CUTOUT_MIPPED", 1, "Mipped Cutout");
        SOLID = new EnumWorldBlockLayer("CUTOUT", 2, "Cutout");
        TRANSLUCENT = new EnumWorldBlockLayer("TRANSLUCENT", 3, "Translucent");
        EnumWorldBlockLayer[] enumWorldBlockLayerArray = new EnumWorldBlockLayer[4];
        enumWorldBlockLayerArray[0] = CUTOUT;
        enumWorldBlockLayerArray[1] = CUTOUT_MIPPED;
        enumWorldBlockLayerArray[2] = SOLID;
        enumWorldBlockLayerArray[3] = TRANSLUCENT;
        $VALUES = enumWorldBlockLayerArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumWorldBlockLayer() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        EnumWorldBlockLayer a;
        a.layerName = var3_2;
    }

    public String toString() {
        EnumWorldBlockLayer a;
        return a.layerName;
    }
}

