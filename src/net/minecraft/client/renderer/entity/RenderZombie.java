/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.model.ModelZombieVillager;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderZombie$1;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerVillagerArmor;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.util.ResourceLocation;

public class RenderZombie
extends RenderBiped {
    private static final ResourceLocation zombieTextures = new ResourceLocation("textures/entity/zombie/zombie.png");
    private final ModelBiped field_82434_o;
    private static final ResourceLocation zombieVillagerTextures = new ResourceLocation("textures/entity/zombie/zombie_villager.png");
    private final List field_177121_n;
    private final ModelZombieVillager zombieVillagerModel;
    private final List field_177122_o;

    public void doRender(EntityZombie a, double a2, double a3, double a4, float a5, float a6) {
        RenderZombie a7;
        a7.func_82427_a(a);
        super.renderLeash(a, a2, a3, a4, a5, a6);
    }

    private void func_82427_a(EntityZombie a) {
        RenderZombie renderZombie;
        RenderZombie a2;
        if (a.isConverting()) {
            RenderZombie renderZombie2 = a2;
            renderZombie = renderZombie2;
            renderZombie2.zombieVillagerModel = renderZombie2.zombieVillagerModel;
            renderZombie2.zombieTextures = renderZombie2.field_177121_n;
        } else {
            RenderZombie renderZombie3 = a2;
            renderZombie = renderZombie3;
            renderZombie3.zombieVillagerModel = renderZombie3.field_82434_o;
            renderZombie3.zombieTextures = renderZombie3.field_177122_o;
        }
        renderZombie.field_177121_n = a2.zombieVillagerModel;
    }

    public ResourceLocation getEntityTexture(EntityZombie a) {
        if (a.isConverting()) {
            return zombieVillagerTextures;
        }
        return zombieTextures;
    }

    public void rotateCorpse(EntityZombie a, float a2, float a3, float a4) {
        RenderZombie a5;
        if (a.isChild()) {
            a3 += (float)(Math.cos((double)a.chunkCoordY * 3.25) * Math.PI * 0.25);
        }
        super.rotateCorpse(a, a2, a3, a4);
    }

    public RenderZombie(RenderManager a) {
        RenderZombie a2;
        RenderZombie renderZombie = a2;
        super(a, new ModelZombie(), 0.5f, 1.0f);
        LayerRenderer a3 = (LayerRenderer)renderZombie.zombieTextures.get(0);
        RenderZombie renderZombie2 = a2;
        renderZombie2.field_82434_o = renderZombie2.field_177121_n;
        RenderZombie renderZombie3 = a2;
        renderZombie3.zombieVillagerModel = new ModelZombieVillager();
        RenderZombie renderZombie4 = a2;
        renderZombie2.removeLayer(new LayerHeldItem(a2));
        RenderZombie renderZombie5 = a2;
        RenderZombie$1 a4 = new RenderZombie$1(renderZombie5, renderZombie5);
        a2.removeLayer(a4);
        a2.field_177122_o = Lists.newArrayList((Iterable)((Object)a2.zombieTextures));
        if (a3 instanceof LayerCustomHead) {
            a2.addLayer(a3);
            RenderZombie renderZombie6 = a2;
            RenderZombie renderZombie7 = a2;
            renderZombie7.removeLayer(new LayerCustomHead(renderZombie7.zombieVillagerModel.bipedHeadwear));
        }
        a2.addLayer(a4);
        RenderZombie renderZombie8 = a2;
        RenderZombie renderZombie9 = a2;
        renderZombie9.removeLayer(new LayerVillagerArmor(renderZombie9));
        a2.field_177121_n = Lists.newArrayList((Iterable)((Object)a2.zombieTextures));
    }
}

