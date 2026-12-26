/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package today.flux.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.StringUtils;
import org.lwjgl.input.Keyboard;

public class Class566
extends GuiScreen {
    private GuiTextField guiTextField;
    private GuiScreen guiScreen;
    private String text;

    public Class566(GuiScreen guiScreen) {
        Class566 a;
        a.guiScreen = guiScreen;
    }

    public void method2185() {
        Class566 a;
        Class566 class566 = a;
        class566.guiTextField.setCursorPositionEnd();
        super.handleInput();
    }

    public void method2186(char a, int a2) throws IOException {
        Class566 a3;
        int n = a2;
        a3.guiTextField.textboxKeyTyped(a, n);
        if (n == 1) {
            Class566 class566 = a3;
            class566.mc.displayGuiScreen(class566.guiScreen);
        }
    }

    public void method2187() {
        Class566 a;
        this.buttonList.clear();
        a.guiTextField = new GuiTextField(0, Minecraft.getMinecraft().standardGalacticFontRenderer, a.eventButton / 2 - 100, a.width / 4 + 20, 200, 20);
        a.guiTextField.moveCursorBy(250);
        a.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 70, "Set"));
        a.buttonList.add(new GuiButton(2, a.eventButton / 2 - 100, a.width / 4 + 95, "Done"));
        Keyboard.enableRepeatEvents((boolean)true);
    }

    /*
     * WARNING - void declaration
     */
    public void method2188(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        Class566 a4;
        Class566 class566 = a4;
        class566();
        Class566 class5662 = a4;
        class5662.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, "Configure SOCKS proxy", class5662.eventButton / 2, 48, -1);
        class566.guiTextField.drawTextBox();
        class566.drawString(Minecraft.getMinecraft().standardGalacticFontRenderer, "IP:Port", a4.eventButton / 2 - 100, a4.width / 4 + 8, -1);
        String string = System.getProperty("socksProxyHost") == null ? "none" : new StringBuilder().insert(0, System.getProperty("socksProxyHost")).append(":").append(System.getProperty("socksProxyPort")).toString();
        Class566 class5663 = a4;
        class5663.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, new StringBuilder().insert(0, "Current proxy: \u00a7a").append(string).toString(), class5663.eventButton / 2, 12, -1);
        if (!StringUtils.isNullOrEmpty(class5663.text)) {
            Class566 class5664 = a4;
            class5664.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, a4.text, class5664.eventButton / 2, 24, 0xFF0000);
        }
        super.drawScreen((int)a3, (int)a2, (float)a);
    }

    public void method2189(GuiButton a) throws IOException {
        switch (a.width) {
            case 0: {
                Class566 a2;
                while (false) {
                }
                if (!StringUtils.isNullOrEmpty(a2.guiTextField.getText())) {
                    try {
                        Class566 class566 = a2;
                        String a3 = class566.guiTextField.getText().split(":")[0];
                        String a4 = class566.guiTextField.getText().split(":")[1];
                        System.setProperty("socksProxyHost", a3);
                        System.setProperty("socksProxyPort", a4);
                        class566.text = null;
                        return;
                    }
                    catch (Exception a5) {
                        a2.text = a5.getMessage();
                        return;
                    }
                }
                System.clearProperty("socksProxyHost");
                System.clearProperty("socksProxyPort");
                return;
            }
            case 2: {
                Class566 a2;
                Class566 class566 = a2;
                class566.mc.displayGuiScreen(class566.guiScreen);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void method2190(int n, int n2, int n3) throws IOException {
        void a;
        void a2;
        void a3;
        Class566 a4;
        Class566 class566 = a4;
        class566.guiTextField.mouseClicked((int)a3, (int)a2, (int)a);
        super.mouseClicked(n, (int)a2, (int)a);
    }
}

