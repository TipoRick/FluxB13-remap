/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.EXTFramebufferObject
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.glu.Cylinder
 */
package today.flux.gui.clickgui.classic;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;
import today.flux.Flux;
import today.flux.misc.Class1542;
import today.flux.misc.Class2798;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.implement.Misc.MurderMystery;
import today.flux.utility.Wrapper;

public class RenderUtil {
    /*
     * WARNING - void declaration
     */
    public static double method597(double d, double d2, float f, double d3) {
        void a;
        void a2;
        double a3;
        double d4 = a3;
        return d4 + (d2 - d4) * (double)a2 - a;
    }

    /*
     * WARNING - void declaration
     */
    public static void method598(float a, float a2, float a3, float a4, float a5, int a6, int a7) {
        void a8;
        float a9 = (float)(a6 >> 24 & 0xFF) / 255.0f;
        float a10 = (float)(a6 >> 16 & 0xFF) / 255.0f;
        float a11 = (float)(a6 >> 8 & 0xFF) / 255.0f;
        float a12 = (float)(a6 & 0xFF) / 255.0f;
        GlStateManager.disableRescaleNormal();
        RenderUtil.method622(a, a2, a3, a4, new Color(a10, a11, a12, a9));
        GlStateManager.enableFog();
        GlStateManager.enableRescaleNormal();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(a10, a11, a12, a9);
        if (a5 == 1.0f) {
            GL11.glEnable((int)2848);
        }
        GL11.glLineWidth((float)a5);
        Tessellator a13 = Tessellator.getInstance();
        WorldRenderer worldRenderer = a13.getWorldRenderer();
        void v0 = a8;
        v0.begin(1, DefaultVertexFormats.POSITION_TEX);
        v0.pos(a, a2, 0.0);
        a8.pos(a, a4, 0.0);
        a8.pos(a3, a4, 0.0);
        a8.pos(a3, a2, 0.0);
        a8.pos(a, a2, 0.0);
        a8.pos(a3, a2, 0.0);
        a8.pos(a, a4, 0.0);
        a8.pos(a3, a4, 0.0);
        a13.<clinit>();
        GL11.glLineWidth((float)2.0f);
        if (a5 == 1.0f) {
            GL11.glDisable((int)2848);
        }
        GlStateManager.disableNormalize();
        GlStateManager.<clinit>();
        GlStateManager.pushMatrix();
    }

    public static ScaledResolution method599() {
        return new ScaledResolution(Wrapper.mc);
    }

    @Deprecated
    public static int method600() {
        return new ScaledResolution(Minecraft.getMinecraft()).getScaledWidth();
    }

    public static void method601(float a) {
        GL11.glDisable((int)3008);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)2884);
        GL11.glEnable((int)2848);
        GL11.glHint((int)3154, (int)4354);
        GL11.glHint((int)3155, (int)4354);
        GL11.glLineWidth((float)a);
    }

    public static void method602(double a, double a2, double a3, int a4) {
        float a5 = (float)(a4 >> 24 & 0xFF) / 255.0f;
        float a6 = (float)(a4 >> 16 & 0xFF) / 255.0f;
        float a7 = (float)(a4 >> 8 & 0xFF) / 255.0f;
        float a8 = (float)(a4 & 0xFF) / 255.0f;
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a6, (float)a7, (float)a8, (float)a5);
        RenderUtil.method651(new AxisAlignedBB(a, a2, a3, a + 0.1, a2 + 0.1, a3 + 0.1));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    @Deprecated
    public static int method603() {
        return new ScaledResolution(Minecraft.getMinecraft()).getScaledHeight();
    }

    public static void method604(Color a) {
        GL11.glColor4f((float)((float)a.getRed() / 255.0f), (float)((float)a.getGreen() / 255.0f), (float)((float)a.getBlue() / 255.0f), (float)((float)a.getAlpha() / 255.0f));
    }

    public static int method605(Entity a) {
        ScorePlayerTeam a2;
        int a3 = 0xFFFFFF;
        if (a instanceof EntityPlayer && (a2 = (ScorePlayerTeam)((EntityPlayer)a).getTeam()) != null) {
            String a4 = FontRenderer.trimStringNewline(a2.getColorPrefix());
            if (a4.length() >= 2) {
                if (!"0123456789abcdef".contains(String.valueOf(a4.charAt(1)))) {
                    return a3;
                }
                a3 = Wrapper.mc.standardGalacticFontRenderer.getColorCode(a4.charAt(1));
            }
        }
        return a3;
    }

    public static void method606() {
        RenderUtil.method645();
        GL11.glPushAttrib((int)1048575);
        GL11.glDisable((int)3008);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glLineWidth((float)3.0f);
        GL11.glEnable((int)2848);
        GL11.glEnable((int)2960);
        GL11.glClear((int)1024);
        GL11.glClearStencil((int)15);
        GL11.glStencilFunc((int)512, (int)1, (int)15);
        GL11.glStencilOp((int)7681, (int)7681, (int)7681);
        GL11.glPolygonMode((int)1032, (int)6913);
    }

    public static void method607() {
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2929);
        GL11.glDisable((int)2848);
        GL11.glHint((int)3154, (int)4352);
        GL11.glHint((int)3155, (int)4352);
    }

    public static void method608(EntityLivingBase a) {
        if (a != null) {
            int a2;
            int n = a2 = Flux.fluxClient.getClass1452().method1087(a.getSplashSound()) ? -11157267 : RenderUtil.method605(a);
            if (Class2798.murderMystery.isEnabled() && a instanceof EntityPlayer && MurderMystery.method3086((EntityPlayer)a)) {
                a2 = new Color(0xFF0010).getRGB();
            }
            if (Class2798.killAura.isEnabled() && KillAura.entityLivingBase != null && a.getPortalCooldown() == KillAura.entityLivingBase.getPortalCooldown()) {
                a2 = new Color(0xFF00AF).getRGB();
            }
            RenderUtil.method610(a2);
        }
        GL11.glDepthMask((boolean)false);
        GL11.glDisable((int)2929);
        GL11.glEnable((int)10754);
        GL11.glPolygonOffset((float)1.0f, (float)-2000000.0f);
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, 240.0f, 240.0f);
    }

    public static String method609(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 3;
        int n5 = 4 << 4 ^ (3 ^ 5) << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public static void method610(int a) {
        float a2 = (float)(a >> 24 & 0xFF) / 255.0f;
        float a3 = (float)(a >> 16 & 0xFF) / 255.0f;
        float a4 = (float)(a >> 8 & 0xFF) / 255.0f;
        float a5 = (float)(a & 0xFF) / 255.0f;
        GL11.glColor4f((float)a3, (float)a4, (float)a5, (float)(a2 == 0.0f ? 1.0f : a2));
    }

    @Deprecated
    public static void method611(float a, float a2, float a3, float a4) {
        GL11.glBegin((int)7);
        GL11.glVertex2f((float)a, (float)a4);
        GL11.glVertex2f((float)a3, (float)a4);
        GL11.glVertex2f((float)a3, (float)a2);
        GL11.glVertex2f((float)a, (float)a2);
        GL11.glEnd();
    }

    public static void method612(float a, float a2, float a3, int a4) {
        int a5;
        RenderUtil.method660();
        RenderUtil.method610(a4);
        int a6 = (int)Math.min(Math.max(a3, 45.0f), 360.0f);
        GL11.glBegin((int)9);
        int n = a5 = 0;
        while (n < a6) {
            double a7 = Math.PI * 2 * (double)a5 / (double)a6;
            GL11.glVertex2d((double)((double)a + Math.sin(a7) * (double)a3), (double)((double)a2 + Math.cos(a7) * (double)a3));
            n = ++a5;
        }
        GL11.glEnd();
        RenderUtil.method607();
        RenderUtil.method636(a, a2, a3, 1.5f, 0xFFFFFF);
    }

    public static void method613(double a, double a2, double a3, double a4) {
        GL11.glBegin((int)7);
        GL11.glVertex2f((float)((float)a), (float)((float)a4));
        GL11.glVertex2f((float)((float)a3), (float)((float)a4));
        GL11.glVertex2f((float)((float)a3), (float)((float)a2));
        GL11.glVertex2f((float)((float)a), (float)((float)a2));
        GL11.glEnd();
    }

    public static void method614(int a, double a2, double a3, double a4) {
        AxisAlignedBB a5 = new AxisAlignedBB(a2 - 0.4, a3, a4 - 0.4, a2 + 0.4, a3 + 2.0, a4 + 0.4);
        GlStateManager.disableRescaleNormal();
        GlStateManager.scale(a2, a3, a4);
        GlStateManager.scale(-a2, -a3, -a4);
        RenderUtil.method601(1.0f);
        RenderUtil.method610(a);
        RenderUtil.method615(a5);
        RenderUtil.method641();
        GlStateManager.pushMatrix();
    }

    public static void method615(AxisAlignedBB a) {
        WorldRenderer a2;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = a2 = tessellator.getWorldRenderer();
        AxisAlignedBB axisAlignedBB = a;
        WorldRenderer worldRenderer2 = a2;
        a2.begin(3, DefaultVertexFormats.POSITION_TEX);
        worldRenderer2.pos(a.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer2.pos(a.minX, a.minZ, a.maxX).noColor();
        a2.pos(axisAlignedBB.minX, a.minZ, a.maxY).noColor();
        worldRenderer.pos(axisAlignedBB.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer.pos(a.maxZ, a.minZ, a.maxX).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer3 = a2;
        AxisAlignedBB axisAlignedBB2 = a;
        WorldRenderer worldRenderer4 = a2;
        a2.begin(3, DefaultVertexFormats.POSITION_TEX);
        worldRenderer4.pos(a.maxZ, a.minY, a.maxX).noColor();
        worldRenderer4.pos(a.minX, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB2.minX, a.minY, a.maxY).noColor();
        worldRenderer3.pos(axisAlignedBB2.maxZ, a.minY, a.maxY).noColor();
        worldRenderer3.pos(a.maxZ, a.minY, a.maxX).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer5 = a2;
        AxisAlignedBB axisAlignedBB3 = a;
        WorldRenderer worldRenderer6 = a2;
        AxisAlignedBB axisAlignedBB4 = a;
        WorldRenderer worldRenderer7 = a2;
        a2.begin(1, DefaultVertexFormats.POSITION_TEX);
        worldRenderer7.pos(a.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer7.pos(a.maxZ, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB4.minX, a.minZ, a.maxX).noColor();
        worldRenderer6.pos(axisAlignedBB4.minX, a.minY, a.maxX).noColor();
        worldRenderer6.pos(a.minX, a.minZ, a.maxY).noColor();
        a2.pos(axisAlignedBB3.minX, a.minY, a.maxY).noColor();
        worldRenderer5.pos(axisAlignedBB3.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer5.pos(a.maxZ, a.minY, a.maxY).noColor();
        tessellator.<clinit>();
    }

    public static void method616() {
        GL11.glStencilFunc((int)512, (int)0, (int)15);
        GL11.glStencilOp((int)7681, (int)7681, (int)7681);
        GL11.glPolygonMode((int)1032, (int)6914);
    }

    public static void method617(int a) {
        RenderUtil.method610(a);
        GL11.glDepthMask((boolean)false);
        GL11.glDisable((int)2929);
        GL11.glEnable((int)10754);
        GL11.glPolygonOffset((float)1.0f, (float)-2000000.0f);
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, 240.0f, 240.0f);
    }

    private static void method618(ItemStack a, int a2, int a3) {
        int a4;
        int a5;
        int a6;
        int a7;
        int a8 = a3 - 24;
        if (a.getEnchantmentTagList() != null) {
            if (a.getEnchantmentTagList().getTagType() >= 6) {
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow("god", a2 * 2, a8, 0xFF0000);
                return;
            }
        }
        if (a.getItem() instanceof ItemArmor) {
            a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.lure.effectId, a);
            a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.looting.effectId, a);
            a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.luckOfTheSea.effectId, a);
            a4 = EnchantmentHelper.getEnchantmentLevel(Enchantment.aquaAffinity.effectId, a);
            int a9 = EnchantmentHelper.getEnchantmentLevel(Enchantment.depthStrider.effectId, a);
            int a10 = EnchantmentHelper.getEnchantmentLevel(Enchantment.respiration.effectId, a);
            if (a7 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "pr").append(a7).toString(), a2 * 2, n, -1052689);
            }
            if (a6 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "pp").append(a6).toString(), a2 * 2, n, -1052689);
            }
            if (a5 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "bp").append(a5).toString(), a2 * 2, n, -1052689);
            }
            if (a4 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "fp").append(a4).toString(), a2 * 2, n, -1052689);
            }
            if (a9 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "t").append(a9).toString(), a2 * 2, n, -1052689);
            }
            if (a10 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "u").append(a10).toString(), a2 * 2, n, -1052689);
            }
        }
        if (a.getItem() instanceof ItemBow) {
            a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.fortune.effectId, a);
            a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, a);
            a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.featherFalling.effectId, a);
            a4 = EnchantmentHelper.getEnchantmentLevel(Enchantment.respiration.effectId, a);
            if (a7 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "po").append(a7).toString(), a2 * 2, n, -1052689);
            }
            if (a6 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "pu").append(a6).toString(), a2 * 2, n, -1052689);
            }
            if (a5 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "f").append(a5).toString(), a2 * 2, n, -1052689);
            }
            if (a4 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "u").append(a4).toString(), a2 * 2, n, -1052689);
            }
        }
        if (a.getItem() instanceof ItemSword) {
            a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.blastProtection.effectId, a);
            a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.infinity.effectId, a);
            a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, a);
            a4 = EnchantmentHelper.getEnchantmentLevel(Enchantment.respiration.effectId, a);
            if (a7 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "sh").append(a7).toString(), a2 * 2, n, -1052689);
            }
            if (a6 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "kn").append(a6).toString(), a2 * 2, n, -1052689);
            }
            if (a5 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "f").append(a5).toString(), a2 * 2, n, -1052689);
            }
            if (a4 > 0) {
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "ub").append(a4).toString(), a2 * 2, a8, -1052689);
            }
        }
        if (a.getItem() instanceof ItemTool) {
            a7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.respiration.effectId, a);
            a6 = EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, a);
            a5 = EnchantmentHelper.getEnchantmentLevel(Enchantment.fireProtection.effectId, a);
            a4 = EnchantmentHelper.getEnchantmentLevel(Enchantment.projectileProtection.effectId, a);
            if (a6 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "eff").append(a6).toString(), a2 * 2, n, -1052689);
            }
            if (a5 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "fo").append(a5).toString(), a2 * 2, n, -1052689);
            }
            if (a4 > 0) {
                int n = a8;
                a8 += 8;
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "st").append(a4).toString(), a2 * 2, n, -1052689);
            }
            if (a7 > 0) {
                Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow(new StringBuilder().insert(0, "ub").append(a7).toString(), a2 * 2, a8, -1052689);
            }
        }
        if (a.getItem() == Items.rabbit && a.isOnItemFrame()) {
            Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow("god", a2 * 2, a8, -1052689);
        }
    }

    @Deprecated
    public static void method619(int a, int a2, int a3, int a4, int a5, int a6, int a7) {
        Gui.drawRect(a + a7, a2 + a7, a3 - a7, a4 - a7, a6);
        int n = a;
        Gui.drawRect(n, a2 + 1, n + a7, a4 - 1, a5);
        int n2 = a2;
        Gui.drawRect(a + a7, n2, a3, n2 + a7, a5);
        Gui.drawRect(a + a7, a4 - a7, a3, a4, a5);
        Gui.drawRect(a3 - a7, a2 + a7, a3, a4 - a7, a5);
    }

    public static void method620(int a, int a2, double a3, int a4) {
        int a5;
        float a6 = (float)(a4 >> 24 & 0xFF) / 255.0f;
        float a7 = (float)(a4 >> 16 & 0xFF) / 255.0f;
        float a8 = (float)(a4 >> 8 & 0xFF) / 255.0f;
        float a9 = (float)(a4 & 0xFF) / 255.0f;
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)a7, (float)a8, (float)a9, (float)a6);
        GL11.glBegin((int)6);
        int n = a5 = 0;
        while (true) {
            if (n > 360) break;
            double a10 = Math.sin((double)a5 * Math.PI / 180.0) * a3;
            double a11 = Math.cos((double)a5 * Math.PI / 180.0) * a3;
            GL11.glVertex2d((double)((double)a + a10), (double)((double)a2 + a11));
            n = ++a5;
        }
        GL11.glEnd();
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
    }

    public static void method621(double a, double a2, double a3, float a4, float a5, float a6, float a7) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a4, (float)a5, (float)a6, (float)a7);
        RenderUtil.method651(new AxisAlignedBB(a, a2, a3, a + 1.0, a2 + 1.0, a3 + 1.0));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method622(double a, double a2, double a3, double a4, Color a5) {
        RenderUtil.method660();
        RenderUtil.method604(a5);
        RenderUtil.method613(a, a2, a3, a4);
        RenderUtil.method607();
    }

    public static void method623(double a, double a2, double a3, double a4, double a5, float a6, float a7, float a8, float a9, float a10, float a11, float a12, float a13, float a14) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a6, (float)a7, (float)a8, (float)a9);
        RenderUtil.method651(new AxisAlignedBB(a - a4, a2, a3 - a4, a + a4, a2 + a5, a3 + a4));
        GL11.glLineWidth((float)a14);
        GL11.glColor4f((float)a10, (float)a11, (float)a12, (float)a13);
        RenderUtil.method615(new AxisAlignedBB(a - a4, a2, a3 - a4, a + a4, a2 + a5, a3 + a4));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method624(int a, int a2, double a3, int a4) {
        int a5;
        float a6 = (float)(a4 >> 24 & 0xFF) / 255.0f;
        float a7 = (float)(a4 >> 16 & 0xFF) / 255.0f;
        float a8 = (float)(a4 >> 8 & 0xFF) / 255.0f;
        float a9 = (float)(a4 & 0xFF) / 255.0f;
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)a7, (float)a8, (float)a9, (float)a6);
        GL11.glBegin((int)2);
        int n = a5 = 0;
        while (true) {
            if (n > 360) break;
            double a10 = Math.sin((double)a5 * Math.PI / 180.0) * a3;
            double a11 = Math.cos((double)a5 * Math.PI / 180.0) * a3;
            GL11.glVertex2d((double)((double)a + a10), (double)((double)a2 + a11));
            n = ++a5;
        }
        GL11.glEnd();
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
    }

    public static void method625(double a, double a2, double a3, double a4, double a5, float a6, float a7, float a8, float a9) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a6, (float)a7, (float)a8, (float)a9);
        RenderUtil.method651(new AxisAlignedBB(a - a4, a2, a3 - a4, a + a4, a2 + a5, a3 + a4));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    @Deprecated
    public static void method626(float a, float a2, float a3, float a4, int a5) {
        RenderUtil.method660();
        RenderUtil.method656(a5);
        RenderUtil.method611(a, a2, a3, a4);
        RenderUtil.method607();
    }

    public static void method627(AxisAlignedBB a, int a2) {
        GL11.glPushMatrix();
        float a3 = (float)(a2 >> 24 & 0xFF) / 255.0f;
        float a4 = (float)(a2 >> 16 & 0xFF) / 255.0f;
        float a5 = (float)(a2 >> 8 & 0xFF) / 255.0f;
        float a6 = (float)(a2 & 0xFF) / 255.0f;
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a3, (float)a4, (float)a5, (float)a6);
        RenderUtil.method657(a);
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method628() {
        GL11.glStencilFunc((int)514, (int)1, (int)15);
        GL11.glStencilOp((int)7680, (int)7680, (int)7680);
        GL11.glPolygonMode((int)1032, (int)6913);
    }

    public static void method629(double a, double a2, double a3, float a4, float a5, float a6, float a7, float a8, float a9, float a10, float a11, float a12) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a4, (float)a5, (float)a6, (float)a7);
        RenderUtil.method651(new AxisAlignedBB(a, a2, a3, a + 1.0, a2 + 1.0, a3 + 1.0));
        GL11.glLineWidth((float)a12);
        GL11.glColor4f((float)a8, (float)a9, (float)a10, (float)a11);
        RenderUtil.method615(new AxisAlignedBB(a, a2, a3, a + 1.0, a2 + 1.0, a3 + 1.0));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method630(AxisAlignedBB a) {
        if (a != null) {
            GL11.glBegin((int)3);
            AxisAlignedBB axisAlignedBB = a;
            AxisAlignedBB axisAlignedBB2 = a;
            AxisAlignedBB axisAlignedBB3 = a;
            AxisAlignedBB axisAlignedBB4 = a;
            GL11.glVertex3d((double)axisAlignedBB4.maxZ, (double)a.minZ, (double)a.maxX);
            AxisAlignedBB axisAlignedBB5 = a;
            GL11.glVertex3d((double)axisAlignedBB4.minX, (double)axisAlignedBB5.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB5.minX, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minZ, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)3);
            GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minY, (double)a.maxX);
            AxisAlignedBB axisAlignedBB6 = a;
            GL11.glVertex3d((double)axisAlignedBB3.minX, (double)axisAlignedBB6.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB6.minX, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minY, (double)a.maxX);
            GL11.glEnd();
            GL11.glBegin((int)1);
            GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minZ, (double)a.maxX);
            AxisAlignedBB axisAlignedBB7 = a;
            GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)axisAlignedBB7.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB7.minX, (double)a.minZ, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minY, (double)a.maxX);
            GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minY, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)a.minZ, (double)a.maxY);
            GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)a.minY, (double)a.maxY);
            GL11.glEnd();
        }
    }

    public static void method631(double a, double a2, double a3, double a4, double a5, float a6, float a7, float a8, float a9, float a10, float a11, float a12, float a13, float a14) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a6, (float)a7, (float)a8, (float)a9);
        RenderUtil.method651(new AxisAlignedBB(a - a4, a2, a3 - a4, a + a4, a2 + a5, a3 + a4));
        GL11.glLineWidth((float)a14);
        GL11.glColor4f((float)a10, (float)a11, (float)a12, (float)a13);
        RenderUtil.method615(new AxisAlignedBB(a - a4, a2, a3 - a4, a + a4, a2 + a5, a3 + a4));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method632(double a, double a2, double a3, float a4, float a5, float a6, float a7, float a8, float a9, float a10, float a11, float a12) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a4, (float)a5, (float)a6, (float)a7);
        RenderUtil.method651(new AxisAlignedBB(a, a2 + 1.1, a3, a + 1.0, a2 + 1.0, a3 + 1.0));
        GL11.glLineWidth((float)a12);
        GL11.glColor4f((float)a8, (float)a9, (float)a10, (float)a11);
        RenderUtil.method615(new AxisAlignedBB(a, a2 + 1.1, a3, a + 1.0, a2 + 1.0, a3 + 1.0));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    @Deprecated
    public static void method633(float a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        RenderUtil.method660();
        GL11.glColor4f((float)a5, (float)a6, (float)a7, (float)a8);
        RenderUtil.method611(a, a2, a3, a4);
        RenderUtil.method607();
    }

    public static void method634(AxisAlignedBB a, int a2, boolean a3) {
        GlStateManager.disableRescaleNormal();
        float a4 = (float)(a2 >> 24 & 0xFF) / 255.0f;
        float a5 = (float)(a2 >> 16 & 0xFF) / 255.0f;
        float a6 = (float)(a2 >> 8 & 0xFF) / 255.0f;
        float a7 = (float)(a2 & 0xFF) / 255.0f;
        WorldRenderer a8 = Tessellator.getInstance().getWorldRenderer();
        if (a3) {
            GlStateManager.color(a5, a6, a7, a4);
        }
        int n = 7;
        WorldRenderer worldRenderer = a8;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(a.maxZ, a.minZ, a.maxX);
        a8.pos(a.maxZ, a.minY, a.maxX);
        a8.pos(a.minX, a.minZ, a.maxX);
        a8.pos(a.minX, a.minY, a.maxX);
        a8.pos(a.minX, a.minZ, a.maxY);
        a8.pos(a.minX, a.minY, a.maxY);
        a8.pos(a.maxZ, a.minZ, a.maxY);
        a8.pos(a.maxZ, a.minY, a.maxY);
        Tessellator.getInstance().<clinit>();
        WorldRenderer worldRenderer2 = a8;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer2.pos(a.minX, a.minY, a.maxX);
        a8.pos(a.minX, a.minZ, a.maxX);
        a8.pos(a.maxZ, a.minY, a.maxX);
        a8.pos(a.maxZ, a.minZ, a.maxX);
        a8.pos(a.maxZ, a.minY, a.maxY);
        a8.pos(a.maxZ, a.minZ, a.maxY);
        a8.pos(a.minX, a.minY, a.maxY);
        a8.pos(a.minX, a.minZ, a.maxY);
        Tessellator.getInstance().<clinit>();
        WorldRenderer worldRenderer3 = a8;
        worldRenderer3.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer3.pos(a.maxZ, a.minY, a.maxX);
        a8.pos(a.minX, a.minY, a.maxX);
        a8.pos(a.minX, a.minY, a.maxY);
        a8.pos(a.maxZ, a.minY, a.maxY);
        a8.pos(a.maxZ, a.minY, a.maxX);
        a8.pos(a.maxZ, a.minY, a.maxY);
        a8.pos(a.minX, a.minY, a.maxY);
        a8.pos(a.minX, a.minY, a.maxX);
        Tessellator.getInstance().<clinit>();
        WorldRenderer worldRenderer4 = a8;
        worldRenderer4.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer4.pos(a.maxZ, a.minZ, a.maxX);
        a8.pos(a.minX, a.minZ, a.maxX);
        a8.pos(a.minX, a.minZ, a.maxY);
        a8.pos(a.maxZ, a.minZ, a.maxY);
        a8.pos(a.maxZ, a.minZ, a.maxX);
        a8.pos(a.maxZ, a.minZ, a.maxY);
        a8.pos(a.minX, a.minZ, a.maxY);
        a8.pos(a.minX, a.minZ, a.maxX);
        Tessellator.getInstance().<clinit>();
        WorldRenderer worldRenderer5 = a8;
        worldRenderer5.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer5.pos(a.maxZ, a.minZ, a.maxX);
        a8.pos(a.maxZ, a.minY, a.maxX);
        a8.pos(a.maxZ, a.minZ, a.maxY);
        a8.pos(a.maxZ, a.minY, a.maxY);
        a8.pos(a.minX, a.minZ, a.maxY);
        a8.pos(a.minX, a.minY, a.maxY);
        a8.pos(a.minX, a.minZ, a.maxX);
        a8.pos(a.minX, a.minY, a.maxX);
        Tessellator.getInstance().<clinit>();
        WorldRenderer worldRenderer6 = a8;
        worldRenderer6.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer6.pos(a.maxZ, a.minY, a.maxY);
        a8.pos(a.maxZ, a.minZ, a.maxY);
        a8.pos(a.maxZ, a.minY, a.maxX);
        a8.pos(a.maxZ, a.minZ, a.maxX);
        a8.pos(a.minX, a.minY, a.maxX);
        a8.pos(a.minX, a.minZ, a.maxX);
        a8.pos(a.minX, a.minY, a.maxY);
        a8.pos(a.minX, a.minZ, a.maxY);
        Tessellator.getInstance().<clinit>();
        GlStateManager.depthMask(true);
        GlStateManager.pushMatrix();
    }

    public static void method635(double a, double a2, double a3, double a4, int a5, int a6, int a7) {
        RenderUtil.method640(a, a2, a3, a4, 1.0f, a5, a6, a7);
    }

    public static void method636(float a, float a2, float a3, float a4, int a5) {
        int a6;
        RenderUtil.method660();
        RenderUtil.method610(a5);
        GL11.glLineWidth((float)a4);
        int a7 = (int)Math.min(Math.max(a3, 45.0f), 360.0f);
        GL11.glBegin((int)2);
        int n = a6 = 0;
        while (n < a7) {
            double a8 = Math.PI * 2 * (double)a6 / (double)a7;
            GL11.glVertex2d((double)((double)a + Math.sin(a8) * (double)a3), (double)((double)a2 + Math.cos(a8) * (double)a3));
            n = ++a6;
        }
        GL11.glEnd();
        RenderUtil.method607();
    }

    public static void method637(EntityLivingBase a, int a2, double a3, double a4, double a5) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)a3, (double)a4, (double)a5);
        GL11.glRotatef((float)(-a.prevDistanceWalkedModified), (float)0.0f, (float)1.0f, (float)0.0f);
        RenderUtil.method610(a2);
        RenderUtil.method601(1.0f);
        Cylinder a6 = new Cylinder();
        GL11.glRotatef((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        Cylinder cylinder = a6;
        cylinder.setDrawStyle(100011);
        cylinder.draw(0.5f, 0.5f, a.width + 0.1f, 18, 1);
        RenderUtil.method641();
        GL11.glPopMatrix();
    }

    @Deprecated
    public static int method638() {
        return new ScaledResolution(Wrapper.mc).getScaleFactor();
    }

    @Deprecated
    public static int method639() {
        return new ScaledResolution(Minecraft.getMinecraft()).getScaleFactor();
    }

    public RenderUtil() {
        RenderUtil a;
    }

    /*
     * WARNING - void declaration
     */
    public static void method640(double a, double a2, double a3, double a4, float a5, int a6, int a7, int a8) {
        void a9;
        float a10 = (float)(a6 >> 24 & 0xFF) / 255.0f;
        float a11 = (float)(a6 >> 16 & 0xFF) / 255.0f;
        float a12 = (float)(a6 >> 8 & 0xFF) / 255.0f;
        float a13 = (float)(a6 & 0xFF) / 255.0f;
        GlStateManager.disableRescaleNormal();
        RenderUtil.method646(a, a2, a3, a4, a7, a8);
        GlStateManager.enableFog();
        GlStateManager.enableRescaleNormal();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(a11, a12, a13, a10);
        if (a5 == 1.0f) {
            GL11.glEnable((int)2848);
        }
        GL11.glLineWidth((float)a5);
        Tessellator a14 = Tessellator.getInstance();
        WorldRenderer worldRenderer = a14.getWorldRenderer();
        void v0 = a9;
        v0.begin(1, DefaultVertexFormats.POSITION_TEX);
        v0.pos(a, a2, 0.0);
        a9.pos(a, a4, 0.0);
        a9.pos(a3, a4, 0.0);
        a9.pos(a3, a2, 0.0);
        a9.pos(a, a2, 0.0);
        a9.pos(a3, a2, 0.0);
        a9.pos(a, a4, 0.0);
        a9.pos(a3, a4, 0.0);
        a14.<clinit>();
        GL11.glLineWidth((float)2.0f);
        if (a5 == 1.0f) {
            GL11.glDisable((int)2848);
        }
        GlStateManager.disableNormalize();
        GlStateManager.<clinit>();
        GlStateManager.pushMatrix();
    }

    public static void method641() {
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3008);
        GL11.glDepthMask((boolean)true);
        GL11.glCullFace((int)1029);
        GL11.glDisable((int)2848);
        GL11.glHint((int)3154, (int)4352);
        GL11.glHint((int)3155, (int)4352);
    }

    public static void method642(double a, double a2, double a3, double a4, float a5, int a6) {
        GL11.glEnable((int)3042);
        GL11.glDisable((int)2884);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glLineWidth((float)1.0f);
        RenderUtil.method610(a6);
        GL11.glLineWidth((float)a5);
        GL11.glBegin((int)1);
        GL11.glVertex2d((double)a, (double)a2);
        GL11.glVertex2d((double)a3, (double)a4);
        GL11.glEnd();
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2884);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)2848);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.colorLogicOp(7424);
        GlStateManager.<clinit>();
        GlStateManager.disableNormalize();
    }

    public static void method643(double a, double a2, double a3, double a4, double a5, float a6, float a7, float a8, float a9) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glLineWidth((float)3.0f);
        GL11.glColor4f((float)a6, (float)a7, (float)a8, (float)a9);
        RenderUtil.method615(new AxisAlignedBB(a - a4, a2, a3 - a4, a + a4, a2 + a5, a3 + a4));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method644(double a, double a2, double a3, double a4, int a5) {
        if (a < a3) {
            double d = a;
            a = a3;
            a3 = d;
        }
        if (a2 < a4) {
            double d = a2;
            a2 = a4;
            a4 = d;
        }
        float a6 = (float)(a5 >> 24 & 0xFF) / 255.0f;
        float a7 = (float)(a5 >> 16 & 0xFF) / 255.0f;
        float a8 = (float)(a5 >> 8 & 0xFF) / 255.0f;
        float a9 = (float)(a5 & 0xFF) / 255.0f;
        Tessellator a10 = Tessellator.getInstance();
        WorldRenderer a11 = a10.getWorldRenderer();
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glColor4f((float)a7, (float)a8, (float)a9, (float)a6);
        WorldRenderer worldRenderer = a11;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(a, a4, 0.0);
        a11.pos(a3, a4, 0.0);
        a11.pos(a3, a2, 0.0);
        a11.pos(a, a2, 0.0);
        a10.<clinit>();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
    }

    public static void method645() {
        Framebuffer a = Minecraft.getMinecraft().getFramebuffer();
        if (a != null) {
            if (a.framebufferWidth > -1) {
                RenderUtil.method659(a);
                a.framebufferWidth = -1;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void method646(double a, double a2, double a3, double a4, int a5, int a6) {
        void a7;
        float a8 = (float)(a5 >> 24 & 0xFF) / 255.0f;
        float a9 = (float)(a5 >> 16 & 0xFF) / 255.0f;
        float a10 = (float)(a5 >> 8 & 0xFF) / 255.0f;
        float a11 = (float)(a5 & 0xFF) / 255.0f;
        float a12 = (float)(a6 >> 24 & 0xFF) / 255.0f;
        float a13 = (float)(a6 >> 16 & 0xFF) / 255.0f;
        float a14 = (float)(a6 >> 8 & 0xFF) / 255.0f;
        float a15 = (float)(a6 & 0xFF) / 255.0f;
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableFog();
        GlStateManager.enableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.colorLogicOp(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a7;
        double d = a;
        void v3 = a7;
        v3.begin(7, DefaultVertexFormats.BLOCK);
        v3.pos(a3, a2, 0.0).color(a9, a10, a11, a8).noColor();
        a7.pos(d, a2, 0.0).color(a9, a10, a11, a8).noColor();
        v1.pos(d, a4, 0.0).color(a13, a14, a15, a12).noColor();
        v1.pos(a3, a4, 0.0).color(a13, a14, a15, a12).noColor();
        tessellator.<clinit>();
        GlStateManager.colorLogicOp(7424);
        GlStateManager.<clinit>();
        GlStateManager.disableTexture2D();
        GlStateManager.disableNormalize();
    }

    public static int method647(int a, float a2) {
        Color a3 = new Color(a);
        float a4 = 0.003921569f * (float)a3.getRed();
        float a5 = 0.003921569f * (float)a3.getGreen();
        float a6 = 0.003921569f * (float)a3.getBlue();
        return new Color(a4, a5, a6, a2).getRGB();
    }

    @Deprecated
    public static int method648() {
        return new ScaledResolution(Wrapper.mc).getScaledWidth();
    }

    public static void method649(float a, float a2, float a3, float a4, int a5, int a6) {
        RenderUtil.method598(a, a2, a3, a4, 1.0f, a5, a6);
    }

    public static void method650(Entity a, double a2, double a3, double a4, int a5, int a6) {
        GlStateManager.disableRescaleNormal();
        GL11.glLineWidth((float)1.0f);
        AxisAlignedBB a7 = a.getEntityBoundingBox();
        AxisAlignedBB a8 = new AxisAlignedBB(a7.maxZ - a.lastTickPosX + a2, a7.minZ - a.motionY + a3, a7.maxX - a.posZ + a4, a7.minX - a.lastTickPosX + a2, a7.minY - a.motionY + a3, a7.maxY - a.posZ + a4);
        if (a5 != 0) {
            GlStateManager.enableColorMaterial();
            RenderUtil.method634(a8, a6, true);
            GlStateManager.disableAlpha();
            int[] nArray = Class1542.method1368(a5);
        }
        GlStateManager.pushMatrix();
    }

    public static void method651(AxisAlignedBB a) {
        WorldRenderer a2;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = a2 = tessellator.getWorldRenderer();
        AxisAlignedBB axisAlignedBB = a;
        WorldRenderer worldRenderer2 = a2;
        AxisAlignedBB axisAlignedBB2 = a;
        WorldRenderer worldRenderer3 = a2;
        a2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer3.pos(a.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer3.pos(a.maxZ, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB2.minX, a.minZ, a.maxX).noColor();
        worldRenderer2.pos(axisAlignedBB2.minX, a.minY, a.maxX).noColor();
        worldRenderer2.pos(a.minX, a.minZ, a.maxY).noColor();
        a2.pos(axisAlignedBB.minX, a.minY, a.maxY).noColor();
        worldRenderer.pos(axisAlignedBB.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer.pos(a.maxZ, a.minY, a.maxY).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer4 = a2;
        AxisAlignedBB axisAlignedBB3 = a;
        WorldRenderer worldRenderer5 = a2;
        AxisAlignedBB axisAlignedBB4 = a;
        WorldRenderer worldRenderer6 = a2;
        a2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer6.pos(a.minX, a.minY, a.maxX).noColor();
        worldRenderer6.pos(a.minX, a.minZ, a.maxX).noColor();
        a2.pos(axisAlignedBB4.maxZ, a.minY, a.maxX).noColor();
        worldRenderer5.pos(axisAlignedBB4.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer5.pos(a.maxZ, a.minY, a.maxY).noColor();
        a2.pos(axisAlignedBB3.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer4.pos(axisAlignedBB3.minX, a.minY, a.maxY).noColor();
        worldRenderer4.pos(a.minX, a.minZ, a.maxY).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer7 = a2;
        AxisAlignedBB axisAlignedBB5 = a;
        WorldRenderer worldRenderer8 = a2;
        AxisAlignedBB axisAlignedBB6 = a;
        WorldRenderer worldRenderer9 = a2;
        a2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer9.pos(a.maxZ, a.minY, a.maxX).noColor();
        worldRenderer9.pos(a.minX, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB6.minX, a.minY, a.maxY).noColor();
        worldRenderer8.pos(axisAlignedBB6.maxZ, a.minY, a.maxY).noColor();
        worldRenderer8.pos(a.maxZ, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB5.maxZ, a.minY, a.maxY).noColor();
        worldRenderer7.pos(axisAlignedBB5.minX, a.minY, a.maxY).noColor();
        worldRenderer7.pos(a.minX, a.minY, a.maxX).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer10 = a2;
        AxisAlignedBB axisAlignedBB7 = a;
        WorldRenderer worldRenderer11 = a2;
        AxisAlignedBB axisAlignedBB8 = a;
        WorldRenderer worldRenderer12 = a2;
        a2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer12.pos(a.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer12.pos(a.minX, a.minZ, a.maxX).noColor();
        a2.pos(axisAlignedBB8.minX, a.minZ, a.maxY).noColor();
        worldRenderer11.pos(axisAlignedBB8.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer11.pos(a.maxZ, a.minZ, a.maxX).noColor();
        a2.pos(axisAlignedBB7.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer10.pos(axisAlignedBB7.minX, a.minZ, a.maxY).noColor();
        worldRenderer10.pos(a.minX, a.minZ, a.maxX).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer13 = a2;
        AxisAlignedBB axisAlignedBB9 = a;
        WorldRenderer worldRenderer14 = a2;
        AxisAlignedBB axisAlignedBB10 = a;
        WorldRenderer worldRenderer15 = a2;
        a2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer15.pos(a.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer15.pos(a.maxZ, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB10.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer14.pos(axisAlignedBB10.maxZ, a.minY, a.maxY).noColor();
        worldRenderer14.pos(a.minX, a.minZ, a.maxY).noColor();
        a2.pos(axisAlignedBB9.minX, a.minY, a.maxY).noColor();
        worldRenderer13.pos(axisAlignedBB9.minX, a.minZ, a.maxX).noColor();
        worldRenderer13.pos(a.minX, a.minY, a.maxX).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer16 = a2;
        AxisAlignedBB axisAlignedBB11 = a;
        WorldRenderer worldRenderer17 = a2;
        AxisAlignedBB axisAlignedBB12 = a;
        WorldRenderer worldRenderer18 = a2;
        a2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer18.pos(a.maxZ, a.minY, a.maxY).noColor();
        worldRenderer18.pos(a.maxZ, a.minZ, a.maxY).noColor();
        a2.pos(axisAlignedBB12.maxZ, a.minY, a.maxX).noColor();
        worldRenderer17.pos(axisAlignedBB12.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer17.pos(a.minX, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB11.minX, a.minZ, a.maxX).noColor();
        worldRenderer16.pos(axisAlignedBB11.minX, a.minY, a.maxY).noColor();
        worldRenderer16.pos(a.minX, a.minZ, a.maxY).noColor();
        tessellator.<clinit>();
    }

    @Deprecated
    public static void method652(float a, float a2, float a3, float a4, float a5, int a6, int a7) {
        RenderUtil.method660();
        RenderUtil.method626(a, a2, a3, a4, a6);
        RenderUtil.method656(a7);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glLineWidth((float)a5);
        GL11.glBegin((int)3);
        GL11.glVertex2f((float)a, (float)a2);
        GL11.glVertex2f((float)a, (float)a4);
        GL11.glVertex2f((float)a3, (float)a4);
        GL11.glVertex2f((float)a3, (float)a2);
        GL11.glVertex2f((float)a, (float)a2);
        GL11.glEnd();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        RenderUtil.method607();
    }

    public static void method653(float a, int a2, int a3, int a4) {
        float a5 = 0.003921569f * (float)a2;
        float a6 = 0.003921569f * (float)a3;
        float a7 = 0.003921569f * (float)a4;
        GL11.glColor4f((float)a5, (float)a6, (float)a7, (float)a);
    }

    public static void method654(int a, double a2, double a3, double a4) {
        GL11.glPushMatrix();
        RenderUtil.method601(2.0f);
        RenderUtil.method610(new Color(255, 0, 0).getRGB());
        GL11.glBegin((int)2);
        GL11.glVertex3d((double)0.0, (double)Minecraft.getMinecraft().thePlayer.getAbsorptionAmount(), (double)0.0);
        GL11.glVertex3d((double)a2, (double)a3, (double)a4);
        GL11.glEnd();
        RenderUtil.method641();
        GL11.glPopMatrix();
    }

    public static void method655(double a, double a2, double a3, Color a4, float a5) {
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)((float)a4.getRed() / 255.0f), (float)((float)a4.getGreen() / 255.0f), (float)((float)a4.getBlue() / 255.0f), (float)((float)a4.getAlpha() / 255.0f));
        RenderUtil.method651(new AxisAlignedBB(a, a2, a3, a + (double)a5, a2 + (double)a5, a3 + (double)a5));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method656(int a) {
        float a2 = (float)(a >> 24 & 0xFF) / 255.0f;
        float a3 = (float)(a >> 16 & 0xFF) / 255.0f;
        float a4 = (float)(a >> 8 & 0xFF) / 255.0f;
        float a5 = (float)(a & 0xFF) / 255.0f;
        GL11.glColor4f((float)a3, (float)a4, (float)a5, (float)a2);
    }

    public static void method657(AxisAlignedBB a) {
        if (a == null) {
            return;
        }
        GL11.glBegin((int)7);
        AxisAlignedBB axisAlignedBB = a;
        AxisAlignedBB axisAlignedBB2 = a;
        AxisAlignedBB axisAlignedBB3 = a;
        AxisAlignedBB axisAlignedBB4 = a;
        AxisAlignedBB axisAlignedBB5 = a;
        AxisAlignedBB axisAlignedBB6 = a;
        AxisAlignedBB axisAlignedBB7 = a;
        AxisAlignedBB axisAlignedBB8 = a;
        AxisAlignedBB axisAlignedBB9 = a;
        AxisAlignedBB axisAlignedBB10 = a;
        AxisAlignedBB axisAlignedBB11 = a;
        AxisAlignedBB axisAlignedBB12 = a;
        GL11.glVertex3d((double)axisAlignedBB12.maxZ, (double)a.minZ, (double)a.maxX);
        AxisAlignedBB axisAlignedBB13 = a;
        GL11.glVertex3d((double)axisAlignedBB12.maxZ, (double)axisAlignedBB13.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB13.maxZ, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB12.minX, (double)a.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB12.minX, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB12.minX, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB11.maxZ, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB11.maxZ, (double)a.minY, (double)a.maxY);
        GL11.glEnd();
        GL11.glBegin((int)7);
        GL11.glVertex3d((double)axisAlignedBB11.minX, (double)a.minY, (double)a.maxX);
        AxisAlignedBB axisAlignedBB14 = a;
        GL11.glVertex3d((double)axisAlignedBB10.minX, (double)axisAlignedBB14.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB14.maxZ, (double)a.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB10.maxZ, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB10.maxZ, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB10.maxZ, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB10.minX, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB9.minX, (double)a.minZ, (double)a.maxY);
        GL11.glEnd();
        GL11.glBegin((int)7);
        GL11.glVertex3d((double)axisAlignedBB9.maxZ, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB9.maxZ, (double)a.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB8.minX, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB8.minX, (double)a.minY, (double)a.maxX);
        GL11.glEnd();
        GL11.glBegin((int)7);
        GL11.glVertex3d((double)axisAlignedBB8.maxZ, (double)a.minY, (double)a.maxX);
        AxisAlignedBB axisAlignedBB15 = a;
        GL11.glVertex3d((double)axisAlignedBB7.minX, (double)axisAlignedBB15.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB15.minX, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB7.maxZ, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB7.maxZ, (double)a.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB7.maxZ, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB6.minX, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB6.minX, (double)a.minY, (double)a.maxX);
        GL11.glEnd();
        GL11.glBegin((int)7);
        GL11.glVertex3d((double)axisAlignedBB6.maxZ, (double)a.minZ, (double)a.maxX);
        AxisAlignedBB axisAlignedBB16 = a;
        GL11.glVertex3d((double)axisAlignedBB5.minX, (double)axisAlignedBB16.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB16.minX, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB5.maxZ, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB5.maxZ, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB5.maxZ, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB4.minX, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB4.minX, (double)a.minZ, (double)a.maxX);
        GL11.glEnd();
        GL11.glBegin((int)7);
        GL11.glVertex3d((double)axisAlignedBB4.maxZ, (double)a.minZ, (double)a.maxX);
        AxisAlignedBB axisAlignedBB17 = a;
        GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)axisAlignedBB17.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB17.maxZ, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB3.maxZ, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB3.minX, (double)a.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB3.minX, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB2.minX, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB2.minX, (double)a.minY, (double)a.maxX);
        GL11.glEnd();
        GL11.glBegin((int)7);
        GL11.glVertex3d((double)axisAlignedBB2.maxZ, (double)a.minY, (double)a.maxY);
        AxisAlignedBB axisAlignedBB18 = a;
        GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)axisAlignedBB18.minZ, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB18.maxZ, (double)a.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB.maxZ, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minY, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minZ, (double)a.maxX);
        GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minY, (double)a.maxY);
        GL11.glVertex3d((double)axisAlignedBB.minX, (double)a.minZ, (double)a.maxY);
        GL11.glEnd();
    }

    public static void method658(AxisAlignedBB a, float a2, int a3) {
        GL11.glPushMatrix();
        float a4 = (float)(a3 >> 24 & 0xFF) / 255.0f;
        float a5 = (float)(a3 >> 16 & 0xFF) / 255.0f;
        float a6 = (float)(a3 >> 8 & 0xFF) / 255.0f;
        float a7 = (float)(a3 & 0xFF) / 255.0f;
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glLineWidth((float)a2);
        GL11.glColor4f((float)a4, (float)a5, (float)a6, (float)a7);
        RenderUtil.method630(a);
        GL11.glLineWidth((float)1.0f);
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    public static void method659(Framebuffer a) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT((int)a.framebufferWidth);
        int a2 = EXTFramebufferObject.glGenRenderbuffersEXT();
        EXTFramebufferObject.glBindRenderbufferEXT((int)36161, (int)a2);
        EXTFramebufferObject.glRenderbufferStorageEXT((int)36161, (int)34041, (int)Minecraft.getMinecraft().leftClickCounter, (int)Minecraft.getMinecraft().tempDisplayHeight);
        EXTFramebufferObject.glFramebufferRenderbufferEXT((int)36160, (int)36128, (int)36161, (int)a2);
        EXTFramebufferObject.glFramebufferRenderbufferEXT((int)36160, (int)36096, (int)36161, (int)a2);
    }

    public static void method660() {
        GL11.glDisable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable((int)2848);
        GL11.glHint((int)3154, (int)4354);
        GL11.glHint((int)3155, (int)4354);
    }

    public static void method661() {
        GL11.glPolygonOffset((float)1.0f, (float)2000000.0f);
        GL11.glDisable((int)10754);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)2960);
        GL11.glDisable((int)2848);
        GL11.glHint((int)3154, (int)4352);
        GL11.glEnable((int)3042);
        GL11.glEnable((int)2896);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)3008);
        GL11.glPopAttrib();
    }

    public static void method662(double a, double a2, double a3, int a4, int a5, float a6) {
        float a7 = (float)(a4 >> 24 & 0xFF) / 255.0f;
        float a8 = (float)(a4 >> 16 & 0xFF) / 255.0f;
        float a9 = (float)(a4 >> 8 & 0xFF) / 255.0f;
        float a10 = (float)(a4 & 0xFF) / 255.0f;
        float a11 = (float)(a5 >> 24 & 0xFF) / 255.0f;
        float a12 = (float)(a5 >> 16 & 0xFF) / 255.0f;
        float a13 = (float)(a5 >> 8 & 0xFF) / 255.0f;
        float a14 = (float)(a5 & 0xFF) / 255.0f;
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glColor4f((float)a8, (float)a9, (float)a10, (float)a7);
        RenderUtil.method651(new AxisAlignedBB(a, a2, a3, a + 1.0, a2 + 1.0, a3 + 1.0));
        GL11.glLineWidth((float)a6);
        GL11.glColor4f((float)a12, (float)a13, (float)a14, (float)a11);
        RenderUtil.method615(new AxisAlignedBB(a, a2, a3, a + 1.0, a2 + 1.0, a3 + 1.0));
        GL11.glDisable((int)2848);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }
}

