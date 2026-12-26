/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.player;

public final class EntityPlayer$EnumStatus
extends Enum {
    public static final /* enum */ EntityPlayer$EnumStatus OK;
    public static final /* enum */ EntityPlayer$EnumStatus NOT_POSSIBLE_HERE;
    public static final /* enum */ EntityPlayer$EnumStatus NOT_POSSIBLE_NOW;
    public static final /* enum */ EntityPlayer$EnumStatus TOO_FAR_AWAY;
    private static final EntityPlayer$EnumStatus[] $VALUES;
    public static final /* enum */ EntityPlayer$EnumStatus OTHER_PROBLEM;
    public static final /* enum */ EntityPlayer$EnumStatus NOT_SAFE;

    public static EntityPlayer$EnumStatus[] values() {
        return (EntityPlayer$EnumStatus[])$VALUES.clone();
    }

    static {
        TOO_FAR_AWAY = new EntityPlayer$EnumStatus("OK", 0);
        OK = new EntityPlayer$EnumStatus("NOT_POSSIBLE_HERE", 1);
        NOT_POSSIBLE_HERE = new EntityPlayer$EnumStatus("NOT_POSSIBLE_NOW", 2);
        NOT_SAFE = new EntityPlayer$EnumStatus("TOO_FAR_AWAY", 3);
        OTHER_PROBLEM = new EntityPlayer$EnumStatus("OTHER_PROBLEM", 4);
        NOT_POSSIBLE_NOW = new EntityPlayer$EnumStatus("NOT_SAFE", 5);
        EntityPlayer$EnumStatus[] entityPlayer$EnumStatusArray = new EntityPlayer$EnumStatus[6];
        entityPlayer$EnumStatusArray[0] = TOO_FAR_AWAY;
        entityPlayer$EnumStatusArray[1] = OK;
        entityPlayer$EnumStatusArray[2] = NOT_POSSIBLE_HERE;
        entityPlayer$EnumStatusArray[3] = NOT_SAFE;
        entityPlayer$EnumStatusArray[4] = OTHER_PROBLEM;
        entityPlayer$EnumStatusArray[5] = NOT_POSSIBLE_NOW;
        $VALUES = entityPlayer$EnumStatusArray;
    }

    public static EntityPlayer$EnumStatus valueOf(String a) {
        return Enum.valueOf(EntityPlayer$EnumStatus.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EntityPlayer$EnumStatus() {
        void var2_-1;
        void var1_-1;
        EntityPlayer$EnumStatus a;
    }
}

