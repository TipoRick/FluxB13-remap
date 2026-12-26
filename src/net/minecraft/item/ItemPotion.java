/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemPotion
extends Item {
    private Map effectCache;
    private static final Map SUB_ITEMS_CACHE = Maps.newLinkedHashMap();

    public int getColorFromDamage(int a) {
        return PotionHelper.getLiquidColor(a, false);
    }

    public ItemPotion() {
        ItemPotion a;
        ItemPotion itemPotion = a;
        itemPotion.effectCache = Maps.newHashMap();
        itemPotion.setMaxStackSize(1);
        a.setHasSubtypes(true);
        a.setMaxDamage(0);
        a.setCreativeTab(CreativeTabs.tabCombat);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void addInformation(ItemStack a, EntityPlayer a, List a, boolean a) {
        block12: {
            if (a.getMetadata() == 0) break block12;
            a = Items.potionitem.getEffects(a);
            a = HashMultimap.create();
            if (a != null && !a.isEmpty()) {
                for (Object a : a) {
                    a = StatCollector.translateToLocal(a.toString()).trim();
                    a = Potion.potionTypes[a.getDuration()];
                    a = a.getAttributeModifierMap();
                    if (a != null && a.size() > 0) {
                        v0 = a.entrySet().iterator();
                        while (v0.hasNext()) {
                            a = var12_13.next();
                            a = (AttributeModifier)a.getValue();
                            a = new AttributeModifier(a.toString(), a.getAttributeModifierAmount(a.getAmplifier(), a), a.hashCode());
                            a.put((Object)((IAttribute)a.getKey()).getAttributeUnlocalizedName(), (Object)a);
                            v0 = var12_13;
                        }
                    }
                    if (a.getAmplifier() > 0) {
                        a = new StringBuilder().insert(0, (String)a).append(" ").append(StatCollector.translateToLocal(new StringBuilder().insert(0, "potion.potency.").append(a.getAmplifier()).toString()).trim()).toString();
                    }
                    if (a.getPotionID() > 20) {
                        a = new StringBuilder().insert(0, (String)a).append(" (").append(Potion.getDurationString((PotionEffect)a)).append(")").toString();
                    }
                    if (a.isBadEffect()) {
                        a.add((Object)EnumChatFormatting.RED + (String)a);
                        continue;
                    }
                    a.add((Object)EnumChatFormatting.GOLD + (String)a);
                }
            } else {
                var7_7 = StatCollector.translateToLocal("potion.empty").trim();
                a.add((Object)EnumChatFormatting.GOLD + (String)a);
            }
            if (a.isEmpty()) break block12;
            a.add("");
            a.add((Object)EnumChatFormatting.DARK_BLUE + StatCollector.translateToLocal("potion.effects.whenDrank"));
            var7_7 = a.entries().iterator();
            while (var7_7.hasNext()) {
                a = (Map.Entry)var7_7.next();
                a = (AttributeModifier)a.getValue();
                a = a.getAmount();
                if (a.hashCode() == 1) ** GOTO lbl-1000
                if (a.hashCode() != 2) {
                    var12_14 = a.getAmount();
                    v1 = a;
                } else lbl-1000:
                // 2 sources

                {
                    a = a.getAmount() * 100.0;
                    v1 = a;
                }
                if (v1 > 0.0) {
                    v2 = new Object[2];
                    v2[0] = ItemStack.DECIMALFORMAT.format(a);
                    v2[1] = StatCollector.translateToLocal(new StringBuilder().insert(0, "attribute.name.").append((String)a.getKey()).toString());
                    a.add((Object)EnumChatFormatting.BLACK + StatCollector.translateToLocalFormatted(new StringBuilder().insert(0, "attribute.modifier.plus.").append(a.hashCode()).toString(), v2));
                    continue;
                }
                if (!(a < 0.0)) continue;
                a *= -1.0;
                v3 = new Object[2];
                v3[0] = ItemStack.DECIMALFORMAT.format(a);
                v3[1] = StatCollector.translateToLocal(new StringBuilder().insert(0, "attribute.name.").append((String)a.getKey()).toString());
                a.add((Object)EnumChatFormatting.RED + StatCollector.translateToLocalFormatted(new StringBuilder().insert(0, "attribute.modifier.take.").append(a.hashCode()).toString(), v3));
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void getSubItems(Item a, CreativeTabs a, List a) {
        block8: {
            super.getSubItems(a, a, a);
            if (!ItemPotion.SUB_ITEMS_CACHE.isEmpty()) break block8;
            v0 = a = 0;
            while (true) {
                if (v0 > 15) break;
                v1 = a = 0;
                while (true) {
                    if (v1 > 1) break;
                    a = a == 0 ? a | 8192 : a | 16384;
                    v2 = a = 0;
                    while (true) {
                        if (v2 > 2) break;
                        a = a;
                        if (a == 0) ** GOTO lbl36
                        if (a == 1) {
                            v3 = a = a | 32;
                        } else {
                            if (a == 2) {
                                a = a | 64;
                            }
lbl36:
                            // 4 sources

                            v3 = a;
                        }
                        a = PotionHelper.getPotionEffects(v3, false);
                        if (a != null && !a.isEmpty()) {
                            ItemPotion.SUB_ITEMS_CACHE.put(a, a);
                        }
                        v2 = ++a;
                    }
                    v1 = ++a;
                }
                v0 = ++a;
            }
        }
        v4 = a = ItemPotion.SUB_ITEMS_CACHE.values().iterator();
        while (v4.hasNext()) {
            a = (Integer)a.next();
            v4 = a;
            a.add(new ItemStack(a, 1, a));
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack onItemUseFinish(ItemStack a, World a2, EntityPlayer a3) {
        ItemPotion a4;
        List a5;
        if (!a3.capabilities.isCreativeMode) {
            --a.itemDamage;
        }
        if (!a2.scheduledUpdatesAreImmediate && (a5 = a4.getEffects(a)) != null) {
            Iterator iterator;
            Iterator iterator2 = iterator = a5.iterator();
            while (iterator2.hasNext()) {
                void a6;
                PotionEffect potionEffect;
                PotionEffect potionEffect2 = (PotionEffect)iterator.next();
                iterator2 = iterator;
                potionEffect.combine((PotionEffect)a6);
                a3.onFinishedPotionEffect(potionEffect);
            }
        }
        EntityPlayer entityPlayer = a3;
        entityPlayer.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
        if (!entityPlayer.capabilities.isCreativeMode) {
            ItemStack itemStack;
            if (a.itemDamage <= 0) {
                ItemStack itemStack2;
                itemStack2.setItem(Items.reeds);
                return itemStack2;
            }
            InventoryPlayer inventoryPlayer = a3.inventory;
            itemStack.setItem(Items.reeds);
            inventoryPlayer.addItemStackToInventory(itemStack);
        }
        return a;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack a) {
        return EnumAction.BLOCK;
    }

    @Override
    public boolean hasEffect(ItemStack a) {
        ItemPotion a2;
        List a3 = a2.getEffects(a);
        if (a3 != null && !a3.isEmpty()) {
            return true;
        }
        return false;
    }

    public List getEffects(int a) {
        ItemPotion a2;
        List a3 = (List)a2.effectCache.get(a);
        if (a3 == null) {
            a3 = PotionHelper.getPotionEffects(a, false);
            a2.effectCache.put(a, a3);
        }
        return a3;
    }

    @Override
    public String getItemStackDisplayName(ItemStack a) {
        ItemPotion a2;
        List a3;
        if (a.getMetadata() == 0) {
            return StatCollector.translateToLocal("item.emptyPotion.name").trim();
        }
        String a4 = "";
        if (ItemPotion.isEffectInstant(a.getMetadata())) {
            a4 = new StringBuilder().insert(0, StatCollector.translateToLocal("potion.prefix.grenade").trim()).append(" ").toString();
        }
        if ((a3 = Items.potionitem.getEffects(a)) != null && !a3.isEmpty()) {
            String a5 = ((PotionEffect)a3.get(0)).toString();
            a5 = new StringBuilder().insert(0, a5).append(".postfix").toString();
            return new StringBuilder().insert(0, a4).append(StatCollector.translateToLocal(a5).trim()).toString();
        }
        String a6 = PotionHelper.getPotionPrefix(a.getMetadata());
        return new StringBuilder().insert(0, StatCollector.translateToLocal(a6).trim()).append(" ").append(super.getPotionEffect(a)).toString();
    }

    @Override
    public int getColorFromItemStack(ItemStack a, int a2) {
        ItemPotion a3;
        if (a2 > 0) {
            return 0xFFFFFF;
        }
        return a3.getColorFromDamage(a.getMetadata());
    }

    public boolean isSplash(int a) {
        ItemPotion a2;
        List a3 = a2.getEffects(a);
        if (a3 != null && !a3.isEmpty()) {
            for (PotionEffect a4 : a3) {
                if (!Potion.potionTypes[a4.getDuration()].isInstant()) continue;
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack a) {
        return 32;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemPotion a4;
        if (ItemPotion.isEffectInstant(a.getMetadata())) {
            if (!a3.capabilities.isCreativeMode) {
                --a.itemDamage;
            }
            World world = a2;
            world.playSoundAtEntity(a3, "random.bow", 0.5f, 0.4f / (((Random)((Object)effectCache)).nextFloat() * 0.4f + 0.8f));
            if (!world.scheduledUpdatesAreImmediate) {
                World world2 = a2;
                World world3 = a2;
                world3.spawnEntityInWorld(new EntityPotion(world3, (EntityLivingBase)a3, a));
            }
            a3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
            return a;
        }
        ItemStack itemStack = a;
        a3.updateItemUse(itemStack, a4.getMaxItemUseDuration(itemStack));
        return a;
    }

    public static boolean isEffectInstant(int a) {
        if ((a & 0x4000) != 0) {
            return true;
        }
        return false;
    }

    public List getEffects(ItemStack a) {
        ItemPotion a2;
        List a3;
        if (a.isItemEnchantable()) {
            if (a.getTagCompound().hasKey("CustomPotionEffects", 9)) {
                int a4;
                ArrayList a5 = Lists.newArrayList();
                NBTTagList a6 = a.getTagCompound().getTagList("CustomPotionEffects", 10);
                int n = a4 = 0;
                while (n < a6.getTagType()) {
                    PotionEffect a7 = PotionEffect.readCustomPotionEffectFromNBT(a6.getCompoundTagAt(a4));
                    if (a7 != null) {
                        a5.add(a7);
                    }
                    n = ++a4;
                }
                return a5;
            }
        }
        if ((a3 = (List)a2.effectCache.get(a.getMetadata())) == null) {
            a3 = PotionHelper.getPotionEffects(a.getMetadata(), false);
            a2.effectCache.put(a.getMetadata(), a3);
        }
        return a3;
    }
}

