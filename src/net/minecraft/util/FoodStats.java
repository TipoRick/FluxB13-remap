/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.EnumDifficulty;

public class FoodStats {
    private int foodLevel;
    private int foodTimer;
    private float foodSaturationLevel;
    private int prevFoodLevel;
    private float foodExhaustionLevel;

    /*
     * WARNING - void declaration
     */
    public void readNBT(NBTTagCompound nBTTagCompound) {
        FoodStats a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        v1.setInteger("foodLevel", a.foodLevel);
        v1.setInteger("foodTickTimer", a.prevFoodLevel);
        v0.setFloat("foodSaturationLevel", a.foodExhaustionLevel);
        v0.setFloat("foodExhaustionLevel", a.foodSaturationLevel);
    }

    public void addStats(ItemFood a, ItemStack a2) {
        FoodStats a3;
        a3.addStats(a.getHealAmount(a2), a.getSaturationModifier(a2));
    }

    public void writeNBT(NBTTagCompound a) {
        if (a.hasKey("foodLevel", 99)) {
            FoodStats a2;
            FoodStats foodStats = a2;
            NBTTagCompound nBTTagCompound = a;
            a2.foodLevel = a.getInteger("foodLevel");
            a2.prevFoodLevel = nBTTagCompound.getInteger("foodTickTimer");
            foodStats.foodExhaustionLevel = nBTTagCompound.getFloat("foodSaturationLevel");
            foodStats.foodSaturationLevel = a.getFloat("foodExhaustionLevel");
        }
    }

    public void addExhaustion(float a) {
        FoodStats a2;
        a2.foodSaturationLevel = Math.min(a2.foodSaturationLevel + a, 40.0f);
    }

    /*
     * Unable to fully structure code
     */
    public void onUpdate(EntityPlayer a) {
        a = a.worldObj.getDifficulty();
        v0 = a;
        v0.foodTimer = v0.foodLevel;
        if (!(v0.foodSaturationLevel > 4.0f)) ** GOTO lbl17
        v1 = a;
        v1.foodSaturationLevel -= 4.0f;
        if (v1.foodExhaustionLevel > 0.0f) {
            v2 = a;
            a.foodExhaustionLevel = Math.max(a.foodExhaustionLevel - 1.0f, 0.0f);
        } else {
            if (a != EnumDifficulty.PEACEFUL) {
                a.foodLevel = Math.max(a.foodLevel - 1, 0);
            }
lbl17:
            // 4 sources

            v2 = a;
        }
        if (!v2.worldObj.getGameRules().getBoolean("naturalRegeneration")) ** GOTO lbl-1000
        if (a.foodLevel >= 18 && a.isPlayerSleeping()) {
            v3 = a;
            ++v3.prevFoodLevel;
            if (v3.prevFoodLevel >= 80) {
                a.damageArmor(1.0f);
                a.addExhaustion(3.0f);
                a.prevFoodLevel = 0;
                return;
            }
        } else if (a.foodLevel <= 0) {
            v4 = a;
            ++v4.prevFoodLevel;
            if (v4.prevFoodLevel >= 80) {
                if (a.getSoundPitch() > 10.0f || a == EnumDifficulty.HARD || a.getSoundPitch() > 1.0f && a == EnumDifficulty.EASY) {
                    a.attackEntityFrom(DamageSource.fallingBlock, 1.0f);
                }
                a.prevFoodLevel = 0;
                return;
            }
        } else {
            a.prevFoodLevel = 0;
        }
    }

    public void setFoodLevel(int a) {
        a.foodLevel = a;
    }

    public int getFoodLevel() {
        FoodStats a;
        return a.foodTimer;
    }

    public void addStats(int n, float f) {
        FoodStats a;
        FoodStats foodStats = this;
        foodStats.foodLevel = Math.min(n + foodStats.foodLevel, 20);
        a.foodExhaustionLevel = Math.min(foodStats.foodExhaustionLevel + (float)n * f * 2.0f, (float)a.foodLevel);
    }

    public int getPrevFoodLevel() {
        FoodStats a;
        return a.foodLevel;
    }

    public float getSaturationLevel() {
        FoodStats a;
        return a.foodExhaustionLevel;
    }

    public boolean needFood() {
        FoodStats a;
        if (a.foodLevel < 20) {
            return true;
        }
        return false;
    }

    public FoodStats() {
        FoodStats a;
        FoodStats foodStats = a;
        a.foodLevel = 20;
        foodStats.foodExhaustionLevel = 5.0f;
        foodStats.foodTimer = 20;
    }

    public static String method2251(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = 3 << 3 ^ 2;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void setFoodSaturationLevel(float a) {
        a.foodExhaustionLevel = a;
    }
}

