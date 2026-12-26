/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderEntity
extends Render {
    @Override
    public ResourceLocation getEntityTexture(Entity a) {
        return null;
    }

    @Override
    public void doRender(Entity a, double a2, double a3, double a4, float a5, float a6) {
        RenderEntity a7;
        GlStateManager.disableRescaleNormal();
        Entity entity = a;
        RenderEntity.renderOffsetAABB(entity.getEntityBoundingBox(), a2 - a.motionX, a3 - a.lastTickPosY, a4 - a.prevPosZ);
        GlStateManager.pushMatrix();
        super.doRender(entity, a2, a3, a4, a5, a6);
    }

    public RenderEntity(RenderManager a) {
        super(a);
        RenderEntity a2;
    }
}

