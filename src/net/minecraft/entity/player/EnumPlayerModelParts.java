/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.player;

import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public final class EnumPlayerModelParts
extends Enum {
    private final String partName;
    private static final EnumPlayerModelParts[] $VALUES;
    private final IChatComponent field_179339_k;
    public static final /* enum */ EnumPlayerModelParts CAPE;
    public static final /* enum */ EnumPlayerModelParts JACKET;
    private final int partId;
    private final int partMask;
    public static final /* enum */ EnumPlayerModelParts LEFT_SLEEVE;
    public static final /* enum */ EnumPlayerModelParts RIGHT_SLEEVE;
    public static final /* enum */ EnumPlayerModelParts LEFT_PANTS_LEG;
    public static final /* enum */ EnumPlayerModelParts RIGHT_PANTS_LEG;
    public static final /* enum */ EnumPlayerModelParts HAT;

    static {
        CAPE = new EnumPlayerModelParts("CAPE", 0, 0, "cape");
        JACKET = new EnumPlayerModelParts("JACKET", 1, 1, "jacket");
        LEFT_SLEEVE = new EnumPlayerModelParts("LEFT_SLEEVE", 2, 2, "left_sleeve");
        RIGHT_PANTS_LEG = new EnumPlayerModelParts("RIGHT_SLEEVE", 3, 3, "right_sleeve");
        HAT = new EnumPlayerModelParts("LEFT_PANTS_LEG", 4, 4, "left_pants_leg");
        LEFT_PANTS_LEG = new EnumPlayerModelParts("RIGHT_PANTS_LEG", 5, 5, "right_pants_leg");
        RIGHT_SLEEVE = new EnumPlayerModelParts("HAT", 6, 6, "hat");
        EnumPlayerModelParts[] enumPlayerModelPartsArray = new EnumPlayerModelParts[7];
        enumPlayerModelPartsArray[0] = CAPE;
        enumPlayerModelPartsArray[1] = JACKET;
        enumPlayerModelPartsArray[2] = LEFT_SLEEVE;
        enumPlayerModelPartsArray[3] = RIGHT_PANTS_LEG;
        enumPlayerModelPartsArray[4] = HAT;
        enumPlayerModelPartsArray[5] = LEFT_PANTS_LEG;
        enumPlayerModelPartsArray[6] = RIGHT_SLEEVE;
        $VALUES = enumPlayerModelPartsArray;
    }

    /*
     * WARNING - void declaration
     */
    private EnumPlayerModelParts() {
        void a;
        void var4_1;
        void a2;
        void var2_-1;
        void var1_-1;
        EnumPlayerModelParts a3;
        EnumPlayerModelParts enumPlayerModelParts = a3;
        a3.partMask = a2;
        enumPlayerModelParts.partId = 1 << a2;
        enumPlayerModelParts.partName = var4_1;
        EnumPlayerModelParts enumPlayerModelParts2 = a3;
        enumPlayerModelParts.field_179339_k = new ChatComponentTranslation(new StringBuilder().insert(0, "options.modelPart.").append((String)a).toString(), new Object[0]);
    }

    public IChatComponent func_179326_d() {
        EnumPlayerModelParts a;
        return a.field_179339_k;
    }

    public static EnumPlayerModelParts valueOf(String a) {
        return Enum.valueOf(EnumPlayerModelParts.class, a);
    }

    public String getPartName() {
        EnumPlayerModelParts a;
        return a.partName;
    }

    public int getPartMask() {
        EnumPlayerModelParts a;
        return a.partMask;
    }

    public static EnumPlayerModelParts[] values() {
        return (EnumPlayerModelParts[])$VALUES.clone();
    }

    public int getPartId() {
        EnumPlayerModelParts a;
        return a.partId;
    }
}

