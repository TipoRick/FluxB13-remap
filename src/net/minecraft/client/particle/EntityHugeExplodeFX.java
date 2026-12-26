/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityHugeExplodeFX
extends EntityFX {
    private int timeSinceStart;
    private int maximumTime = 8;

    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onUpdate() {
        EntityHugeExplodeFX a;
        int a2;
        int n = a2 = 0;
        while (true) {
            void a3;
            if (n >= 6) break;
            EntityHugeExplodeFX entityHugeExplodeFX = a;
            double d = entityHugeExplodeFX.particleTextureJitterX + (a.particleGravity.nextDouble() - a.particleGravity.nextDouble()) * 4.0;
            EntityHugeExplodeFX entityHugeExplodeFX2 = a;
            double a4 = entityHugeExplodeFX.motionY + (entityHugeExplodeFX2.particleGravity.nextDouble() - a.particleGravity.nextDouble()) * 4.0;
            double a5 = entityHugeExplodeFX2.posZ + (a.particleGravity.nextDouble() - a.particleGravity.nextDouble()) * 4.0;
            entityHugeExplodeFX.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_NORMAL, (double)a3, a4, a5, (double)((float)a.timeSinceStart / (float)a.maximumTime), 0.0, 0.0, new int[0]);
            n = ++a2;
        }
        EntityHugeExplodeFX entityHugeExplodeFX = a;
        ++entityHugeExplodeFX.timeSinceStart;
        if (entityHugeExplodeFX.timeSinceStart == a.maximumTime) {
            a.preparePlayerToSpawn();
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityHugeExplodeFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        super((World)a4, (double)a3, (double)a2, (double)a, 0.0, 0.0, 0.0);
        void a;
        void a2;
        void a3;
        void a4;
        EntityHugeExplodeFX a5;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }
}

