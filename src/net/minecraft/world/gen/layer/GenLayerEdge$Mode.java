/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

public final class GenLayerEdge$Mode
extends Enum {
    public static final /* enum */ GenLayerEdge$Mode COOL_WARM;
    public static final /* enum */ GenLayerEdge$Mode HEAT_ICE;
    public static final /* enum */ GenLayerEdge$Mode SPECIAL;
    private static final GenLayerEdge$Mode[] $VALUES;

    public static GenLayerEdge$Mode[] values() {
        return (GenLayerEdge$Mode[])$VALUES.clone();
    }

    static {
        HEAT_ICE = new GenLayerEdge$Mode("COOL_WARM", 0);
        SPECIAL = new GenLayerEdge$Mode("HEAT_ICE", 1);
        COOL_WARM = new GenLayerEdge$Mode("SPECIAL", 2);
        GenLayerEdge$Mode[] genLayerEdge$ModeArray = new GenLayerEdge$Mode[3];
        genLayerEdge$ModeArray[0] = HEAT_ICE;
        genLayerEdge$ModeArray[1] = SPECIAL;
        genLayerEdge$ModeArray[2] = COOL_WARM;
        $VALUES = genLayerEdge$ModeArray;
    }

    public static GenLayerEdge$Mode valueOf(String a) {
        return Enum.valueOf(GenLayerEdge$Mode.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GenLayerEdge$Mode() {
        void var2_-1;
        void var1_-1;
        GenLayerEdge$Mode a;
    }
}

