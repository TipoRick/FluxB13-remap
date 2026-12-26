/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntitySnowman
extends EntityGolem
implements IRangedAttackMob {
    @Override
    public void applyEntityAttributes() {
        EntitySnowman a;
        EntitySnowman entitySnowman = a;
        super.updateEntityActionState();
        entitySnowman.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(4.0);
        entitySnowman.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.2f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void attackEntityWithRangedAttack(EntityLivingBase a, float a2) {
        void a3;
        EntitySnowman a4;
        EntitySnowball entitySnowball = new EntitySnowball(a4.worldObj, a4);
        EntityLivingBase entityLivingBase = a;
        EntityLivingBase entityLivingBase2 = a;
        reference var4_4 = entityLivingBase.entityLivingToAttack + (double)entityLivingBase2.getEyeHeight() - (double)1.1f;
        float a6 = entityLivingBase2.movedDistance - a4.bodyHelper;
        reference var8_6 = var4_4 - a3.motionY;
        float a8 = entityLivingBase.limbSwingAmount - a4.limbSwingAmount;
        float f = a6;
        float f2 = a8;
        float a9 = MathHelper.sqrt_double(f * f + f2 * f2) * 0.2f;
        a3.setThrowableHeading(a6, (double)(var8_6 + (double)a9), a8, 1.6f, 12.0f);
        a4.playSound("random.bow", 1.0f, 1.0f / (a4.getRNG().nextFloat() * 0.4f + 0.8f));
        a4.worldObj.spawnEntityInWorld((Entity)a3);
    }

    /*
     * WARNING - void declaration
     */
    public EntitySnowman(World world) {
        void a;
        EntitySnowman a2;
        EntitySnowman entitySnowman = a2;
        super((World)a);
        entitySnowman.setAngles(0.7f, 1.9f);
        ((PathNavigateGround)entitySnowman.getNavigator()).setAvoidSun(true);
        EntitySnowman entitySnowman2 = a2;
        entitySnowman2.maximumHomeDistance.addTask(1, new EntityAIArrowAttack(a2, 1.25, 20, 10.0f));
        entitySnowman2.maximumHomeDistance.addTask(2, new EntityAIWander(a2, 1.0));
        entitySnowman2.maximumHomeDistance.addTask(3, new EntityAIWatchClosest(a2, EntityPlayer.class, 6.0f));
        entitySnowman2.maximumHomeDistance.addTask(4, new EntityAILookIdle(a2));
        entitySnowman2.tasks.addTask(1, new EntityAINearestAttackableTarget(a2, EntityLiving.class, 10, true, false, IMob.mobSelector));
    }

    @Override
    public Item getDropItem() {
        return Items.stone_hoe;
    }

    @Override
    public void onLivingUpdate() {
        EntitySnowman a;
        EntitySnowman entitySnowman = a;
        super.enablePersistence();
        if (!entitySnowman.worldObj.scheduledUpdatesAreImmediate) {
            int a2;
            EntitySnowman entitySnowman2 = a;
            int a3 = MathHelper.floor_double(entitySnowman2.bodyHelper);
            int a4 = MathHelper.floor_double(entitySnowman2.entityLivingToAttack);
            int a5 = MathHelper.floor_double(entitySnowman2.limbSwingAmount);
            if (entitySnowman2.isBurning()) {
                a.attackEntityFrom(DamageSource.anvil, 1.0f);
            }
            BlockPos blockPos = new BlockPos(a3, 0, a5);
            BlockPos blockPos2 = new BlockPos(a3, a4, a5);
            if (a.worldObj.getBiomeGenForCoords(blockPos).getFloatTemperature(blockPos2) > 1.0f) {
                a.attackEntityFrom(DamageSource.onFire, 1.0f);
            }
            int n = a2 = 0;
            while (true) {
                if (n >= 4) break;
                EntitySnowman entitySnowman3 = a;
                a3 = MathHelper.floor_double(entitySnowman3.bodyHelper + (double)((float)(a2 % 2 * 2 - 1) * 0.25f));
                a4 = MathHelper.floor_double(entitySnowman3.entityLivingToAttack);
                a5 = MathHelper.floor_double(entitySnowman3.limbSwingAmount + (double)((float)(a2 / 2 % 2 * 2 - 1) * 0.25f));
                BlockPos a6 = new BlockPos(a3, a4, a5);
                if (entitySnowman3.worldObj.getBlockState(a6).getBlock().getMaterial() == Material.clay) {
                    BlockPos blockPos3 = new BlockPos(a3, 0, a5);
                    if (a.worldObj.getBiomeGenForCoords(blockPos3).getFloatTemperature(a6) < 0.8f && Blocks.nether_brick_fence.canPlaceBlockAt(a.worldObj, a6)) {
                        a.worldObj.setBlockState(a6, Blocks.nether_brick_fence.getDefaultState());
                    }
                }
                n = ++a2;
            }
        }
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntitySnowman a4;
        int a5 = a4.persistenceRequired.nextInt(16);
        int n = a3 = 0;
        while (n < a5) {
            a4.dropItem(Items.stone_hoe, 1);
            n = ++a3;
        }
    }

    @Override
    public float getEyeHeight() {
        return 1.7f;
    }
}

