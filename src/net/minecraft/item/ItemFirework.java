/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFireworkCharge;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemFirework
extends Item {
    /*
     * WARNING - void declaration
     */
    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        if (!a3.scheduledUpdatesAreImmediate) {
            void a9;
            EntityFireworkRocket entityFireworkRocket = new EntityFireworkRocket(a3, (float)a4.getY() + a6, (float)a4.getX() + a7, (float)a4.getZ() + a8, a);
            a3.spawnEntityInWorld((Entity)a9);
            if (!a2.capabilities.isCreativeMode) {
                --a.itemDamage;
            }
            return true;
        }
        return false;
    }

    @Override
    public void addInformation(ItemStack a, EntityPlayer a2, List a3, boolean a4) {
        NBTTagCompound a5;
        if (a.isItemEnchantable() && (a5 = a.getTagCompound().getCompoundTag("Fireworks")) != null) {
            NBTTagList a6;
            if (a5.hasKey("Flight", 99)) {
                a3.add(StatCollector.translateToLocal("item.fireworks.flight") + " " + a5.getByte("Flight"));
            }
            if ((a6 = a5.getTagList("Explosions", 10)) != null && a6.getTagType() > 0) {
                int a7;
                int n = a7 = 0;
                while (n < a6.getTagType()) {
                    ArrayList a8;
                    NBTTagCompound a9 = a6.getCompoundTagAt(a7);
                    ArrayList arrayList = a8 = Lists.newArrayList();
                    ItemFireworkCharge.addExplosionInfo(a9, arrayList);
                    if (arrayList.size() > 0) {
                        int a10;
                        int n2 = a10 = 1;
                        while (n2 < a8.size()) {
                            int n3 = a10;
                            ArrayList arrayList2 = a8;
                            String string = (String)arrayList2.get(a10);
                            arrayList2.set(n3, "  " + string);
                            n2 = ++a10;
                        }
                        a3.addAll(a8);
                    }
                    n = ++a7;
                }
            }
        }
    }

    public ItemFirework() {
        ItemFirework a;
    }
}

