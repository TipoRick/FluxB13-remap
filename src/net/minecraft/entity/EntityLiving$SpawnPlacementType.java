/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

public final class EntityLiving$SpawnPlacementType
extends Enum {
    public static final /* enum */ EntityLiving$SpawnPlacementType ON_GROUND = new EntityLiving$SpawnPlacementType("ON_GROUND", 0, "ON_GROUND", 0);
    private static final EntityLiving$SpawnPlacementType[] $VALUES;
    public static final /* enum */ EntityLiving$SpawnPlacementType IN_AIR;
    private static final EntityLiving$SpawnPlacementType[] array;
    public static final /* enum */ EntityLiving$SpawnPlacementType IN_WATER;

    public static EntityLiving$SpawnPlacementType valueOf(String a) {
        return Enum.valueOf(EntityLiving$SpawnPlacementType.class, a);
    }

    public static EntityLiving$SpawnPlacementType[] values() {
        return (EntityLiving$SpawnPlacementType[])$VALUES.clone();
    }

    private EntityLiving$SpawnPlacementType() {
        EntityLiving$SpawnPlacementType a;
    }

    static {
        IN_WATER = new EntityLiving$SpawnPlacementType("IN_AIR", 1, "IN_AIR", 1);
        IN_AIR = new EntityLiving$SpawnPlacementType("IN_WATER", 2, "IN_WATER", 2);
        EntityLiving$SpawnPlacementType[] entityLiving$SpawnPlacementTypeArray = new EntityLiving$SpawnPlacementType[3];
        entityLiving$SpawnPlacementTypeArray[0] = ON_GROUND;
        entityLiving$SpawnPlacementTypeArray[1] = IN_WATER;
        entityLiving$SpawnPlacementTypeArray[2] = IN_AIR;
        $VALUES = entityLiving$SpawnPlacementTypeArray;
        EntityLiving$SpawnPlacementType[] entityLiving$SpawnPlacementTypeArray2 = new EntityLiving$SpawnPlacementType[3];
        entityLiving$SpawnPlacementTypeArray2[0] = ON_GROUND;
        entityLiving$SpawnPlacementTypeArray2[1] = IN_WATER;
        entityLiving$SpawnPlacementTypeArray2[2] = IN_AIR;
        array = entityLiving$SpawnPlacementTypeArray2;
    }
}

