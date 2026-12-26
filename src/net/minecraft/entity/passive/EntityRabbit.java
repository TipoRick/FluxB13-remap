/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityRabbit$AIAvoidEntity;
import net.minecraft.entity.passive.EntityRabbit$AIEvilAttack;
import net.minecraft.entity.passive.EntityRabbit$AIPanic;
import net.minecraft.entity.passive.EntityRabbit$AIRaidFarm;
import net.minecraft.entity.passive.EntityRabbit$EnumMoveType;
import net.minecraft.entity.passive.EntityRabbit$RabbitJumpHelper;
import net.minecraft.entity.passive.EntityRabbit$RabbitMoveHelper;
import net.minecraft.entity.passive.EntityRabbit$RabbitTypeData;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityRabbit
extends EntityAnimal {
    private boolean field_175536_bo;
    private int field_175540_bm;
    private int field_175535_bn;
    private int currentMoveTypeDuration;
    private EntityPlayer field_175543_bt;
    private EntityRabbit$EnumMoveType moveType;
    private EntityRabbit$AIAvoidEntity aiAvoidWolves;
    private int carrotTicks;
    private boolean field_175537_bp;

    public float func_175521_o(float a) {
        EntityRabbit a2;
        if (a2.field_175535_bn == 0) {
            return 0.0f;
        }
        return ((float)a2.carrotTicks + a) / (float)a2.field_175535_bn;
    }

    public IAnimals method2054(DifficultyInstance a, IAnimals a2) {
        EntityRabbit entityRabbit;
        EntityRabbit a3;
        EntityRabbit entityRabbit2 = a3;
        a2 = super.method2868(a, a2);
        int a4 = entityRabbit2.field_175535_bn.nextInt(6);
        boolean a5 = false;
        if (a2 instanceof EntityRabbit$RabbitTypeData) {
            a4 = ((EntityRabbit$RabbitTypeData)a2).typeData;
            a5 = true;
            entityRabbit = a3;
        } else {
            a2 = new EntityRabbit$RabbitTypeData(a4);
            entityRabbit = a3;
        }
        entityRabbit.setRabbitType(a4);
        if (a5) {
            a3.setGrowingAge(-24000);
        }
        return a2;
    }

    public String getJumpingSound() {
        return "mob.rabbit.idle";
    }

    @Override
    public String getLivingSound() {
        return "mob.rabbit.hop";
    }

    public void setMovementSpeed(double a) {
        EntityRabbit a2;
        EntityRabbit entityRabbit = a2;
        entityRabbit.getNavigator().setSpeed(a);
        entityRabbit.growingAge.setMoveTo(a2.growingAge.getSpeed(), a2.growingAge.getZ(), a2.growingAge.getX(), a);
    }

    @Override
    public void entityInit() {
        EntityRabbit a;
        block12: {
            EntityRabbit entityRabbit;
            block10: {
                Object a2;
                block11: {
                    EntityRabbit entityRabbit2;
                    if (a.growingAge.getY() > 0.8) {
                        EntityRabbit entityRabbit3 = a;
                        entityRabbit2 = entityRabbit3;
                        entityRabbit3.setMoveType(EntityRabbit$EnumMoveType.SPRINT);
                    } else {
                        if (a.moveType != EntityRabbit$EnumMoveType.HOP) {
                            a.setMoveType(EntityRabbit$EnumMoveType.STEP);
                        }
                        entityRabbit2 = a;
                    }
                    if (entityRabbit2.currentMoveTypeDuration > 0) {
                        --a.currentMoveTypeDuration;
                    }
                    if (a.field_175540_bm > 0) {
                        EntityRabbit entityRabbit4 = a;
                        a.field_175540_bm -= entityRabbit4.field_175535_bn.nextInt(3);
                        if (entityRabbit4.field_175540_bm < 0) {
                            a.field_175540_bm = 0;
                        }
                    }
                    if (!a.prevLimbSwingAmount) break block10;
                    if (!a.field_175536_bo) {
                        EntityRabbit entityRabbit5 = a;
                        entityRabbit5.setJumping(false, EntityRabbit$EnumMoveType.NONE);
                        entityRabbit5.updateAITasks();
                    }
                    if (a.getMoveTypeDuration() == 99 && a.currentMoveTypeDuration == 0 && (a2 = a.getAttackTarget()) != null && a.getDistanceSqToEntity((Entity)a2) < 16.0) {
                        EntityRabbit entityRabbit6 = a;
                        a.calculateRotationYaw(((EntityLivingBase)a2).movedDistance, ((EntityLivingBase)a2).limbSwingAmount);
                        entityRabbit6.growingAge.setMoveTo(((EntityLivingBase)a2).movedDistance, (double)((EntityLivingBase)a2).entityLivingToAttack, ((EntityLivingBase)a2).limbSwingAmount, a.growingAge.getY());
                        entityRabbit6.doMovementAction(EntityRabbit$EnumMoveType.HOP);
                        entityRabbit6.field_175536_bo = true;
                    }
                    if (((EntityRabbit$RabbitJumpHelper)(a2 = (EntityRabbit$RabbitJumpHelper)a.carrotTicks)).func_180065_d()) break block11;
                    if (!a.growingAge.isUpdating() || a.currentMoveTypeDuration != 0) break block10;
                    PathEntity a3 = a.navigator.getPath();
                    Vec3 a4 = new Vec3(a.growingAge.getSpeed(), a.growingAge.getZ(), a.growingAge.getX());
                    if (a3 != null && a3.getCurrentPathLength() < a3.getCurrentPathIndex()) {
                        a4 = a3.getPosition(a);
                    }
                    EntityRabbit entityRabbit7 = a;
                    entityRabbit = entityRabbit7;
                    entityRabbit7.calculateRotationYaw(a4.zCoord, a4.xCoord);
                    entityRabbit7.doMovementAction(entityRabbit7.moveType);
                    break block12;
                }
                if (!((EntityRabbit$RabbitJumpHelper)a2).getIsJumping()) {
                    a.func_175518_cr();
                }
            }
            entityRabbit = a;
        }
        entityRabbit.field_175536_bo = a.prevLimbSwingAmount;
    }

    @Override
    private void updateAITasks() {
        EntityRabbit a;
        EntityRabbit entityRabbit = a;
        entityRabbit.createEatingParticles();
        entityRabbit.func_175520_cs();
    }

    @Override
    public void spawnRunningParticles() {
        EntityRabbit a;
        EntityRabbit entityRabbit = a;
        super.onGrowingAdult();
        entityRabbit.dataWatcher.updateObject(18, (byte)0);
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntityRabbit a4;
        int a5 = a4.field_175535_bn.nextInt(2) + a4.field_175535_bn.nextInt(1 + a2);
        int n = a3 = 0;
        while (n < a5) {
            a4.dropItem(Items.dark_oak_door, 1);
            n = ++a3;
        }
        a5 = a4.field_175535_bn.nextInt(2);
        int n2 = a3 = 0;
        while (n2 < a5) {
            if (a4.getAlwaysRenderNameTag()) {
                a4.dropItem(Items.poisonous_potato, 1);
            } else {
                a4.dropItem(Items.flint, 1);
            }
            n2 = ++a3;
        }
    }

    @Override
    public boolean attackEntityAsMob(Entity a) {
        EntityRabbit a2;
        if (a2.getMoveTypeDuration() == 99) {
            EntityRabbit entityRabbit = a2;
            entityRabbit.playSound("mob.attack", 1.0f, (entityRabbit.field_175535_bn.nextFloat() - a2.field_175535_bn.nextFloat()) * 0.2f + 1.0f);
            return a.attackEntityFrom(DamageSource.causeMobDamage(entityRabbit), 8.0f);
        }
        return a.attackEntityFrom(DamageSource.causeMobDamage(a2), 3.0f);
    }

    public EntityRabbit(World a) {
        EntityRabbit a2;
        EntityRabbit entityRabbit = a2;
        EntityRabbit entityRabbit2 = a2;
        EntityRabbit entityRabbit3 = a2;
        super(a);
        entityRabbit3.carrotTicks = 0;
        entityRabbit3.field_175535_bn = 0;
        entityRabbit2.field_175537_bp = 0;
        entityRabbit2.field_175536_bo = false;
        entityRabbit.currentMoveTypeDuration = 0;
        entityRabbit.moveType = EntityRabbit$EnumMoveType.STEP;
        entityRabbit.field_175540_bm = 0;
        a2.field_175543_bt = null;
        a2.setSize(0.6f, 0.7f);
        EntityRabbit entityRabbit4 = a2;
        EntityRabbit entityRabbit5 = a2;
        a2.carrotTicks = (int)new EntityRabbit$RabbitJumpHelper(entityRabbit5, entityRabbit5);
        EntityRabbit entityRabbit6 = a2;
        entityRabbit4.growingAge = new EntityRabbit$RabbitMoveHelper(a2);
        ((PathNavigateGround)a2.getNavigator()).setAvoidSun(true);
        EntityRabbit entityRabbit7 = a2;
        EntityRabbit entityRabbit8 = a2;
        entityRabbit8.navigator.setHeightRequirement(2.5f);
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(1, new EntityAISwimming(a2));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(1, new EntityRabbit$AIPanic(a2, 1.33));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(2, new EntityAITempt(a2, 1.0, Items.flower_pot, false));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(2, new EntityAITempt(a2, 1.0, Items.lava_bucket, false));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(2, new EntityAITempt(a2, 1.0, Item.getItemFromBlock(Blocks.yellow_flower), false));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(3, new EntityAIMate(a2, 0.8));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(5, new EntityRabbit$AIRaidFarm(a2));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(5, new EntityAIWander(a2, 0.6));
        ((EntityAITasks)((Object)entityRabbit8.field_175543_bt)).addTask(11, new EntityAIWatchClosest(a2, EntityPlayer.class, 10.0f));
        EntityRabbit entityRabbit9 = a2;
        entityRabbit8.aiAvoidWolves = new EntityRabbit$AIAvoidEntity(a2, EntityWolf.class, 16.0f, 1.33, 1.33);
        ((EntityAITasks)((Object)entityRabbit7.field_175543_bt)).addTask(4, a2.aiAvoidWolves);
        entityRabbit7.setMovementSpeed(0.0);
    }

    private boolean isRabbitBreedingItem(Item a) {
        if (a == Items.flower_pot || a == Items.lava_bucket || a == Item.getItemFromBlock(Blocks.yellow_flower)) {
            return true;
        }
        return false;
    }

    private void func_175518_cr() {
        EntityRabbit a;
        ((EntityRabbit$RabbitJumpHelper)a.carrotTicks).func_180066_a(true);
    }

    public void setJumping(boolean a, EntityRabbit$EnumMoveType a2) {
        block2: {
            EntityRabbit entityRabbit;
            EntityRabbit a3;
            block1: {
                block0: {
                    boolean bl = a;
                    super.setSprinting(bl);
                    if (bl) break block0;
                    if (a3.moveType != EntityRabbit$EnumMoveType.HOP) break block1;
                    entityRabbit = a3;
                    a3.moveType = EntityRabbit$EnumMoveType.STEP;
                    break block2;
                }
                EntityRabbit entityRabbit2 = a3;
                entityRabbit2.setMovementSpeed(1.5 * (double)a2.getSpeed());
                entityRabbit2.playSound(entityRabbit2.getLivingSound(), a3.getRotationYawHead(), ((a3.field_175535_bn.nextFloat() - a3.field_175535_bn.nextFloat()) * 0.2f + 1.0f) * 0.8f);
            }
            entityRabbit = a3;
        }
        entityRabbit.field_175537_bp = a;
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityRabbit a2;
        if (a == 1) {
            EntityRabbit entityRabbit = a2;
            a2.resetHeight();
            entityRabbit.field_175535_bn = 10;
            entityRabbit.carrotTicks = 0;
            return;
        }
        super.handleStatusUpdate(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityRabbit a;
        void a2;
        void v0 = a2;
        super.readEntityFromNBT((NBTTagCompound)v0);
        a.setRabbitType(v0.getInteger("RabbitType"));
        a.field_175540_bm = nBTTagCompound.getInteger("MoreCarrotTicks");
    }

    public int getTotalArmorValue() {
        EntityRabbit a;
        if (a.getMoveTypeDuration() == 99) {
            return 8;
        }
        return super.getRevengeTimer();
    }

    private void func_175520_cs() {
        EntityRabbit a;
        ((EntityRabbit$RabbitJumpHelper)a.carrotTicks).func_180066_a(false);
    }

    public int getRabbitType() {
        EntityRabbit a;
        return a.moveType.func_180073_d();
    }

    public void updateMoveTypeDuration() {
        EntityRabbit a;
        int[] nArray = new int[1];
        nArray[0] = Block.getMetaFromState(Blocks.quartz_stairs.getStateById(7));
        a.worldObj.spawnParticle(EnumParticleTypes.ITEM_TAKE, a.bodyHelper + (double)(a.field_175535_bn.nextFloat() * a.currentMoveTypeDuration * 2.0f) - (double)a.currentMoveTypeDuration, a.entityLivingToAttack + 0.5 + (double)(a.field_175535_bn.nextFloat() * a.width), a.limbSwingAmount + (double)(a.field_175535_bn.nextFloat() * a.currentMoveTypeDuration * 2.0f) - (double)a.currentMoveTypeDuration, 0.0, 0.0, 0.0, nArray);
        a.field_175540_bm = 100;
    }

    public void setRabbitType(int a) {
        EntityRabbit a2;
        if (a == 99) {
            EntityRabbit entityRabbit = a2;
            EntityRabbit entityRabbit2 = a2;
            ((EntityAITasks)((Object)entityRabbit.field_175543_bt)).removeTask(entityRabbit2.aiAvoidWolves);
            ((EntityAITasks)((Object)entityRabbit.field_175543_bt)).addTask(4, new EntityRabbit$AIEvilAttack(a2));
            entityRabbit2.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, false, new Class[0]));
            EntityRabbit entityRabbit3 = a2;
            entityRabbit3.tasks.addTask(2, new EntityAINearestAttackableTarget((EntityCreature)a2, EntityPlayer.class, true));
            entityRabbit3.tasks.addTask(2, new EntityAINearestAttackableTarget((EntityCreature)a2, EntityWolf.class, true));
            if (!entityRabbit3.shouldSetPosAfterLoading()) {
                a2.setCustomNameTag(StatCollector.translateToLocal("entity.KillerBunny.name"));
            }
        }
        a2.dataWatcher.addObject(18, (byte)a);
    }

    @Override
    public boolean isBreedingItem(ItemStack a) {
        EntityRabbit a2;
        if (a != null && a2.isRabbitBreedingItem(a.getItem())) {
            return true;
        }
        return false;
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityRabbit a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeEntityToNBT(nBTTagCompound);
        nBTTagCompound.setInteger("RabbitType", a2.getMoveTypeDuration());
        nBTTagCompound.setInteger("MoreCarrotTicks", a2.field_175540_bm);
    }

    public static boolean access$000(EntityRabbit a) {
        return a.func_175523_cj();
    }

    private boolean func_175523_cj() {
        EntityRabbit a;
        if (a.field_175540_bm == 0) {
            return true;
        }
        return false;
    }

    public void setMoveType(EntityRabbit$EnumMoveType a) {
        a.moveType = a;
    }

    /*
     * WARNING - void declaration
     */
    private void calculateRotationYaw(double d, double d2) {
        void a;
        EntityRabbit a2;
        a2.prevDistanceWalkedModified = (float)(MathHelper.abs_max(d2 - a2.limbSwingAmount, (double)(a - a2.bodyHelper)) * 180.0 / Math.PI) - 90.0f;
    }

    /*
     * WARNING - void declaration
     */
    public void doMovementAction(EntityRabbit$EnumMoveType entityRabbit$EnumMoveType) {
        void a;
        EntityRabbit a2;
        EntityRabbit entityRabbit = a2;
        void v1 = a;
        a2.setJumping(true, (EntityRabbit$EnumMoveType)v1);
        entityRabbit.field_175535_bn = v1.getDuration();
        entityRabbit.carrotTicks = 0;
    }

    public void func_175517_cu() {
        EntityRabbit a;
        EntityRabbit entityRabbit = a;
        super.onLivingUpdate();
        if (entityRabbit.carrotTicks != a.field_175535_bn) {
            if (a.carrotTicks == 0 && !a.worldObj.scheduledUpdatesAreImmediate) {
                a.worldObj.setEntityState(a, (byte)1);
            }
            ++a.carrotTicks;
            return;
        }
        if (a.field_175535_bn != 0) {
            EntityRabbit entityRabbit2 = a;
            entityRabbit2.carrotTicks = 0;
            entityRabbit2.field_175535_bn = 0;
        }
    }

    @Override
    public void onLivingUpdate() {
        EntityRabbit a;
        EntityRabbit entityRabbit = a;
        super.updateEntityActionState();
        entityRabbit.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(10.0);
        entityRabbit.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.3f);
    }

    @Override
    public void applyEntityAttributes() {
        EntityRabbit a;
        a.entityDropItem(new ItemStack(Items.jungle_door, 1), 0.0f);
    }

    @Override
    public EntityRabbit createChild(EntityAgeable a) {
        EntityRabbit a2;
        EntityRabbit a3 = new EntityRabbit(a2.worldObj);
        if (a instanceof EntityRabbit) {
            a3.setRabbitType(a2.field_175535_bn.nextBoolean() ? a2.getMoveTypeDuration() : ((EntityRabbit)a).getMoveTypeDuration());
        }
        return a3;
    }

    public int getMoveTypeDuration() {
        EntityRabbit a;
        return a.dataWatcher.getWatchableObjectByte(18);
    }

    @Override
    public void addRandomDrop() {
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityRabbit a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        return super.attackEntityFrom(a, a2);
    }

    public boolean isCarrotEaten() {
        EntityRabbit a;
        return a.field_175537_bp;
    }

    @Override
    public String getHurtSound() {
        return "mob.rabbit.death";
    }

    @Override
    public String getDeathSound() {
        return "mob.rabbit.hurt";
    }

    @Override
    public float getJumpUpwardsMotion() {
        EntityRabbit a;
        if (a.growingAge.isUpdating() && a.growingAge.getZ() > a.entityLivingToAttack + 0.5) {
            return 0.5f;
        }
        return a.moveType.func_180074_b();
    }

    private void createEatingParticles() {
        EntityRabbit a;
        a.currentMoveTypeDuration = a.getRabbitType();
    }
}

