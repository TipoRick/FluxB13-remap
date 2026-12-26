/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.ai.EntityAISit;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.management.PreYggdrasilConverter;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public abstract class EntityTameable
extends EntityAnimal
implements IEntityOwnable {
    public EntityAISit aiSit;

    public boolean isTamed() {
        EntityTameable a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public void onDeath(DamageSource a) {
        EntityTameable a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && a2.worldObj.getGameRules().getBoolean("showDeathMessages") && a2.shouldSetPosAfterLoading() && a2.getOwner() instanceof EntityPlayerMP) {
            ((EntityPlayerMP)a2.getOwner()).addChatComponentMessage(a2.getCombatTracker().getDeathMessage());
        }
        super.onDeath(a);
    }

    public void playTameEffect(boolean a) {
        EntityTameable entityTameable;
        EntityTameable a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            EntityTameable entityTameable2 = a2;
            entityTameable = entityTameable2;
            entityTameable2.dataWatcher.addObject(16, (byte)(a3 | 4));
        } else {
            EntityTameable entityTameable3 = a2;
            entityTameable = entityTameable3;
            entityTameable3.dataWatcher.addObject(16, (byte)(a3 & 0xFFFFFFFB));
        }
        entityTameable.setupTamedAI();
    }

    @Override
    public Team getTeam() {
        Entity a;
        EntityTameable a2;
        if (a2.isTamed() && (a = a2.getOwner()) != null) {
            return ((EntityLivingBase)a).getTeam();
        }
        return super.getTeam();
    }

    public EntityAISit getAISit() {
        EntityTameable a;
        return a.aiSit;
    }

    @Override
    public String getOwnerId() {
        EntityTameable a;
        return a.dataWatcher.getWatchableObjectString(17);
    }

    @Override
    public void entityInit() {
        EntityTameable a;
        EntityTameable entityTameable = a;
        super.onGrowingAdult();
        entityTameable.dataWatcher.updateObject(16, (byte)0);
        entityTameable.dataWatcher.updateObject(17, "");
    }

    public boolean isOwner(EntityLivingBase a) {
        EntityTameable a2;
        if (a2.isTamed()) {
            Entity a3 = a2.getOwner();
            if (a == a3) {
                return true;
            }
            if (a3 != null) {
                return ((EntityLivingBase)a3).isOnSameTeam(a);
            }
        }
        return super.isOnSameTeam(a);
    }

    public EntityTameable(World world) {
        super(world);
        EntityTameable a;
        this.aiSit = new EntityAISit(a);
        a.setupTamedAI();
    }

    public void setTamed(boolean a) {
        EntityTameable a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            a2.dataWatcher.addObject(16, (byte)(a3 | 1));
            return;
        }
        a2.dataWatcher.addObject(16, (byte)(a3 & 0xFFFFFFFE));
    }

    public void setOwnerId(String a) {
        EntityTameable a2;
        a2.dataWatcher.addObject(17, a);
    }

    @Override
    public EntityLivingBase getOwner() {
        UUID a;
        EntityTameable a2;
        block3: {
            try {
                a = UUID.fromString(a2.getOwnerId());
                if (a != null) break block3;
                return null;
            }
            catch (IllegalArgumentException a3) {
                return null;
            }
        }
        return a2.worldObj.getPlayerEntityByUUID(a);
    }

    public void setupTamedAI() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityTameable a2;
        super.readEntityFromNBT((NBTTagCompound)a);
        String a3 = "";
        if ((a.hasKey("OwnerUUID", 8) ? (a3 = a.getString("OwnerUUID")) : (a3 = PreYggdrasilConverter.getStringUUIDFromName(a.getString("Owner")))).length() > 0) {
            EntityTameable entityTameable = a2;
            entityTameable.setOwnerId(a3);
            entityTameable.playTameEffect(true);
        }
        void v1 = a;
        a2.aiSit.setSitting(v1.getBoolean("Sitting"));
        a2.setTamed(v1.getBoolean("Sitting"));
    }

    public void setSitting(boolean a) {
        int a2;
        EnumParticleTypes a3 = EnumParticleTypes.SPELL;
        if (!a) {
            a3 = EnumParticleTypes.SLIME;
        }
        int n = a2 = 0;
        while (true) {
            EntityTameable a4;
            if (n >= 7) break;
            EntityTameable entityTameable = a4;
            double a5 = entityTameable.persistenceRequired.nextGaussian() * 0.02;
            double a6 = entityTameable.persistenceRequired.nextGaussian() * 0.02;
            double a7 = entityTameable.persistenceRequired.nextGaussian() * 0.02;
            entityTameable.worldObj.spawnParticle(a3, a4.bodyHelper + (double)(a4.persistenceRequired.nextFloat() * a4.senses * 2.0f) - (double)a4.senses, a4.entityLivingToAttack + 0.5 + (double)(a4.persistenceRequired.nextFloat() * a4.width), a4.limbSwingAmount + (double)(a4.persistenceRequired.nextFloat() * a4.senses * 2.0f) - (double)a4.senses, a5, a6, a7, new int[0]);
            n = ++a2;
        }
    }

    @Override
    public boolean isOnSameTeam(EntityLivingBase a) {
        EntityTameable a2;
        if (a == a2.getOwner()) {
            return true;
        }
        return false;
    }

    public boolean isSitting() {
        EntityTameable a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        NBTTagCompound nBTTagCompound;
        EntityTameable a2;
        EntityTameable entityTameable = a2;
        super.writeEntityToNBT(a);
        if (entityTameable.getOwnerId() == null) {
            NBTTagCompound nBTTagCompound2 = a;
            nBTTagCompound = nBTTagCompound2;
            nBTTagCompound2.setString("OwnerUUID", "");
        } else {
            NBTTagCompound nBTTagCompound3 = a;
            nBTTagCompound = nBTTagCompound3;
            nBTTagCompound3.setString("OwnerUUID", a2.getOwnerId());
        }
        nBTTagCompound.setBoolean("Sitting", a2.isSitting());
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityTameable a2;
        if (a == 7) {
            a2.setSitting(true);
            return;
        }
        if (a == 6) {
            a2.setSitting(false);
            return;
        }
        super.handleStatusUpdate(a);
    }

    public boolean shouldAttackEntity(EntityLivingBase a, EntityLivingBase a2) {
        return true;
    }
}

