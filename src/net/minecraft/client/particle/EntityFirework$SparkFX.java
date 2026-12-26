/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class EntityFirework$SparkFX
extends EntityFX {
    private float fadeColourRed;
    private boolean trail;
    private float fadeColourGreen;
    private float fadeColourBlue;
    private boolean twinkle;
    private boolean hasFadeColour;
    private final EffectRenderer field_92047_az;
    private int baseTextureIndex;

    /*
     * WARNING - void declaration
     */
    public EntityFirework$SparkFX(World world, double d, double d2, double d3, double d4, double d5, double d6, EffectRenderer effectRenderer) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        EntityFirework$SparkFX a9;
        EntityFirework$SparkFX entityFirework$SparkFX = a9;
        EntityFirework$SparkFX entityFirework$SparkFX2 = a9;
        super((World)a8, (double)a7, (double)a6, (double)a5);
        a9.baseTextureIndex = 160;
        entityFirework$SparkFX2.posY = a4;
        entityFirework$SparkFX2.motionZ = a3;
        a9.prevPosX = a2;
        a9.field_92047_az = a;
        a9.hasFadeColour *= 0.75f;
        entityFirework$SparkFX.fadeColourRed = 48 + a9.particleGravity.nextInt(12);
        entityFirework$SparkFX.particleGreen = false;
    }

    /*
     * WARNING - void declaration
     */
    public void setColour(int n) {
        void a;
        EntityFirework$SparkFX a2;
        EntityFirework$SparkFX entityFirework$SparkFX = a2;
        void v1 = a;
        a2.fadeColourBlue = (float)((a & 0xFF0000) >> 16) / 255.0f;
        a2.fadeColourRed = (float)((v1 & 0xFF00) >> 8) / 255.0f;
        entityFirework$SparkFX.fadeColourGreen = (float)((v1 & 0xFF) >> 0) / 255.0f;
        entityFirework$SparkFX.twinkle = true;
    }

    @Override
    public boolean canBePushed() {
        return false;
    }

    public void setTrail(boolean a) {
        a.hasFadeColour = a;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox() {
        return null;
    }

    @Override
    public float getBrightness(float a) {
        return 1.0f;
    }

    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        block3: {
            EntityFirework$SparkFX a9;
            block2: {
                if (!a9.trail) break block2;
                EntityFirework$SparkFX entityFirework$SparkFX = a9;
                if (entityFirework$SparkFX.particleMaxAge < entityFirework$SparkFX.fadeColourRed / 3) break block2;
                EntityFirework$SparkFX entityFirework$SparkFX2 = a9;
                if ((entityFirework$SparkFX2.particleMaxAge + entityFirework$SparkFX2.fadeColourRed) / 3 % 2 != 0) break block3;
            }
            super.renderParticle(a, a2, a3, a4, a5, a6, a7, a8);
        }
    }

    public void setTwinkle(boolean a) {
        a.trail = a;
    }

    @Override
    public int getBrightnessForRender(float a) {
        return 0xF000F0;
    }

    public void setFadeColour(int a) {
        EntityFirework$SparkFX a2;
        float a3 = (float)((a & 0xFF0000) >> 16) / 255.0f;
        float a4 = (float)((a & 0xFF00) >> 8) / 255.0f;
        float a5 = (float)((a & 0xFF) >> 0) / 255.0f;
        float a6 = 1.0f;
        a2.setRBGColorF(a3 * a6, a4 * a6, a5 * a6);
    }

    @Override
    public void onUpdate() {
        EntityFirework$SparkFX a;
        EntityFirework$SparkFX entityFirework$SparkFX = a;
        entityFirework$SparkFX.posX = entityFirework$SparkFX.particleTextureJitterX;
        entityFirework$SparkFX.twinkle = entityFirework$SparkFX.motionY;
        entityFirework$SparkFX.field_92047_az = (EffectRenderer)entityFirework$SparkFX.posZ;
        int n = entityFirework$SparkFX.particleMaxAge;
        entityFirework$SparkFX.particleMaxAge = n + 1;
        if (n >= a.fadeColourRed) {
            a.preparePlayerToSpawn();
        }
        EntityFirework$SparkFX entityFirework$SparkFX2 = a;
        if (entityFirework$SparkFX2.particleMaxAge > entityFirework$SparkFX2.fadeColourRed / 2) {
            EntityFirework$SparkFX entityFirework$SparkFX3 = a;
            entityFirework$SparkFX3.setAlphaF(1.0f - ((float)entityFirework$SparkFX3.particleMaxAge - (float)(a.fadeColourRed / 2)) / (float)a.fadeColourRed);
            if (entityFirework$SparkFX3.twinkle) {
                EntityFirework$SparkFX entityFirework$SparkFX4 = a;
                EntityFirework$SparkFX entityFirework$SparkFX5 = a;
                entityFirework$SparkFX4.particleScale += (entityFirework$SparkFX5.fadeColourBlue - entityFirework$SparkFX5.particleScale) * 0.2f;
                EntityFirework$SparkFX entityFirework$SparkFX6 = a;
                entityFirework$SparkFX4.particleGreen += (entityFirework$SparkFX6.fadeColourRed - a.particleGreen) * 0.2f;
                EntityFirework$SparkFX entityFirework$SparkFX7 = a;
                entityFirework$SparkFX6.particleRed += (entityFirework$SparkFX7.fadeColourGreen - entityFirework$SparkFX7.particleRed) * 0.2f;
            }
        }
        EntityFirework$SparkFX entityFirework$SparkFX8 = a;
        EntityFirework$SparkFX entityFirework$SparkFX9 = a;
        entityFirework$SparkFX9.setParticleTextureIndex(entityFirework$SparkFX8.baseTextureIndex + (7 - entityFirework$SparkFX9.particleMaxAge * 8 / a.fadeColourRed));
        entityFirework$SparkFX8.motionZ -= 0.004;
        entityFirework$SparkFX8.setPositionAndUpdate(entityFirework$SparkFX8.posY, a.motionZ, a.prevPosX);
        entityFirework$SparkFX8.posY *= (double)0.91f;
        entityFirework$SparkFX8.motionZ *= (double)0.91f;
        entityFirework$SparkFX8.prevPosX *= (double)0.91f;
        if (entityFirework$SparkFX8.isCollidedHorizontally) {
            EntityFirework$SparkFX entityFirework$SparkFX10 = a;
            entityFirework$SparkFX10.posY *= (double)0.7f;
            entityFirework$SparkFX10.prevPosX *= (double)0.7f;
        }
        if (a.hasFadeColour) {
            EntityFirework$SparkFX entityFirework$SparkFX11 = a;
            if (entityFirework$SparkFX11.particleMaxAge < entityFirework$SparkFX11.fadeColourRed / 2) {
                EntityFirework$SparkFX entityFirework$SparkFX12 = a;
                if ((entityFirework$SparkFX12.particleMaxAge + entityFirework$SparkFX12.fadeColourRed) % 2 == 0) {
                    EntityFirework$SparkFX entityFirework$SparkFX13 = a;
                    EntityFirework$SparkFX a2 = new EntityFirework$SparkFX(entityFirework$SparkFX13.worldObj, entityFirework$SparkFX13.particleTextureJitterX, a.motionY, a.posZ, 0.0, 0.0, 0.0, a.field_92047_az);
                    EntityFirework$SparkFX entityFirework$SparkFX14 = a;
                    EntityFirework$SparkFX entityFirework$SparkFX15 = a2;
                    entityFirework$SparkFX15.setAlphaF(0.99f);
                    EntityFirework$SparkFX entityFirework$SparkFX16 = a;
                    a2.setRBGColorF(entityFirework$SparkFX14.particleScale, entityFirework$SparkFX16.particleGreen, entityFirework$SparkFX16.particleRed);
                    a2.particleMaxAge = (int)(entityFirework$SparkFX15.fadeColourRed / 2);
                    if (entityFirework$SparkFX14.twinkle) {
                        EntityFirework$SparkFX entityFirework$SparkFX17 = a2;
                        EntityFirework$SparkFX entityFirework$SparkFX18 = a;
                        a2.twinkle = true;
                        a2.fadeColourBlue = entityFirework$SparkFX18.fadeColourBlue;
                        entityFirework$SparkFX17.fadeColourRed = entityFirework$SparkFX18.fadeColourRed;
                        entityFirework$SparkFX17.fadeColourGreen = a.fadeColourGreen;
                    }
                    a2.trail = a.trail;
                    a.field_92047_az.moveToAlphaLayer(a2);
                }
            }
        }
    }
}

