/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class EntityPickupFX
extends EntityFX {
    private int age;
    private Entity field_174840_a;
    private Entity field_174843_ax;
    private float field_174841_aA;
    private int maxAge;
    private RenderManager field_174842_aB;

    @Override
    public void onUpdate() {
        EntityPickupFX a;
        EntityPickupFX entityPickupFX = a;
        ++entityPickupFX.age;
        if (entityPickupFX.age == a.maxAge) {
            a.preparePlayerToSpawn();
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityPickupFX(World world, Entity entity, Entity entity2, float f) {
        void a;
        void a2;
        void a3;
        EntityPickupFX a4;
        EntityPickupFX entityPickupFX = a4;
        EntityPickupFX entityPickupFX2 = a4;
        super((World)a3, a2.lastTickPosX, a2.motionY, a2.posZ, a2.posY, a2.motionZ, a2.prevPosX);
        a4.field_174842_aB = Minecraft.getMinecraft().getRenderManager();
        entityPickupFX2.field_174843_ax = a2;
        entityPickupFX2.field_174840_a = a;
        entityPickupFX.maxAge = 3;
        entityPickupFX.field_174841_aA = f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        void a9;
        EntityPickupFX a10;
        EntityPickupFX entityPickupFX = a10;
        EntityPickupFX entityPickupFX2 = a10;
        float a11 = ((float)entityPickupFX.age + a3) / (float)entityPickupFX2.maxAge;
        a11 *= a11;
        double a12 = entityPickupFX.field_174843_ax.lastTickPosX;
        double a13 = entityPickupFX2.field_174843_ax.motionY;
        double a14 = entityPickupFX.field_174843_ax.posZ;
        double a15 = entityPickupFX.field_174840_a.motionX + (a10.field_174840_a.lastTickPosX - a10.field_174840_a.motionX) * (double)a3;
        double a16 = entityPickupFX.field_174840_a.lastTickPosY + (a10.field_174840_a.motionY - a10.field_174840_a.lastTickPosY) * (double)a3 + (double)a10.field_174841_aA;
        double d = entityPickupFX.field_174840_a.prevPosZ + (a10.field_174840_a.posZ - a10.field_174840_a.prevPosZ) * (double)a3;
        double d2 = a12;
        double d3 = d2 + (a15 - d2) * (double)a11;
        double d4 = a13;
        double d5 = d4 + (a16 - d4) * (double)a11;
        double d6 = a14;
        double a17 = d6 + (a9 - d6) * (double)a11;
        int a18 = entityPickupFX.getBrightnessForRender(a3);
        int a19 = a18 % 65536;
        int a20 = a18 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a19 / 1.0f, (float)a20 / 1.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        entityPickupFX.field_174842_aB.renderEntityWithPosYaw(a10.field_174843_ax, (float)(a -= maxAge), (float)(a -= field_174843_ax), (float)(a17 -= interpPosX), a10.field_174843_ax.prevDistanceWalkedModified, a3);
    }

    @Override
    public int getFXLayer() {
        return 3;
    }
}

