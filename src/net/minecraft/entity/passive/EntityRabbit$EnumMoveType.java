/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

public final class EntityRabbit$EnumMoveType
extends Enum {
    private final float speed;
    private final int duration;
    private final int field_180085_i;
    public static final /* enum */ EntityRabbit$EnumMoveType NONE = new EntityRabbit$EnumMoveType("NONE", 0, 0.0f, 0.0f, 30, 1);
    private static final EntityRabbit$EnumMoveType[] $VALUES;
    public static final /* enum */ EntityRabbit$EnumMoveType HOP;
    public static final /* enum */ EntityRabbit$EnumMoveType STEP;
    private final float field_180077_g;
    public static final /* enum */ EntityRabbit$EnumMoveType SPRINT;
    public static final /* enum */ EntityRabbit$EnumMoveType ATTACK;

    static {
        STEP = new EntityRabbit$EnumMoveType("HOP", 1, 0.8f, 0.2f, 20, 10);
        ATTACK = new EntityRabbit$EnumMoveType("STEP", 2, 1.0f, 0.45f, 14, 14);
        SPRINT = new EntityRabbit$EnumMoveType("SPRINT", 3, 1.75f, 0.4f, 1, 8);
        HOP = new EntityRabbit$EnumMoveType("ATTACK", 4, 2.0f, 0.7f, 7, 8);
        EntityRabbit$EnumMoveType[] entityRabbit$EnumMoveTypeArray = new EntityRabbit$EnumMoveType[5];
        entityRabbit$EnumMoveTypeArray[0] = NONE;
        entityRabbit$EnumMoveTypeArray[1] = STEP;
        entityRabbit$EnumMoveTypeArray[2] = ATTACK;
        entityRabbit$EnumMoveTypeArray[3] = SPRINT;
        entityRabbit$EnumMoveTypeArray[4] = HOP;
        $VALUES = entityRabbit$EnumMoveTypeArray;
    }

    public float getSpeed() {
        EntityRabbit$EnumMoveType a;
        return a.speed;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EntityRabbit$EnumMoveType(int n, int n2) {
        void var6_4;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        EntityRabbit$EnumMoveType a4;
        EntityRabbit$EnumMoveType entityRabbit$EnumMoveType = a4;
        EntityRabbit$EnumMoveType entityRabbit$EnumMoveType2 = a4;
        entityRabbit$EnumMoveType2.speed = a3;
        entityRabbit$EnumMoveType2.field_180077_g = a2;
        entityRabbit$EnumMoveType.field_180085_i = a;
        entityRabbit$EnumMoveType.duration = var6_4;
    }

    public static EntityRabbit$EnumMoveType[] values() {
        return (EntityRabbit$EnumMoveType[])$VALUES.clone();
    }

    public int getDuration() {
        EntityRabbit$EnumMoveType a;
        return a.duration;
    }

    public static EntityRabbit$EnumMoveType valueOf(String a) {
        return Enum.valueOf(EntityRabbit$EnumMoveType.class, a);
    }

    public int func_180073_d() {
        EntityRabbit$EnumMoveType a;
        return a.field_180085_i;
    }

    public float func_180074_b() {
        EntityRabbit$EnumMoveType a;
        return a.field_180077_g;
    }
}

