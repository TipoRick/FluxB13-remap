/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityMooshroom
extends EntityCow {
    /*
     * WARNING - void declaration
     */
    public EntityMooshroom(World world) {
        void a;
        EntityMooshroom a2;
        EntityMooshroom entityMooshroom = a2;
        super((World)a);
        entityMooshroom.setSize(0.9f, 1.3f);
        entityMooshroom.spawnableBlock = Blocks.mycelium;
    }

    @Override
    public EntityMooshroom createChild(EntityAgeable a) {
        EntityMooshroom a2;
        return new EntityMooshroom(a2.worldObj);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean interact(EntityPlayer a) {
        EntityMooshroom a2;
        ItemStack a3 = a.inventory.getItemStack();
        if (a3 != null && a3.getItem() == Items.bed && a2.getGrowingAge() >= 0) {
            ItemStack itemStack;
            if (a3.itemDamage == 1) {
                ItemStack itemStack2;
                EntityPlayer entityPlayer = a;
                int n = entityPlayer.inventory.currentItem;
                itemStack2.setItem(Items.diamond_axe);
                entityPlayer.inventory.setInventorySlotContents(n, itemStack2);
                return true;
            }
            InventoryPlayer inventoryPlayer = a.inventory;
            itemStack.setItem(Items.diamond_axe);
            if (inventoryPlayer.addItemStackToInventory(itemStack) && !a.capabilities.isCreativeMode) {
                EntityPlayer entityPlayer = a;
                entityPlayer.inventory.decrStackSize(entityPlayer.inventory.currentItem, 1);
                return true;
            }
        }
        if (a3 != null && a3.getItem() == Items.shears && a2.getGrowingAge() >= 0) {
            EntityMooshroom entityMooshroom = a2;
            entityMooshroom.preparePlayerToSpawn();
            EntityMooshroom entityMooshroom2 = a2;
            entityMooshroom.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_NORMAL, entityMooshroom2.bodyHelper, a2.entityLivingToAttack + (double)(a2.width / 2.0f), a2.limbSwingAmount, 0.0, 0.0, 0.0, new int[0]);
            if (!entityMooshroom2.worldObj.scheduledUpdatesAreImmediate) {
                void a4;
                EntityCow a5 = new EntityCow(a2.worldObj);
                EntityMooshroom entityMooshroom3 = a2;
                EntityCow entityCow = a5;
                EntityMooshroom entityMooshroom4 = a2;
                entityCow.setLocationAndAngles(a2.bodyHelper, a2.entityLivingToAttack, a2.limbSwingAmount, entityMooshroom4.prevDistanceWalkedModified, entityMooshroom4.blockPos);
                entityCow.setAbsorptionAmount(a2.getSoundPitch());
                new EntityCow(a2.worldObj).cameraPitch = entityMooshroom3.cameraPitch;
                if (entityMooshroom3.shouldSetPosAfterLoading()) {
                    a5.setCustomNameTag(a2.getEntityString());
                }
                a2.worldObj.spawnEntityInWorld(a5);
                boolean bl = false;
                void v11 = a4;
                while (true) {
                    if (v11 >= 5) break;
                    EntityMooshroom entityMooshroom5 = a2;
                    a2.worldObj.spawnEntityInWorld(new EntityItem(entityMooshroom5.worldObj, entityMooshroom5.bodyHelper, a2.entityLivingToAttack + (double)a2.width, a2.limbSwingAmount, new ItemStack(Blocks.brown_mushroom)));
                    v11 = ++a4;
                }
                a3.damageItem(1, a);
                a2.playSound("mob.sheep.shear", 1.0f, 1.0f);
            }
            return true;
        }
        return super.interact(a);
    }
}

