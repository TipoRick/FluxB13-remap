/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.ResourceLocation;
import org.yaml.snakeyaml.Yaml$YamlIterable;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.EventRendererLivingEntity;

public class RenderPlayer
extends RendererLivingEntity {
    private boolean smallArms;

    public ResourceLocation getEntityTexture(AbstractClientPlayer a) {
        return a.getLocationCape();
    }

    public void rotateCorpse(AbstractClientPlayer a, float a2, float a3, float a4) {
        RenderPlayer a5;
        if (a.isPlayerSleeping() && a.canTriggerWalking()) {
            AbstractClientPlayer abstractClientPlayer = a;
            GlStateManager.clearColor(abstractClientPlayer.getBedOrientationInDegrees(), 0.0f, 1.0f, 0.0f);
            GlStateManager.clearColor(a5.getDeathMaxRotation(abstractClientPlayer), 0.0f, 0.0f, 1.0f);
            GlStateManager.clearColor(270.0f, 0.0f, 1.0f, 0.0f);
            return;
        }
        super.rotateCorpse(a, a2, a3, a4);
    }

    public void renderLivingAt(AbstractClientPlayer a, double a2, double a3, double a4) {
        RenderPlayer a5;
        if (a.isPlayerSleeping() && a.canTriggerWalking()) {
            AbstractClientPlayer abstractClientPlayer = a;
            super.renderLivingAt(abstractClientPlayer, a2 + (double)abstractClientPlayer.renderOffsetY, a3 + (double)a.experience, a4 + (double)a.speedOnGround);
            return;
        }
        super.renderLivingAt(a, a2, a3, a4);
    }

    @Override
    public ModelPlayer getMainModel() {
        RenderPlayer a;
        return (ModelPlayer)super.getMainModel();
    }

    private void setModelVisibilities(AbstractClientPlayer a) {
        RenderPlayer a2;
        ModelBase a3 = a2.getMainModel();
        if (a.isSpectator()) {
            ((ModelPlayer)a3).setInvisible(false);
            ((ModelPlayer)a3).bipedHeadwear.compiled = true;
            ((ModelPlayer)a3).bipedBody.compiled = true;
            return;
        }
        ItemStack a4 = a.inventory.getItemStack();
        ModelBase modelBase = a3;
        ModelBase modelBase2 = a3;
        ((ModelPlayer)a3).setInvisible(true);
        ((ModelPlayer)a3).bipedBody.compiled = a.isWearing(EnumPlayerModelParts.RIGHT_SLEEVE);
        ((ModelPlayer)a3).bipedBodyWear.compiled = a.isWearing(EnumPlayerModelParts.JACKET);
        ((ModelPlayer)a3).bipedLeftArmwear.compiled = a.isWearing(EnumPlayerModelParts.HAT);
        ((ModelPlayer)a3).bipedDeadmau5Head.compiled = a.isWearing(EnumPlayerModelParts.LEFT_PANTS_LEG);
        ((ModelPlayer)modelBase2).bipedRightLegwear.compiled = a.isWearing(EnumPlayerModelParts.LEFT_SLEEVE);
        ((ModelPlayer)modelBase2).bipedLeftLegwear.compiled = a.isWearing(EnumPlayerModelParts.RIGHT_PANTS_LEG);
        ((ModelPlayer)modelBase2).smallArms = false;
        ((ModelPlayer)modelBase).bipedBodyWear = (ModelRenderer)false;
        ((ModelPlayer)modelBase).bipedRightLegwear = (ModelRenderer)a.isSilent();
        if (a4 == null) {
            ((ModelPlayer)a3).bipedCape = (ModelRenderer)false;
            return;
        }
        ((ModelPlayer)a3).bipedCape = (ModelRenderer)true;
        if (a.getTotalArmorValue() > 0) {
            EnumAction a5 = a4.getItemUseAction();
            if (a5 == EnumAction.BOW) {
                ((ModelPlayer)a3).bipedCape = (ModelRenderer)3;
                return;
            }
            if (a5 == EnumAction.EAT) {
                ((ModelPlayer)a3).bipedBodyWear = (ModelRenderer)true;
            }
        }
    }

    @Override
    public void transformHeldFull3DItemLayer() {
        GlStateManager.translate(0.0f, 0.1875f, 0.0f);
    }

    public void renderRightArm(AbstractClientPlayer a) {
        RenderPlayer a2;
        GlStateManager.color(1.0f, 1.0f, 1.0f);
        RenderPlayer renderPlayer = a2;
        ModelBase a3 = renderPlayer.getMainModel();
        renderPlayer.setModelVisibilities(a);
        ModelBase modelBase = a3;
        ((ModelPlayer)a3).bipedLeftArm = 0.0f;
        ((ModelPlayer)modelBase).bipedRightLegwear = (ModelRenderer)false;
        ((ModelPlayer)modelBase).setRotationAngles(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, a);
        ((ModelPlayer)modelBase).renderRightArm();
    }

    public void doRender(AbstractClientPlayer a, double a2, double a3, double a4, float a5, float a6) {
        RenderPlayer a7;
        SafeRepresenter$RepresentEnum.method238(new EventRendererLivingEntity(a));
        if (!a.isBlocking() || a7.logger.pointedEntity == a) {
            double a8 = a3;
            if (a.isSilent() && !(a instanceof EntityPlayerSP)) {
                a8 = a3 - 0.125;
            }
            a7.setModelVisibilities(a);
            super.doRender(a, a2, a8, a4, a5, a6);
        }
        Yaml$YamlIterable a9 = new Yaml$YamlIterable(a);
        SafeRepresenter$RepresentEnum.method238(a9);
    }

    public void preRenderCallback(AbstractClientPlayer a, float a2) {
        GlStateManager.scale(0.9375f, 0.9375f, 0.9375f);
    }

    public RenderPlayer(RenderManager a) {
        a2(a, false);
        RenderPlayer a2;
    }

    /*
     * WARNING - void declaration
     */
    public void renderOffsetLivingLabel(AbstractClientPlayer a, double a2, double a3, double a4, String a5, float a6, double a7) {
        RenderPlayer a8;
        if (a7 < 100.0) {
            Scoreboard a9 = a.getWorldScoreboard();
            ScoreObjective a10 = a9.getObjectiveInDisplaySlot(2);
            if (a10 != null) {
                void a11;
                Score score = a9.getValueFromObjective(a.getName(), a10);
                a8.renderLivingLabel(a, a11.getScorePoints() + " " + a10.getName(), a2, a3, a4, 64);
                a3 += (double)((float)a8.getFontRendererFromRenderManager().FONT_HEIGHT * 1.15f * a6);
            }
        }
        super.renderOffsetLivingLabel(a, a2, a3, a4, a5, a6, a7);
    }

    public void renderLeftArm(AbstractClientPlayer a) {
        RenderPlayer a2;
        GlStateManager.color(1.0f, 1.0f, 1.0f);
        RenderPlayer renderPlayer = a2;
        ModelBase a3 = renderPlayer.getMainModel();
        renderPlayer.setModelVisibilities(a);
        ModelBase modelBase = a3;
        ((ModelPlayer)a3).bipedRightLegwear = (ModelRenderer)false;
        ((ModelPlayer)modelBase).bipedLeftArm = 0.0f;
        ((ModelPlayer)modelBase).setRotationAngles(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, a);
        ((ModelPlayer)modelBase).renderLeftArm();
    }

    /*
     * WARNING - void declaration
     */
    public RenderPlayer(RenderManager renderManager, boolean bl) {
        void a;
        void a2;
        RenderPlayer a3;
        RenderPlayer renderPlayer = a3;
        super((RenderManager)a2, new ModelPlayer(0.0f, (boolean)a), 0.5f);
        renderPlayer.smallArms = bl;
        RenderPlayer renderPlayer2 = a3;
        renderPlayer.removeLayer(new LayerBipedArmor(a3));
        RenderPlayer renderPlayer3 = a3;
        RenderPlayer renderPlayer4 = a3;
        renderPlayer4.removeLayer(new LayerHeldItem(renderPlayer4));
        RenderPlayer renderPlayer5 = a3;
        RenderPlayer renderPlayer6 = a3;
        renderPlayer6.removeLayer(new LayerArrow(renderPlayer6));
        RenderPlayer renderPlayer7 = a3;
        RenderPlayer renderPlayer8 = a3;
        renderPlayer8.removeLayer(new LayerDeadmau5Head(renderPlayer8));
        RenderPlayer renderPlayer9 = a3;
        RenderPlayer renderPlayer10 = a3;
        renderPlayer10.removeLayer(new LayerCape(renderPlayer10));
        RenderPlayer renderPlayer11 = a3;
        RenderPlayer renderPlayer12 = a3;
        renderPlayer12.removeLayer(new LayerCustomHead(((ModelPlayer)renderPlayer12.getMainModel()).bipedHeadwear));
    }
}

