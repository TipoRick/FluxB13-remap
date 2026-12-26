/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelVillager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.ResourceLocation;

public class RenderVillager
extends RenderLiving {
    private static final ResourceLocation villagerTextures;
    private static final ResourceLocation farmerVillagerTextures;
    private static final ResourceLocation librarianVillagerTextures;
    private static final ResourceLocation priestVillagerTextures;
    private static final ResourceLocation smithVillagerTextures;
    private static final ResourceLocation butcherVillagerTextures;

    /*
     * Enabled aggressive block sorting
     */
    public ResourceLocation getEntityTexture(EntityVillager a) {
        switch (a.getProfession()) {
            case 0: {
                return smithVillagerTextures;
            }
            case 1: {
                return priestVillagerTextures;
            }
            case 2: {
                return butcherVillagerTextures;
            }
            case 3: {
                return librarianVillagerTextures;
            }
            case 4: {
                return villagerTextures;
            }
        }
        return farmerVillagerTextures;
    }

    @Override
    public ModelVillager getMainModel() {
        RenderVillager a;
        return (ModelVillager)super.getMainModel();
    }

    static {
        farmerVillagerTextures = new ResourceLocation("textures/entity/villager/villager.png");
        smithVillagerTextures = new ResourceLocation("textures/entity/villager/farmer.png");
        priestVillagerTextures = new ResourceLocation("textures/entity/villager/librarian.png");
        butcherVillagerTextures = new ResourceLocation("textures/entity/villager/priest.png");
        librarianVillagerTextures = new ResourceLocation("textures/entity/villager/smith.png");
        villagerTextures = new ResourceLocation("textures/entity/villager/butcher.png");
    }

    public void preRenderCallback(EntityVillager a, float a2) {
        float f;
        float a3 = 0.9375f;
        if (a.getGrowingAge() < 0) {
            f = a3 = (float)((double)a3 * 0.5);
            a.butcherVillagerTextures = (ResourceLocation)0.25f;
        } else {
            a.butcherVillagerTextures = (ResourceLocation)0.5f;
            f = a3;
        }
        float f2 = a3;
        GlStateManager.scale(f, f2, f2);
    }

    public RenderVillager(RenderManager renderManager) {
        super(renderManager, new ModelVillager(0.0f), 0.5f);
        RenderVillager a;
        RenderVillager renderVillager = this;
        RenderVillager renderVillager2 = a;
        renderVillager2.removeLayer(new LayerCustomHead(renderVillager2.getMainModel().villagerArms));
    }
}

