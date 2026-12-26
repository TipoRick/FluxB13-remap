/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.entity.item;

import com.google.common.collect.Maps;
import java.util.Map;

public final class EntityMinecart$EnumMinecartType
extends Enum {
    public static final /* enum */ EntityMinecart$EnumMinecartType RIDEABLE;
    public static final /* enum */ EntityMinecart$EnumMinecartType CHEST;
    private final String name;
    public static final /* enum */ EntityMinecart$EnumMinecartType FURNACE;
    public static final /* enum */ EntityMinecart$EnumMinecartType TNT;
    private final int networkID;
    private static final EntityMinecart$EnumMinecartType[] $VALUES;
    private static final Map ID_LOOKUP;
    public static final /* enum */ EntityMinecart$EnumMinecartType SPAWNER;
    public static final /* enum */ EntityMinecart$EnumMinecartType HOPPER;
    public static final /* enum */ EntityMinecart$EnumMinecartType COMMAND_BLOCK;

    public static EntityMinecart$EnumMinecartType byNetworkID(int a) {
        EntityMinecart$EnumMinecartType a2 = (EntityMinecart$EnumMinecartType)((Object)ID_LOOKUP.get(a));
        if (a2 == null) {
            return COMMAND_BLOCK;
        }
        return a2;
    }

    public int getNetworkID() {
        EntityMinecart$EnumMinecartType a;
        return a.networkID;
    }

    public String getName() {
        EntityMinecart$EnumMinecartType a;
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    private EntityMinecart$EnumMinecartType() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        EntityMinecart$EnumMinecartType a2;
        EntityMinecart$EnumMinecartType entityMinecart$EnumMinecartType = a2;
        entityMinecart$EnumMinecartType.networkID = a;
        entityMinecart$EnumMinecartType.name = var4_1;
    }

    public static EntityMinecart$EnumMinecartType valueOf(String a) {
        return Enum.valueOf(EntityMinecart$EnumMinecartType.class, a);
    }

    public static EntityMinecart$EnumMinecartType[] values() {
        return (EntityMinecart$EnumMinecartType[])$VALUES.clone();
    }

    static {
        int n;
        COMMAND_BLOCK = new EntityMinecart$EnumMinecartType("RIDEABLE", 0, 0, "MinecartRideable");
        SPAWNER = new EntityMinecart$EnumMinecartType("CHEST", 1, 1, "MinecartChest");
        FURNACE = new EntityMinecart$EnumMinecartType("FURNACE", 2, 2, "MinecartFurnace");
        HOPPER = new EntityMinecart$EnumMinecartType("TNT", 3, 3, "MinecartTNT");
        TNT = new EntityMinecart$EnumMinecartType("SPAWNER", 4, 4, "MinecartSpawner");
        RIDEABLE = new EntityMinecart$EnumMinecartType("HOPPER", 5, 5, "MinecartHopper");
        CHEST = new EntityMinecart$EnumMinecartType("COMMAND_BLOCK", 6, 6, "MinecartCommandBlock");
        EntityMinecart$EnumMinecartType[] entityMinecart$EnumMinecartTypeArray = new EntityMinecart$EnumMinecartType[7];
        entityMinecart$EnumMinecartTypeArray[0] = COMMAND_BLOCK;
        entityMinecart$EnumMinecartTypeArray[1] = SPAWNER;
        entityMinecart$EnumMinecartTypeArray[2] = FURNACE;
        entityMinecart$EnumMinecartTypeArray[3] = HOPPER;
        entityMinecart$EnumMinecartTypeArray[4] = TNT;
        entityMinecart$EnumMinecartTypeArray[5] = RIDEABLE;
        entityMinecart$EnumMinecartTypeArray[6] = CHEST;
        $VALUES = entityMinecart$EnumMinecartTypeArray;
        ID_LOOKUP = Maps.newHashMap();
        EntityMinecart$EnumMinecartType[] entityMinecart$EnumMinecartTypeArray2 = EntityMinecart$EnumMinecartType.values();
        int n2 = entityMinecart$EnumMinecartTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EntityMinecart$EnumMinecartType a = entityMinecart$EnumMinecartTypeArray2[n];
            ID_LOOKUP.put(a.getNetworkID(), a);
            n3 = ++n;
        }
    }
}

