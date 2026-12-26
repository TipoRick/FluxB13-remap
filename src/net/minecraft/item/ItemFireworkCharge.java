/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.util.StatCollector;

public class ItemFireworkCharge
extends Item {
    @Override
    public int getColorFromItemStack(ItemStack a, int a2) {
        int n;
        if (a2 != 1) {
            ItemFireworkCharge a3;
            return super.getColorFromItemStack(a, a2);
        }
        NBTBase a4 = ItemFireworkCharge.getExplosionTag(a, "Colors");
        if (!(a4 instanceof NBTTagIntArray)) {
            return 0x8A8A8A;
        }
        int[] a5 = ((NBTTagIntArray)a4).getIntArray();
        if (a5.length == 1) {
            return a5[0];
        }
        int a6 = 0;
        int a7 = 0;
        int a8 = 0;
        int[] nArray = a5;
        int n2 = a5.length;
        int n3 = n = 0;
        while (n3 < n2) {
            int a9 = nArray[n];
            a6 += (a9 & 0xFF0000) >> 16;
            a7 += (a9 & 0xFF00) >> 8;
            a8 += (a9 & 0xFF) >> 0;
            n3 = ++n;
        }
        a6 /= a5.length;
        return a6 << 16 | (a7 /= a5.length) << 8 | (a8 /= a5.length);
    }

    /*
     * Unable to fully structure code
     */
    public static void addExplosionInfo(NBTTagCompound a, List a) {
        a = a.getByte("Type");
        if (a < 0) ** GOTO lbl-1000
        if (a <= 4) {
            v0 = a;
            a.add(StatCollector.translateToLocal("item.fireworksCharge.type." + a).trim());
        } else lbl-1000:
        // 2 sources

        {
            a.add(StatCollector.translateToLocal("item.fireworksCharge.type").trim());
            v0 = a;
        }
        a = v0.getIntArray("Colors");
        if (a.length > 0) {
            a = true;
            a = "";
            var6_9 = a;
            var7_11 = a.length;
            v1 = var8_13 = 0;
            while (v1 < var7_11) {
                block16: {
                    a = var6_9[var8_13];
                    if (!a) {
                        a = new StringBuilder().insert(0, a).append(", ").toString();
                    }
                    a = false;
                    a = 0;
                    v2 = a = 0;
                    while (v2 < ItemDye.dyeColors.length) {
                        if (a == ItemDye.dyeColors[a]) {
                            a = 1;
                            a = new StringBuilder().insert(0, a).append(StatCollector.translateToLocal(new StringBuilder().insert(0, "item.fireworksCharge.").append(EnumDyeColor.byDyeDamage(a).getName()).toString())).toString();
                            v3 = a;
                            break block16;
                        }
                        v2 = ++a;
                    }
                    v3 = a;
                }
                if (v3 == 0) {
                    a = new StringBuilder().insert(0, a).append(StatCollector.translateToLocal("item.fireworksCharge.customColor")).toString();
                }
                v1 = ++var8_13;
            }
            a.add(a);
        }
        if ((a = a.getIntArray("FadeColors")).length > 0) {
            a = true;
            a = new StringBuilder().insert(0, StatCollector.translateToLocal("item.fireworksCharge.fadeTo")).append(" ").toString();
            var7_12 = a;
            var8_13 = a.length;
            v4 = var9_14 = 0;
            while (v4 < var8_13) {
                block17: {
                    a = var7_12[var9_14];
                    if (!a) {
                        a = new StringBuilder().insert(0, a).append(", ").toString();
                    }
                    a = false;
                    a = 0;
                    v5 = a = 0;
                    while (true) {
                        if (v5 >= 16) break;
                        if (a == ItemDye.dyeColors[a]) {
                            a = 1;
                            a = new StringBuilder().insert(0, a).append(StatCollector.translateToLocal(new StringBuilder().insert(0, "item.fireworksCharge.").append(EnumDyeColor.byDyeDamage(a).getName()).toString())).toString();
                            v6 = a;
                            break block17;
                        }
                        v5 = ++a;
                    }
                    v6 = a;
                }
                if (v6 == 0) {
                    a = new StringBuilder().insert(0, a).append(StatCollector.translateToLocal("item.fireworksCharge.customColor")).toString();
                }
                v4 = ++var9_14;
            }
            a.add(a);
        }
        if (a = a.getBoolean("Trail")) {
            a.add(StatCollector.translateToLocal("item.fireworksCharge.trail"));
        }
        if (a = a.getBoolean("Flicker")) {
            a.add(StatCollector.translateToLocal("item.fireworksCharge.flicker"));
        }
    }

    public ItemFireworkCharge() {
        ItemFireworkCharge a;
    }

    @Override
    public void addInformation(ItemStack a, EntityPlayer a2, List a3, boolean a4) {
        NBTTagCompound a5;
        if (a.isItemEnchantable() && (a5 = a.getTagCompound().getCompoundTag("Explosion")) != null) {
            ItemFireworkCharge.addExplosionInfo(a5, a3);
        }
    }

    public static NBTBase getExplosionTag(ItemStack a, String a2) {
        NBTTagCompound a3;
        if (a.isItemEnchantable() && (a3 = a.getTagCompound().getCompoundTag("Explosion")) != null) {
            return a3.getTag(a2);
        }
        return null;
    }
}

