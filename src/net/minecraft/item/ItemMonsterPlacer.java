/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityList$EntityEggInfo;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemMonsterPlacer
extends Item {
    @Override
    public String getItemStackDisplayName(ItemStack a) {
        ItemMonsterPlacer a2;
        String a3 = new StringBuilder().insert(0, "").append(StatCollector.translateToLocal(new StringBuilder().insert(0, a2.getUnlocalizedName()).append(".name").toString())).toString().trim();
        String a4 = EntityList.getStringFromID(a.getMetadata());
        if (a4 != null) {
            a3 = new StringBuilder().insert(0, a3).append(" ").append(StatCollector.translateToLocal(new StringBuilder().insert(0, "entity.").append(a4).append(".name").toString())).toString();
        }
        return a3;
    }

    @Override
    public int getColorFromItemStack(ItemStack a, int a2) {
        EntityList$EntityEggInfo a3 = (EntityList$EntityEggInfo)EntityList.classToIDMapping.get(a.getMetadata());
        if (a3 != null) {
            if (a2 == 0) {
                return a3.spawnedID;
            }
            return a3.secondaryColor;
        }
        return 0xFFFFFF;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemMonsterPlacer a4;
        if (a2.scheduledUpdatesAreImmediate) {
            return a;
        }
        MovingObjectPosition a5 = a4.getMovingObjectPositionFromPlayer(a2, a3, true);
        if (a5 == null) {
            return a;
        }
        if (a5.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY) {
            Entity a6;
            BlockPos a7 = a5.getBlockPos();
            if (!a2.isBlockModifiable(a3, a7)) {
                return a;
            }
            if (!a3.canPlayerEdit(a7, a5.sideHit, a)) {
                return a;
            }
            if (a2.getBlockState(a7).getBlock() instanceof BlockLiquid && (a6 = ItemMonsterPlacer.spawnCreature(a2, a.getMetadata(), (double)a7.getY() + 0.5, (double)a7.getX() + 0.5, (double)a7.getZ() + 0.5)) != null) {
                if (a6 instanceof EntityLivingBase && a.hasEffect()) {
                    ((EntityLiving)a6).setCustomNameTag(a.getDisplayName());
                }
                if (!a3.capabilities.isCreativeMode) {
                    --a.itemDamage;
                }
                a3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
            }
        }
        return a;
    }

    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        Entity a9;
        TileEntity a10;
        if (a3.scheduledUpdatesAreImmediate) {
            return true;
        }
        if (!a2.canPlayerEdit(a4.offset(a5), a5, a)) {
            return false;
        }
        IBlockState a11 = a3.getBlockState(a4);
        if (a11.getBlock() == Blocks.log && (a10 = a3.getTileEntity(a4)) instanceof TileEntityMobSpawner) {
            ((TileEntityMobSpawner)a10).getSpawnerBaseLogic().setEntityName(EntityList.getStringFromID(a.getMetadata()));
            a10.updateContainingBlockInfo();
            a3.notifyLightSet(a4);
            if (!a2.capabilities.isCreativeMode) {
                --a.itemDamage;
            }
            return true;
        }
        a4 = a4.offset(a5);
        double a22 = 0.0;
        if (a5 == EnumFacing.DOWN && a11 instanceof BlockFence) {
            a22 = 0.5;
        }
        if ((a9 = ItemMonsterPlacer.spawnCreature(a3, a.getMetadata(), (double)a4.getY() + 0.5, (double)a4.getX() + a22, (double)a4.getZ() + 0.5)) != null) {
            if (a9 instanceof EntityLivingBase && a.hasEffect()) {
                a9.setCustomNameTag(a.getDisplayName());
            }
            if (!a2.capabilities.isCreativeMode) {
                --a.itemDamage;
            }
        }
        return true;
    }

    public ItemMonsterPlacer() {
        ItemMonsterPlacer a;
        ItemMonsterPlacer itemMonsterPlacer = a;
        itemMonsterPlacer.setHasSubtypes(true);
        a.setCreativeTab(CreativeTabs.tabMaterials);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubItems(Item a, CreativeTabs a2, List a3) {
        Iterator iterator;
        Iterator iterator2 = iterator = EntityList.classToIDMapping.values().iterator();
        while (iterator2.hasNext()) {
            void a4;
            EntityList$EntityEggInfo entityList$EntityEggInfo = (EntityList$EntityEggInfo)iterator.next();
            iterator2 = iterator;
            a3.add(new ItemStack(a, 1, a4.primaryColor));
        }
    }

    /*
     * WARNING - void declaration
     */
    public static Entity spawnCreature(World a, int a2, double a3, double a4, double a5) {
        int a6;
        if (!EntityList.classToIDMapping.containsKey(a2)) {
            return null;
        }
        Entity a7 = null;
        int n = a6 = 0;
        while (true) {
            if (n >= true) break;
            a7 = EntityList.createEntityByID(a2, a);
            if (a7 instanceof EntityLivingBase) {
                void a8;
                EntityLiving entityLiving = (EntityLiving)a7;
                a7.setLocationAndAngles(a3, a4, a5, MathHelper.sin(a.rand.nextFloat() * 360.0f), 0.0f);
                void v1 = a8;
                a8.equipment = (ItemStack[])a8.prevDistanceWalkedModified;
                v1.cameraPitch = v1.prevDistanceWalkedModified;
                World world = a;
                v1.method2868(a.getDifficultyForLocation(new BlockPos((Entity)a8)), null);
                a.spawnEntityInWorld(a7);
                a8.eatGrassBonus();
            }
            n = ++a6;
        }
        return a7;
    }
}

