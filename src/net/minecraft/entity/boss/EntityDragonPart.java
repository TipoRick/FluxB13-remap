/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;

public class EntityDragonPart
extends Entity {
    public final IEntityMultiPart entityDragonObj;
    public final String partName;

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityDragonPart a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        return a3.entityDragonObj.attackEntityFromPart(a3, a, a2);
    }

    @Override
    public boolean isEntityEqual(Entity a) {
        EntityDragonPart a2;
        if (a2 == a || a2.entityDragonObj == a) {
            return true;
        }
        return false;
    }

    @Override
    public void entityInit() {
    }

    /*
     * WARNING - void declaration
     */
    public EntityDragonPart(IEntityMultiPart iEntityMultiPart, String string, float f, float f2) {
        void a;
        void a2;
        void a3;
        EntityDragonPart a4;
        EntityDragonPart entityDragonPart = a4;
        EntityDragonPart entityDragonPart2 = a4;
        super.setWorld(a3.getWorld());
        entityDragonPart2.setAngles((float)a2, (float)a);
        entityDragonPart.entityDragonObj = a3;
        entityDragonPart.partName = string;
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
    }
}

