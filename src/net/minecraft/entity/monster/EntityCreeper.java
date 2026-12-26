/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAICreeperSwell;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityCreeper
extends EntityMob {
    private int lastActiveTime;
    private int timeSinceIgnited;
    private int fuseTime;
    private int explosionRadius;
    private int field_175494_bm;

    @Override
    public void fall(float a, float a2) {
        EntityCreeper a3;
        EntityCreeper entityCreeper = a3;
        super.moveEntityWithHeading(a, a2);
        entityCreeper.explosionRadius = (int)((float)entityCreeper.explosionRadius + a * 1.5f);
        if (entityCreeper.explosionRadius > a3.timeSinceIgnited - 5) {
            a3.explosionRadius = a3.timeSinceIgnited - 5;
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        EntityCreeper a2;
        EntityCreeper entityCreeper = a2;
        super.readEntityFromNBT(a);
        entityCreeper.dataWatcher.addObject(17, (byte)(a.getBoolean("powered") ? 1 : 0));
        if (a.hasKey("Fuse", 99)) {
            a2.timeSinceIgnited = a.getShort("Fuse");
        }
        if (a.hasKey("ExplosionRadius", 99)) {
            a2.field_175494_bm = a.getByte("ExplosionRadius");
        }
        if (a.getBoolean("ignited")) {
            a2.applyEntityAttributes();
        }
    }

    public boolean getPowered() {
        EntityCreeper a;
        if (a.lastActiveTime < 1 && a.worldObj.getGameRules().getBoolean("doMobLoot")) {
            return true;
        }
        return false;
    }

    public void setCreeperState(int a) {
        EntityCreeper a2;
        a2.dataWatcher.addObject(16, (byte)a);
    }

    @Override
    public int getMaxFallHeight() {
        EntityCreeper a;
        return a.dataWatcher.getWatchableObjectByte(16);
    }

    public boolean hasIgnited() {
        EntityCreeper a;
        if (a.dataWatcher.getWatchableObjectByte(17) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public Item getDropItem() {
        return Items.speckled_melon;
    }

    public int getCreeperState() {
        EntityCreeper a;
        if (a.getAttackTarget() == null) {
            return 3;
        }
        return 3 + (int)(a.getSoundPitch() - 1.0f);
    }

    @Override
    public void applyEntityAttributes() {
        EntityCreeper a;
        a.dataWatcher.addObject(18, (byte)1);
    }

    @Override
    public boolean attackEntityAsMob(Entity a) {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onDeath(DamageSource a) {
        EntityCreeper a2;
        DamageSource damageSource = a;
        super.onDeath(damageSource);
        if (damageSource.getSourceOfDamage() instanceof EntitySkeleton) {
            void a3;
            int a4 = Item.getIdFromItem(Items.diamond_horse_armor);
            int n = Item.getIdFromItem(Items.cooked_fish);
            int n2 = a4;
            int a5 = n2 + a2.persistenceRequired.nextInt((int)(a3 - n2 + true));
            a2.dropItem(Item.getItemById(a5), 1);
            return;
        }
        if (a.getSourceOfDamage() instanceof EntityCreeper && a.getSourceOfDamage() != a2 && ((EntityCreeper)a.getSourceOfDamage()).hasIgnited() && ((EntityCreeper)a.getSourceOfDamage()).getPowered()) {
            ((EntityCreeper)a.getSourceOfDamage()).onUpdate();
            a2.entityDropItem(new ItemStack(Items.record_strad, 1, 4), 0.0f);
        }
    }

    public float getCreeperFlashIntensity(float a) {
        EntityCreeper a2;
        EntityCreeper entityCreeper = a2;
        return ((float)a2.fuseTime + (float)(entityCreeper.explosionRadius - entityCreeper.fuseTime) * a) / (float)(a2.timeSinceIgnited - 2);
    }

    @Override
    public boolean interact(EntityPlayer a) {
        EntityCreeper a2;
        ItemStack a3 = a.inventory.getItemStack();
        if (a3 != null && a3.getItem() == Items.fireworks) {
            EntityCreeper entityCreeper = a2;
            a2.worldObj.playSoundEffect(entityCreeper.bodyHelper + 0.5, a2.entityLivingToAttack + 0.5, a2.limbSwingAmount + 0.5, "fire.ignite", 1.0f, a2.persistenceRequired.nextFloat() * 0.4f + 0.8f);
            a.setBeenAttacked();
            if (!entityCreeper.worldObj.scheduledUpdatesAreImmediate) {
                a2.applyEntityAttributes();
                a3.damageItem(1, a);
                return true;
            }
        }
        return super.interact(a);
    }

    @Override
    public void onStruckByLightning(EntityLightningBolt a) {
        EntityCreeper a2;
        EntityCreeper entityCreeper = a2;
        super.onStruckByLightning(a);
        entityCreeper.dataWatcher.addObject(17, (byte)1);
    }

    @Override
    private void entityInit() {
        EntityCreeper a;
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            EntityCreeper entityCreeper = a;
            boolean a2 = entityCreeper.worldObj.getGameRules().getBoolean("mobGriefing");
            float a3 = entityCreeper.hasIgnited() ? 2.0f : 1.0f;
            EntityCreeper entityCreeper2 = a;
            EntityCreeper entityCreeper3 = a;
            entityCreeper2.worldObj.createExplosion(entityCreeper3, entityCreeper2.bodyHelper, entityCreeper3.entityLivingToAttack, a.limbSwingAmount, (float)a.field_175494_bm * a3, a2);
            a.preparePlayerToSpawn();
        }
    }

    @Override
    public void onUpdate() {
        EntityCreeper a;
        ++a.lastActiveTime;
    }

    public void explode() {
        EntityCreeper a;
        EntityCreeper entityCreeper = a;
        super.spawnExplosionParticle();
        entityCreeper.dataWatcher.updateObject(16, (byte)-1);
        entityCreeper.dataWatcher.updateObject(17, (byte)0);
        entityCreeper.dataWatcher.updateObject(18, (byte)0);
    }

    public void ignite() {
        EntityCreeper a;
        if (a.isPlayerSleeping()) {
            int a2;
            EntityCreeper entityCreeper = a;
            entityCreeper.fuseTime = entityCreeper.explosionRadius;
            if (entityCreeper.isAIEnabled()) {
                a.setCreeperState(1);
            }
            if ((a2 = a.getMaxFallHeight()) > 0 && a.explosionRadius == 0) {
                a.playSound("creeper.primed", 1.0f, 0.5f);
            }
            EntityCreeper entityCreeper2 = a;
            entityCreeper2.explosionRadius += a2;
            if (entityCreeper2.explosionRadius < 0) {
                a.explosionRadius = 0;
            }
            EntityCreeper entityCreeper3 = a;
            if (entityCreeper3.explosionRadius >= entityCreeper3.timeSinceIgnited) {
                EntityCreeper entityCreeper4 = a;
                entityCreeper4.explosionRadius = entityCreeper4.timeSinceIgnited;
                entityCreeper4.entityInit();
            }
        }
        super.onLivingUpdate();
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityCreeper a2;
        EntityCreeper entityCreeper = a2;
        super.writeEntityToNBT(a);
        if (entityCreeper.dataWatcher.getWatchableObjectByte(17) == 1) {
            a.setBoolean("powered", true);
        }
        NBTTagCompound nBTTagCompound = a;
        nBTTagCompound.setShort("Fuse", (short)a2.timeSinceIgnited);
        nBTTagCompound.setByte("ExplosionRadius", (byte)a2.field_175494_bm);
        a.setBoolean("ignited", a2.isAIEnabled());
    }

    public void func_175493_co() {
        EntityCreeper a;
        EntityCreeper entityCreeper = a;
        super.onUpdate();
        entityCreeper.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.25);
    }

    @Override
    public String getHurtSound() {
        return "mob.creeper.say";
    }

    public boolean isAIEnabled() {
        EntityCreeper a;
        if (a.dataWatcher.getWatchableObjectByte(18) != 0) {
            return true;
        }
        return false;
    }

    public EntityCreeper(World a) {
        EntityCreeper a2;
        EntityCreeper entityCreeper = a2;
        super(a);
        a2.timeSinceIgnited = 30;
        a2.field_175494_bm = 3;
        entityCreeper.lastActiveTime = 0;
        a2.maximumHomeDistance.addTask(1, new EntityAISwimming(a2));
        entityCreeper.maximumHomeDistance.addTask(2, new EntityAICreeperSwell(a2));
        entityCreeper.maximumHomeDistance.addTask(3, new EntityAIAvoidEntity(a2, EntityOcelot.class, 6.0f, 1.0, 1.2));
        entityCreeper.maximumHomeDistance.addTask(4, new EntityAIAttackOnCollide(a2, 1.0, false));
        entityCreeper.maximumHomeDistance.addTask(5, new EntityAIWander(a2, 0.8));
        entityCreeper.maximumHomeDistance.addTask(6, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entityCreeper.maximumHomeDistance.addTask(6, new EntityAILookIdle(a2));
        entityCreeper.tasks.addTask(1, new EntityAINearestAttackableTarget((EntityCreature)a2, EntityPlayer.class, true));
        entityCreeper.tasks.addTask(2, new EntityAIHurtByTarget((EntityCreature)a2, false, new Class[0]));
    }

    @Override
    public String getDeathSound() {
        return "mob.creeper.death";
    }
}

