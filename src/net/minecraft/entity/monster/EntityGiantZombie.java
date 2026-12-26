/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityGiantZombie
extends EntityMob {
    @Override
    public float getEyeHeight() {
        return 10.440001f;
    }

    @Override
    public float getBlockPathWeight(BlockPos a) {
        EntityGiantZombie a2;
        return a2.worldObj.getLightBrightness(a) - 0.5f;
    }

    @Override
    public void applyEntityAttributes() {
        EntityGiantZombie a;
        EntityGiantZombie entityGiantZombie = a;
        super.onUpdate();
        entityGiantZombie.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(100.0);
        entityGiantZombie.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.5);
        entityGiantZombie.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(50.0);
    }

    public EntityGiantZombie(World world) {
        EntityGiantZombie a;
        EntityGiantZombie entityGiantZombie = this;
        super(world);
        EntityGiantZombie entityGiantZombie2 = a;
        entityGiantZombie2.setAngles(entityGiantZombie.senses * 6.0f, entityGiantZombie2.width * 6.0f);
    }
}

