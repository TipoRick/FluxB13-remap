/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;

public class RenderRabbit
extends RenderLiving {
    private static final ResourceLocation BROWN;
    private static final ResourceLocation WHITE;
    private static final ResourceLocation BLACK;
    private static final ResourceLocation GOLD;
    private static final ResourceLocation SALT;
    private static final ResourceLocation WHITE_SPLOTCHED;
    private static final ResourceLocation TOAST;
    private static final ResourceLocation CAERBANNOG;

    public ResourceLocation getEntityTexture(EntityRabbit a) {
        String a2 = EnumChatFormatting.getTextWithoutFormattingCodes(a.getSplashSound());
        if (a2 != null && a2.equals("Toast")) {
            return CAERBANNOG;
        }
        switch (a.getMoveTypeDuration()) {
            default: {
                return SALT;
            }
            case 1: {
                while (false) {
                }
                return WHITE;
            }
            case 2: {
                return TOAST;
            }
            case 3: {
                return GOLD;
            }
            case 4: {
                return WHITE_SPLOTCHED;
            }
            case 5: {
                return BLACK;
            }
            case 99: {
                return BROWN;
            }
        }
    }

    static {
        SALT = new ResourceLocation("textures/entity/rabbit/brown.png");
        WHITE = new ResourceLocation("textures/entity/rabbit/white.png");
        TOAST = new ResourceLocation("textures/entity/rabbit/black.png");
        WHITE_SPLOTCHED = new ResourceLocation("textures/entity/rabbit/gold.png");
        BLACK = new ResourceLocation("textures/entity/rabbit/salt.png");
        GOLD = new ResourceLocation("textures/entity/rabbit/white_splotched.png");
        CAERBANNOG = new ResourceLocation("textures/entity/rabbit/toast.png");
        BROWN = new ResourceLocation("textures/entity/rabbit/caerbannog.png");
    }

    public RenderRabbit(RenderManager a, ModelBase a2, float a3) {
        super(a, a2, a3);
        RenderRabbit a4;
    }
}

