/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.util.EnumChatFormatting;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.Flux;
import today.flux.event.DrawTextEvent;
import today.flux.event.NameTagRenderEvent;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class1582;
import today.flux.misc.Class1671;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.AntiBots;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;
import today.flux.utility.Wrapper;

public class NameTags
extends Module {
    private static final String text;
    public static FloatValue scale;
    public static BooleanValue armor;
    public static BooleanValue botInvis;
    public static BooleanValue health;
    public static BooleanValue distance;
    private static final String text2;

    private void method682(ItemStack a, int a2, int a3) {
        NameTags a4;
        GlStateManager.disableRescaleNormal();
        GlStateManager.enableTexture2D();
        NameTags nameTags = a4;
        nameTags.mc.getRenderItem().zLevel = -150.0f;
        GlStateManager.enableDepth();
        nameTags.mc.getRenderItem().renderItemIntoGUI(a, a2, a3);
        nameTags.mc.getRenderItem().renderItemOverlays(a4.mc.standardGalacticFontRenderer, a, a2, a3);
        GlStateManager.disableFog();
        a4.mc.getRenderItem().zLevel = 0.0f;
        GlStateManager.<clinit>();
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        GlStateManager.enableColorMaterial();
        GlStateManager.disableAlpha();
        a4.method689(a, a2, a3);
        GlStateManager.enableColorLogic();
        GlStateManager.disableLighting();
        GlStateManager.scale(2.0f, 2.0f, 2.0f);
        GlStateManager.disableTexture2D();
        GlStateManager.pushMatrix();
    }

    @EventTarget
    private void onEvent2020(NameTagRenderEvent a) {
        NameTags a2;
        if (a.getEntity() instanceof EntityPlayer && a2.method687((EntityPlayer)a.getEntity())) {
            a.setCancelled(true);
        }
    }

    public NameTags() {
        super("NameTags", Category.category5, false, new SubModule[0]);
        NameTags a;
    }

    private String method684(EntityLivingBase a) {
        NameTags a2;
        double d;
        String a3 = a.getDisplayName().getUnformattedTextForChat();
        if (Flux.fluxClient.getClass1452().method1087(a.getSplashSound())) {
            a3 = a3.replace(a.getDisplayName().getUnformattedTextForChat(), (Object)((Object)EnumChatFormatting.GRAY) + a.getSplashSound());
        }
        double a4 = Class1582.method1476((double)a.getSoundPitch() / 2.0, 2);
        EnumChatFormatting a5 = d >= 6.0 ? EnumChatFormatting.BLUE : (a4 >= 2.0 ? EnumChatFormatting.DARK_GRAY : EnumChatFormatting.RED);
        a3 = (distance.getValue() != false ? (Object)((Object)EnumChatFormatting.GOLD) + "[" + (int)a.getDistanceToEntity(a2.mc.thePlayer) + "m] " : "") + (Object)((Object)EnumChatFormatting.BOLD) + a3 + " " + (health.getValue() != false ? new StringBuilder().insert(0, "").append((Object)a5).append(a4).toString() : "");
        DrawTextEvent a6 = new DrawTextEvent(a3);
        SafeRepresenter$RepresentEnum.method238(a6);
        a3 = a6.text;
        return a3;
    }

    static {
        text2 = "pro";
        text = "sha";
        scale = new FloatValue("NameTags", "Scale", 1.0f, 0.1f, 1.0f, 0.1f);
        botInvis = new BooleanValue("NameTags", "Bot & Invis", false);
        health = new BooleanValue("NameTags", "Health", true);
        distance = new BooleanValue("NameTags", "Distance", true);
        armor = new BooleanValue("NameTags", "Armor", true);
    }

    private void method685(EntityPlayer a) {
        NameTags a2;
        ItemStack a3;
        ItemStack a4;
        int a5;
        int a6 = 0;
        int n = a5 = 3;
        while (n >= 0) {
            a4 = a.inventory.armorInventory[a5];
            if (a4 != null) {
                a6 -= 8;
            }
            n = --a5;
        }
        if (a.getItemInUse() != null) {
            a6 -= 8;
            a3 = a.getItemInUse().copy();
            if (a3.isOnItemFrame() && (a3.getItem() instanceof ItemTool || a3.getItem() instanceof ItemArmor)) {
                a3.itemDamage = 1;
            }
            int n2 = a6;
            a6 += 16;
            a2.method682(a3, n2, -26);
        }
        int n3 = a5 = 3;
        while (n3 >= 0) {
            a4 = a.inventory.armorInventory[a5];
            if (a4 != null) {
                a3 = a4.copy();
                if (a3.isOnItemFrame() && (a3.getItem() instanceof ItemTool || a3.getItem() instanceof ItemArmor)) {
                    a3.itemDamage = 1;
                }
                int n4 = a6;
                a6 += 16;
                a2.method682(a3, n4, -26);
            }
            n3 = --a5;
        }
    }

    private int method686(EntityPlayer a) {
        int a2 = new Color(0xFFFFFF).getRGB();
        if (Flux.fluxClient.getClass1452().method1087(a.getName())) {
            return -11157267;
        }
        if (a.isInvisible()) {
            a2 = -1113785;
        }
        return a2;
    }

    private boolean method687(EntityPlayer a) {
        if (a.isInvisible() && !botInvis.getValue().booleanValue()) {
            return false;
        }
        if (!AntiBots.method11(a) && !botInvis.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private double method688(double d, double d2, float f) {
        void a;
        void a2;
        void v0 = a2;
        return (double)(v0 + (d2 - v0) * (double)a);
    }

    private void method689(ItemStack a, int a2, int a3) {
        try {
            NameTags a4;
            int a5;
            int a6;
            int a7;
            int a8 = a3 - 24;
            int a9 = new Color(0xFFFFFF).getRGB();
            if (a.getItem() instanceof ItemArmor) {
                a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.lure.effectId, a);
                a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.looting.effectId, a);
                a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.luckOfTheSea.effectId, a);
                int a10 = EnchantmentHelper.getEnchantmentLevel(Enchantment.aquaAffinity.effectId, a);
                int a11 = EnchantmentHelper.getEnchantmentLevel(Enchantment.depthStrider.effectId, a);
                int a12 = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, a);
                int a13 = EnchantmentHelper.getEnchantmentLevel(Enchantment.respiration.effectId, a);
                if (a7 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "pro").append(a7).toString(), a2 * 2, n, a9);
                }
                if (a13 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.respiration.getName().substring(0, 3)).append(a13).toString(), a2 * 2, n, a9);
                }
                if (a6 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.looting.getName().substring(0, 3)).append(a6).toString(), a2 * 2, n, a9);
                }
                if (a5 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.luckOfTheSea.getName().substring(0, 3)).append(a5).toString(), a2 * 2, n, a9);
                }
                if (a10 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.efficiency.getName().substring(0, 3)).append(a10).toString(), a2 * 2, n, a9);
                }
                if (a11 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.depthStrider.getName().substring(0, 3)).append(a11).toString(), a2 * 2, n, a9);
                }
                if (a12 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.power.getName().substring(0, 3)).append(a12).toString(), a2 * 2, n, a9);
                }
            }
            if (a.getItem() instanceof ItemBow) {
                a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.fortune.effectId, a);
                a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, a);
                a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.featherFalling.effectId, a);
                if (a7 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.fortune.getName().substring(0, 3)).append(a7).toString(), a2 * 2, n, a9);
                }
                if (a6 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.sharpness.getName().substring(0, 3)).append(a6).toString(), a2 * 2, n, a9);
                }
                if (a5 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.featherFalling.getName().substring(0, 3)).append(a5).toString(), a2 * 2, n, a9);
                }
            }
            if (a.getItem() instanceof ItemPickaxe) {
                a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, a);
                a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.fireProtection.effectId, a);
                if (a7 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.flame.getName().substring(0, 3)).append(a7).toString(), a2 * 2, n, a9);
                }
                if (a6 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.fireProtection.getName().substring(0, 3)).append(a6).toString(), a2 * 2, n, a9);
                }
            }
            if (a.getItem() instanceof ItemAxe) {
                a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.blastProtection.effectId, a);
                a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, a);
                a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, a);
                if (a7 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.blastProtection.getName().substring(0, 3)).append(a7).toString(), a2 * 2, n, a9);
                }
                if (a6 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.efficiency.getName().substring(0, 3)).append(a6).toString(), a2 * 2, n, a9);
                }
                if (a5 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.flame.getName().substring(0, 3)).append(a5).toString(), a2 * 2, n, a9);
                }
            }
            if (a.getItem() instanceof ItemSword) {
                a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.blastProtection.effectId, a);
                a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.infinity.effectId, a);
                a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, a);
                if (a7 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "sha").append(a7).toString(), a2 * 2, n, a9);
                }
                if (a6 > 0) {
                    int n = a8;
                    a8 += 8;
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.infinity.getName().substring(0, 3)).append(a6).toString(), a2 * 2, n, a9);
                }
                if (a5 > 0) {
                    a4.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, Enchantment.efficiency.getName().substring(0, 3)).append(a5).toString(), a2 * 2, a8, a9);
                    a8 += 8;
                    return;
                }
            }
        }
        catch (Exception a14) {
            a14.printStackTrace();
        }
    }

    @EventTarget(\ue680=4)
    private void onEvent2897(WorldRenderEvent a) {
        NameTags a2;
        if (a2.mc.theWorld == null) {
            return;
        }
        for (EntityPlayer a3 : Class1671.method1628()) {
            if (!a2.method687(a3)) continue;
            double a4 = a3.isSilent() ? -0.25 : 0.0;
            EntityPlayer entityPlayer = a3;
            EntityPlayer entityPlayer2 = a3;
            double a5 = entityPlayer.prevCameraPitch + (entityPlayer2.movedDistance - a3.prevCameraPitch) * (double)Wrapper.timer.elapsedPartialTicks - a2.mc.getRenderManager().getRenderPosY();
            double a6 = entityPlayer2.attributeMap + a4 + (a3.renderOffsetY + a4 - (a3.attributeMap + a4)) * (double)Wrapper.timer.elapsedPartialTicks - a2.mc.getRenderManager().getRenderPosX();
            NameTags nameTags = a2;
            reference var10_7 = entityPlayer.foodStats + (a3.limbSwingAmount - a3.foodStats) * (double)Wrapper.timer.elapsedPartialTicks - nameTags.mc.getRenderManager().getViewerPosX();
            Wrapper.mc.entityRenderer.renderHand(Wrapper.timer.elapsedPartialTicks, 0);
            nameTags.method691(a3, a5, a6, (double)var10_7, a.getFloatValue());
        }
    }

    /*
     * WARNING - void declaration
     */
    private void method691(EntityPlayer a, double a2, double a3, double a4, float a5) {
        void a6;
        void a7;
        void a8;
        double d;
        NameTags a9;
        double d2 = a3 + 0.7;
        Entity a10 = a9.mc.getRenderViewEntity();
        NameTags nameTags = a9;
        NameTags nameTags2 = a9;
        Entity entity = a10;
        double a11 = a10.lastTickPosX;
        double d3 = entity.motionY;
        double a12 = entity.posZ;
        entity.lastTickPosX = nameTags2.method688(a10.posX, a10.lastTickPosX, a5);
        a10.motionY = nameTags2.method688(a10.entityRiderPitchDelta, a10.motionY, a5);
        a10.posZ = nameTags.method688(a10.entityRiderYawDelta, a10.posZ, a5);
        double a13 = a10.getDistance(a2 + a9.mc.getRenderManager().viewerPosZ, a3 + a9.mc.getRenderManager().viewerPosY, a4 + a9.mc.getRenderManager().renderPosZ);
        int a14 = nameTags.mc.standardGalacticFontRenderer.getStringWidth(a9.method684(a)) / 2;
        double a15 = (double)(0.004f * scale.getFloatValue().floatValue()) * a13;
        if (d < 0.01) {
            a15 = 0.01;
        }
        GlStateManager.disableRescaleNormal();
        GlStateManager.pushAttrib();
        GlStateManager.doPolygonOffset(1.0f, -1500000.0f);
        GlStateManager.disableAlpha();
        GlStateManager.translate((float)a2, (float)a8 + 1.4f, (float)a4);
        NameTags nameTags3 = a9;
        GlStateManager.clearColor(-nameTags3.mc.getRenderManager().playerViewX, 0.0f, 1.0f, 0.0f);
        float f = nameTags3.mc.gameSettings.intValue23 == 2 ? -1.0f : 1.0f;
        NameTags nameTags4 = a9;
        GlStateManager.clearColor(nameTags4.mc.getRenderManager().playerViewY, (float)a7, 0.0f, 0.0f);
        GlStateManager.translate(-a15, -a15, a15);
        RenderUtil.method652(-a14 - 2, -(a9.mc.standardGalacticFontRenderer.FONT_HEIGHT + 3), (float)a14 + 2.0f, 2.0f, (float)a15, new Color(25, 25, 25, 160).getRGB(), new Color(0, 0, 0, 180).getRGB());
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glDepthMask((boolean)false);
        nameTags4.mc.standardGalacticFontRenderer.drawStringWithShadow(a9.method684(a), -a14, -a9.mc.standardGalacticFontRenderer.FONT_HEIGHT, a9.method686(a));
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glDepthMask((boolean)true);
        if (armor.getValue().booleanValue()) {
            a9.method685(a);
            GlStateManager.<clinit>();
            GlStateManager.disableTexture2D();
        }
        GlStateManager.disableAlpha();
        Entity entity2 = a10;
        a10.lastTickPosX = a11;
        entity2.motionY = a6;
        entity2.posZ = a12;
        GlStateManager.doPolygonOffset(1.0f, 1500000.0f);
        GlStateManager.loadIdentity();
        GlStateManager.pushMatrix();
    }
}

