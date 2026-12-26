/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFirework$OverlayFX
extends EntityFX {
    /*
     * WARNING - void declaration
     */
    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        void a9;
        EntityFirework$OverlayFX a10;
        float a11 = 0.25f;
        float a12 = 0.5f;
        float a13 = 0.125f;
        float a14 = 0.375f;
        float a15 = 7.1f * MathHelper.cos(((float)a10.particleMaxAge + a3 - 1.0f) * 0.25f * (float)Math.PI);
        EntityFirework$OverlayFX entityFirework$OverlayFX = a10;
        a10.particleTextureJitterY = 0.6f - ((float)a10.particleMaxAge + a3 - 1.0f) * 0.25f * 0.5f;
        EntityFirework$OverlayFX entityFirework$OverlayFX2 = a10;
        float a16 = (float)(entityFirework$OverlayFX.posX + (entityFirework$OverlayFX2.particleTextureJitterX - a10.posX) * (double)a3 - interpPosZ);
        float a17 = (float)(entityFirework$OverlayFX2.entityRiderPitchDelta + (a10.motionY - a10.entityRiderPitchDelta) * (double)a3 - interpPosY);
        float a18 = (float)(entityFirework$OverlayFX.entityRiderYawDelta + (a10.posZ - a10.entityRiderYawDelta) * (double)a3 - interpPosX);
        int a19 = entityFirework$OverlayFX.getBrightnessForRender(a3);
        int a20 = a19 >> 16 & 0xFFFF;
        int n = a19 & 0xFFFF;
        WorldRenderer worldRenderer = a;
        float f = a16;
        EntityFirework$OverlayFX entityFirework$OverlayFX3 = a10;
        EntityFirework$OverlayFX entityFirework$OverlayFX4 = a10;
        a.pos(a16 - a4 * a15 - a7 * a15, a17 - a5 * a15, a18 - a6 * a15 - a8 * a15).tex(0.5, 0.375).color(entityFirework$OverlayFX3.particleScale, entityFirework$OverlayFX3.particleGreen, entityFirework$OverlayFX4.particleRed, entityFirework$OverlayFX4.particleTextureJitterY).lightmap(a20, (int)a9).noColor();
        EntityFirework$OverlayFX entityFirework$OverlayFX5 = a10;
        EntityFirework$OverlayFX entityFirework$OverlayFX6 = a10;
        a.pos(f - a4 * a15 + a7 * a15, a17 + a5 * a15, a18 - a6 * a15 + a8 * a15).tex(0.5, 0.125).color(entityFirework$OverlayFX5.particleScale, entityFirework$OverlayFX5.particleGreen, entityFirework$OverlayFX6.particleRed, entityFirework$OverlayFX6.particleTextureJitterY).lightmap(a20, (int)a9).noColor();
        EntityFirework$OverlayFX entityFirework$OverlayFX7 = a10;
        EntityFirework$OverlayFX entityFirework$OverlayFX8 = a10;
        worldRenderer.pos(f + a4 * a15 + a7 * a15, a17 + a5 * a15, a18 + a6 * a15 + a8 * a15).tex(0.25, 0.125).color(entityFirework$OverlayFX7.particleScale, entityFirework$OverlayFX7.particleGreen, entityFirework$OverlayFX8.particleRed, entityFirework$OverlayFX8.particleTextureJitterY).lightmap(a20, (int)a9).noColor();
        EntityFirework$OverlayFX entityFirework$OverlayFX9 = a10;
        EntityFirework$OverlayFX entityFirework$OverlayFX10 = a10;
        worldRenderer.pos(a16 + a4 * a15 - a7 * a15, a17 - a5 * a15, a18 + a6 * a15 - a8 * a15).tex(0.25, 0.375).color(entityFirework$OverlayFX9.particleScale, entityFirework$OverlayFX9.particleGreen, entityFirework$OverlayFX10.particleRed, entityFirework$OverlayFX10.particleTextureJitterY).lightmap(a20, (int)a9).noColor();
    }

    /*
     * WARNING - void declaration
     */
    public EntityFirework$OverlayFX(World world, double d, double d2, double d3) {
        super((World)a4, (double)a3, (double)a2, (double)a);
        void a;
        void a2;
        void a3;
        void a4;
        EntityFirework$OverlayFX a5;
        a5.particleTextureIndexX = 4;
    }
}

