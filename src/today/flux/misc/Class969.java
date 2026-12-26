/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumChatFormatting;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.resolver.Resolver$1;
import today.flux.Flux;
import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1022;
import today.flux.misc.Class1214;
import today.flux.misc.Class1468;
import today.flux.misc.Class1528;
import today.flux.misc.Class2798;
import today.flux.misc.Class2843;
import today.flux.misc.Class2956;
import today.flux.module.implement.Render.Hud;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;
import today.flux.utility.Wrapper;

public class Class969
extends GuiIngame {
    public static Color color;
    private List list;
    private static List list2;
    public static final Class1468 class1468;
    private Class1528 class1528;
    private int intValue;
    private List list3;

    public void method2289() {
        Class969 a;
        super.updateTick();
        NotificationManager.method2306();
    }

    public static List method2290() {
        return list2;
    }

    public static void func_175177_a() {
        list2 = new ArrayList();
        class1468 = new Class1468();
    }

    private void method2291(ItemStack a, int a2, int a3) {
        if (a == null) {
            return;
        }
        GlStateManager.disableRescaleNormal();
        RenderHelper.disableStandardItemLighting();
        Wrapper.mc.getRenderItem().renderItemIntoGUI(a, a2, a3);
        Wrapper.mc.getRenderItem().renderItemOverlays(Wrapper.mc.standardGalacticFontRenderer, a, a2, a3);
        GlStateManager.disableTexture2D();
        GlStateManager.<clinit>();
        RenderHelper.<clinit>();
        GlStateManager.pushMatrix();
    }

    public Class969(Minecraft a) {
        int a2;
        Class969 a3;
        Class969 class969 = a3;
        super(a);
        a3.intValue = 0;
        Class969 class9692 = a3;
        class969.class1528 = new Class1528();
        Class969 class9693 = a3;
        class9692.list3 = new ArrayList();
        Class969 class9694 = a3;
        class969.list = new ArrayList();
        int n = a2 = 0;
        while (true) {
            if (n >= 100) break;
            int n2 = a2 * 255 / 100;
            a3.list3.add(new Color(n2, 255, 0));
            n = ++a2;
        }
        int n3 = a2 = 100;
        while (n3 > 0) {
            int n4 = a2 * 255 / 100;
            a3.list3.add(new Color(255, n4, 0));
            n3 = --a2;
        }
        int n5 = a2 = 0;
        while (true) {
            if (n5 >= 100) break;
            int n6 = a2 * 255;
            a3.list3.add(new Color(255, 0, n6 / 100));
            n5 = ++a2;
        }
        int n7 = a2 = 100;
        while (n7 > 0) {
            int n8 = a2 * 255 / 100;
            a3.list3.add(new Color(n8, 0, 255));
            n7 = --a2;
        }
        int n9 = a2 = 0;
        while (true) {
            if (n9 >= 100) break;
            int n10 = a2 * 255 / 100;
            a3.list3.add(new Color(0, n10, 255));
            n9 = ++a2;
        }
        int n11 = a2 = 100;
        while (n11 > 0) {
            int n12 = a2 * 255;
            a3.list3.add(new Color(0, 255, n12 / 100));
            n11 = --a2;
        }
        a3.list.add(new Class2956());
        a3.list.add(new Class2843());
        a3.list.add(new Class1022());
    }

    public void method2292(float a) {
        ItemStack a2;
        Object a3;
        Class969 a4;
        Class969 class969 = a4;
        super.renderGameOverlay(a);
        if (class969.class1528.method1328(1.0)) {
            Class969 class9692 = a4;
            class9692.intValue += 5;
            if (class9692.intValue > a4.list3.size() - 1) {
                a4.intValue = 0;
            }
            Class969 class9693 = a4;
            class9693.class1528.method1330();
            color = (Color)class9693.list3.get(a4.intValue);
        }
        if (Class1214.method518() == null) {
            a3 = new ScaledResolution(Wrapper.mc);
            String a5 = "SinglePlayer isn't supported. Some modules don't work correctly!";
            float a6 = ((ScaledResolution)a3).getScaledWidth() / 2 - Wrapper.mc.standardGalacticFontRenderer.getStringWidth("SinglePlayer isn't supported. Some modules don't work correctly!") / 2;
            float a7 = Wrapper.mc.standardGalacticFontRenderer.getStringWidth("SinglePlayer isn't supported. Some modules don't work correctly!");
            GLUtils.method3117(a6 - 2.0f, 38.0f, a7 + 2.0f, Wrapper.mc.standardGalacticFontRenderer.FONT_HEIGHT + 2, new Color(0, 0, 0, 160).getRGB());
            Wrapper.mc.standardGalacticFontRenderer.drawStringWithShadow("SinglePlayer isn't supported. Some modules don't work correctly!", a6, 40.0f, new Color(0xFEFF00).getRGB());
        }
        if (!Class2798.hud.isEnabled()) {
            return;
        }
        if (Wrapper.mc.gameSettings.flag10) {
            return;
        }
        a3 = Flux.hudTheme.getValue();
        for (Resolver$1 a8 : a4.list) {
            if (!a8.method513().equalsIgnoreCase((String)a3)) continue;
            if (Hud.watermark.getValue().booleanValue() && !(Minecraft.getMinecraft().currentScreen instanceof Class359)) {
                a8.method512();
            }
            if (!Hud.arraylist.getValue().booleanValue()) break;
            a8.method514();
            break;
        }
        if (Hud.tabgui.getValue().booleanValue() && !(Minecraft.getMinecraft().currentScreen instanceof Class359)) {
            GL11.glPushMatrix();
            class1468.method1150();
            GL11.glPopMatrix();
        }
        if (Hud.notification.getValue().booleanValue() && !(Minecraft.getMinecraft().currentScreen instanceof Class359)) {
            GL11.glPushMatrix();
            NotificationManager.method2309();
            GL11.glPopMatrix();
        }
        if (Hud.armor.getValue().booleanValue()) {
            int a9;
            int a10 = RenderUtil.method599().getScaledWidth() / 2 + 7;
            int a11 = RenderUtil.method599().getScaleFactor() - 55;
            int n = a9 = 3;
            while (n >= 0) {
                a2 = Wrapper.mc.thePlayer.inventory.armorItemInSlot(a9);
                int n2 = a10;
                a10 += 17;
                a4.method2291(a2, n2, a11);
                n = --a9;
            }
            ItemStack a22 = Wrapper.mc.thePlayer.getItemInUse();
            a4.method2291(a22, a10, a11);
        }
        if (Hud.potionEffects.getValue().booleanValue()) {
            int a12 = RenderUtil.method599().getScaledWidth() / 2 + 97;
            int a13 = RenderUtil.method599().getScaleFactor() - (int)Fonts.fontRenderer3.method2696("SUPERLOOL") - 2;
            if (!Wrapper.mc.thePlayer.getActivePotionEffects().isEmpty()) {
                Iterator iterator;
                Iterator iterator2 = iterator = Wrapper.mc.thePlayer.getActivePotionEffects().iterator();
                while (iterator2.hasNext()) {
                    a2 = iterator.next();
                    PotionEffect a14 = (PotionEffect)((Object)a2);
                    Potion a15 = Potion.potionTypes[a14.getDuration()];
                    String a16 = I18n.format(a15.getName(), new Object[0]);
                    String a17 = a14.getAmplifier() == 0 ? "" : (a14.getAmplifier() == 1 ? new StringBuilder().insert(0, " ").append(I18n.format("enchantment.level.2", new Object[0])).toString() : (a14.getAmplifier() == 2 ? new StringBuilder().insert(0, " ").append(I18n.format("enchantment.level.3", new Object[0])).toString() : (a14.getAmplifier() == 3 ? new StringBuilder().insert(0, " ").append(I18n.format("enchantment.level.4", new Object[0])).toString() : new StringBuilder().insert(0, " ").append(a14.getAmplifier()).toString())));
                    String a18 = new StringBuilder().insert(0, a16).append((Object)EnumChatFormatting.DARK_RED).append(a17).append((Object)EnumChatFormatting.GOLD).append(" : ").append(Potion.getDurationString(a14)).toString();
                    Fonts.fontRenderer3.method2694(a18, a12, a13, a15.getId());
                    a13 = (int)((float)a13 - (Fonts.fontRenderer3.method2696(a18) + 2.0f));
                    iterator2 = iterator;
                }
            }
        }
    }
}

