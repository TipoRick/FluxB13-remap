/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

public final class EnumCreatureAttribute
extends Enum {
    public static final /* enum */ EnumCreatureAttribute UNDEFINED = new EnumCreatureAttribute("UNDEFINED", 0);
    public static final /* enum */ EnumCreatureAttribute UNDEAD;
    private static final EnumCreatureAttribute[] $VALUES;
    public static final /* enum */ EnumCreatureAttribute ARTHROPOD;

    static {
        ARTHROPOD = new EnumCreatureAttribute("UNDEAD", 1);
        UNDEAD = new EnumCreatureAttribute("ARTHROPOD", 2);
        EnumCreatureAttribute[] enumCreatureAttributeArray = new EnumCreatureAttribute[3];
        enumCreatureAttributeArray[0] = UNDEFINED;
        enumCreatureAttributeArray[1] = ARTHROPOD;
        enumCreatureAttributeArray[2] = UNDEAD;
        $VALUES = enumCreatureAttributeArray;
    }

    public static EnumCreatureAttribute valueOf(String a) {
        return Enum.valueOf(EnumCreatureAttribute.class, a);
    }

    public static EnumCreatureAttribute[] values() {
        return (EnumCreatureAttribute[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumCreatureAttribute() {
        void var2_-1;
        void var1_-1;
        EnumCreatureAttribute a;
    }
}

