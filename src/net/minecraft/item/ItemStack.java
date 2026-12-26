/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Multimap
 */
package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentDurability;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent$Action;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public final class ItemStack {
    private boolean canDestroyCacheResult;
    private EntityItemFrame itemFrame;
    public int stackSize;
    private int animationsToGo;
    private NBTTagCompound stackTagCompound;
    public static final DecimalFormat DECIMALFORMAT;
    private Block canDestroyCacheBlock;
    private Item item;
    private boolean canPlaceOnCacheResult;
    public int itemDamage;
    private Block canPlaceOnCacheBlock;

    public int getMaxStackSize() {
        ItemStack a;
        return a.getItem().getMaxItemUseDuration(a);
    }

    public static boolean areItemStackTagsEqual(ItemStack a, ItemStack a2) {
        if (a == null && a2 == null) {
            return true;
        }
        if (a != null && a2 != null) {
            return a.isItemStackEqual(a2);
        }
        return false;
    }

    public boolean isStackable() {
        ItemStack a;
        return a.item.getShareTag();
    }

    public void onBlockDestroyed(World a, Block a2, BlockPos a3, EntityPlayer a4) {
        ItemStack a5;
        if (a5.item.onBlockDestroyed(a5, a, a2, a3, a4)) {
            a4.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a5.item)]);
        }
    }

    public boolean isItemStackDamageable() {
        ItemStack a;
        if (a.item == null) {
            return false;
        }
        if (a.item.getItemStackLimit() <= 0) {
            return false;
        }
        if (!a.isItemEnchantable() || !a.getTagCompound().getBoolean("Unbreakable")) {
            return true;
        }
        return false;
    }

    public void setTagInfo(String a, NBTBase a2) {
        ItemStack a3;
        if (a3.stackTagCompound == null) {
            a3.readFromNBT(new NBTTagCompound());
        }
        a3.stackTagCompound.setTag(a, a2);
    }

    public static ItemStack() {
        DECIMALFORMAT = new DecimalFormat("#.###");
    }

    public boolean isItemStackEqual(ItemStack a) {
        ItemStack a2;
        if (a != null && a2.item == a.item && a2.animationsToGo == a.animationsToGo) {
            return true;
        }
        return false;
    }

    public ItemStack(Block a, int a2, int a3) {
        a4(Item.getItemFromBlock(a), a2, a3);
        ItemStack a4;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Multimap getAttributeModifiers() {
        int a;
        ItemStack a2;
        if (!a2.isItemEnchantable()) return a2.getItem().getItemAttributeModifiers();
        if (!a2.stackTagCompound.hasKey("AttributeModifiers", 9)) return a2.getItem().getItemAttributeModifiers();
        Multimap a3 = HashMultimap.create();
        NBTTagList a4 = a2.stackTagCompound.getTagList("AttributeModifiers", 10);
        int n = a = 0;
        while (n < a4.getTagType()) {
            NBTTagCompound a5 = a4.getCompoundTagAt(a);
            AttributeModifier a6 = SharedMonsterAttributes.readAttributeModifierFromNBT(a5);
            if (a6 != null && a6.getID().getLeastSignificantBits() != 0L && a6.getID().getMostSignificantBits() != 0L) {
                a3.put((Object)a5.getString("AttributeName"), (Object)a6);
            }
            n = ++a;
        }
        return a3;
    }

    public boolean getHasSubtypes() {
        ItemStack a;
        return a.getItem().isMap();
    }

    public String getUnlocalizedName() {
        ItemStack a;
        return a.itemDamage + "x" + a.item.getUnlocalizedName() + "@" + a.animationsToGo;
    }

    public NBTTagCompound getTagCompound() {
        ItemStack a;
        return a.stackTagCompound;
    }

    public static boolean areItemStacksEqual(ItemStack a, ItemStack a2) {
        if (a == null && a2 == null) {
            return true;
        }
        if (a != null && a2 != null) {
            if (a.stackTagCompound == null && a2.stackTagCompound != null) {
                return false;
            }
            if (a.stackTagCompound == null || a.stackTagCompound.equals(a2.stackTagCompound)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int getItemDamage() {
        ItemStack a;
        return a.item.getItemStackLimit();
    }

    public void readFromNBT(NBTTagCompound a) {
        a.stackTagCompound = a;
    }

    public static ItemStack loadItemStackFromNBT(NBTTagCompound a) {
        ItemStack itemStack;
        itemStack.clearCustomName();
        ItemStack a2 = itemStack;
        itemStack.setTagCompound(a);
        if (itemStack.getItem() != null) {
            return a2;
        }
        return null;
    }

    public NBTTagCompound writeToNBT(NBTTagCompound a) {
        ItemStack a2;
        ResourceLocation a3 = (ResourceLocation)Item.itemRegistry.getNameForObject(a2.item);
        a.setString("id", a3 == null ? "minecraft:air" : a3.getResourcePath());
        NBTTagCompound nBTTagCompound = a;
        nBTTagCompound.setByte("Count", (byte)a2.itemDamage);
        ItemStack itemStack = a2;
        nBTTagCompound.setShort("Damage", (short)itemStack.animationsToGo);
        if (itemStack.stackTagCompound != null) {
            a.setTag("tag", a2.stackTagCompound);
        }
        return a;
    }

    public Item getItem() {
        ItemStack a;
        return a.item;
    }

    public String toString() {
        ItemStack a;
        return a.item.getUnlocalizedName(a);
    }

    public boolean isItemDamaged() {
        ItemStack a;
        if (!a.getItem().isItemTool(a)) {
            return false;
        }
        if (!a.hasDisplayName()) {
            return true;
        }
        return false;
    }

    public boolean attemptDamageItem(int a, Random a2) {
        ItemStack a3;
        if (!a3.isItemStackDamageable()) {
            return false;
        }
        if (a > 0) {
            int a4 = EnchantmentHelper.getEnchantmentLevel(Enchantment.respiration.effectId, a3);
            int a5 = 0;
            int n = a4;
            for (int a6 = 0; n > 0 && a6 < a; ++a6) {
                if (EnchantmentDurability.negateDamage(a3, a4, a2)) {
                    ++a5;
                }
                n = a4;
            }
            if ((a -= a5) <= 0) {
                return false;
            }
        }
        ItemStack itemStack = a3;
        itemStack.animationsToGo += a;
        if (itemStack.animationsToGo > a3.getItemDamage()) {
            return true;
        }
        return false;
    }

    public boolean onItemUse(EntityPlayer a, World a2, BlockPos a3, EnumFacing a4, float a5, float a6, float a7) {
        ItemStack a8;
        boolean a9 = a8.getItem().onItemUse(a8, a, a2, a3, a4, a5, a6, a7);
        if (a9) {
            a.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a8.item)]);
        }
        return a9;
    }

    public NBTTagList getEnchantmentTagList() {
        ItemStack a;
        if (a.stackTagCompound == null) {
            return null;
        }
        return a.stackTagCompound.getTagList("ench", 10);
    }

    public IChatComponent getChatComponent() {
        ItemStack a;
        ChatComponentText a2 = new ChatComponentText(a.getDisplayName());
        if (a.hasEffect()) {
            a2.getChatStyle().setObfuscated(true);
        }
        IChatComponent a3 = new ChatComponentText("[").appendSibling(a2).appendText("]");
        if (a.item != null) {
            NBTTagCompound a4 = new NBTTagCompound();
            a.writeToNBT(a4);
            a3.getChatStyle().setChatHoverEvent(new HoverEvent(HoverEvent$Action.SHOW_ITEM, new ChatComponentText(a4.toString())));
            a3.getChatStyle().setColor(a.getRarity().rarityColor);
        }
        return a3;
    }

    public ItemStack(Block a, int a2) {
        a3(a, a2, 0);
        ItemStack a3;
    }

    public NBTTagCompound getSubCompound(String a, boolean a2) {
        ItemStack a3;
        if (a3.stackTagCompound != null) {
            if (a3.stackTagCompound.hasKey(a, 10)) {
                return a3.stackTagCompound.getCompoundTag(a);
            }
        }
        if (a2) {
            NBTTagCompound a4;
            NBTTagCompound nBTTagCompound = a4 = new NBTTagCompound();
            a3.setTagInfo(a, nBTTagCompound);
            return nBTTagCompound;
        }
        return null;
    }

    public boolean hasTagCompound() {
        ItemStack a;
        if (a.itemFrame != null) {
            return true;
        }
        return false;
    }

    public int getMetadata() {
        ItemStack a;
        return a.animationsToGo;
    }

    /*
     * Unable to fully structure code
     */
    public List getTooltip(EntityPlayer a, boolean a) {
        block43: {
            block42: {
                a = Lists.newArrayList();
                v0 = a;
                a = v0.getDisplayName();
                if (v0.hasEffect()) {
                    a = (Object)EnumChatFormatting.YELLOW + a;
                }
                a = new StringBuilder().insert(0, a).append((Object)EnumChatFormatting.BOLD).toString();
                if (a) {
                    a = "";
                    if (a.length() > 0) {
                        a = new StringBuilder().insert(0, a).append(" (").toString();
                        a = ")";
                    }
                    v1 = a;
                    a = Item.getIdFromItem(v1.item);
                    if (v1.isStackable()) {
                        v2 = new Object[3];
                        v2[0] = a;
                        v2[1] = a.animationsToGo;
                        v2[2] = a;
                        a = new StringBuilder().insert(0, a).append(String.format("#%04d/%d%s", v2)).toString();
                    } else {
                        v3 = new Object[2];
                        v3[0] = a;
                        v3[1] = a;
                        a = new StringBuilder().insert(0, a).append(String.format("#%04d%s", v3)).toString();
                    }
                } else if (!a.hasEffect() && a.item == Items.filled_map) {
                    a = new StringBuilder().insert(0, a).append(" #").append(a.animationsToGo).toString();
                }
                a.add(a);
                a = 0;
                if (a.isItemEnchantable()) {
                    if (a.stackTagCompound.hasKey("HideFlags", 99)) {
                        a = a.stackTagCompound.getInteger("HideFlags");
                    }
                }
                if ((a & 32) == 0) {
                    a.item.addInformation(a, a, a, a);
                }
                if (!a.isItemEnchantable()) break block42;
                if ((a & 1) == 0 && (a = a.getEnchantmentTagList()) != null) {
                    v4 = a = 0;
                    while (v4 < a.getTagType()) {
                        v5 = a;
                        a = v5.getCompoundTagAt(a).getShort("id");
                        a = v5.getCompoundTagAt(a).getShort("lvl");
                        if (Enchantment.getEnchantmentById(a) != null) {
                            a.add(Enchantment.getEnchantmentById(a).getTranslatedName(a));
                        }
                        v4 = ++a;
                    }
                }
                if (!a.stackTagCompound.hasKey("display", 10)) break block42;
                a = a.stackTagCompound.getCompoundTag("display");
                if (!a.hasKey("color", 3)) ** GOTO lbl92
                v6 = a;
                if (a) {
                    v7 = a;
                    v6.add("Color: #" + Integer.toHexString(a.getInteger("color")).toUpperCase());
                    v8 = a;
                } else {
                    v6.add((Object)EnumChatFormatting.YELLOW + StatCollector.translateToLocal("item.dyed"));
lbl92:
                    // 2 sources

                    v8 = a;
                }
                if (v8.getTagId("Lore") == 9) {
                    a = a.getTagList("Lore", 8);
                    if (a.getTagType() > 0) {
                        v9 = a = 0;
                        while (v9 < a.getTagType()) {
                            v10 = a.getStringTagAt(a);
                            a.add((Object)EnumChatFormatting.DARK_BLUE + "" + (Object)EnumChatFormatting.YELLOW + v10);
                            v9 = ++a;
                        }
                    }
                }
            }
            if ((a = a.getAttributeModifiers()).isEmpty()) break block43;
            if ((a & 2) != 0) break block43;
            a.add("");
            a = a.entries().iterator();
            while (a.hasNext()) {
                a = (Map.Entry)a.next();
                a = (AttributeModifier)a.getValue();
                a = a.getAmount();
                if (a.getID() == Item.itemModifierUUID) {
                    a += (double)EnchantmentHelper.func_152377_a(a, EnumCreatureAttribute.UNDEFINED);
                }
                if (a.hashCode() == 1) ** GOTO lbl-1000
                if (a.hashCode() != 2) {
                    var12_25 = a;
                    v11 = a;
                } else lbl-1000:
                // 2 sources

                {
                    a = a * 100.0;
                    v11 = a;
                }
                if (v11 > 0.0) {
                    v12 = new Object[2];
                    v12[0] = ItemStack.DECIMALFORMAT.format(a);
                    v12[1] = StatCollector.translateToLocal(new StringBuilder().insert(0, "attribute.name.").append((String)a.getKey()).toString());
                    a.add((Object)EnumChatFormatting.BLACK + StatCollector.translateToLocalFormatted(new StringBuilder().insert(0, "attribute.modifier.plus.").append(a.hashCode()).toString(), v12));
                    continue;
                }
                if (!(a < 0.0)) continue;
                a *= -1.0;
                v13 = new Object[2];
                v13[0] = ItemStack.DECIMALFORMAT.format(a);
                v13[1] = StatCollector.translateToLocal(new StringBuilder().insert(0, "attribute.name.").append((String)a.getKey()).toString());
                a.add((Object)EnumChatFormatting.RED + StatCollector.translateToLocalFormatted(new StringBuilder().insert(0, "attribute.modifier.take.").append(a.hashCode()).toString(), v13));
            }
        }
        if (a.isItemEnchantable() && a.getTagCompound().getBoolean("Unbreakable")) {
            if ((a & 4) == 0) {
                a.add((Object)EnumChatFormatting.BLACK + StatCollector.translateToLocal("item.unbreakable"));
            }
        }
        if (a.isItemEnchantable()) {
            if (a.stackTagCompound.hasKey("CanDestroy", 9)) {
                if ((a & 8) == 0) {
                    a = a.stackTagCompound.getTagList("CanDestroy", 8);
                    if (a.getTagType() > 0) {
                        a.add("");
                        a.add((Object)EnumChatFormatting.GOLD + StatCollector.translateToLocal("item.canBreak"));
                        a = 0;
                        v14 = a;
                        while (v14 < a.getTagType()) {
                            a = Block.getBlockFromName(a.getStringTagAt(a));
                            v15 = a;
                            if (a != null) {
                                v16 = a;
                                v15.add((Object)EnumChatFormatting.RESET + a.getUnlocalizedName());
                            } else {
                                v15.add((Object)EnumChatFormatting.RESET + "missingno");
                            }
                            v14 = ++a;
                        }
                    }
                }
            }
        }
        if (a.isItemEnchantable()) {
            if (a.stackTagCompound.hasKey("CanPlaceOn", 9)) {
                if ((a & 16) == 0) {
                    a = a.stackTagCompound.getTagList("CanPlaceOn", 8);
                    if (a.getTagType() > 0) {
                        a.add("");
                        a.add((Object)EnumChatFormatting.GOLD + StatCollector.translateToLocal("item.canPlace"));
                        a = 0;
                        v17 = a;
                        while (v17 < a.getTagType()) {
                            a = Block.getBlockFromName(a.getStringTagAt(a));
                            v18 = a;
                            if (a != null) {
                                v19 = a;
                                v18.add((Object)EnumChatFormatting.RESET + a.getUnlocalizedName());
                            } else {
                                v18.add((Object)EnumChatFormatting.RESET + "missingno");
                            }
                            v17 = ++a;
                        }
                    }
                }
            }
        }
        if (a) {
            if (a.canEditBlocks()) {
                a.add("Durability: " + (a.getItemDamage() - a.getMaxItemUseDuration()) + " / " + a.getItemDamage());
            }
            a.add((Object)EnumChatFormatting.RESET + ((ResourceLocation)Item.itemRegistry.getNameForObject(a.item)).getResourcePath());
            if (a.isItemEnchantable()) {
                a.add((Object)EnumChatFormatting.RESET + "NBT: " + a.getTagCompound().getKeySet().size() + " tag(s)");
            }
        }
        return a;
    }

    public void setItemDamage(int a) {
        ItemStack a2;
        a2.animationsToGo = a;
        if (a2.animationsToGo < 0) {
            a2.animationsToGo = 0;
        }
    }

    public EnumRarity getRarity() {
        ItemStack a;
        return a.getItem().getRarity(a);
    }

    public static ItemStack copyItemStack(ItemStack a) {
        if (a == null) {
            return null;
        }
        return a.copy();
    }

    public ItemStack useItemRightClick(World a, EntityPlayer a2) {
        ItemStack a3;
        return a3.getItem().onItemRightClick(a3, a, a2);
    }

    public void damageItem(int a, EntityLivingBase a2) {
        ItemStack a3;
        if ((!(a2 instanceof EntityPlayer) || !((EntityPlayer)a2).capabilities.isCreativeMode) && a3.isItemStackDamageable() && a3.attemptDamageItem(a, a2.getRNG())) {
            EntityLivingBase entityLivingBase = a2;
            entityLivingBase.renderBrokenItemStack(a3);
            --a3.itemDamage;
            if (entityLivingBase instanceof EntityPlayer) {
                EntityPlayer a4 = (EntityPlayer)a2;
                ItemStack itemStack = a3;
                a4.triggerAchievement(StatList.mineBlockStatArray[Item.getIdFromItem(itemStack.item)]);
                if (itemStack.itemDamage == 0 && a3.getItem() instanceof ItemBow) {
                    a4.onItemUseFinish();
                }
            }
            if (a3.itemDamage < 0) {
                a3.itemDamage = 0;
            }
            a3.animationsToGo = 0;
        }
    }

    public boolean canHarvestBlock(Block a) {
        ItemStack a2;
        if (a == a2.canDestroyCacheBlock) {
            return a2.canDestroyCacheResult;
        }
        a2.canDestroyCacheBlock = a;
        if (a2.isItemEnchantable()) {
            if (a2.stackTagCompound.hasKey("CanDestroy", 9)) {
                int a3;
                NBTTagList a4 = a2.stackTagCompound.getTagList("CanDestroy", 8);
                int n = a3 = 0;
                while (n < a4.getTagType()) {
                    if (Block.getBlockFromName(a4.getStringTagAt(a3)) == a) {
                        a2.canDestroyCacheResult = true;
                        return true;
                    }
                    n = ++a3;
                }
            }
        }
        a2.canDestroyCacheResult = false;
        return false;
    }

    public static boolean areItemsEqual(ItemStack a, ItemStack a2) {
        if (a == null && a2 == null) {
            return true;
        }
        if (a != null && a2 != null) {
            return a.getIsItemStackEqual(a2);
        }
        return false;
    }

    public ItemStack setStackDisplayName(String a) {
        ItemStack a2;
        if (a2.stackTagCompound == null) {
            ItemStack itemStack = a2;
            itemStack.stackTagCompound = new NBTTagCompound();
        }
        if (!a2.stackTagCompound.hasKey("display", 10)) {
            a2.stackTagCompound.setTag("display", new NBTTagCompound());
        }
        ItemStack itemStack = a2;
        itemStack.stackTagCompound.getCompoundTag("display").setString("Name", a);
        return itemStack;
    }

    public ItemStack(Item a, int a2) {
        a3(a, a2, 0);
        ItemStack a3;
    }

    public void onCrafting(World a, EntityPlayer a2, int a3) {
        ItemStack a4;
        a4.getItem().onPlayerStoppedUsing(a4, a, a2, a3);
    }

    public boolean isItemEqual(ItemStack a) {
        ItemStack a2;
        return a2.getIsItemStackEqual(a);
    }

    public boolean hasDisplayName() {
        ItemStack a;
        if (a.stackTagCompound != null) {
            if (a.stackTagCompound.hasKey("ench", 9)) {
                return true;
            }
        }
        return false;
    }

    public float getStrVsBlock(Block a) {
        ItemStack a2;
        return a2.getItem().getStrVsBlock(a2, a);
    }

    public boolean canDestroy(Block a) {
        ItemStack a2;
        if (a == a2.canPlaceOnCacheBlock) {
            return a2.canPlaceOnCacheResult;
        }
        a2.canPlaceOnCacheBlock = a;
        if (a2.isItemEnchantable()) {
            if (a2.stackTagCompound.hasKey("CanPlaceOn", 9)) {
                int a3;
                NBTTagList a4 = a2.stackTagCompound.getTagList("CanPlaceOn", 8);
                int n = a3 = 0;
                while (n < a4.getTagType()) {
                    if (Block.getBlockFromName(a4.getStringTagAt(a3)) == a) {
                        a2.canPlaceOnCacheResult = true;
                        return true;
                    }
                    n = ++a3;
                }
            }
        }
        a2.canPlaceOnCacheResult = false;
        return false;
    }

    public ItemStack onItemUseFinish(World a, EntityPlayer a2) {
        ItemStack a3;
        return a3.getItem().onItemUseFinish(a3, a, a2);
    }

    public boolean hasEffect() {
        ItemStack a;
        if (a.stackTagCompound == null) {
            return false;
        }
        if (!a.stackTagCompound.hasKey("display", 10)) {
            return false;
        }
        return a.stackTagCompound.getCompoundTag("display").hasKey("Name", 8);
    }

    public boolean isItemEnchantable() {
        ItemStack a;
        if (a.stackTagCompound != null) {
            return true;
        }
        return false;
    }

    public ItemStack splitStack(int a) {
        ItemStack a2;
        ItemStack a3 = new ItemStack(a2.item, a, a2.animationsToGo);
        if (a2.stackTagCompound != null) {
            a3.stackTagCompound = (NBTTagCompound)a2.stackTagCompound.copy();
        }
        a2.itemDamage -= a;
        return a3;
    }

    public ItemStack(Item a) {
        a.item = a;
    }

    public boolean isItemEnchanted() {
        ItemStack a;
        if (!(a.getMaxDamage() <= 1 || a.isItemStackDamageable() && a.canEditBlocks())) {
            return true;
        }
        return false;
    }

    private void clearCustomName() {
        ItemStack a;
        ItemStack itemStack = a;
        ItemStack itemStack2 = a;
        ((Object)a)();
        itemStack2.canDestroyCacheBlock = null;
        itemStack2.canDestroyCacheResult = false;
        itemStack.canPlaceOnCacheBlock = null;
        itemStack.canPlaceOnCacheResult = false;
    }

    public void setRepairCost(int a) {
        ItemStack a2;
        if (!a2.isItemEnchantable()) {
            ItemStack itemStack = a2;
            itemStack.stackTagCompound = new NBTTagCompound();
        }
        a2.stackTagCompound.setInteger("RepairCost", a);
    }

    public boolean canEditBlocks() {
        ItemStack a;
        if (a.isItemStackDamageable() && a.animationsToGo > 0) {
            return true;
        }
        return false;
    }

    public boolean interactWithEntity(EntityPlayer a, EntityLivingBase a2) {
        ItemStack a3;
        return a3.item.itemInteractionForEntity(a3, a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public void addEnchantment(Enchantment a, int a2) {
        void a3;
        ItemStack a4;
        if (a4.stackTagCompound == null) {
            a4.readFromNBT(new NBTTagCompound());
        }
        if (!a4.stackTagCompound.hasKey("ench", 9)) {
            a4.stackTagCompound.setTag("ench", new NBTTagList());
        }
        NBTTagList a5 = a4.stackTagCompound.getTagList("ench", 10);
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a3;
        v0.setShort("id", (short)a.effectId);
        v0.setShort("lvl", (byte)a2);
        a5.appendTag((NBTBase)v0);
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public EntityItemFrame getItemFrame() {
        ItemStack a;
        return a.itemFrame;
    }

    public String getDisplayName() {
        ItemStack a;
        ItemStack itemStack = a;
        String a2 = this.getItem().getPotionEffect(itemStack);
        if (itemStack.stackTagCompound != null) {
            if (a.stackTagCompound.hasKey("display", 10)) {
                NBTTagCompound a3 = a.stackTagCompound.getCompoundTag("display");
                if (a3.hasKey("Name", 8)) {
                    a2 = a3.getString("Name");
                }
            }
        }
        return a2;
    }

    public boolean canPlaceOn(Block a) {
        ItemStack a2;
        return a2.item.canHarvestBlock(a);
    }

    public ItemStack(Block a) {
        a2(a, 1);
        ItemStack a2;
    }

    public boolean isOnItemFrame() {
        ItemStack a;
        return a.getItem().isPotionIngredient(a);
    }

    public void setTagCompound(NBTTagCompound a) {
        ItemStack itemStack;
        ItemStack a2;
        if (a.hasKey("id", 8)) {
            itemStack = a2;
            a2.item = Item.setUnlocalizedName(a.getString("id"));
        } else {
            itemStack = a2;
            a2.item = Item.getItemById(a.getShort("id"));
        }
        itemStack.itemDamage = a.getByte("Count");
        a2.animationsToGo = a.getShort("Damage");
        if (a2.animationsToGo < 0) {
            a2.animationsToGo = 0;
        }
        if (a.hasKey("tag", 10)) {
            a2.stackTagCompound = a.getCompoundTag("tag");
            if (a2.item != null) {
                ItemStack itemStack2 = a2;
                itemStack2.item.updateItemStackNBT(itemStack2.stackTagCompound);
            }
        }
    }

    public void setItem(Item a) {
        ItemStack a2;
        a2(a, 1);
    }

    public void onPlayerStoppedUsing(World a, EntityPlayer a2, int a3) {
        ItemStack a4;
        ItemStack itemStack = a4;
        a2.addStat(StatList.objectBreakStats[Item.getIdFromItem(itemStack.item)], a3);
        itemStack.item.onCreated(a4, a, a2);
    }

    public void hitEntity(EntityLivingBase a, EntityPlayer a2) {
        ItemStack a3;
        if (a3.item.hitEntity(a3, a, a2)) {
            a2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a3.item)]);
        }
    }

    public int getMaxDamage() {
        ItemStack a;
        return a.getItem().getMaxDamage();
    }

    public void updateAnimation(World a, Entity a2, int a3, boolean a4) {
        ItemStack a5;
        if (a5.stackSize > 0) {
            --a5.stackSize;
        }
        a5.item.onUpdate(a5, a, a2, a3, a4);
    }

    public ItemStack copy() {
        ItemStack a;
        ItemStack itemStack = a;
        ItemStack a2 = new ItemStack(itemStack.item, itemStack.itemDamage, a.animationsToGo);
        if (a.stackTagCompound != null) {
            a2.stackTagCompound = (NBTTagCompound)a.stackTagCompound.copy();
        }
        return a2;
    }

    private boolean getIsItemStackEqual(ItemStack a) {
        ItemStack a2;
        if (a2.itemDamage != a.itemDamage) {
            return false;
        }
        if (a2.item != a.item) {
            return false;
        }
        if (a2.animationsToGo != a.animationsToGo) {
            return false;
        }
        if (a2.stackTagCompound == null && a.stackTagCompound != null) {
            return false;
        }
        if (a2.stackTagCompound == null || a2.stackTagCompound.equals(a.stackTagCompound)) {
            return true;
        }
        return false;
    }

    public int getMaxItemUseDuration() {
        ItemStack a;
        return a.animationsToGo;
    }

    public int getRepairCost() {
        ItemStack a;
        if (a.isItemEnchantable()) {
            if (a.stackTagCompound.hasKey("RepairCost", 3)) {
                return a.stackTagCompound.getInteger("RepairCost");
            }
        }
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    public ItemStack(Item item, int n, int n2) {
        void a;
        void a2;
        ItemStack a3;
        ItemStack itemStack = a3;
        ItemStack itemStack2 = a3;
        a3.canDestroyCacheBlock = null;
        itemStack2.canDestroyCacheResult = false;
        itemStack2.canPlaceOnCacheBlock = null;
        itemStack.canPlaceOnCacheResult = false;
        itemStack.item = a2;
        a3.itemDamage = a;
        a3.animationsToGo = n2;
        if (a3.animationsToGo < 0) {
            a3.animationsToGo = 0;
        }
    }

    public void setItemFrame(EntityItemFrame a) {
        a.itemFrame = a;
    }

    public EnumAction getItemUseAction() {
        ItemStack a;
        return a.getItem().getItemUseAction(a);
    }
}

