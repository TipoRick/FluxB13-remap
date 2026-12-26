/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityCreature;
import net.minecraft.util.Cartesian$1;
import net.minecraft.world.World;

public abstract class EntityGolem
extends EntityCreature
implements Cartesian$1 {
    @Override
    public int getTalkInterval() {
        return 120;
    }

    @Override
    public String getLivingSound() {
        return "none";
    }

    public EntityGolem(World a) {
        super(a);
        EntityGolem a2;
    }

    @Override
    public void fall(float a, float a2) {
    }

    @Override
    public String getHurtSound() {
        return "none";
    }

    @Override
    public boolean canDespawn() {
        return false;
    }

    @Override
    public String getDeathSound() {
        return "none";
    }
}

