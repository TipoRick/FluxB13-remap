/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class Barrier
extends EntityFX {
    public Barrier(World a, double a2, double a3, double a4, Item a5) {
        Barrier a6;
        Barrier barrier = a6;
        super(a, a2, a3, a4, 0.0, 0.0, 0.0);
        a6.setParticleIcon(Minecraft.getMinecraft().getRenderItem().getItemModelMesher().getParticleIcon(a5));
        barrier.particleRed = 1.0f;
        a6.particleGreen = 1.0f;
        barrier.particleScale = 1.0f;
        Barrier barrier2 = a6;
        barrier2.prevPosX = 0.0;
        barrier2.motionZ = 0.0;
        barrier2.posY = 0.0;
        Barrier barrier3 = a6;
        barrier3.particleGravity = 0.0f;
        barrier3.particleTextureIndexX = 80;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        void a9;
        Barrier a10;
        Barrier barrier = a10;
        float a11 = barrier.particleIcon.getMinU();
        float a12 = barrier.particleIcon.getMaxV();
        float a13 = barrier.particleIcon.getMinV();
        float a14 = barrier.particleIcon.getMaxU();
        float a15 = 0.5f;
        float a16 = (float)(barrier.posX + (a10.particleTextureJitterX - a10.posX) * (double)a3 - interpPosZ);
        float a17 = (float)(barrier.entityRiderPitchDelta + (a10.motionY - a10.entityRiderPitchDelta) * (double)a3 - interpPosY);
        float a18 = (float)(barrier.entityRiderYawDelta + (a10.posZ - a10.entityRiderYawDelta) * (double)a3 - interpPosX);
        int a19 = barrier.getBrightnessForRender(a3);
        int a20 = a19 >> 16 & 0xFFFF;
        int n = a19 & 0xFFFF;
        WorldRenderer worldRenderer = a;
        float f = a16;
        Barrier barrier2 = a10;
        a.pos(a16 - a4 * 0.5f - a7 * 0.5f, a17 - a5 * 0.5f, a18 - a6 * 0.5f - a8 * 0.5f).tex(a12, a14).color(barrier2.particleScale, barrier2.particleGreen, a10.particleRed, 1.0f).lightmap(a20, (int)a9).noColor();
        Barrier barrier3 = a10;
        a.pos(f - a4 * 0.5f + a7 * 0.5f, a17 + a5 * 0.5f, a18 - a6 * 0.5f + a8 * 0.5f).tex(a12, a13).color(barrier3.particleScale, barrier3.particleGreen, a10.particleRed, 1.0f).lightmap(a20, (int)a9).noColor();
        Barrier barrier4 = a10;
        worldRenderer.pos(f + a4 * 0.5f + a7 * 0.5f, a17 + a5 * 0.5f, a18 + a6 * 0.5f + a8 * 0.5f).tex(a11, a13).color(barrier4.particleScale, barrier4.particleGreen, a10.particleRed, 1.0f).lightmap(a20, (int)a9).noColor();
        Barrier barrier5 = a10;
        worldRenderer.pos(a16 + a4 * 0.5f - a7 * 0.5f, a17 - a5 * 0.5f, a18 + a6 * 0.5f - a8 * 0.5f).tex(a11, a14).color(barrier5.particleScale, barrier5.particleGreen, a10.particleRed, 1.0f).lightmap(a20, (int)a9).noColor();
    }
}

