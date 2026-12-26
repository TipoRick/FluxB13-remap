/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package today.flux.gui;

import java.io.IOException;
import java.net.URI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.StringUtils;
import org.lwjgl.input.Keyboard;
import today.flux.misc.Class1636;
import today.flux.misc.Class20;
import today.flux.misc.Class2041;

public class Class379
extends GuiScreen {
    private String text;
    private GuiTextField guiTextField;
    private int intValue;
    private GuiScreen guiScreen;

    public void method199(char a, int a2) throws IOException {
        Class379 a3;
        int n = a2;
        a3.guiTextField.textboxKeyTyped(a, n);
        if (n == 1) {
            Class379 class379 = a3;
            class379.mc.displayGuiScreen(class379.guiScreen);
        }
    }

    public void method200(int a, int a2, float a3) {
        Class379 a4;
        Class379 class379 = a4;
        class379();
        Class379 class3792 = a4;
        class3792.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, "Login with MCLeaks Token.", class3792.eventButton / 2, 48, -1);
        class379.guiTextField.drawTextBox();
        class379.drawString(Minecraft.getMinecraft().standardGalacticFontRenderer, "Token", a4.eventButton / 2 - 100, a4.width / 4 + 8, -1);
        class379.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, new StringBuilder().insert(0, "Current name: \u00a7a").append(Minecraft.getMinecraft().getSession().getUsername()).toString(), a4.eventButton / 2, 12, -1);
        if (class379.text != null) {
            Class379 class3793 = a4;
            class3793.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, a4.text, class3793.eventButton / 2, 24, -1);
        }
        super.drawScreen(a, a2, a3);
    }

    public Class379(GuiScreen guiScreen) {
        Class379 a;
        a.guiScreen = guiScreen;
    }

    /*
     * WARNING - void declaration
     */
    public void method201(int n, int n2, int n3) throws IOException {
        void a;
        void a2;
        void a3;
        Class379 a4;
        Class379 class379 = a4;
        class379.guiTextField.mouseClicked((int)a3, (int)a2, (int)a);
        super.mouseClicked(n, (int)a2, (int)a);
    }

    public static String method202(Class379 a, String a2) {
        a.text = a2;
        return a.text;
    }

    public void method203() {
        Class379 a;
        Class379 class379 = a;
        class379.buttonList.clear();
        class379.guiTextField = new GuiTextField(0, Minecraft.getMinecraft().standardGalacticFontRenderer, a.eventButton / 2 - 100, a.width / 4 + 20, 200, 20);
        a.guiTextField.moveCursorBy(250);
        class379.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 45, "Redeem Token"));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 4 + 90, "Get Token"));
        a.buttonList.add(new GuiButton(3, a.eventButton / 2 - 100, a.width / 4 + 115, "Done"));
        Keyboard.enableRepeatEvents((boolean)true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method204(GuiButton a) throws IOException {
        switch (a.width) {
            case 0: {
                Class379 a2;
                if (StringUtils.isNullOrEmpty(a2.guiTextField.getText())) return;
                if (a2.guiTextField.getText().length() != 16) {
                    a2.text = "Error! The token has to be 16 characters long!";
                    return;
                }
            }
            a.enabled = false;
            a.displayString = "Loading...";
            try {
                Class379 a2;
                Class2041.method2681(a2.guiTextField.getText(), new Class20(a2, a));
                Class2041.method2682(Class1636.method1557());
                return;
            }
            catch (Exception a3) {
                a3.printStackTrace();
                return;
            }
            case 1: {
                try {
                    Class<?> a4 = Class.forName("java.awt.Desktop");
                    Object a5 = a4.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
                    Class[] classArray = new Class[1];
                    classArray[0] = URI.class;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = new URI("https://mcleaks.net/");
                    a4.getMethod("browse", classArray).invoke(a5, objectArray);
                    return;
                }
                catch (Throwable a6) {
                    a6.printStackTrace();
                    return;
                }
            }
            case 3: {
                Class379 a2;
                Class379 class379 = a2;
                class379.mc.displayGuiScreen(class379.guiScreen);
                return;
            }
        }
    }

    public void method205() {
        Class379 a;
        Class379 class379 = a;
        class379.guiTextField.setCursorPositionEnd();
        super.handleInput();
    }
}

