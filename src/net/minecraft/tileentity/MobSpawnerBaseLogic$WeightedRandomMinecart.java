/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.util.WeightedRandom$Item;

public class MobSpawnerBaseLogic$WeightedRandomMinecart
extends WeightedRandom$Item {
    private final String entityType;
    private final NBTTagCompound nbtData;
    public final MobSpawnerBaseLogic field_98221_d;

    public MobSpawnerBaseLogic$WeightedRandomMinecart(MobSpawnerBaseLogic a, NBTTagCompound a2) {
        a3(a, a2.getCompoundTag("Properties"), a2.getString("Type"), a2.getInteger("Weight"));
        MobSpawnerBaseLogic$WeightedRandomMinecart a3;
    }

    public static NBTTagCompound access$100(MobSpawnerBaseLogic$WeightedRandomMinecart a) {
        return a.nbtData;
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound toNBT() {
        MobSpawnerBaseLogic$WeightedRandomMinecart a;
        void a2;
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a2;
        a2.setTag("Properties", a.nbtData);
        v0.setString("Type", a.entityType);
        v0.setInteger("Weight", (int)a.field_98221_d);
        return v0;
    }

    /*
     * Unable to fully structure code
     */
    private MobSpawnerBaseLogic$WeightedRandomMinecart(MobSpawnerBaseLogic var1_1, NBTTagCompound var2_2, String var3_3, int var4_4) {
        a.field_98221_d = a;
        super((int)a);
        if (!var3_3.equals("Minecart")) ** GOTO lbl9
        if (a != null) {
            a = EntityMinecart$EnumMinecartType.byNetworkID(a.getInteger("Type")).getName();
            v0 = a;
        } else {
            a = "MinecartRideable";
lbl9:
            // 2 sources

            v0 = a;
        }
        v0.nbtData = a;
        a.entityType = a;
    }

    public MobSpawnerBaseLogic$WeightedRandomMinecart(MobSpawnerBaseLogic a, NBTTagCompound a2, String a3) {
        a4(a, a2, a3, 1);
        MobSpawnerBaseLogic$WeightedRandomMinecart a4;
    }

    public static String access$000(MobSpawnerBaseLogic$WeightedRandomMinecart a) {
        return a.entityType;
    }
}

