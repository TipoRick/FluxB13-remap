/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.util.UUIDTypeAdapter
 */
package net.minecraft.realms;

import com.mojang.util.UUIDTypeAdapter;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreenRealmsProxy;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.realms.RealmsAnvilLevelStorageSource;
import net.minecraft.realms.RealmsButton;
import net.minecraft.realms.RealmsEditBox;
import net.minecraft.util.ResourceLocation;

public class RealmsScreen {
    public static final int SKIN_HEAD_U = 64;
    public static final int SKIN_HEAD_V = 8;
    public static final int SKIN_HEAD_WIDTH = 64;
    public Minecraft minecraft;
    public static final int SKIN_HEAD_HEIGHT = 8;
    private GuiScreenRealmsProxy proxy;
    public static final int SKIN_HAT_U = 8;
    public static final int SKIN_HAT_V = 8;
    public int SKIN_HAT_WIDTH;
    public static final int SKIN_HAT_HEIGHT = 8;
    public static final int SKIN_TEX_WIDTH = 40;
    public int SKIN_TEX_HEIGHT;
    public static final int width = 8;
    public static final int height = 8;

    public boolean isPauseScreen() {
        RealmsScreen a;
        return a.proxy.doesGuiPauseGame();
    }

    public void init() {
        RealmsScreen a;
        a.proxy.handleKeyboardInput();
    }

    public void renderBackground() {
    }

    public void tick() {
        RealmsScreen a;
        ((Object)this)();
        RealmsScreen realmsScreen = this;
        a.proxy = new GuiScreenRealmsProxy(a);
    }

    public List fontSplit(String a, int a2) {
        RealmsScreen a3;
        return a3.proxy.func_154323_a(a, a2);
    }

    public static void bindFace(String a, String a2) {
        ResourceLocation a3 = AbstractClientPlayer.getLocationSkin(a2);
        if (a3 == null) {
            a3 = DefaultPlayerSkin.getDefaultSkin(UUIDTypeAdapter.fromString((String)a));
        }
        AbstractClientPlayer.getDownloadImageSkin(a3, a2);
        Minecraft.getMinecraft().getTextureManager().deleteTexture(a3);
    }

    public void drawCenteredString(String a, int a2, int a3, int a4) {
        RealmsScreen a5;
        a5.proxy.func_154322_b(a, a2, a3, a4);
    }

    public static void blit(int a, int a2, float a3, float a4, int a5, int a6, float a7, float a8) {
        Gui.drawModalRectWithCustomSizedTexture(a, a2, a3, a4, a5, a6, a7, a8);
    }

    public void buttonClicked(RealmsButton a) {
    }

    public void renderBackground(int a) {
        RealmsScreen a2;
        a2.proxy.drawWorldBackground(a);
    }

    public void renderTooltip(List a, int a2, int a3) {
        RealmsScreen a4;
        a4.proxy.drawHoveringText(a, a2, a3);
    }

    public void buttonsAdd(RealmsButton a) {
        RealmsScreen a2;
        a2.proxy.func_154327_a(a);
    }

    public static String getLocalizedString(String a) {
        return I18n.format(a, new Object[0]);
    }

    public void mouseClicked(int a, int a2, int a3) {
    }

    public RealmsAnvilLevelStorageSource getLevelStorageSource() {
        return new RealmsAnvilLevelStorageSource(Minecraft.getMinecraft().getSaveLoader());
    }

    public void confirmResult(boolean a, int a2) {
    }

    public void drawString(String a, int a2, int a3, int a4) {
        RealmsScreen a5;
        a5.proxy.func_154319_c(a, a2, a3, a4);
    }

    public void buttonsClear() {
    }

    public static void bind(String a) {
        ResourceLocation a2 = new ResourceLocation(a);
        Minecraft.getMinecraft().getTextureManager().deleteTexture(a2);
    }

    public void mouseDragged(int a, int a2, int a3, long a4) {
    }

    public static RealmsButton newButton(int a, int a2, int a3, int a4, int a5, String a6) {
        return new RealmsButton(a, a2, a3, a4, a5, a6);
    }

    public GuiScreenRealmsProxy getProxy() {
        RealmsScreen a;
        return a.proxy;
    }

    public void buttonsRemove(RealmsButton a) {
        RealmsScreen a2;
        a2.proxy.func_154328_b(a);
    }

    public void blit(int a, int a2, int a3, int a4, int a5, int a6) {
        RealmsScreen a7;
        a7.proxy.drawTexturedModalRect(a, a2, a3, a4, a5, a6);
    }

    public void renderTooltip(ItemStack a, int a2, int a3) {
        RealmsScreen a4;
        a4.proxy.renderToolTip(a, a2, a3);
    }

    public void mouseReleased(int a, int a2, int a3) {
    }

    public int width() {
        RealmsScreen a;
        return a.proxy.eventButton;
    }

    public void init(Minecraft a, int a2, int a3) {
    }

    public void mouseEvent() {
        RealmsScreen a;
        a.proxy.func_154324_i();
    }

    public static String getLocalizedString(String a, Object ... a2) {
        return I18n.format(a, a2);
    }

    public RealmsEditBox newEditBox(int a, int a2, int a3, int a4, int a5) {
        return new RealmsEditBox(a, a2, a3, a4, a5);
    }

    public void fontDrawShadow(String a, int a2, int a3, int a4) {
        RealmsScreen a5;
        a5.proxy.func_154325_a(a, a2, a3, a4);
    }

    public void fillGradient(int a, int a2, int a3, int a4, int a5, int a6) {
        RealmsScreen a7;
        a7.proxy.drawGradientRect(a, a2, a3, a4, a5, a6);
    }

    public List buttons() {
        RealmsScreen a;
        return a.proxy.func_154320_j();
    }

    public int height() {
        RealmsScreen a;
        return a.proxy.width;
    }

    public void keyboardEvent() {
    }

    public static RealmsButton newButton(int a, int a2, int a3, String a4) {
        return new RealmsButton(a, a2, a3, a4);
    }

    public int fontLineHeight() {
        RealmsScreen a;
        return a.proxy.func_154329_h();
    }

    public static void blit(int a, int a2, float a3, float a4, int a5, int a6, int a7, int a8, float a9, float a10) {
        Gui.drawScaledCustomSizeModalRect(a, a2, a3, a4, a5, a6, a7, a8, a9, a10);
    }

    public void render(int a, int a2, float a3) {
        RealmsScreen a4;
        int a5;
        int n = a5 = 0;
        while (n < a4.proxy.func_154320_j().size()) {
            RealmsButton realmsButton = (RealmsButton)a4.proxy.func_154320_j().get(a5);
            realmsButton.released(a, a2);
            n = ++a5;
        }
    }

    public void removed() {
    }

    public void keyPressed(char a, int a2) {
    }

    public int fontWidth(String a) {
        RealmsScreen a2;
        return a2.proxy.func_154326_c(a);
    }

    public void renderTooltip(String a, int a2, int a3) {
        RealmsScreen a4;
        a4.proxy.drawCreativeTabHoveringText(a, a2, a3);
    }

    public static String method2004(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ 4;
        int cfr_ignored_0 = 4 << 3 ^ (3 ^ 5);
        int n5 = (3 ^ 5) << 4 ^ 1;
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
}

