/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.INpc;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIFollowGolem;
import net.minecraft.entity.ai.EntityAIHarvestFarmland;
import net.minecraft.entity.ai.EntityAILookAtTradePlayer;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import net.minecraft.entity.ai.EntityAIPlay;
import net.minecraft.entity.ai.EntityAIRestrictOpenDoor;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAITradePlayer;
import net.minecraft.entity.ai.EntityAIVillagerInteract;
import net.minecraft.entity.ai.EntityAIVillagerMate;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIWatchClosest2;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityVillager$EmeraldForItems;
import net.minecraft.entity.passive.EntityVillager$ITradeList;
import net.minecraft.entity.passive.EntityVillager$ItemAndEmeraldToItem;
import net.minecraft.entity.passive.EntityVillager$ListEnchantedBookForEmeralds;
import net.minecraft.entity.passive.EntityVillager$ListEnchantedItemForEmeralds;
import net.minecraft.entity.passive.EntityVillager$ListItemForEmeralds;
import net.minecraft.entity.passive.EntityVillager$PriceInfo;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.village.Village;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityVillager
extends EntityAgeable
implements IMerchant,
INpc {
    private EntityPlayer buyingPlayer;
    private MerchantRecipeList buyingList;
    public Village villageObj;
    private int randomTickDivider;
    private boolean isMating;
    private boolean isPlaying;
    private boolean needsInitilization;
    private InventoryBasic villagerInventory;
    private int timeUntilReset;
    private static final EntityVillager$ITradeList[][][][] DEFAULT_TRADE_LIST_MAP;
    private boolean isWillingToMate;
    private String lastBuyingPlayer;
    private int wealth;
    private int careerId;
    private int careerLevel;
    private boolean isLookingForHome;
    private boolean areAdditionalTasksSet;

    @Override
    public void updateEquipmentIfNeeded(EntityItem a) {
        EntityVillager a2;
        ItemStack a3 = a.getEntityItem();
        Item a4 = a3.getItem();
        if (a2.canVillagerPickupItem(a4)) {
            ItemStack a5 = a2.villagerInventory.func_174894_a(a3);
            if (a5 == null) {
                a.preparePlayerToSpawn();
                return;
            }
            a3.itemDamage = a5.itemDamage;
        }
    }

    public void setMating(boolean a) {
        a.areAdditionalTasksSet = a;
    }

    private void spawnParticles(EnumParticleTypes a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            EntityVillager a3;
            if (n >= 5) break;
            EntityVillager entityVillager = a3;
            double a4 = entityVillager.timeUntilReset.nextGaussian() * 0.02;
            double a5 = entityVillager.timeUntilReset.nextGaussian() * 0.02;
            double a6 = entityVillager.timeUntilReset.nextGaussian() * 0.02;
            entityVillager.worldObj.spawnParticle(a, a3.isMating + (double)(a3.timeUntilReset.nextFloat() * a3.DEFAULT_TRADE_LIST_MAP * 2.0f) - (double)a3.DEFAULT_TRADE_LIST_MAP, a3.entityLivingToAttack + 1.0 + (double)(a3.timeUntilReset.nextFloat() * a3.width), a3.limbSwingAmount + (double)(a3.timeUntilReset.nextFloat() * a3.DEFAULT_TRADE_LIST_MAP * 2.0f) - (double)a3.DEFAULT_TRADE_LIST_MAP, a4, a5, a6, new int[0]);
            n = ++a2;
        }
    }

    public static void setAdditionalAItasks() {
        EntityVillager$ITradeList[][][][] entityVillager$ITradeListArrayArray = new EntityVillager$ITradeList[5][][][];
        EntityVillager$ITradeList[][][] entityVillager$ITradeListArrayArray2 = new EntityVillager$ITradeList[4][][];
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray3 = new EntityVillager$ITradeList[4][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray = new EntityVillager$ITradeList[4];
        entityVillager$ITradeListArray[0] = new EntityVillager$EmeraldForItems(Items.fire_charge, new EntityVillager$PriceInfo(18, 22));
        entityVillager$ITradeListArray[1] = new EntityVillager$EmeraldForItems(Items.firework_charge, new EntityVillager$PriceInfo(15, 19));
        entityVillager$ITradeListArray[2] = new EntityVillager$EmeraldForItems(Items.flower_pot, new EntityVillager$PriceInfo(15, 19));
        entityVillager$ITradeListArray[3] = new EntityVillager$ListItemForEmeralds(Items.record_chirp, new EntityVillager$PriceInfo(-4, -2));
        entityVillager$ITradeListArrayArray3[0] = entityVillager$ITradeListArray;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray2 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray2[0] = new EntityVillager$EmeraldForItems(Item.getItemFromBlock(Blocks.sandstone), new EntityVillager$PriceInfo(8, 13));
        entityVillager$ITradeListArray2[1] = new EntityVillager$ListItemForEmeralds(Items.egg, new EntityVillager$PriceInfo(-3, -2));
        entityVillager$ITradeListArrayArray3[1] = entityVillager$ITradeListArray2;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray3 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray3[0] = new EntityVillager$EmeraldForItems(Item.getItemFromBlock(Blocks.redstone_ore), new EntityVillager$PriceInfo(7, 12));
        entityVillager$ITradeListArray3[1] = new EntityVillager$ListItemForEmeralds(Items.beef, new EntityVillager$PriceInfo(-5, -7));
        entityVillager$ITradeListArrayArray3[2] = entityVillager$ITradeListArray3;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray4 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray4[0] = new EntityVillager$ListItemForEmeralds(Items.compass, new EntityVillager$PriceInfo(-6, -10));
        entityVillager$ITradeListArray4[1] = new EntityVillager$ListItemForEmeralds(Items.ghast_tear, new EntityVillager$PriceInfo(1, 1));
        entityVillager$ITradeListArrayArray3[3] = entityVillager$ITradeListArray4;
        entityVillager$ITradeListArrayArray2[0] = entityVillager$ITradeListArrayArray3;
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray4 = new EntityVillager$ITradeList[2][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray5 = new EntityVillager$ITradeList[3];
        entityVillager$ITradeListArray5[0] = new EntityVillager$EmeraldForItems(Items.acacia_door, new EntityVillager$PriceInfo(15, 20));
        entityVillager$ITradeListArray5[1] = new EntityVillager$EmeraldForItems(Items.slime_ball, new EntityVillager$PriceInfo(16, 24));
        entityVillager$ITradeListArray5[2] = new EntityVillager$ItemAndEmeraldToItem(Items.brick, new EntityVillager$PriceInfo(6, 6), Items.snowball, new EntityVillager$PriceInfo(6, 6));
        entityVillager$ITradeListArrayArray4[0] = entityVillager$ITradeListArray5;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray6 = new EntityVillager$ITradeList[1];
        entityVillager$ITradeListArray6[0] = new EntityVillager$ListEnchantedItemForEmeralds(Items.fishing_rod, new EntityVillager$PriceInfo(7, 8));
        entityVillager$ITradeListArrayArray4[1] = entityVillager$ITradeListArray6;
        entityVillager$ITradeListArrayArray2[1] = entityVillager$ITradeListArrayArray4;
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray5 = new EntityVillager$ITradeList[2][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray7 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray7[0] = new EntityVillager$EmeraldForItems(Item.getItemFromBlock(Blocks.wall_sign), new EntityVillager$PriceInfo(16, 22));
        entityVillager$ITradeListArray7[1] = new EntityVillager$ListItemForEmeralds(Items.shears, new EntityVillager$PriceInfo(3, 4));
        entityVillager$ITradeListArrayArray5[0] = entityVillager$ITradeListArray7;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray8 = new EntityVillager$ITradeList[16];
        entityVillager$ITradeListArray8[0] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 0), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[1] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 1), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[2] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 2), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[3] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 3), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[4] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 4), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[5] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 5), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[6] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 6), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[7] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 7), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[8] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 8), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[9] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 9), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[10] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 10), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[11] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 11), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[12] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 12), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[13] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 13), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[14] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 14), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArray8[15] = new EntityVillager$ListItemForEmeralds(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, 15), new EntityVillager$PriceInfo(1, 2));
        entityVillager$ITradeListArrayArray5[1] = entityVillager$ITradeListArray8;
        entityVillager$ITradeListArrayArray2[2] = entityVillager$ITradeListArrayArray5;
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray6 = new EntityVillager$ITradeList[2][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray9 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray9[0] = new EntityVillager$EmeraldForItems(Items.acacia_door, new EntityVillager$PriceInfo(15, 20));
        entityVillager$ITradeListArray9[1] = new EntityVillager$ListItemForEmeralds(Items.repeater, new EntityVillager$PriceInfo(-12, -8));
        entityVillager$ITradeListArrayArray6[0] = entityVillager$ITradeListArray9;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray10 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray10[0] = new EntityVillager$ListItemForEmeralds(Items.bow, new EntityVillager$PriceInfo(2, 3));
        entityVillager$ITradeListArray10[1] = new EntityVillager$ItemAndEmeraldToItem(Item.getItemFromBlock(Blocks.carpet), new EntityVillager$PriceInfo(10, 10), Items.cauldron, new EntityVillager$PriceInfo(6, 10));
        entityVillager$ITradeListArrayArray6[1] = entityVillager$ITradeListArray10;
        entityVillager$ITradeListArrayArray2[3] = entityVillager$ITradeListArrayArray6;
        entityVillager$ITradeListArrayArray[0] = entityVillager$ITradeListArrayArray2;
        EntityVillager$ITradeList[][][] entityVillager$ITradeListArrayArray7 = new EntityVillager$ITradeList[1][][];
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray8 = new EntityVillager$ITradeList[6][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray11 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray11[0] = new EntityVillager$EmeraldForItems(Items.gunpowder, new EntityVillager$PriceInfo(24, 36));
        entityVillager$ITradeListArray11[1] = new EntityVillager$ListEnchantedBookForEmeralds();
        entityVillager$ITradeListArrayArray8[0] = entityVillager$ITradeListArray11;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray12 = new EntityVillager$ITradeList[3];
        entityVillager$ITradeListArray12[0] = new EntityVillager$EmeraldForItems(Items.iron_axe, new EntityVillager$PriceInfo(8, 10));
        entityVillager$ITradeListArray12[1] = new EntityVillager$ListItemForEmeralds(Items.command_block_minecart, new EntityVillager$PriceInfo(10, 12));
        entityVillager$ITradeListArray12[2] = new EntityVillager$ListItemForEmeralds(Item.getItemFromBlock(Blocks.wall_banner), new EntityVillager$PriceInfo(3, 4));
        entityVillager$ITradeListArrayArray8[1] = entityVillager$ITradeListArray12;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray13 = new EntityVillager$ITradeList[3];
        entityVillager$ITradeListArray13[0] = new EntityVillager$EmeraldForItems(Items.spawn_egg, new EntityVillager$PriceInfo(2, 2));
        entityVillager$ITradeListArray13[1] = new EntityVillager$ListItemForEmeralds(Items.mutton, new EntityVillager$PriceInfo(10, 12));
        entityVillager$ITradeListArray13[2] = new EntityVillager$ListItemForEmeralds(Item.getItemFromBlock(Blocks.rail), new EntityVillager$PriceInfo(-5, -3));
        entityVillager$ITradeListArrayArray8[2] = entityVillager$ITradeListArray13;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray14 = new EntityVillager$ITradeList[1];
        entityVillager$ITradeListArray14[0] = new EntityVillager$ListEnchantedBookForEmeralds();
        entityVillager$ITradeListArrayArray8[3] = entityVillager$ITradeListArray14;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray15 = new EntityVillager$ITradeList[1];
        entityVillager$ITradeListArray15[0] = new EntityVillager$ListEnchantedBookForEmeralds();
        entityVillager$ITradeListArrayArray8[4] = entityVillager$ITradeListArray15;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray16 = new EntityVillager$ITradeList[1];
        entityVillager$ITradeListArray16[0] = new EntityVillager$ListItemForEmeralds(Items.fish, new EntityVillager$PriceInfo(20, 22));
        entityVillager$ITradeListArrayArray8[5] = entityVillager$ITradeListArray16;
        entityVillager$ITradeListArrayArray7[0] = entityVillager$ITradeListArrayArray8;
        entityVillager$ITradeListArrayArray[1] = entityVillager$ITradeListArrayArray7;
        EntityVillager$ITradeList[][][] entityVillager$ITradeListArrayArray9 = new EntityVillager$ITradeList[1][][];
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray10 = new EntityVillager$ITradeList[4][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray17 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray17[0] = new EntityVillager$EmeraldForItems(Items.chicken, new EntityVillager$PriceInfo(36, 40));
        entityVillager$ITradeListArray17[1] = new EntityVillager$EmeraldForItems(Items.record_13, new EntityVillager$PriceInfo(8, 10));
        entityVillager$ITradeListArrayArray10[0] = entityVillager$ITradeListArray17;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray18 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray18[0] = new EntityVillager$ListItemForEmeralds(Items.sign, new EntityVillager$PriceInfo(-4, -1));
        entityVillager$ITradeListArray18[1] = new EntityVillager$ListItemForEmeralds(new ItemStack(Items.flint_and_steel, 1, EnumDyeColor.GREEN.getDyeDamage()), new EntityVillager$PriceInfo(-2, -1));
        entityVillager$ITradeListArrayArray10[1] = entityVillager$ITradeListArray18;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray19 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray19[0] = new EntityVillager$ListItemForEmeralds(Items.clay_ball, new EntityVillager$PriceInfo(7, 11));
        entityVillager$ITradeListArray19[1] = new EntityVillager$ListItemForEmeralds(Item.getItemFromBlock(Blocks.tripwire), new EntityVillager$PriceInfo(-3, -1));
        entityVillager$ITradeListArrayArray10[2] = entityVillager$ITradeListArray19;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray20 = new EntityVillager$ITradeList[1];
        entityVillager$ITradeListArray20[0] = new EntityVillager$ListItemForEmeralds(Items.rabbit_stew, new EntityVillager$PriceInfo(3, 11));
        entityVillager$ITradeListArrayArray10[3] = entityVillager$ITradeListArray20;
        entityVillager$ITradeListArrayArray9[0] = entityVillager$ITradeListArrayArray10;
        entityVillager$ITradeListArrayArray[2] = entityVillager$ITradeListArrayArray9;
        EntityVillager$ITradeList[][][] entityVillager$ITradeListArrayArray11 = new EntityVillager$ITradeList[3][][];
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray12 = new EntityVillager$ITradeList[4][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray21 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray21[0] = new EntityVillager$EmeraldForItems(Items.slime_ball, new EntityVillager$PriceInfo(16, 24));
        entityVillager$ITradeListArray21[1] = new EntityVillager$ListItemForEmeralds(Items.golden_chestplate, new EntityVillager$PriceInfo(4, 6));
        entityVillager$ITradeListArrayArray12[0] = entityVillager$ITradeListArray21;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray22 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray22[0] = new EntityVillager$EmeraldForItems(Items.magma_cream, new EntityVillager$PriceInfo(7, 9));
        entityVillager$ITradeListArray22[1] = new EntityVillager$ListItemForEmeralds(Items.leather_chestplate, new EntityVillager$PriceInfo(10, 14));
        entityVillager$ITradeListArrayArray12[1] = entityVillager$ITradeListArray22;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray23 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray23[0] = new EntityVillager$EmeraldForItems(Items.blaze_powder, new EntityVillager$PriceInfo(3, 4));
        entityVillager$ITradeListArray23[1] = new EntityVillager$ListEnchantedItemForEmeralds(Items.diamond_helmet, new EntityVillager$PriceInfo(16, 19));
        entityVillager$ITradeListArrayArray12[2] = entityVillager$ITradeListArray23;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray24 = new EntityVillager$ITradeList[4];
        entityVillager$ITradeListArray24[0] = new EntityVillager$ListItemForEmeralds(Items.chainmail_helmet, new EntityVillager$PriceInfo(5, 7));
        entityVillager$ITradeListArray24[1] = new EntityVillager$ListItemForEmeralds(Items.iron_chestplate, new EntityVillager$PriceInfo(9, 11));
        entityVillager$ITradeListArray24[2] = new EntityVillager$ListItemForEmeralds(Items.diamond_leggings, new EntityVillager$PriceInfo(5, 7));
        entityVillager$ITradeListArray24[3] = new EntityVillager$ListItemForEmeralds(Items.chainmail_chestplate, new EntityVillager$PriceInfo(11, 15));
        entityVillager$ITradeListArrayArray12[3] = entityVillager$ITradeListArray24;
        entityVillager$ITradeListArrayArray11[0] = entityVillager$ITradeListArrayArray12;
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray13 = new EntityVillager$ITradeList[3][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray25 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray25[0] = new EntityVillager$EmeraldForItems(Items.slime_ball, new EntityVillager$PriceInfo(16, 24));
        entityVillager$ITradeListArray25[1] = new EntityVillager$ListItemForEmeralds(Items.iron_hoe, new EntityVillager$PriceInfo(6, 8));
        entityVillager$ITradeListArrayArray13[0] = entityVillager$ITradeListArray25;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray26 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray26[0] = new EntityVillager$EmeraldForItems(Items.magma_cream, new EntityVillager$PriceInfo(7, 9));
        entityVillager$ITradeListArray26[1] = new EntityVillager$ListEnchantedItemForEmeralds(Items.painting, new EntityVillager$PriceInfo(9, 10));
        entityVillager$ITradeListArrayArray13[1] = entityVillager$ITradeListArray26;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray27 = new EntityVillager$ITradeList[3];
        entityVillager$ITradeListArray27[0] = new EntityVillager$EmeraldForItems(Items.blaze_powder, new EntityVillager$PriceInfo(3, 4));
        entityVillager$ITradeListArray27[1] = new EntityVillager$ListEnchantedItemForEmeralds(Items.prismarine_crystals, new EntityVillager$PriceInfo(12, 15));
        entityVillager$ITradeListArray27[2] = new EntityVillager$ListEnchantedItemForEmeralds(Items.banner, new EntityVillager$PriceInfo(9, 12));
        entityVillager$ITradeListArrayArray13[2] = entityVillager$ITradeListArray27;
        entityVillager$ITradeListArrayArray11[1] = entityVillager$ITradeListArrayArray13;
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray14 = new EntityVillager$ITradeList[3][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray28 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray28[0] = new EntityVillager$EmeraldForItems(Items.slime_ball, new EntityVillager$PriceInfo(16, 24));
        entityVillager$ITradeListArray28[1] = new EntityVillager$ListEnchantedItemForEmeralds(Items.cooked_mutton, new EntityVillager$PriceInfo(5, 7));
        entityVillager$ITradeListArrayArray14[0] = entityVillager$ITradeListArray28;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray29 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray29[0] = new EntityVillager$EmeraldForItems(Items.magma_cream, new EntityVillager$PriceInfo(7, 9));
        entityVillager$ITradeListArray29[1] = new EntityVillager$ListEnchantedItemForEmeralds(Items.cookie, new EntityVillager$PriceInfo(9, 11));
        entityVillager$ITradeListArrayArray14[1] = entityVillager$ITradeListArray29;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray30 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray30[0] = new EntityVillager$EmeraldForItems(Items.blaze_powder, new EntityVillager$PriceInfo(3, 4));
        entityVillager$ITradeListArray30[1] = new EntityVillager$ListEnchantedItemForEmeralds(Items.pumpkin_pie, new EntityVillager$PriceInfo(12, 15));
        entityVillager$ITradeListArrayArray14[2] = entityVillager$ITradeListArray30;
        entityVillager$ITradeListArrayArray11[2] = entityVillager$ITradeListArrayArray14;
        entityVillager$ITradeListArrayArray[3] = entityVillager$ITradeListArrayArray11;
        EntityVillager$ITradeList[][][] entityVillager$ITradeListArrayArray15 = new EntityVillager$ITradeList[2][][];
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray16 = new EntityVillager$ITradeList[2][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray31 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray31[0] = new EntityVillager$EmeraldForItems(Items.writable_book, new EntityVillager$PriceInfo(14, 18));
        entityVillager$ITradeListArray31[1] = new EntityVillager$EmeraldForItems(Items.water_bucket, new EntityVillager$PriceInfo(14, 18));
        entityVillager$ITradeListArrayArray16[0] = entityVillager$ITradeListArray31;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray32 = new EntityVillager$ITradeList[3];
        entityVillager$ITradeListArray32[0] = new EntityVillager$EmeraldForItems(Items.slime_ball, new EntityVillager$PriceInfo(16, 24));
        entityVillager$ITradeListArray32[1] = new EntityVillager$ListItemForEmeralds(Items.diamond, new EntityVillager$PriceInfo(-7, -5));
        entityVillager$ITradeListArray32[2] = new EntityVillager$ListItemForEmeralds(Items.cake, new EntityVillager$PriceInfo(-8, -6));
        entityVillager$ITradeListArrayArray16[1] = entityVillager$ITradeListArray32;
        entityVillager$ITradeListArrayArray15[0] = entityVillager$ITradeListArrayArray16;
        EntityVillager$ITradeList[][] entityVillager$ITradeListArrayArray17 = new EntityVillager$ITradeList[3][];
        EntityVillager$ITradeList[] entityVillager$ITradeListArray33 = new EntityVillager$ITradeList[2];
        entityVillager$ITradeListArray33[0] = new EntityVillager$EmeraldForItems(Items.nether_star, new EntityVillager$PriceInfo(9, 12));
        entityVillager$ITradeListArray33[1] = new EntityVillager$ListItemForEmeralds(Items.leather_leggings, new EntityVillager$PriceInfo(2, 4));
        entityVillager$ITradeListArrayArray17[0] = entityVillager$ITradeListArray33;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray34 = new EntityVillager$ITradeList[1];
        entityVillager$ITradeListArray34[0] = new EntityVillager$ListEnchantedItemForEmeralds(Items.iron_leggings, new EntityVillager$PriceInfo(7, 12));
        entityVillager$ITradeListArrayArray17[1] = entityVillager$ITradeListArray34;
        EntityVillager$ITradeList[] entityVillager$ITradeListArray35 = new EntityVillager$ITradeList[1];
        entityVillager$ITradeListArray35[0] = new EntityVillager$ListItemForEmeralds(Items.oak_door, new EntityVillager$PriceInfo(8, 10));
        entityVillager$ITradeListArrayArray17[2] = entityVillager$ITradeListArray35;
        entityVillager$ITradeListArrayArray15[1] = entityVillager$ITradeListArrayArray17;
        entityVillager$ITradeListArrayArray[4] = entityVillager$ITradeListArrayArray15;
        DEFAULT_TRADE_LIST_MAP = entityVillager$ITradeListArrayArray;
    }

    @Override
    public boolean canDespawn() {
        EntityVillager a;
        if (a.buyingPlayer != null) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        int a;
        NBTTagList a2;
        EntityVillager a3;
        void a4;
        void v0 = a4;
        EntityVillager entityVillager = a3;
        void v2 = a4;
        EntityVillager entityVillager2 = a3;
        super.writeEntityToNBT((NBTTagCompound)a4);
        entityVillager2.setProfession(a4.getInteger("Profession"));
        a3.timeUntilReset = v2.getInteger("Riches");
        entityVillager.careerId = v2.getInteger("Career");
        entityVillager.careerLevel = a4.getInteger("CareerLevel");
        a3.areAdditionalTasksSet = v0.getBoolean("Willing");
        if (v0.hasKey("Offers", 10)) {
            NBTTagCompound nBTTagCompound2 = a4.getCompoundTag("Offers");
            EntityVillager entityVillager3 = a3;
            entityVillager3.buyingList = new MerchantRecipeList((NBTTagCompound)((Object)a2));
        }
        a2 = a4.getTagList("Inventory", 10);
        int n = a = 0;
        while (n < a2.getTagType()) {
            ItemStack a5 = ItemStack.loadItemStackFromNBT(a2.getCompoundTagAt(a));
            if (a5 != null) {
                a3.villagerInventory.func_174894_a(a5);
            }
            n = ++a;
        }
        EntityVillager entityVillager4 = a3;
        entityVillager4.setNoAI(true);
        entityVillager4.updateAITasks();
    }

    @Override
    public void onStruckByLightning(EntityLightningBolt a) {
        EntityVillager a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && !a2.biomeGenBase) {
            EntityWitch a3;
            EntityWitch entityWitch = a3 = new EntityWitch(a2.worldObj);
            EntityVillager entityVillager = a2;
            entityWitch.setLocationAndAngles((double)a2.isMating, a2.entityLivingToAttack, a2.limbSwingAmount, entityVillager.prevDistanceWalkedModified, entityVillager.wealth);
            entityWitch.method2868(a2.worldObj.getDifficultyForLocation(new BlockPos(a3)), null);
            a3.setCanPickUpLoot(a2.canBeSteered());
            if (a2.shouldSetPosAfterLoading()) {
                EntityWitch entityWitch2 = a3;
                entityWitch2.setCustomNameTag(a2.getEntityString());
                entityWitch2.setAlwaysRenderNameTag(a2.handleWaterMovement());
            }
            a2.worldObj.spawnEntityInWorld(a3);
            a2.preparePlayerToSpawn();
        }
    }

    @Override
    public void onGrowingAdult() {
        a.isMating = true;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void applyEntityAttributes() {
        if (--a.randomTickDivider > 0) ** GOTO lbl31
        a = new BlockPos(a);
        v0 = a;
        v0.worldObj.getVillageCollection().addToNewDoorsList(a);
        a.randomTickDivider = 70 + a.timeUntilReset.nextInt(50);
        a.villageObj = v0.worldObj.getVillageCollection().getNearestVillage(a, 32);
        if (a.villageObj == null) {
            v1 = a;
            v2 = v1;
            v1.detachHome();
        } else {
            v3 = a;
            a = v3.villageObj.getCenter();
            v4 = a;
            v4.setHomePosAndDistance((BlockPos)a, (int)((float)v4.villageObj.getVillageRadius() * 1.0f));
            if (v3.isMating) {
                a.isMating = false;
                a.villageObj.tick(5);
            }
lbl31:
            // 4 sources

            v2 = a;
        }
        if (!v2.canDespawn() && a.wealth > 0) {
            v5 = a;
            --v5.wealth;
            if (v5.wealth <= 0) {
                if (a.isWillingToMate) {
                    for (Object a : a.buyingList) {
                        if (!a.hasSecondItemToBuy()) continue;
                        a.increaseMaxTradeUses(a.timeUntilReset.nextInt(6) + a.timeUntilReset.nextInt(6) + 2);
                    }
                    a.populateBuyingList();
                    a.isWillingToMate = false;
                    if (a.villageObj != null && a.lastBuyingPlayer != null) {
                        v6 = a;
                        a.worldObj.setEntityState(v6, (byte)14);
                        v6.villageObj.setReputationForPlayer(a.lastBuyingPlayer, 1);
                    }
                }
                a.onFinishedPotionEffect(new PotionEffect(Potion.regeneration.id, 200, 0));
            }
        }
        super.entityInit();
    }

    private void updateAITasks() {
        EntityVillager a;
        if (!a.isLookingForHome) {
            a.isLookingForHome = true;
            if (a.isChild()) {
                ((EntityAITasks)((Object)a.lastBuyingPlayer)).addTask(8, new EntityAIPlay(a, 0.32));
                return;
            }
            if (a.getProfession() == 0) {
                ((EntityAITasks)((Object)a.lastBuyingPlayer)).addTask(6, new EntityAIHarvestFarmland(a, 0.6));
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean getIsWillingToMate(boolean a) {
        EntityVillager entityVillager;
        EntityVillager a2;
        block6: {
            int a3;
            if (a2.areAdditionalTasksSet || !a || !a2.isMating()) break block6;
            boolean a4 = false;
            int n = a3 = 0;
            while (n < a2.villagerInventory.getFieldCount()) {
                boolean bl;
                block9: {
                    block7: {
                        ItemStack a5;
                        block10: {
                            block8: {
                                a5 = a2.villagerInventory.removeStackFromSlot(a3);
                                if (a5 == null) break block7;
                                if (a5.getItem() != Items.record_chirp) break block8;
                                if (a5.itemDamage < 3) break block8;
                                bl = a4 = true;
                                a2.villagerInventory.decrStackSize(a3, 3);
                                break block9;
                            }
                            if (a5.getItem() == Items.firework_charge) break block10;
                            if (a5.getItem() != Items.flower_pot) break block7;
                        }
                        if (a5.itemDamage >= 12) {
                            a4 = true;
                            a2.villagerInventory.decrStackSize(a3, 12);
                        }
                    }
                    bl = a4;
                }
                if (bl) {
                    EntityVillager entityVillager2 = a2;
                    entityVillager = entityVillager2;
                    entityVillager2.worldObj.setEntityState(a2, (byte)18);
                    entityVillager2.areAdditionalTasksSet = true;
                    return entityVillager.areAdditionalTasksSet;
                }
                n = ++a3;
            }
        }
        entityVillager = a2;
        return entityVillager.areAdditionalTasksSet;
    }

    public void setPlaying(boolean a) {
        a.needsInitilization = a;
    }

    @Override
    public String getLivingSound() {
        return "mob.villager.death";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void useRecipe(MerchantRecipe merchantRecipe) {
        int a;
        EntityVillager a2;
        void a3;
        block6: {
            block5: {
                void v0 = a3;
                v0.compensateToolUses();
                a2.intValue = -a2.getMaxSpawnedInChunk();
                EntityVillager entityVillager = a2;
                entityVillager.playSound("mob.villager.yes", a2.getRotationYawHead(), entityVillager.getMaxHealth());
                a = 3 + a2.timeUntilReset.nextInt(4);
                if (v0.getToolUses() == 1) break block5;
                if (a2.timeUntilReset.nextInt(5) != 0) break block6;
            }
            EntityVillager entityVillager = a2;
            a2.wealth = 40;
            entityVillager.isWillingToMate = true;
            entityVillager.areAdditionalTasksSet = true;
            a2.lastBuyingPlayer = a2.buyingPlayer != null ? a2.buyingPlayer.getName() : null;
            a += 5;
        }
        if (a3.getItemToSell().getItem() == Items.iron_sword) {
            a2.timeUntilReset += a3.getItemToSell().itemDamage;
        }
        if (a3.getRewardsExp()) {
            EntityVillager entityVillager = a2;
            a2.worldObj.spawnEntityInWorld(new EntityXPOrb(entityVillager.worldObj, (double)entityVillager.isMating, a2.entityLivingToAttack + 0.5, a2.limbSwingAmount, a));
        }
    }

    public boolean isMating() {
        EntityVillager a;
        return a.hasEnoughItems(1);
    }

    @Override
    public void setRecipes(MerchantRecipeList a) {
    }

    public EntityVillager(World a) {
        a2(a, 0);
        EntityVillager a2;
    }

    @Override
    public void entityInit() {
        EntityVillager a;
        EntityVillager entityVillager = a;
        super.onGrowingAdult();
        entityVillager.dataWatcher.updateObject(16, 0);
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityVillager a2;
        if (a == 12) {
            a2.spawnParticles(EnumParticleTypes.SPELL);
            return;
        }
        if (a == 13) {
            a2.spawnParticles(EnumParticleTypes.NOTE);
            return;
        }
        if (a == 14) {
            a2.spawnParticles(EnumParticleTypes.MOB_APPEARANCE);
            return;
        }
        super.handleStatusUpdate(a);
    }

    @Override
    public String getHurtSound() {
        EntityVillager a;
        if (a.canDespawn()) {
            return "mob.villager.haggle";
        }
        return "mob.villager.idle";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        EntityVillager a3;
        NBTTagCompound nBTTagCompound2 = nBTTagCompound;
        EntityVillager entityVillager = a3;
        super.readEntityFromNBT((NBTTagCompound)a2);
        void v2 = a2;
        a2.setInteger("Profession", a3.getProfession());
        v2.setInteger("Riches", a3.timeUntilReset);
        v2.setInteger("Career", a3.careerId);
        nBTTagCompound2.setInteger("CareerLevel", a3.careerLevel);
        nBTTagCompound2.setBoolean("Willing", a3.areAdditionalTasksSet);
        if (entityVillager.buyingList != null) {
            a2.setTag("Offers", a3.buyingList.getRecipiesAsTags());
        }
        NBTTagList a4 = new NBTTagList();
        int n = a = 0;
        while (n < a3.villagerInventory.getFieldCount()) {
            ItemStack a5 = a3.villagerInventory.removeStackFromSlot(a);
            if (a5 != null) {
                a4.appendTag(a5.writeToNBT(new NBTTagCompound()));
            }
            n = ++a;
        }
        a2.setTag("Inventory", a4);
    }

    public boolean isPlaying() {
        EntityVillager a;
        return a.isPlaying;
    }

    public InventoryBasic getVillagerInventory() {
        EntityVillager a;
        return a.villagerInventory;
    }

    private boolean canVillagerPickupItem(Item a) {
        if (a == Items.record_chirp || a == Items.firework_charge || a == Items.flower_pot || a == Items.fire_charge || a == Items.mushroom_stew) {
            return true;
        }
        return false;
    }

    public void setProfession(int a) {
        EntityVillager a2;
        a2.dataWatcher.addObject(16, a);
    }

    @Override
    public EntityVillager createChild(EntityAgeable a) {
        EntityVillager a2;
        EntityVillager a3 = new EntityVillager(a2.worldObj);
        a3.method2819(a2.worldObj.getDifficultyForLocation(new BlockPos(a3)), null);
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    public EntityVillager(World world, int n) {
        void a;
        void a2;
        EntityVillager a3;
        EntityVillager entityVillager = a3;
        super((World)a2);
        EntityVillager entityVillager2 = a3;
        entityVillager2.villagerInventory = new InventoryBasic("Items", false, 8);
        entityVillager.setProfession((int)a);
        entityVillager.setSize(0.6f, 1.8f);
        ((PathNavigateGround)entityVillager.getNavigator()).setBreakDoors(true);
        ((PathNavigateGround)a3.getNavigator()).setAvoidSun(true);
        EntityVillager entityVillager3 = a3;
        EntityVillager entityVillager4 = a3;
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(0, new EntityAISwimming(a3));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(1, new EntityAIAvoidEntity(a3, EntityZombie.class, 8.0f, 0.6, 0.6));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(1, new EntityAITradePlayer(a3));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(1, new EntityAILookAtTradePlayer(a3));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(2, new EntityAIMoveIndoors(a3));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(3, new EntityAIRestrictOpenDoor(a3));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(4, new EntityAIOpenDoor(a3, true));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(5, new EntityAIMoveTowardsRestriction(a3, 0.6));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(6, new EntityAIVillagerMate(a3));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(7, new EntityAIFollowGolem(a3));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(9, new EntityAIWatchClosest2(a3, EntityPlayer.class, 3.0f, 1.0f));
        ((EntityAITasks)((Object)entityVillager4.lastBuyingPlayer)).addTask(9, new EntityAIVillagerInteract(a3));
        ((EntityAITasks)((Object)entityVillager3.lastBuyingPlayer)).addTask(9, new EntityAIWander(a3, 0.6));
        ((EntityAITasks)((Object)entityVillager3.lastBuyingPlayer)).addTask(10, new EntityAIWatchClosest(a3, EntityLiving.class, 8.0f));
        entityVillager3.setNoAI(true);
    }

    @Override
    public void onDeath(DamageSource a) {
        EntityVillager entityVillager;
        block4: {
            EntityVillager a2;
            block1: {
                block2: {
                    Entity a3;
                    block3: {
                        if (a2.villageObj == null) break block1;
                        a3 = a.getSourceOfDamage();
                        if (a3 == null) break block2;
                        if (!(a3 instanceof EntityPlayer)) break block3;
                        EntityVillager entityVillager2 = a2;
                        entityVillager = entityVillager2;
                        entityVillager2.villageObj.setReputationForPlayer(a3.getSplashSound(), -2);
                        break block4;
                    }
                    if (!(a3 instanceof IMob)) break block1;
                    EntityVillager entityVillager3 = a2;
                    entityVillager = entityVillager3;
                    entityVillager3.villageObj.removeDeadAndOutOfRangeDoors();
                    break block4;
                }
                if (a2.worldObj.getClosestPlayerToEntity(a2, 16.0) != null) {
                    a2.villageObj.removeDeadAndOutOfRangeDoors();
                }
            }
            entityVillager = a2;
        }
        super.onDeath(a);
    }

    public boolean isTrading() {
        return false;
    }

    public void setIsWillingToMate(boolean a) {
        a.isPlaying = a;
    }

    @Override
    public MerchantRecipeList getRecipes(EntityPlayer a) {
        EntityVillager a2;
        if (a2.buyingList == null) {
            a2.populateBuyingList();
        }
        return a2.buyingList;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public IChatComponent getDisplayName() {
        a = a.getEntityString();
        if (a != null && a.length() > 0) {
            var2_2 = new ChatComponentText(a);
            v0 = a;
            var2_2.getChatStyle().setChatHoverEvent(a.getHoverEvent());
            v0.getChatStyle().setInsertion(a.getUniqueID().toString());
            return v0;
        }
        if (a.buyingList == null) {
            a.populateBuyingList();
        }
        a = null;
        switch (a.getProfession()) lbl-1000:
        // 2 sources

        {
            case 0: {
                if (false) ** GOTO lbl-1000
                if (a.careerId == 1) {
                    v1 = a = "farmer";
                    break;
                }
                if (a.careerId == 2) {
                    v1 = a = "fisherman";
                    break;
                }
                if (a.careerId == 3) {
                    v1 = a = "shepherd";
                    break;
                }
                if (a.careerId == 4) {
                    v1 = a = "fletcher";
                    break;
                }
                ** GOTO lbl58
            }
            case 1: {
                v1 = a = "librarian";
                break;
            }
            case 2: {
                v1 = a = "cleric";
                break;
            }
            case 3: {
                if (a.careerId == 1) {
                    v1 = a = "armor";
                    break;
                }
                if (a.careerId == 2) {
                    v1 = a = "weapon";
                    break;
                }
                if (a.careerId == 3) {
                    v1 = a = "tool";
                    break;
                }
                ** GOTO lbl58
            }
            case 4: {
                if (a.careerId == 1) {
                    v1 = a = "butcher";
                    break;
                }
                if (a.careerId == 2) {
                    a = "leather";
                }
            }
lbl58:
            // 6 sources

            default: {
                v1 = a;
            }
        }
        if (v1 != null) {
            var3_4 = new ChatComponentTranslation(new StringBuilder().insert(0, "entity.Villager.").append(a).toString(), new Object[0]);
            v2 = a;
            var3_4.getChatStyle().setChatHoverEvent(a.getHoverEvent());
            v2.getChatStyle().setInsertion(a.getUniqueID().toString());
            return v2;
        }
        return super.getDisplayName();
    }

    @Override
    public void setRevengeTarget(EntityLivingBase a) {
        EntityVillager a2;
        EntityVillager entityVillager = a2;
        super.setRevengeTarget(a);
        if (entityVillager.villageObj != null && a != null) {
            EntityLivingBase entityLivingBase = a;
            a2.villageObj.addOrRenewAgressor(entityLivingBase);
            if (entityLivingBase instanceof EntityPlayer) {
                int a3 = -1;
                if (a2.isChild()) {
                    a3 = -3;
                }
                EntityVillager entityVillager2 = a2;
                entityVillager2.villageObj.setReputationForPlayer(a.getSplashSound(), a3);
                if (entityVillager2.isPlayerSleeping()) {
                    a2.worldObj.setEntityState(a2, (byte)13);
                }
            }
        }
    }

    private void populateBuyingList() {
        EntityVillager entityVillager;
        EntityVillager a;
        EntityVillager$ITradeList[][][] a2 = DEFAULT_TRADE_LIST_MAP[a.getProfession()];
        if (a.careerId != 0 && a.careerLevel != 0) {
            EntityVillager entityVillager2 = a;
            entityVillager = entityVillager2;
            ++entityVillager2.careerLevel;
        } else {
            a.careerId = a.timeUntilReset.nextInt(a2.length) + 1;
            entityVillager = a;
            a.careerLevel = 1;
        }
        if (entityVillager.buyingList == null) {
            EntityVillager entityVillager3 = a;
            entityVillager3.buyingList = new MerchantRecipeList();
        }
        EntityVillager entityVillager4 = a;
        int a3 = entityVillager4.careerId - 1;
        int a4 = entityVillager4.careerLevel - 1;
        EntityVillager$ITradeList[][] a5 = a2[a3];
        if (a4 >= 0 && a4 < a5.length) {
            int n;
            EntityVillager$ITradeList[] entityVillager$ITradeListArray = a5[a4];
            int n2 = entityVillager$ITradeListArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                EntityVillager$ITradeList entityVillager$ITradeList = entityVillager$ITradeListArray[n];
                EntityVillager entityVillager5 = a;
                entityVillager$ITradeList.modifyMerchantRecipeList(entityVillager5.buyingList, (Random)entityVillager5.timeUntilReset);
                n3 = ++n;
            }
        }
    }

    @Override
    public float getEyeHeight() {
        EntityVillager a;
        float a2 = 1.62f;
        if (a.isChild()) {
            a2 = (float)((double)a2 - 0.81);
        }
        return a2;
    }

    public int getProfession() {
        EntityVillager a;
        return Math.max(a.dataWatcher.getWatchableObjectInt(16) % 5, 0);
    }

    @Override
    public EntityPlayer getCustomer() {
        EntityVillager a;
        return a.buyingPlayer;
    }

    @Override
    public void verifySellingItem(ItemStack a) {
        EntityVillager a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            if (a2.intValue > -a2.getMaxSpawnedInChunk() + 20) {
                a2.intValue = -a2.getMaxSpawnedInChunk();
                if (a != null) {
                    EntityVillager entityVillager = a2;
                    entityVillager.playSound("mob.villager.yes", a2.getRotationYawHead(), entityVillager.getMaxHealth());
                    return;
                }
                a2.playSound("mob.villager.no", a2.getRotationYawHead(), a2.getMaxHealth());
            }
        }
    }

    @Override
    public boolean allowLeashing() {
        return false;
    }

    @Override
    public String getDeathSound() {
        return "mob.villager.hit";
    }

    public boolean func_175553_cp() {
        EntityVillager a;
        boolean a2 = a.getProfession() == 0;
        if (a2) {
            if (!a.hasEnoughItems(5)) {
                return true;
            }
            return false;
        }
        if (!a.hasEnoughItems(1)) {
            return true;
        }
        return false;
    }

    public void setLookingForHome() {
        EntityVillager a;
        if (a.getProfession() == 0) {
            ((EntityAITasks)((Object)a.lastBuyingPlayer)).addTask(8, new EntityAIHarvestFarmland(a, 0.6));
        }
        super.entityInit();
    }

    @Override
    public boolean interact(EntityPlayer a) {
        EntityVillager a2;
        ItemStack a3 = a.inventory.getItemStack();
        boolean a4 = a3 != null && a3.getItem() == Items.saddle;
        if (!a4 && a2.isPlayerSleeping() && !a2.canDespawn() && !a2.isChild()) {
            if (!(a2.worldObj.scheduledUpdatesAreImmediate || a2.buyingList != null && a2.buyingList.size() <= 0)) {
                a2.setCustomer(a);
                a.displayVillagerTradeGui(a2);
            }
            a.triggerAchievement(StatList.treasureFishedStat);
            return true;
        }
        return super.interact(a);
    }

    @Override
    public boolean replaceItemInInventory(int a, ItemStack a2) {
        EntityVillager a3;
        if (super.replaceItemInInventory(a, a2)) {
            return true;
        }
        int a4 = a - 300;
        if (a4 >= 0 && a4 < a3.villagerInventory.getFieldCount()) {
            a3.villagerInventory.setInventorySlotContents(a4, a2);
            return true;
        }
        return false;
    }

    public IAnimals method2819(DifficultyInstance a, IAnimals a2) {
        EntityVillager a3;
        EntityVillager entityVillager = a3;
        a2 = super.method2868(a, a2);
        entityVillager.setProfession(entityVillager.worldObj.rand.nextInt(5));
        entityVillager.updateAITasks();
        return a2;
    }

    private boolean hasEnoughItems(int a) {
        int a2;
        EntityVillager a3;
        boolean a4 = a3.getProfession() == 0;
        int n = a2 = 0;
        while (n < a3.villagerInventory.getFieldCount()) {
            block6: {
                ItemStack a5;
                block10: {
                    block8: {
                        block9: {
                            block7: {
                                a5 = a3.villagerInventory.removeStackFromSlot(a2);
                                if (a5 == null) break block6;
                                if (a5.getItem() != Items.record_chirp) break block7;
                                if (a5.itemDamage >= 3 * a) break block8;
                            }
                            if (a5.getItem() != Items.firework_charge) break block9;
                            if (a5.itemDamage >= 12 * a) break block8;
                        }
                        if (a5.getItem() != Items.flower_pot) break block10;
                        if (a5.itemDamage < 12 * a) break block10;
                    }
                    return true;
                }
                if (a4 && a5.getItem() == Items.fire_charge) {
                    if (a5.itemDamage >= 9 * a) {
                        return true;
                    }
                }
            }
            n = ++a2;
        }
        return false;
    }

    public boolean canAbondonItems() {
        EntityVillager a;
        return a.needsInitilization;
    }

    @Override
    public void setCustomer(EntityPlayer a) {
        a.buyingPlayer = a;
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

    public boolean func_175557_cr() {
        EntityVillager a;
        int a2;
        int n = a2 = 0;
        while (n < a.villagerInventory.getFieldCount()) {
            ItemStack a3 = a.villagerInventory.removeStackFromSlot(a2);
            if (a3 != null && (a3.getItem() == Items.mushroom_stew || a3.getItem() == Items.firework_charge || a3.getItem() == Items.flower_pot)) {
                return true;
            }
            n = ++a2;
        }
        return false;
    }

    public boolean isFarmItemInInventory() {
        EntityVillager a;
        return a.hasEnoughItems(2);
    }
}

