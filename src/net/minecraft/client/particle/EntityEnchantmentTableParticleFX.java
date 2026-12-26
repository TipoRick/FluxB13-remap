/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.world.World;

public class EntityEnchantmentTableParticleFX
extends EntityFX {
    private float field_70565_a;
    private double coordX;
    private double coordY;
    private double coordZ;

    @Override
    public void onUpdate() {
        EntityEnchantmentTableParticleFX a;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX = a;
        entityEnchantmentTableParticleFX.posX = entityEnchantmentTableParticleFX.particleTextureJitterX;
        entityEnchantmentTableParticleFX.field_70565_a = (float)entityEnchantmentTableParticleFX.motionY;
        entityEnchantmentTableParticleFX.entityRiderYawDelta = entityEnchantmentTableParticleFX.posZ;
        float a2 = (float)entityEnchantmentTableParticleFX.coordZ / (float)a.particleTextureIndexX;
        a2 = 1.0f - a2;
        float a3 = 1.0f - a2;
        a3 *= a3;
        a3 *= a3;
        entityEnchantmentTableParticleFX.particleTextureJitterX = entityEnchantmentTableParticleFX.coordX + a.posY * (double)a2;
        entityEnchantmentTableParticleFX.motionY = entityEnchantmentTableParticleFX.coordY + a.motionZ * (double)a2 - (double)(a3 * 1.2f);
        entityEnchantmentTableParticleFX.posZ = entityEnchantmentTableParticleFX.coordZ + a.prevPosX * (double)a2;
        double d = entityEnchantmentTableParticleFX.coordZ;
        entityEnchantmentTableParticleFX.coordZ = d + true;
        if (d >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
    }

    @Override
    public float getBrightness(float a) {
        EntityEnchantmentTableParticleFX a2;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX = a2;
        float a3 = super.getBrightness(a);
        float a4 = (float)entityEnchantmentTableParticleFX.coordZ / (float)a2.particleTextureIndexX;
        a4 *= a4;
        a4 *= a4;
        return a3 * (1.0f - a4) + a4;
    }

    /*
     * WARNING - void declaration
     */
    public EntityEnchantmentTableParticleFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        EntityEnchantmentTableParticleFX a8;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX = a8;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX2 = a8;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX3 = a8;
        super((World)a7, (double)a6, (double)a5, (double)a4, (double)a3, (double)a2, (double)a);
        a8.posY = a3;
        entityEnchantmentTableParticleFX3.motionZ = a2;
        entityEnchantmentTableParticleFX3.prevPosX = a;
        entityEnchantmentTableParticleFX2.coordX = a6;
        entityEnchantmentTableParticleFX2.coordY = a5;
        entityEnchantmentTableParticleFX.coordZ = a4;
        entityEnchantmentTableParticleFX.particleTextureJitterX = entityEnchantmentTableParticleFX.posX = d + a3;
        a8.field_70565_a = a5 + a2;
        a8.motionY = a8.field_70565_a;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX4 = a8;
        entityEnchantmentTableParticleFX4.posZ = entityEnchantmentTableParticleFX4.entityRiderYawDelta = a4 + a;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX5 = a8;
        float a9 = entityEnchantmentTableParticleFX5.particleGravity.nextFloat() * 0.6f + 0.4f;
        float f = entityEnchantmentTableParticleFX5.particleGravity.nextFloat() * 0.5f + 0.2f;
        entityEnchantmentTableParticleFX5.coordY = f;
        entityEnchantmentTableParticleFX5.field_70565_a = f;
        a8.particleGreen = a8.particleRed = 1.0f * a9;
        a8.particleScale = a8.particleRed;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX6 = a8;
        entityEnchantmentTableParticleFX6.particleGreen *= 0.9f;
        entityEnchantmentTableParticleFX6.particleScale *= 0.9f;
        a8.particleTextureIndexX = (int)(Math.random() * 10.0) + 30;
        a8.particleGreen = true;
        a8.setParticleTextureIndex((int)(Math.random() * 26.0 + 1.0 + 224.0));
    }

    @Override
    public int getBrightnessForRender(float a) {
        EntityEnchantmentTableParticleFX a2;
        EntityEnchantmentTableParticleFX entityEnchantmentTableParticleFX = a2;
        int a3 = super.getBrightnessForRender(a);
        float a4 = (float)entityEnchantmentTableParticleFX.coordZ / (float)a2.particleTextureIndexX;
        a4 *= a4;
        a4 *= a4;
        int a5 = a3 & 0xFF;
        int a6 = a3 >> 16 & 0xFF;
        if ((a6 += (int)(a4 * 15.0f * 16.0f)) > 240) {
            a6 = 240;
        }
        return a5 | a6 << 16;
    }
}

