/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFX
extends Entity {
    public float particleTextureJitterX;
    public int particleTextureIndexX;
    public float particleTextureJitterY;
    public int particleTextureIndexY;
    public float particleScale;
    public float particleGravity;
    public float particleRed;
    public float particleGreen;
    public int particleAge;
    public TextureAtlasSprite particleIcon;
    public static double interpPosX;
    public float particleBlue;
    public float particleAlpha;
    public static double interpPosY;
    public static double interpPosZ;
    public int particleMaxAge;

    @Override
    public boolean canTriggerWalking() {
        return false;
    }

    public EntityFX multiplyVelocity(float a) {
        EntityFX a2;
        EntityFX entityFX = a2;
        entityFX.posY *= (double)a;
        entityFX.motionZ = (entityFX.motionZ - (double)0.1f) * (double)a + (double)0.1f;
        entityFX.prevPosX *= (double)a;
        return entityFX;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
    }

    public float getRedColorF() {
        EntityFX a;
        return a.particleRed;
    }

    /*
     * WARNING - void declaration
     */
    public EntityFX(World world, double d, double d2, double d3) {
        super.setWorld((World)a4);
        void a;
        void a2;
        void a3;
        void a4;
        EntityFX a5;
        a5.particleTextureJitterY = 1.0f;
        a5.setAngles(0.2f, 0.2f);
        a5.setPosition((double)a3, (double)a2, (double)a);
        a5.motionX = a5.posX = d;
        a5.entityRiderPitchDelta = a2;
        a5.particleTextureIndexX = a5.entityRiderPitchDelta;
        EntityFX entityFX = a5;
        entityFX.prevPosZ = entityFX.entityRiderYawDelta = a;
        EntityFX entityFX2 = a5;
        entityFX2.particleRed = 1.0f;
        entityFX2.particleGreen = 1.0f;
        entityFX2.particleScale = 1.0f;
        EntityFX entityFX3 = a5;
        EntityFX entityFX4 = a5;
        entityFX4.particleBlue = entityFX4.particleGravity.nextFloat() * 3.0f;
        entityFX4.particleTextureJitterX = entityFX4.particleGravity.nextFloat() * 3.0f;
        entityFX4.particleAlpha = (entityFX4.particleGravity.nextFloat() * 0.5f + 0.5f) * 2.0f;
        entityFX3.particleTextureIndexX = (int)(4.0f / (a5.particleGravity.nextFloat() * 0.9f + 0.1f));
        entityFX3.particleMaxAge = 0;
    }

    public float getGreenColorF() {
        EntityFX a;
        return a.particleTextureJitterY;
    }

    /*
     * WARNING - void declaration
     */
    public void setRBGColorF(float f, float f2, float f3) {
        void a;
        void a2;
        EntityFX a3;
        EntityFX entityFX = a3;
        a3.particleScale = a2;
        entityFX.particleGreen = a;
        entityFX.particleRed = f3;
    }

    /*
     * WARNING - void declaration
     */
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        void a9;
        EntityFX a10;
        EntityFX entityFX = this;
        float a11 = (float)entityFX.particleAge / 16.0f;
        float a12 = a11 + 0.0624375f;
        float a13 = (float)entityFX.particleTextureIndexY / 16.0f;
        float a14 = a13 + 0.0624375f;
        EntityFX entityFX2 = a10;
        float a15 = 0.1f * entityFX2.particleAlpha;
        if (entityFX2.particleIcon != null) {
            EntityFX entityFX3 = a10;
            a11 = entityFX3.particleIcon.getMinU();
            a12 = entityFX3.particleIcon.getMaxV();
            a13 = entityFX3.particleIcon.getMinV();
            a14 = entityFX3.particleIcon.getMaxU();
        }
        EntityFX entityFX4 = a10;
        float f7 = (float)(entityFX4.posX + (a10.particleTextureJitterX - a10.posX) * (double)a9 - interpPosZ);
        EntityFX entityFX5 = a10;
        float a16 = (float)(entityFX4.entityRiderPitchDelta + (entityFX5.motionY - a10.entityRiderPitchDelta) * (double)a9 - interpPosY);
        float a17 = (float)(entityFX5.entityRiderYawDelta + (a10.posZ - a10.entityRiderYawDelta) * (double)a9 - interpPosX);
        int a18 = entityFX4.getBrightnessForRender((float)a9);
        int a19 = a18 >> 16 & 0xFFFF;
        int n = a18 & 0xFFFF;
        void v5 = a8;
        void v6 = a7;
        EntityFX entityFX6 = a10;
        EntityFX entityFX7 = a10;
        a8.pos((double)(a7 - a6 * a15 - a5 * a15), a16 - a4 * a15, a17 - a3 * a15 - a2 * a15).tex(a12, a14).color(entityFX6.particleScale, entityFX6.particleGreen, entityFX7.particleRed, entityFX7.particleTextureJitterY).lightmap(a19, (int)a).noColor();
        EntityFX entityFX8 = a10;
        EntityFX entityFX9 = a10;
        a8.pos((double)(v6 - a6 * a15 + a5 * a15), a16 + a4 * a15, a17 - a3 * a15 + a2 * a15).tex(a12, a13).color(entityFX8.particleScale, entityFX8.particleGreen, entityFX9.particleRed, entityFX9.particleTextureJitterY).lightmap(a19, (int)a).noColor();
        EntityFX entityFX10 = a10;
        EntityFX entityFX11 = a10;
        v5.pos((double)(v6 + a6 * a15 + a5 * a15), a16 + a4 * a15, a17 + a3 * a15 + a2 * a15).tex(a11, a13).color(entityFX10.particleScale, entityFX10.particleGreen, entityFX11.particleRed, entityFX11.particleTextureJitterY).lightmap(a19, (int)a).noColor();
        EntityFX entityFX12 = a10;
        EntityFX entityFX13 = a10;
        v5.pos((double)(a7 + a6 * a15 - a5 * a15), a16 - a4 * a15, a17 + a3 * a15 - a2 * a15).tex(a11, a14).color(entityFX12.particleScale, entityFX12.particleGreen, entityFX13.particleRed, entityFX13.particleTextureJitterY).lightmap(a19, (int)a).noColor();
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    public void setParticleIcon(TextureAtlasSprite a) {
        EntityFX a2;
        if (a2.getFXLayer() == 1) {
            a2.particleIcon = a;
            return;
        }
        throw new RuntimeException("Invalid call to Particle.setTex, use coordinate methods");
    }

    @Override
    public String toString() {
        EntityFX a;
        return new StringBuilder().insert(0, a.getClass().getSimpleName()).append(", Pos (").append((double)a.particleTextureJitterX).append(",").append(a.motionY).append(",").append(a.posZ).append("), RGBA (").append(a.particleScale).append(",").append(a.particleGreen).append(",").append(a.particleRed).append(",").append(a.particleTextureJitterY).append("), Age ").append(a.particleMaxAge).toString();
    }

    public void setAlphaF(float a) {
        EntityFX entityFX;
        EntityFX a2;
        if (a2.particleTextureJitterY == 1.0f && a < 1.0f) {
            Minecraft.getMinecraft().effectRenderer.addEffect(a2);
            entityFX = a2;
        } else {
            if (a2.particleTextureJitterY < 1.0f && a == 1.0f) {
                Minecraft.getMinecraft().effectRenderer.tickParticle(a2);
            }
            entityFX = a2;
        }
        entityFX.particleTextureJitterY = a;
    }

    public EntityFX multipleParticleScaleBy(float a) {
        EntityFX a2;
        EntityFX entityFX = a2;
        entityFX.setAngles(0.2f * a, 0.2f * a);
        entityFX.particleAlpha *= a;
        return entityFX;
    }

    public float getBlueColorF() {
        EntityFX a;
        return a.particleGreen;
    }

    public void setParticleTextureIndex(int a) {
        EntityFX a2;
        if (a2.getFXLayer() != 0) {
            throw new RuntimeException("Invalid call to Particle.setMiscTex");
        }
        EntityFX entityFX = a2;
        int n = a;
        entityFX.particleAge = n % 16;
        entityFX.particleTextureIndexY = n / 16;
    }

    public float getAlpha() {
        EntityFX a;
        return a.particleScale;
    }

    public EntityFX(World a, double a2, double a3, double a4, double a5, double a6, double a7) {
        EntityFX a8;
        EntityFX entityFX = a8;
        EntityFX entityFX2 = a8;
        a8(a, a2, a3, a4);
        a8.posY = a5 + (Math.random() * 2.0 - 1.0) * (double)0.4f;
        entityFX2.motionZ = a6 + (Math.random() * 2.0 - 1.0) * (double)0.4f;
        entityFX2.prevPosX = a7 + (Math.random() * 2.0 - 1.0) * (double)0.4f;
        float a9 = (float)(Math.random() + Math.random() + 1.0) * 0.15f;
        EntityFX entityFX3 = a8;
        float a10 = MathHelper.sqrt_double(entityFX.posY * entityFX3.posY + a8.motionZ * a8.motionZ + a8.prevPosX * a8.prevPosX);
        entityFX.posY = entityFX3.posY / (double)a10 * (double)a9 * (double)0.4f;
        entityFX.motionZ = entityFX.motionZ / (double)a10 * (double)a9 * (double)0.4f + (double)0.1f;
        entityFX.prevPosX = entityFX.prevPosX / (double)a10 * (double)a9 * (double)0.4f;
    }

    public int getFXLayer() {
        return 0;
    }

    @Override
    public void entityInit() {
        EntityFX a;
        ++a.particleAge;
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
    }

    @Override
    public void onUpdate() {
        EntityFX a;
        EntityFX entityFX = a;
        entityFX.posX = entityFX.particleTextureJitterX;
        entityFX.entityRiderPitchDelta = entityFX.motionY;
        entityFX.entityRiderYawDelta = entityFX.posZ;
        int n = entityFX.particleMaxAge;
        entityFX.particleMaxAge = n + 1;
        if (n >= a.particleTextureIndexX) {
            a.preparePlayerToSpawn();
        }
        EntityFX entityFX2 = a;
        entityFX2.motionZ -= 0.04 * (double)a.particleGravity;
        EntityFX entityFX3 = a;
        entityFX3.setPositionAndUpdate(entityFX2.posY, entityFX3.motionZ, a.prevPosX);
        entityFX2.posY *= (double)0.98f;
        entityFX2.motionZ *= (double)0.98f;
        entityFX2.prevPosX *= (double)0.98f;
        if (entityFX2.isCollidedHorizontally) {
            EntityFX entityFX4 = a;
            entityFX4.posY *= (double)0.7f;
            entityFX4.prevPosX *= (double)0.7f;
        }
    }

    public void nextTextureIndexX() {
    }
}

