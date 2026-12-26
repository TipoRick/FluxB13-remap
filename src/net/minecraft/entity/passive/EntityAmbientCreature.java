/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Cartesian$1;
import net.minecraft.world.World;

public abstract class EntityAmbientCreature
extends EntityLiving
implements Cartesian$1 {
    @Override
    public boolean interact(EntityPlayer a) {
        return false;
    }

    public EntityAmbientCreature(World a) {
        super(a);
        EntityAmbientCreature a2;
    }

    @Override
    public boolean allowLeashing() {
        return false;
    }
}

