/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntityMobSpawner;

public class TileEntityMobSpawnerRenderer
extends TileEntitySpecialRenderer {
    public TileEntityMobSpawnerRenderer() {
        TileEntityMobSpawnerRenderer a;
    }

    /*
     * WARNING - void declaration
     */
    public static void renderMob(MobSpawnerBaseLogic a, double a2, double a3, double a4, float a5) {
        MobSpawnerBaseLogic mobSpawnerBaseLogic = a;
        Entity a6 = mobSpawnerBaseLogic.func_180612_a(mobSpawnerBaseLogic.getSpawnerWorld());
        if (a6 != null) {
            void a7;
            float f = 0.4375f;
            GlStateManager.translate(0.0f, 0.4f, 0.0f);
            GlStateManager.clearColor((float)(a.getMobRotation() + (a.getPrevMobRotation() - a.getMobRotation()) * (double)a5) * 10.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.clearColor(-30.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.translate(0.0f, -0.4f, 0.0f);
            void v1 = a7;
            GlStateManager.scale((float)v1, (float)v1, (float)v1);
            a6.setLocationAndAngles(a2, a3, a4, 0.0f, 0.0f);
            Minecraft.getMinecraft().getRenderManager().renderEntityWithPosYaw(a6, 0.0, 0.0, 0.0, 0.0f, a5);
        }
    }

    public void renderTileEntityAt(TileEntityMobSpawner a, double a2, double a3, double a4, float a5, int a6) {
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2 + 0.5f, (float)a3, (float)a4 + 0.5f);
        TileEntityMobSpawnerRenderer.renderMob(a.getSpawnerBaseLogic(), a2, a3, a4, a5);
        GlStateManager.pushMatrix();
    }
}

