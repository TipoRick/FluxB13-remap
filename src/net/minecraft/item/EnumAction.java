/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

public final class EnumAction
extends Enum {
    public static final /* enum */ EnumAction NONE;
    public static final /* enum */ EnumAction EAT;
    public static final /* enum */ EnumAction DRINK;
    public static final /* enum */ EnumAction BLOCK;
    private static final EnumAction[] $VALUES;
    public static final /* enum */ EnumAction BOW;

    static {
        DRINK = new EnumAction("NONE", 0);
        NONE = new EnumAction("EAT", 1);
        BLOCK = new EnumAction("DRINK", 2);
        BOW = new EnumAction("BLOCK", 3);
        EAT = new EnumAction("BOW", 4);
        EnumAction[] enumActionArray = new EnumAction[5];
        enumActionArray[0] = DRINK;
        enumActionArray[1] = NONE;
        enumActionArray[2] = BLOCK;
        enumActionArray[3] = BOW;
        enumActionArray[4] = EAT;
        $VALUES = enumActionArray;
    }

    public static EnumAction valueOf(String a) {
        return Enum.valueOf(EnumAction.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumAction() {
        void var2_-1;
        void var1_-1;
        EnumAction a;
    }

    public static EnumAction[] values() {
        return (EnumAction[])$VALUES.clone();
    }
}

