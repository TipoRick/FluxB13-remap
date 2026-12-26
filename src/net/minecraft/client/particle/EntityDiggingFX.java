/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityDiggingFX
extends EntityFX {
    private BlockPos field_181019_az;
    private IBlockState field_174847_a;

    public EntityDiggingFX func_174846_a(BlockPos a) {
        EntityDiggingFX a2;
        a2.field_181019_az = a;
        if (a2.field_174847_a.getBlock() == Blocks.grass) {
            return a2;
        }
        EntityDiggingFX entityDiggingFX = a2;
        EntityDiggingFX entityDiggingFX2 = a2;
        int a3 = entityDiggingFX.field_174847_a.getBlock().getMixedBrightnessForBlock(entityDiggingFX2.worldObj, a);
        entityDiggingFX.particleScale *= (float)(a3 >> 16 & 0xFF) / 255.0f;
        entityDiggingFX2.particleGreen *= (float)(a3 >> 8 & 0xFF) / 255.0f;
        entityDiggingFX.particleRed *= (float)(a3 & 0xFF) / 255.0f;
        return entityDiggingFX;
    }

    @Override
    public int getBrightnessForRender(float a) {
        EntityDiggingFX a2;
        EntityDiggingFX entityDiggingFX = a2;
        int a3 = super.getBrightnessForRender(a);
        int a4 = 0;
        if (entityDiggingFX.worldObj.isWater(a2.field_181019_az)) {
            EntityDiggingFX entityDiggingFX2 = a2;
            a4 = entityDiggingFX2.worldObj.getCombinedLight(entityDiggingFX2.field_181019_az, 0);
        }
        if (a3 == 0) {
            return a4;
        }
        return a3;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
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
        EntityDiggingFX a10;
        EntityDiggingFX entityDiggingFX = this;
        EntityDiggingFX entityDiggingFX2 = a10;
        float a11 = ((float)entityDiggingFX.particleAge + entityDiggingFX2.particleBlue / 4.0f) / 16.0f;
        float a12 = a11 + 0.015609375f;
        float a13 = ((float)entityDiggingFX.particleTextureIndexY + a10.particleTextureJitterX / 4.0f) / 16.0f;
        float a14 = a13 + 0.015609375f;
        float a15 = 0.1f * a10.particleAlpha;
        if (entityDiggingFX2.particleIcon != null) {
            EntityDiggingFX entityDiggingFX3 = a10;
            EntityDiggingFX entityDiggingFX4 = a10;
            a11 = entityDiggingFX3.particleIcon.getInterpolatedU(entityDiggingFX4.particleBlue / 4.0f * 16.0f);
            a12 = entityDiggingFX3.particleIcon.getInterpolatedU((a10.particleBlue + 1.0f) / 4.0f * 16.0f);
            a13 = entityDiggingFX4.particleIcon.getInterpolatedV(a10.particleTextureJitterX / 4.0f * 16.0f);
            a14 = entityDiggingFX3.particleIcon.getInterpolatedV((a10.particleTextureJitterX + 1.0f) / 4.0f * 16.0f);
        }
        EntityDiggingFX entityDiggingFX5 = a10;
        float f7 = (float)(entityDiggingFX5.posX + (a10.particleTextureJitterX - a10.posX) * (double)a9 - field_181019_az);
        EntityDiggingFX entityDiggingFX6 = a10;
        float a16 = (float)(entityDiggingFX5.entityRiderPitchDelta + (entityDiggingFX6.motionY - a10.entityRiderPitchDelta) * (double)a9 - interpPosY);
        float a17 = (float)(entityDiggingFX6.entityRiderYawDelta + (a10.posZ - a10.entityRiderYawDelta) * (double)a9 - interpPosX);
        int a18 = entityDiggingFX5.getBrightnessForRender((float)a9);
        int a19 = a18 >> 16 & 0xFFFF;
        int n = a18 & 0xFFFF;
        void v6 = a8;
        void v7 = a7;
        EntityDiggingFX entityDiggingFX7 = a10;
        a8.pos((double)(a7 - a6 * a15 - a5 * a15), a16 - a4 * a15, a17 - a3 * a15 - a2 * a15).tex(a11, a14).color(entityDiggingFX7.particleScale, entityDiggingFX7.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
        EntityDiggingFX entityDiggingFX8 = a10;
        a8.pos((double)(v7 - a6 * a15 + a5 * a15), a16 + a4 * a15, a17 - a3 * a15 + a2 * a15).tex(a11, a13).color(entityDiggingFX8.particleScale, entityDiggingFX8.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
        EntityDiggingFX entityDiggingFX9 = a10;
        v6.pos((double)(v7 + a6 * a15 + a5 * a15), a16 + a4 * a15, a17 + a3 * a15 + a2 * a15).tex(a12, a13).color(entityDiggingFX9.particleScale, entityDiggingFX9.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
        EntityDiggingFX entityDiggingFX10 = a10;
        v6.pos((double)(a7 + a6 * a15 - a5 * a15), a16 - a4 * a15, a17 + a3 * a15 - a2 * a15).tex(a12, a14).color(entityDiggingFX10.particleScale, entityDiggingFX10.particleGreen, a10.particleRed, 1.0f).lightmap(a19, (int)a).noColor();
    }

    public EntityDiggingFX(World a, double a2, double a3, double a4, double a5, double a6, double a7, IBlockState a8) {
        EntityDiggingFX a9;
        EntityDiggingFX entityDiggingFX = a9;
        EntityDiggingFX entityDiggingFX2 = a9;
        super(a, a2, a3, a4, a5, a6, a7);
        a9.field_174847_a = a8;
        a9.setParticleIcon(Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getTexture(a8));
        entityDiggingFX2.particleGravity = a9.field_174847_a.getBlock().blockHardness;
        entityDiggingFX.particleRed = 0.6f;
        entityDiggingFX2.particleGreen = 0.6f;
        entityDiggingFX.particleScale = 0.6f;
        a9.particleAlpha /= 2.0f;
    }

    public EntityDiggingFX func_174845_l() {
        EntityDiggingFX a;
        a.field_181019_az = new BlockPos(a.particleTextureJitterX, a.motionY, a.posZ);
        Block a2 = a.field_174847_a.getBlock();
        if (a2 == Blocks.grass) {
            return a;
        }
        int a3 = a2.damageDropped(a.field_174847_a);
        EntityDiggingFX entityDiggingFX = a;
        entityDiggingFX.particleScale *= (float)(a3 >> 16 & 0xFF) / 255.0f;
        entityDiggingFX.particleGreen *= (float)(a3 >> 8 & 0xFF) / 255.0f;
        entityDiggingFX.particleRed *= (float)(a3 & 0xFF) / 255.0f;
        return entityDiggingFX;
    }
}

