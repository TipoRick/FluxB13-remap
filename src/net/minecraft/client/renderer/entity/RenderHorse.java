/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer.entity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.ResourceLocation;

public class RenderHorse
extends RenderLiving {
    private static final ResourceLocation whiteHorseTextures;
    private static final ResourceLocation muleTextures;
    private static final ResourceLocation donkeyTextures;
    private static final Map field_110852_a;
    private static final ResourceLocation zombieHorseTextures;
    private static final ResourceLocation skeletonHorseTextures;

    public void preRenderCallback(EntityHorse a, float a2) {
        RenderHorse a3;
        float f;
        float a4 = 1.0f;
        int a5 = a.getHorseType();
        if (a5 == 1) {
            f = a4 = a4 * 0.87f;
        } else {
            if (a5 == 2) {
                a4 *= 0.92f;
            }
            f = a4;
        }
        float f2 = a4;
        GlStateManager.scale(f, f2, f2);
        super.preRenderCallback(a, a2);
    }

    private ResourceLocation getEntityTexture(EntityHorse a) {
        EntityHorse entityHorse = a;
        String a2 = entityHorse.getOwnerId();
        if (!entityHorse.isOnLadder()) {
            return null;
        }
        ResourceLocation a3 = (ResourceLocation)field_110852_a.get(a2);
        if (a3 == null) {
            Minecraft.getMinecraft().getTextureManager().loadTexture(a3 = new ResourceLocation(a2), new LayeredTexture(a.getVariantTexturePaths()));
            field_110852_a.put(a2, a3);
        }
        return a3;
    }

    public RenderHorse(RenderManager a, ModelHorse a2, float a3) {
        super(a, a2, a3);
        RenderHorse a4;
    }

    static {
        field_110852_a = Maps.newHashMap();
        muleTextures = new ResourceLocation("textures/entity/horse/horse_white.png");
        zombieHorseTextures = new ResourceLocation("textures/entity/horse/mule.png");
        donkeyTextures = new ResourceLocation("textures/entity/horse/donkey.png");
        skeletonHorseTextures = new ResourceLocation("textures/entity/horse/horse_zombie.png");
        whiteHorseTextures = new ResourceLocation("textures/entity/horse/horse_skeleton.png");
    }

    public ResourceLocation func_110848_b(EntityHorse a) {
        RenderHorse a2;
        if (!a.func_110239_cn()) {
            switch (a.getHorseType()) {
                default: {
                    return muleTextures;
                }
                case 1: {
                    while (false) {
                    }
                    return donkeyTextures;
                }
                case 2: {
                    return zombieHorseTextures;
                }
                case 3: {
                    return skeletonHorseTextures;
                }
                case 4: {
                    return whiteHorseTextures;
                }
            }
        }
        return a2.getEntityTexture(a);
    }
}

