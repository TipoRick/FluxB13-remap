/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityParticleEmitter
extends EntityFX {
    private EnumParticleTypes particleTypes;
    private Entity attachedEntity;
    private int age;
    private int lifetime;

    @Override
    public int getFXLayer() {
        return 3;
    }

    /*
     * WARNING - void declaration
     */
    public EntityParticleEmitter(World world, Entity entity, EnumParticleTypes enumParticleTypes) {
        super((World)a2, a.lastTickPosX, a.getEntityBoundingBox().minZ + (double)(a.width / 2.0f), a.posZ, a.posY, a.motionZ, a.prevPosX);
        void a;
        void a2;
        EntityParticleEmitter a3;
        a3.attachedEntity = a;
        a3.lifetime = 3;
        a3.particleTypes = enumParticleTypes;
        a3.onUpdate();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onUpdate() {
        EntityParticleEmitter a;
        int a2;
        int n = a2 = 0;
        while (true) {
            if (n >= 16) break;
            EntityParticleEmitter entityParticleEmitter = a;
            double a3 = entityParticleEmitter.particleGravity.nextFloat() * 2.0f - 1.0f;
            double a4 = entityParticleEmitter.particleGravity.nextFloat() * 2.0f - 1.0f;
            double a5 = entityParticleEmitter.particleGravity.nextFloat() * 2.0f - 1.0f;
            double d = a3;
            double d2 = a4;
            double d3 = a5;
            if (d * d + d2 * d2 + d3 * d3 <= 1.0) {
                void a6;
                EntityParticleEmitter entityParticleEmitter2 = a;
                double d4 = entityParticleEmitter2.attachedEntity.lastTickPosX + a3 * (double)a.attachedEntity.fallDistance / 4.0;
                EntityParticleEmitter entityParticleEmitter3 = a;
                double a7 = entityParticleEmitter2.attachedEntity.getEntityBoundingBox().minZ + (double)(entityParticleEmitter3.attachedEntity.width / 2.0f) + a4 * (double)a.attachedEntity.width / 4.0;
                double a8 = entityParticleEmitter3.attachedEntity.posZ + a5 * (double)a.attachedEntity.fallDistance / 4.0;
                entityParticleEmitter2.worldObj.spawnParticle(a.particleTypes, false, (double)a6, a7, a8, a3, a4 + 0.2, a5, new int[0]);
            }
            n = ++a2;
        }
        EntityParticleEmitter entityParticleEmitter = a;
        ++entityParticleEmitter.age;
        if (entityParticleEmitter.age >= a.lifetime) {
            a.preparePlayerToSpawn();
        }
    }

    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
    }
}

