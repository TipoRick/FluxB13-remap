/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIDefendVillage;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookAtVillager;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIMoveTowardsTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityIronGolem$AINearestAttackableTargetNonCreeper;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.village.Village;
import net.minecraft.world.World;

public class EntityIronGolem
extends EntityGolem {
    private int homeCheckTimer;
    public Village villageObj;
    private int attackTimer;
    private int holdRoseTick;

    @Override
    public void entityInit() {
        EntityIronGolem a;
        EntityIronGolem entityIronGolem = a;
        super.updateEntityActionState();
        entityIronGolem.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(100.0);
        entityIronGolem.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.25);
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        int a4;
        EntityIronGolem a5;
        int a6 = a5.persistenceRequired.nextInt(3);
        int n = a4 = 0;
        while (n < a6) {
            a5.dropItemWithOffset(Item.getItemFromBlock(Blocks.red_flower), 1, BlockFlower$EnumFlowerType.BLUE_ORCHID.getMeta());
            n = ++a4;
        }
        a4 = 3 + a5.persistenceRequired.nextInt(3);
        int n2 = a3 = 0;
        while (n2 < a4) {
            a5.dropItem(Items.magma_cream, 1);
            n2 = ++a3;
        }
    }

    @Override
    public void collideWithEntity(Entity a) {
        EntityIronGolem a2;
        if (a instanceof IMob && !(a instanceof EntityCreeper)) {
            if (a2.getRNG().nextInt(20) == 0) {
                a2.setAttackTarget((EntityLivingBase)a);
            }
        }
        super.dismountEntity(a);
    }

    public Village getVillage() {
        EntityIronGolem a;
        return a.villageObj;
    }

    /*
     * WARNING - void declaration
     */
    public EntityIronGolem(World world) {
        void a;
        EntityIronGolem a2;
        EntityIronGolem entityIronGolem = a2;
        super((World)a);
        entityIronGolem.setAngles(1.4f, 2.9f);
        ((PathNavigateGround)entityIronGolem.getNavigator()).setAvoidSun(true);
        EntityIronGolem entityIronGolem2 = a2;
        entityIronGolem2.maximumHomeDistance.addTask(1, new EntityAIAttackOnCollide(a2, 1.0, true));
        entityIronGolem2.maximumHomeDistance.addTask(2, new EntityAIMoveTowardsTarget(a2, 0.9, 32.0f));
        entityIronGolem2.maximumHomeDistance.addTask(3, new EntityAIMoveThroughVillage(a2, 0.6, true));
        entityIronGolem2.maximumHomeDistance.addTask(4, new EntityAIMoveTowardsRestriction(a2, 1.0));
        entityIronGolem2.maximumHomeDistance.addTask(5, new EntityAILookAtVillager(a2));
        entityIronGolem2.maximumHomeDistance.addTask(6, new EntityAIWander(a2, 0.6));
        entityIronGolem2.maximumHomeDistance.addTask(7, new EntityAIWatchClosest(a2, EntityPlayer.class, 6.0f));
        entityIronGolem2.maximumHomeDistance.addTask(8, new EntityAILookIdle(a2));
        entityIronGolem2.tasks.addTask(1, new EntityAIDefendVillage(a2));
        entityIronGolem2.tasks.addTask(2, new EntityAIHurtByTarget((EntityCreature)a2, false, new Class[0]));
        a2.tasks.addTask(3, new EntityIronGolem$AINearestAttackableTargetNonCreeper(a2, EntityLiving.class, 10, false, true, IMob.VISIBLE_MOB_SELECTOR));
    }

    public void updateAITasks() {
        EntityIronGolem a;
        EntityIronGolem entityIronGolem = a;
        super.enablePersistence();
        if (entityIronGolem.holdRoseTick > 0) {
            --a.holdRoseTick;
        }
        if (a.homeCheckTimer > 0) {
            --a.homeCheckTimer;
        }
        if (a.dead * a.dead + a.prevPosX * a.prevPosX > 2.500000277905201E-7) {
            if (a.persistenceRequired.nextInt(5) == 0) {
                int a2;
                int a3;
                EntityIronGolem entityIronGolem2 = a;
                int a4 = MathHelper.floor_double(entityIronGolem2.bodyHelper);
                IBlockState a5 = entityIronGolem2.worldObj.getBlockState(new BlockPos(a4, a3 = MathHelper.floor_double(entityIronGolem2.entityLivingToAttack - (double)0.2f), a2 = MathHelper.floor_double(entityIronGolem2.limbSwingAmount)));
                if (a5.getBlock().getMaterial() != Material.clay) {
                    int[] nArray = new int[1];
                    nArray[0] = Block.getMetaFromState(a5);
                    a.worldObj.spawnParticle(EnumParticleTypes.REDSTONE, a.bodyHelper + ((double)a.persistenceRequired.nextFloat() - 0.5) * (double)a.senses, a.getEntityBoundingBox().minZ + 0.1, a.limbSwingAmount + ((double)a.persistenceRequired.nextFloat() - 0.5) * (double)a.senses, 4.0 * ((double)a.persistenceRequired.nextFloat() - 0.5), 0.5, ((double)a.persistenceRequired.nextFloat() - 0.5) * 4.0, nArray);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void applyEntityAttributes() {
        if (--a.attackTimer > 0) ** GOTO lbl20
        v0 = a;
        a.attackTimer = 70 + v0.persistenceRequired.nextInt(50);
        a.villageObj = v0.worldObj.getVillageCollection().getNearestVillage(new BlockPos(a), 32);
        if (a.villageObj == null) {
            v1 = a;
            v2 = v1;
            v1.detachHome();
        } else {
            v3 = a;
            v3.setHomePosAndDistance(v3.villageObj.getCenter(), (int)((float)a.villageObj.getVillageRadius() * 0.6f));
lbl20:
            // 2 sources

            v2 = a;
        }
        super.entityInit();
    }

    @Override
    public String getHurtSound() {
        return "mob.irongolem.hit";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityIronGolem a2;
        EntityIronGolem entityIronGolem = a2;
        super.readEntityFromNBT((NBTTagCompound)a);
        entityIronGolem.setPlayerCreated(nBTTagCompound.getBoolean("PlayerCreated"));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean attackEntityAsMob(Entity entity) {
        EntityIronGolem a;
        a.holdRoseTick = 10;
        EntityIronGolem entityIronGolem = a;
        a.worldObj.setEntityState(entityIronGolem, (byte)4);
        boolean a2 = entity.attackEntityFrom(DamageSource.causeMobDamage(entityIronGolem), 7 + a.persistenceRequired.nextInt(15));
        if (a2) {
            void a3;
            EntityIronGolem entityIronGolem2 = a;
            a3.motionZ += (double)0.4f;
            entityIronGolem2.applyEnchantments(entityIronGolem2, (Entity)a3);
        }
        a.playSound("mob.irongolem.throw", 1.0f, 1.0f);
        return a2;
    }

    @Override
    public String getDeathSound() {
        return "mob.irongolem.death";
    }

    @Override
    public void onDeath(DamageSource a) {
        EntityIronGolem a2;
        if (!a2.isPlayerCreated() && a2.attackingPlayer != null && a2.villageObj != null) {
            EntityIronGolem entityIronGolem = a2;
            entityIronGolem.villageObj.setReputationForPlayer(entityIronGolem.attackingPlayer.getName(), -5);
        }
        super.onDeath(a);
    }

    @Override
    public int decreaseAirSupply(int a) {
        return a;
    }

    public void setHoldingRose(boolean a) {
        EntityIronGolem a2;
        a2.homeCheckTimer = a ? 400 : 0;
        a2.worldObj.setEntityState(a2, (byte)11);
    }

    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntityIronGolem a3;
        a3.playSound("mob.irongolem.walk", 1.0f, 1.0f);
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityIronGolem a2;
        if (a == 4) {
            a2.holdRoseTick = 10;
            a2.playSound("mob.irongolem.throw", 1.0f, 1.0f);
            return;
        }
        if (a == 11) {
            a2.homeCheckTimer = 400;
            return;
        }
        super.handleStatusUpdate(a);
    }

    public boolean isPlayerCreated() {
        EntityIronGolem a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 1) != 0) {
            return true;
        }
        return false;
    }

    public int getAttackTimer() {
        EntityIronGolem a;
        return a.holdRoseTick;
    }

    @Override
    public void onLivingUpdate() {
        EntityIronGolem a;
        EntityIronGolem entityIronGolem = a;
        super.spawnExplosionParticle();
        entityIronGolem.dataWatcher.updateObject(16, (byte)0);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityIronGolem a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)v0);
        v0.setBoolean("PlayerCreated", a.isPlayerCreated());
    }

    public void setPlayerCreated(boolean a) {
        EntityIronGolem a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            a2.dataWatcher.addObject(16, (byte)(a3 | 1));
            return;
        }
        a2.dataWatcher.addObject(16, (byte)(a3 & 0xFFFFFFFE));
    }

    public int getHoldRoseTick() {
        EntityIronGolem a;
        return a.homeCheckTimer;
    }
}

