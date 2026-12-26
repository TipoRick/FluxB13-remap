/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.Random;
import java.util.UUID;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityBodyHelper;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityJumpHelper;
import net.minecraft.entity.ai.EntityLookHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntitySenses;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.BiomeGenBase;
import today.flux.misc.Class2573;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public abstract class EntityLiving
extends EntityLivingBase {
    private EntityLivingBase attackTarget;
    private Entity leashedToEntity;
    public final EntityAITasks tasks;
    private EntityBodyHelper bodyHelper;
    public PathNavigate navigator;
    private boolean canPickUpLoot;
    public BiomeGenBase biomeGenBase;
    public int livingSoundTime;
    private boolean persistenceRequired;
    private EntitySenses senses;
    private ItemStack[] equipment = new ItemStack[5];
    public final EntityAITasks targetTasks;
    public BlockPos blockPos;
    private NBTTagCompound leashNBTTag;
    public EntityJumpHelper jumpHelper;
    public EntityMoveHelper moveHelper;
    public int experienceValue;
    private EntityLookHelper lookHelper;
    public float[] equipmentDropChances;
    private boolean isLeashed;
    public int intValue;

    @Override
    public void dropFewItems(boolean a, int a2) {
        EntityLiving a3;
        Item a4 = a3.getDropItem();
        if (a4 != null) {
            int a5;
            int a6 = a3.persistenceRequired.nextInt(3);
            if (a2 > 0) {
                a6 += a3.persistenceRequired.nextInt(a2 + 1);
            }
            int n = a5 = 0;
            while (n < a6) {
                a3.dropItem(a4, 1);
                n = ++a5;
            }
        }
    }

    public void faceEntity(Entity a, float a2, float a3) {
        double d;
        Object object;
        EntityLiving a5;
        Entity entity = a;
        double a6 = entity.lastTickPosX - a5.bodyHelper;
        double a7 = entity.posZ - a5.limbSwingAmount;
        if (entity instanceof EntityLivingBase) {
            EntityLivingBase a8 = (EntityLivingBase)a;
            object = a8.entityLivingToAttack + (double)a8.getEyeHeight() - (a5.entityLivingToAttack + (double)a5.getEyeHeight());
            d = a6;
        } else {
            object = (a.getEntityBoundingBox().minZ + a.getEntityBoundingBox().minY) / 2.0 - (a5.entityLivingToAttack + (double)a5.getEyeHeight());
            d = a6;
        }
        double d2 = a7;
        double a9 = MathHelper.sqrt_double(d * a6 + d2 * d2);
        float a10 = (float)(MathHelper.abs_max(a7, a6) * 180.0 / Math.PI) - 90.0f;
        float a11 = (float)(-(MathHelper.abs_max((double)object, a9) * 180.0 / Math.PI));
        EntityLiving entityLiving = a5;
        entityLiving.blockPos = (BlockPos)entityLiving.updateRotation((float)entityLiving.blockPos, a11, a3);
        entityLiving.prevDistanceWalkedModified = entityLiving.updateRotation(entityLiving.prevDistanceWalkedModified, a10, a2);
    }

    public void setMoveForward(float a) {
        a.equipmentDropChances = (float[])a;
    }

    public int getTalkInterval() {
        EntityLiving a;
        if (a.getAttackTarget() == null) {
            return 3;
        }
        int a2 = (int)(a.getSoundPitch() - a.getAIMoveSpeed() * 0.33f);
        if ((a2 -= (3 - a.worldObj.getDifficulty().getDifficultyId()) * 4) < 0) {
            a2 = 0;
        }
        return a2 + 3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        int a2;
        int a3;
        EntityLiving a4;
        NBTTagCompound nBTTagCompound = a;
        super.readEntityFromNBT(nBTTagCompound);
        nBTTagCompound.setBoolean("CanPickUpLoot", a4.isServerWorld());
        nBTTagCompound.setBoolean("PersistenceRequired", a4.isLeashed);
        NBTTagList a5 = new NBTTagList();
        int n = a3 = 0;
        while (n < a4.equipment.length) {
            NBTTagCompound a6 = new NBTTagCompound();
            if (a4.equipment[a3] != null) {
                a4.equipment[a3].writeToNBT(a6);
            }
            a5.appendTag(a6);
            n = ++a3;
        }
        a.setTag("Equipment", a5);
        NBTTagList a22 = new NBTTagList();
        int n2 = a2 = 0;
        while (n2 < a4.equipmentDropChances.length) {
            a22.appendTag(new NBTTagFloat(a4.equipmentDropChances[a2++]));
            n2 = a2;
        }
        a.setTag("DropChances", a22);
        a.setBoolean("Leashed", a4.persistenceRequired);
        if (a4.leashedToEntity != null) {
            NBTTagCompound nBTTagCompound2;
            NBTTagCompound a7 = new NBTTagCompound();
            if (a4.leashedToEntity instanceof EntityLivingBase) {
                nBTTagCompound2 = a;
                NBTTagCompound nBTTagCompound3 = a7;
                nBTTagCompound3.setLong("UUIDMost", a4.leashedToEntity.getUniqueID().getMostSignificantBits());
                nBTTagCompound3.setLong("UUIDLeast", a4.leashedToEntity.getUniqueID().getLeastSignificantBits());
            } else {
                if (a4.leashedToEntity instanceof EntityHanging) {
                    void a8;
                    BlockPos blockPos = ((EntityHanging)a4.leashedToEntity).getHangingPosition();
                    NBTTagCompound nBTTagCompound4 = a7;
                    a7.setInteger("X", a8.getY());
                    nBTTagCompound4.setInteger("Y", a8.getX());
                    nBTTagCompound4.setInteger("Z", a8.getZ());
                }
                nBTTagCompound2 = a;
            }
            nBTTagCompound2.setTag("Leash", a7);
        }
        if (a4.canBeSteered()) {
            a.setBoolean("NoAI", a4.canBeSteered());
        }
    }

    @Override
    public void applyEntityAttributes() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setAIMoveSpeed(float f) {
        void a;
        EntityLiving a2;
        EntityLiving entityLiving = a2;
        super.func_181013_g((float)a);
        entityLiving.setMoveForward(f);
    }

    public EntityLivingBase getAttackTarget() {
        EntityLiving a;
        return a.attackTarget;
    }

    @Override
    public ItemStack[] getInventory() {
        EntityLiving a;
        return a.equipment;
    }

    /*
     * WARNING - void declaration
     */
    public void setLeashedToEntity(Entity entity, boolean bl) {
        void a;
        EntityLiving a2;
        a2.persistenceRequired = true;
        a2.leashedToEntity = entity;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && a != false && a2.worldObj instanceof WorldServer) {
            EntityLiving entityLiving = a2;
            ((WorldServer)a2.worldObj).getEntityTracker().sendToAllTrackingEntity(a2, new S1BPacketEntityAttach(1, entityLiving, entityLiving.leashedToEntity));
        }
    }

    public void setEquipmentDropChance(int a, float a2) {
        a.equipmentDropChances[a] = a2;
    }

    private float updateRotation(float a, float a2, float a3) {
        float f;
        float a4 = MathHelper.sin(a2 - a);
        if (f > a3) {
            a4 = a3;
        }
        if (a4 < -a3) {
            a4 = -a3;
        }
        return a + a4;
    }

    public int getVerticalFaceSpeed() {
        return 4;
    }

    public void eatGrassBonus() {
        EntityLiving a;
        String a2 = a.getLivingSound();
        if (a2 != null) {
            EntityLiving entityLiving = a;
            entityLiving.playSound(a2, a.getRotationYawHead(), entityLiving.getMaxHealth());
        }
    }

    public boolean canDespawn() {
        EntityLiving a;
        if (a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox(), a)) {
            EntityLiving entityLiving = a;
            if (a.worldObj.getEntitiesWithinAABBExcludingEntity(entityLiving, entityLiving.getEntityBoundingBox()).isEmpty() && !a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox())) {
                return true;
            }
        }
        return false;
    }

    public void setEquipmentBasedOnDifficulty(DifficultyInstance a) {
        EntityLiving a2;
        if (a2.persistenceRequired.nextFloat() < 0.15f * a.getAdditionalDifficulty()) {
            int a3;
            float a4;
            EntityLiving entityLiving = a2;
            int a5 = entityLiving.persistenceRequired.nextInt(2);
            float f = a4 = entityLiving.worldObj.getDifficulty() == EnumDifficulty.HARD ? 0.1f : 0.25f;
            if (a2.persistenceRequired.nextFloat() < 0.095f) {
                ++a5;
            }
            if (a2.persistenceRequired.nextFloat() < 0.095f) {
                ++a5;
            }
            if (a2.persistenceRequired.nextFloat() < 0.095f) {
                ++a5;
            }
            int n = a3 = 3;
            while (n >= 0) {
                ItemStack a6 = a2.getCurrentArmor(a3);
                if (a3 < 3 && a2.persistenceRequired.nextFloat() < a4) {
                    return;
                }
                if (a6 == null) {
                    Item a7 = EntityLiving.getArmorItemForSlot(a3 + 1, a5);
                    if (a7 != null) {
                        ItemStack itemStack;
                        itemStack.setItem(a7);
                        a2.setCurrentItemOrArmor(a3 + 1, itemStack);
                    }
                }
                n = --a3;
            }
        }
    }

    public boolean canAttackClass(Class a) {
        if (a != EntityGhast.class) {
            return true;
        }
        return false;
    }

    public void setCanPickUpLoot(boolean a) {
        EntityLiving a2;
        a2.dataWatcher.addObject(15, (byte)(a ? 1 : 0));
    }

    public void setNoAI(boolean a) {
        a.canPickUpLoot = a;
    }

    public Item getDropItem() {
        return null;
    }

    public EntityLookHelper getLookHelper() {
        EntityLiving a;
        return a.lookHelper;
    }

    @Override
    public float func_110146_f(float f, float f2) {
        EntityLiving a;
        a.bodyHelper.updateRenderAngles();
        return f2;
    }

    public EntityMoveHelper getMoveHelper() {
        EntityLiving a;
        return a.moveHelper;
    }

    public boolean func_175448_a(ItemStack a) {
        return true;
    }

    @Override
    public void entityInit() {
    }

    private void playLivingSound() {
        EntityLiving a;
        EntityLiving entityLiving = a;
        ++entityLiving.deathTime;
        if (entityLiving instanceof EntityMob && a.getBrightness(1.0f) > 0.5f) {
            a.deathTime += 2;
        }
        a.recreateLeash();
    }

    @Override
    public final void onEntityUpdate() {
        EntityLiving a;
        EntityLiving entityLiving = a;
        ++entityLiving.deathTime;
        entityLiving.worldObj.theProfiler.endStartSection("checkDespawn");
        entityLiving.recreateLeash();
        entityLiving.worldObj.theProfiler.<clinit>();
        entityLiving.worldObj.theProfiler.endStartSection("sensing");
        entityLiving.senses.clearSensingCache();
        entityLiving.worldObj.theProfiler.<clinit>();
        entityLiving.worldObj.theProfiler.endStartSection("targetSelector");
        entityLiving.tasks.onUpdateTasks();
        entityLiving.worldObj.theProfiler.<clinit>();
        entityLiving.worldObj.theProfiler.endStartSection("goalSelector");
        entityLiving.targetTasks.onUpdateTasks();
        entityLiving.worldObj.theProfiler.<clinit>();
        entityLiving.worldObj.theProfiler.endStartSection("navigation");
        entityLiving.navigator.removeSunnyPath();
        entityLiving.worldObj.theProfiler.<clinit>();
        entityLiving.worldObj.theProfiler.endStartSection("mob tick");
        entityLiving.entityInit();
        entityLiving.worldObj.theProfiler.<clinit>();
        entityLiving.worldObj.theProfiler.endStartSection("controls");
        entityLiving.worldObj.theProfiler.endStartSection("move");
        entityLiving.moveHelper.onUpdateMoveHelper();
        entityLiving.worldObj.theProfiler.startSection("look");
        entityLiving.lookHelper.onUpdateLook();
        entityLiving.worldObj.theProfiler.startSection("jump");
        entityLiving.jumpHelper.setJumping();
        entityLiving.worldObj.theProfiler.<clinit>();
        entityLiving.worldObj.theProfiler.<clinit>();
    }

    public String getLivingSound() {
        return null;
    }

    public Entity getLeashedToEntity() {
        EntityLiving a;
        return a.leashedToEntity;
    }

    /*
     * WARNING - void declaration
     */
    public EntityLiving(World world) {
        super((World)a2);
        int a;
        void a2;
        EntityLiving a3;
        EntityLiving entityLiving = a3;
        EntityLiving entityLiving2 = a3;
        entityLiving2.equipmentDropChances = new float[5];
        entityLiving2.experienceValue = 0;
        entityLiving.biomeGenBase = null;
        entityLiving.blockPos = null;
        EntityLiving entityLiving3 = a3;
        entityLiving.targetTasks = new EntityAITasks(a2 != null && a2.theProfiler != null ? a2.theProfiler : null);
        EntityLiving entityLiving4 = a3;
        entityLiving4.tasks = new EntityAITasks(a2 != null && a2.theProfiler != null ? a2.theProfiler : null);
        EntityLiving entityLiving5 = a3;
        entityLiving5.lookHelper = new EntityLookHelper(a3);
        EntityLiving entityLiving6 = a3;
        entityLiving5.moveHelper = new EntityMoveHelper(a3);
        EntityLiving entityLiving7 = a3;
        a3.jumpHelper = new EntityJumpHelper(a3);
        EntityLiving entityLiving8 = a3;
        a3.bodyHelper = new EntityBodyHelper(a3);
        a3.navigator = a3.getNewNavigator((World)a2);
        EntityLiving entityLiving9 = a3;
        a3.senses = new EntitySenses(a3);
        int n = a = 0;
        while (n < a3.equipmentDropChances.length) {
            a3.equipmentDropChances[a++] = 0.085f;
            n = a;
        }
        UUID a22 = a3.getUniqueID();
        a3.experienceValue = (int)(a22.getLeastSignificantBits() & Integer.MAX_VALUE);
    }

    public boolean getCanSpawnHere() {
        int a;
        EntityLiving a2;
        if (a2.targetTasks != false) {
            return false;
        }
        Class2573 a3 = new Class2573(0, 0, 0);
        int n = a = 0;
        while (true) {
            if (n >= 8) break;
            EntityLiving entityLiving = a2;
            reference var3_3 = a2.bodyHelper + (double)(((float)((a >> 0) % 2) - 0.5f) * a2.senses * 0.8f);
            double a5 = entityLiving.entityLivingToAttack + (double)(((float)((a >> 1) % 2) - 0.5f) * 0.1f);
            double a6 = entityLiving.limbSwingAmount + (double)(((float)((a >> 2) % 2) - 0.5f) * a2.senses * 0.8f);
            a3.method2944((double)var3_3, a5 + (double)a2.getEyeHeight(), a6);
            if (entityLiving.worldObj.getBlockState(a3).getBlock().canSilkHarvest()) {
                return true;
            }
            n = ++a;
        }
        return false;
    }

    public EntityJumpHelper getJumpHelper() {
        EntityLiving a;
        return a.jumpHelper;
    }

    public boolean isNotColliding() {
        return true;
    }

    @Override
    public int getExperiencePoints(EntityPlayer a) {
        EntityLiving a2;
        if (a2.livingSoundTime > 0) {
            int a3;
            EntityLiving entityLiving = a2;
            int a4 = entityLiving.livingSoundTime;
            ItemStack[] a5 = entityLiving.getInventory();
            int n = a3 = 0;
            while (n < a5.length) {
                if (a5[a3] != null && a2.equipmentDropChances[a3] <= 1.0f) {
                    a4 += 1 + a2.persistenceRequired.nextInt(3);
                }
                n = ++a3;
            }
            return a4;
        }
        return a2.livingSoundTime;
    }

    @Override
    public ItemStack getEquipmentInSlot(int a) {
        EntityLiving a2;
        return a2.equipment[a];
    }

    /*
     * Handled duff style switch with additional control
     * Enabled aggressive block sorting
     */
    public static Item getArmorItemForSlot(int a, int a2) {
        int n = 0;
        block6: do {
            switch (n == 0 ? a : n) {
                case 4: {
                    if (a2 == 0) {
                        return Items.iron_helmet;
                    }
                }
                if (a2 == 1) {
                    return Items.golden_leggings;
                }
                if (a2 == 2) {
                    return Items.diamond_leggings;
                }
                if (a2 == 3) {
                    return Items.golden_chestplate;
                }
                n = 3;
                if (a2 != 4) continue block6;
                return Items.diamond_boots;
                case 3: {
                    if (a2 == 0) {
                        return Items.iron_leggings;
                    }
                }
                if (a2 == 1) {
                    return Items.golden_boots;
                }
                if (a2 == 2) {
                    return Items.chainmail_chestplate;
                }
                if (a2 == 3) {
                    return Items.leather_chestplate;
                }
                n = 2;
                if (a2 != 4) continue block6;
                return Items.diamond_helmet;
                case 2: {
                    if (a2 == 0) {
                        return Items.leather_leggings;
                    }
                }
                if (a2 == 1) {
                    return Items.chainmail_boots;
                }
                if (a2 == 2) {
                    return Items.iron_chestplate;
                }
                if (a2 == 3) {
                    return Items.leather_helmet;
                }
                n = 1;
                if (a2 != 4) continue block6;
                return Items.iron_boots;
                case 1: {
                    if (a2 != 0) break;
                    return Items.golden_helmet;
                }
                default: {
                    return null;
                }
            }
            break;
        } while (true);
        if (a2 == 1) {
            return Items.chainmail_leggings;
        }
        if (a2 == 2) {
            return Items.chainmail_helmet;
        }
        if (a2 == 3) {
            return Items.leather_boots;
        }
        if (a2 == 4) {
            return Items.diamond_chestplate;
        }
        return null;
    }

    public void spawnExplosionParticle() {
        EntityLiving a;
        EntityLiving entityLiving = a;
        super.onUpdate();
        entityLiving.dataWatcher.updateObject(15, (byte)0);
    }

    public int getMaxSpawnedInChunk() {
        return 80;
    }

    @Override
    public final boolean interactFirst(EntityPlayer a) {
        EntityLiving a2;
        if (a2.allowLeashing() && a2.getLeashedToEntity() == a) {
            a2.clearLeashed(true, !a.capabilities.isCreativeMode);
            return true;
        }
        ItemStack a3 = a.inventory.getItemStack();
        if (a3 != null && a3.getItem() == Items.dye && a2.isAIDisabled()) {
            if (!(a2 instanceof EntityTameable) || !((EntityTameable)a2).isTamed()) {
                a2.setLeashedToEntity(a, true);
                --a3.itemDamage;
                return 1 != 0;
            }
            if (((EntityTameable)a2).isOnSameTeam(a)) {
                a2.setLeashedToEntity(a, true);
                --a3.itemDamage;
                return 1 != 0;
            }
        }
        if (a2.interact(a)) {
            return true;
        }
        return super.interactFirst(a);
    }

    public boolean canBeSteered() {
        EntityLiving a;
        if (a.dataWatcher.getWatchableObjectByte(15) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public void onUpdate() {
        EntityLiving a;
        if (a.leashNBTTag != null) {
            a.updateAITasks();
        }
        if (a.persistenceRequired) {
            if (!a.isPlayerSleeping()) {
                a.clearLeashed(true, true);
            }
            if (a.leashedToEntity == null || a.leashedToEntity.addedToChunk) {
                a.clearLeashed(true, true);
            }
        }
    }

    @Override
    public void onLivingUpdate() {
        EntityLiving a;
        if (SystemInfo.method2577() && a.method2866()) {
            a.playLivingSound();
            return;
        }
        EntityLiving entityLiving = a;
        super.onKillCommand();
        if (!entityLiving.worldObj.scheduledUpdatesAreImmediate) {
            a.onUpdate();
        }
    }

    public void despawnEntity() {
        a.isLeashed = true;
    }

    public void clearLeashed(boolean a, boolean a2) {
        EntityLiving a3;
        if (a3.persistenceRequired) {
            a3.persistenceRequired = false;
            a3.leashedToEntity = null;
            if (!a3.worldObj.scheduledUpdatesAreImmediate && a2) {
                a3.dropItem(Items.dye, 1);
            }
            if (!a3.worldObj.scheduledUpdatesAreImmediate && a && a3.worldObj instanceof WorldServer) {
                ((WorldServer)a3.worldObj).getEntityTracker().sendToAllTrackingEntity(a3, new S1BPacketEntityAttach(1, a3, null));
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int getArmorPosition(ItemStack a) {
        if (a.getItem() != Item.getItemFromBlock(Blocks.sandstone) && a.getItem() != Items.record_strad) {
            if (a.getItem() instanceof ItemArmor) {
                switch (((ItemArmor)a.getItem()).renderIndex) {
                    case 0: {
                        return 4;
                    }
                    case 1: {
                        return 3;
                    }
                    case 2: {
                        return 2;
                    }
                    case 3: {
                        return 1;
                    }
                }
            }
            return 0;
        }
        return 4;
    }

    @Override
    public ItemStack getHeldItem() {
        EntityLiving a;
        return a.equipment[0];
    }

    @Override
    public void updateEntityActionState() {
        EntityLiving a;
        EntityLiving entityLiving = a;
        super.handleJumpLava();
        entityLiving.getAttributeMap().registerAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(16.0);
    }

    public EntitySenses getEntitySenses() {
        EntityLiving a;
        return a.senses;
    }

    public boolean canPickUpLoot() {
        EntityLiving a;
        return a.isLeashed;
    }

    /*
     * WARNING - void declaration
     */
    public void setEnchantmentBasedOnDifficulty(DifficultyInstance difficultyInstance) {
        int a;
        EntityLiving a2;
        void a3;
        float a4 = a3.getAdditionalDifficulty();
        if (this.getHeldItem() != null && a2.persistenceRequired.nextFloat() < 0.25f * a4) {
            EnchantmentHelper.addRandomEnchantment((Random)a2.persistenceRequired, a2.getHeldItem(), (int)(5.0f + a4 * (float)a2.persistenceRequired.nextInt(18)));
        }
        int n = a = 0;
        while (true) {
            if (n >= 4) break;
            ItemStack a5 = a2.getCurrentArmor(a);
            if (a5 != null && a2.persistenceRequired.nextFloat() < 0.5f * a4) {
                EnchantmentHelper.addRandomEnchantment((Random)a2.persistenceRequired, a5, (int)(5.0f + a4 * (float)a2.persistenceRequired.nextInt(18)));
            }
            n = ++a;
        }
    }

    /*
     * Unable to fully structure code
     */
    private void updateAITasks() {
        block4: {
            if (!a.persistenceRequired || a.leashNBTTag == null) ** GOTO lbl30
            if (!a.leashNBTTag.hasKey("UUIDMost", 4)) break block4;
            if (!a.leashNBTTag.hasKey("UUIDLeast", 4)) break block4;
            a = new UUID(a.leashNBTTag.getLong("UUIDMost"), a.leashNBTTag.getLong("UUIDLeast"));
            for (EntityLivingBase a : a.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, a.getEntityBoundingBox().offset(10.0, 10.0, 10.0))) {
                if (!a.getUniqueID().equals(a)) continue;
                a.leashedToEntity = a;
                ** GOTO lbl30
            }
            ** GOTO lbl30
        }
        if (!a.leashNBTTag.hasKey("X", 99)) ** GOTO lbl-1000
        if (!a.leashNBTTag.hasKey("Y", 99)) ** GOTO lbl-1000
        if (a.leashNBTTag.hasKey("Z", 99)) {
            a = new BlockPos(a.leashNBTTag.getInteger("X"), a.leashNBTTag.getInteger("Y"), a.leashNBTTag.getInteger("Z"));
            a = EntityLeashKnot.getKnotForPosition(a.worldObj, a);
            if (a == null) {
                a = EntityLeashKnot.createKnot(a.worldObj, a);
            }
            v0 = a;
            a.leashedToEntity = a;
        } else lbl-1000:
        // 3 sources

        {
            a.clearLeashed(false, true);
lbl30:
            // 4 sources

            v0 = a;
        }
        v0.leashNBTTag = null;
    }

    @Override
    public int getMaxFallHeight() {
        return 40;
    }

    public PathNavigate getNewNavigator(World a) {
        EntityLiving a2;
        return new PathNavigateGround(a2, a);
    }

    public PathNavigate getNavigator() {
        EntityLiving a;
        return a.navigator;
    }

    @Override
    public void dropEquipment(boolean a, int a2) {
        EntityLiving a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.getInventory().length) {
            EntityLiving entityLiving = a3;
            ItemStack a5 = entityLiving.getEquipmentInSlot(a4);
            boolean a6 = entityLiving.equipmentDropChances[a4] > 1.0f;
            if (a5 != null && (a || a6) && a3.persistenceRequired.nextFloat() - (float)a2 * 0.01f < a3.equipmentDropChances[a4]) {
                if (!a6 && a5.isItemStackDamageable()) {
                    ItemStack itemStack = a5;
                    int a7 = Math.max(itemStack.getItemDamage() - 25, 1);
                    EntityLiving entityLiving2 = a3;
                    int a8 = itemStack.getItemDamage() - entityLiving2.persistenceRequired.nextInt(entityLiving2.persistenceRequired.nextInt(a7) + 1);
                    if (a8 > a7) {
                        a8 = a7;
                    }
                    if (a8 < 1) {
                        a8 = 1;
                    }
                    a5.setItemDamage(a8);
                }
                a3.entityDropItem(a5, 0.0f);
            }
            n = ++a4;
        }
    }

    public void setAttackTarget(EntityLivingBase a) {
        EntityLiving a2;
        a2.attackTarget = a;
        Object[] objectArray = new Object[2];
        objectArray[0] = a2;
        objectArray[1] = a;
        ReflectionUtil.method2660(ReflectionUtil.class7087, objectArray);
    }

    public boolean isNoDespawnRequired() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        int a;
        NBTTagList a2;
        EntityLiving a3;
        void a4;
        void v0 = a4;
        super.writeEntityToNBT((NBTTagCompound)v0);
        if (v0.hasKey("CanPickUpLoot", 1)) {
            a3.setNoAI(a4.getBoolean("CanPickUpLoot"));
        }
        a3.isLeashed = a4.getBoolean("PersistenceRequired");
        if (a4.hasKey("Equipment", 9)) {
            a2 = a4.getTagList("Equipment", 10);
            int n = a = 0;
            while (n < a3.equipment.length) {
                int n2 = a++;
                a3.equipment[n2] = ItemStack.loadItemStackFromNBT(a2.getCompoundTagAt(n2));
                n = a;
            }
        }
        if (a4.hasKey("DropChances", 9)) {
            a2 = a4.getTagList("DropChances", 5);
            int n = a = 0;
            while (n < a2.getTagType()) {
                int n3 = a++;
                a3.equipmentDropChances[n3] = a2.getFloatAt(n3);
                n = a;
            }
        }
        a3.persistenceRequired = a4.getBoolean("Leashed");
        if (a3.persistenceRequired) {
            if (a4.hasKey("Leash", 10)) {
                a3.leashNBTTag = a4.getCompoundTag("Leash");
            }
        }
        a3.setCanPickUpLoot(a4.getBoolean("NoAI"));
    }

    @Override
    public boolean replaceItemInInventory(int a, ItemStack a2) {
        block7: {
            EntityLiving a3;
            int a4;
            block6: {
                ItemStack itemStack;
                if (a == 99) {
                    a4 = 0;
                    itemStack = a2;
                } else {
                    a4 = a - 100 + 1;
                    if (a4 < 0 || a4 >= a3.equipment.length) {
                        return false;
                    }
                    itemStack = a2;
                }
                if (itemStack == null || EntityLiving.getArmorPosition(a2) == a4) break block6;
                if (a4 != 4 || !(a2.getItem() instanceof ItemBlock)) break block7;
            }
            a3.setCurrentItemOrArmor(a4, a2);
            return true;
        }
        return false;
    }

    public boolean allowLeashing() {
        EntityLiving a;
        return a.persistenceRequired;
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityLiving a2;
        if (a == 20) {
            a2.method2867();
            return;
        }
        super.handleStatusUpdate(a);
    }

    public boolean interact(EntityPlayer a) {
        return false;
    }

    public boolean getLeashed() {
        return true;
    }

    /*
     * Unable to fully structure code
     */
    public void updateEquipmentIfNeeded(EntityItem a) {
        block7: {
            block10: {
                block8: {
                    block11: {
                        block9: {
                            a = a.getEntityItem();
                            a = EntityLiving.getArmorPosition(a);
                            if (a <= -1) break block7;
                            a = true;
                            a = a.getEquipmentInSlot(a);
                            if (a == null) ** GOTO lbl38
                            if (a != 0) break block8;
                            if (!(a.getItem() instanceof ItemSword) || a.getItem() instanceof ItemSword) break block9;
                            v0 = a = true;
                            break block10;
                        }
                        if (!(a.getItem() instanceof ItemSword) || !(a.getItem() instanceof ItemSword)) break block11;
                        a = (ItemSword)a.getItem();
                        a = (ItemSword)a.getItem();
                        a = a.method1825() != a.method1825() ? a.method1825() > a.method1825() : a.getMetadata() > a.getMetadata() || a.isItemEnchantable() && !a.isItemEnchantable();
                        ** GOTO lbl38
                    }
                    v0 = a.getItem() instanceof ItemBow && a.getItem() instanceof ItemBow ? (a = a.isItemEnchantable() && !a.isItemEnchantable()) : (a = false);
                    break block10;
                }
                if (a.getItem() instanceof ItemArmor && !(a.getItem() instanceof ItemArmor)) {
                    v0 = a = true;
                } else {
                    if (a.getItem() instanceof ItemArmor && a.getItem() instanceof ItemArmor) {
                        a = (ItemArmor)a.getItem();
                        a = (ItemArmor)a.getItem();
                        a = a.damageReduceAmount != a.damageReduceAmount ? a.damageReduceAmount > a.damageReduceAmount : a.getMetadata() > a.getMetadata() || a.isItemEnchantable() && !a.isItemEnchantable();
                    } else {
                        a = false;
                    }
lbl38:
                    // 4 sources

                    v0 = a;
                }
            }
            if (v0 && a.func_175448_a(a)) {
                if (a != null && a.persistenceRequired.nextFloat() - 0.1f < a.equipmentDropChances[a]) {
                    a.entityDropItem(a, 0.0f);
                }
                if (a.getItem() == Items.blaze_powder && a.getName() != null && (a = a.worldObj.getPlayerEntityByName(a.getName())) != null) {
                    a.triggerAchievement(AchievementList.snipeSkeleton);
                }
                v1 = a;
                v1.setCurrentItemOrArmor(a, a);
                v1.equipmentDropChances[a] = 2.0f;
                v1.isLeashed = 1;
                a.onItemPickup(a, 1);
                a.preparePlayerToSpawn();
            }
        }
    }

    public void enablePersistence() {
        EntityLiving a;
        EntityLiving entityLiving = a;
        super.updateEntityActionState();
        entityLiving.worldObj.theProfiler.endStartSection("looting");
        if (!entityLiving.worldObj.scheduledUpdatesAreImmediate && a.isServerWorld() && !a.isSwingInProgress && a.worldObj.getGameRules().getBoolean("mobGriefing")) {
            for (EntityItem a2 : a.worldObj.getEntitiesWithinAABB(EntityItem.class, a.getEntityBoundingBox().offset(1.0, 0.0, 1.0))) {
                if (a2.addedToChunk || a2.getEntityItem() == null || a2.canAttackWithItem()) continue;
                a.updateEquipmentIfNeeded(a2);
            }
        }
        a.worldObj.theProfiler.<clinit>();
    }

    @Override
    public boolean isServerWorld() {
        EntityLiving a;
        return a.canPickUpLoot;
    }

    public boolean isAIDisabled() {
        EntityLiving a;
        if (!a.allowLeashing() && !(a instanceof IMob)) {
            return true;
        }
        return false;
    }

    public void updateLeashedState() {
        EntityLiving a;
        EntityLiving entityLiving = a;
        super.resetPotionEffectMetadata();
        entityLiving.worldObj.theProfiler.endStartSection("mobBaseTick");
        if (entityLiving.isPlayerSleeping()) {
            int n = a.intValue;
            a.intValue = n + 1;
            if (a.persistenceRequired.nextInt(1000) < n) {
                EntityLiving entityLiving2 = a;
                entityLiving2.intValue = -entityLiving2.getMaxSpawnedInChunk();
                entityLiving2.eatGrassBonus();
            }
        }
        a.worldObj.theProfiler.<clinit>();
    }

    private boolean method2866() {
        EntityLiving a;
        if (a.isChild()) {
            return false;
        }
        if (a.isLeashed > 0) {
            return false;
        }
        if (a.chunkCoordY < 20) {
            return false;
        }
        World a2 = a.getEntityWorld();
        if (a2 == null) {
            return false;
        }
        if (a2.unloadedEntityList.size() != 1) {
            return false;
        }
        Entity a3 = (Entity)a2.unloadedEntityList.get(0);
        EntityLiving entityLiving = a;
        double a4 = Math.abs((double)(entityLiving.bodyHelper - a3.lastTickPosX)) - 16.0;
        double a5 = Math.abs(entityLiving.limbSwingAmount - a3.posZ) - 16.0;
        double d = a4;
        double d2 = a5;
        if (!entityLiving.isInRangeToRenderDist(d * d + d2 * d2)) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack getCurrentArmor(int a) {
        EntityLiving a2;
        return a2.equipment[a + 1];
    }

    public void recreateLeash() {
        EntityPlayer a;
        EntityLiving a2;
        Object a3 = null;
        Object a4 = ReflectionUtil.method2662(ReflectionUtil.class49110);
        Object a5 = ReflectionUtil.method2662(ReflectionUtil.class4917);
        if (a2.isLeashed) {
            a2.deathTime = 0;
            return;
        }
        if ((a2.deathTime & 0x1F) == 31) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            a3 = ReflectionUtil.method2655(ReflectionUtil.class70811, objectArray);
            if (a3 != a4) {
                if (a3 == a5) {
                    a2.deathTime = 0;
                    return;
                }
                a2.preparePlayerToSpawn();
                return;
            }
        }
        if ((a = a2.worldObj.getClosestPlayerToEntity(a2, -1.0)) != null) {
            EntityPlayer entityPlayer = a;
            double a6 = entityPlayer.movedDistance - a2.bodyHelper;
            float a7 = entityPlayer.renderOffsetY - a2.entityLivingToAttack;
            EntityLiving entityLiving = a2;
            double a8 = entityPlayer.limbSwingAmount - entityLiving.limbSwingAmount;
            double d = a6;
            float f = a7;
            double d2 = a8;
            double a9 = d * d + f * f + d2 * d2;
            if (entityLiving.isNotColliding() && a9 > 16384.0) {
                a2.preparePlayerToSpawn();
            }
            if (a2.deathTime > 600) {
                if (a2.persistenceRequired.nextInt(800) == 0 && a9 > 1024.0 && a2.isNotColliding()) {
                    a2.preparePlayerToSpawn();
                    return;
                }
            }
            if (a9 < 1024.0) {
                a2.deathTime = 0;
            }
        }
    }

    @Override
    public void setCurrentItemOrArmor(int a, ItemStack a2) {
        a.equipment[a] = a2;
    }

    public void method2867() {
        EntityLiving a;
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            int a2;
            int n = a2 = 0;
            while (true) {
                if (n < 20) {
                    EntityLiving entityLiving = a;
                    double a3 = entityLiving.persistenceRequired.nextGaussian() * 0.02;
                    double a4 = entityLiving.persistenceRequired.nextGaussian() * 0.02;
                    double a5 = entityLiving.persistenceRequired.nextGaussian() * 0.02;
                    double a6 = 10.0;
                    entityLiving.worldObj.spawnParticle(EnumParticleTypes.VILLAGER_ANGRY, (double)(a.bodyHelper + (double)(a.persistenceRequired.nextFloat() * a.senses * 2.0f) - (double)a.senses - a3 * a6), a.entityLivingToAttack + (double)(a.persistenceRequired.nextFloat() * a.width) - a4 * a6, a.limbSwingAmount + (double)(a.persistenceRequired.nextFloat() * a.senses * 2.0f) - (double)a.senses - a5 * a6, a3, a4, a5, new int[0]);
                    n = ++a2;
                    continue;
                }
                break;
            }
        } else {
            a.worldObj.setEntityState(a, (byte)20);
        }
    }

    public IAnimals method2868(DifficultyInstance difficultyInstance, IAnimals iAnimals) {
        EntityLiving a;
        a.getEntityAttribute(SharedMonsterAttributes.maxHealth).removeModifier(new AttributeModifier("Random spawn bonus", a.persistenceRequired.nextGaussian() * 0.05, 1));
        return iAnimals;
    }

    public float getRenderSizeModifier() {
        return 1.0f;
    }

    public boolean method2869() {
        EntityLiving a;
        if (super.canBePushed() && !a.canBeSteered()) {
            return true;
        }
        return false;
    }
}

