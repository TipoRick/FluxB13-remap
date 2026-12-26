/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingValue;
import today.flux.Flux;
import today.flux.utility.Wrapper;

public class Class793
extends GuiScreen {
    private final GuiScreen guiScreen;
    private boolean flag;
    private boolean flag2;
    private boolean flag3;
    private GuiTextField guiTextField;

    public void method2245(char a, int a2) throws IOException {
        Class793 a3;
        Class793 class793 = a3;
        super.keyTyped(a, a2);
        int n = a2;
        class793.guiTextField.textboxKeyTyped(a, n);
        if (n == 1) {
            Class793 class7932 = a3;
            class7932.mc.displayGuiScreen(class7932.guiScreen);
        }
        Class793 class7933 = a3;
        class7933.guiTextField.writeText(class7933.guiTextField.getText().replace(" ", "").replace("#", ""));
    }

    public Class793(GuiScreen guiScreen) {
        Class793 a;
        a.guiScreen = guiScreen;
    }

    /*
     * WARNING - void declaration
     */
    public void method2246(int n, int n2, int n3) throws IOException {
        void a;
        void a2;
        void a3;
        Class793 a4;
        Class793 class793 = a4;
        class793.guiTextField.mouseClicked((int)a3, (int)a2, (int)a);
        super.mouseClicked(n, (int)a2, (int)a);
    }

    public void method2247(GuiButton a) throws IOException {
        Class793 a2;
        if (a.width == 0) {
            a2.flag2 = !a2.flag2;
        }
        if (a.width == 1) {
            a2.flag = !a2.flag;
        }
        if (a.width == 2) {
            a2.flag3 = !a2.flag3;
        }
        if (a.width == 3) {
            Class793 class793 = a2;
            Emitter$ExpectBlockMappingValue.method1420(a2.guiTextField.getText(), class793.flag2, class793.flag3, a2.flag);
            Flux.fluxClient.getAltStorage().method2762();
            Wrapper.mc.displayGuiScreen(a2.guiScreen);
        }
        if (a.width == 4) {
            Wrapper.mc.displayGuiScreen(a2.guiScreen);
        }
        ((GuiButton)a2.buttonList.get((int)0)).displayString = new StringBuilder().insert(0, "Save activated modules: ").append(a2.flag2 ? "Yes" : "No").toString();
        ((GuiButton)a2.buttonList.get((int)1)).displayString = new StringBuilder().insert(0, "Save settings: ").append(a2.flag ? "Yes" : "No").toString();
        ((GuiButton)a2.buttonList.get((int)2)).displayString = new StringBuilder().insert(0, "Save binds: ").append(a2.flag3 ? "Yes" : "No").toString();
    }

    public void method2248() {
        Class793 a;
        Class793 class793 = a;
        class793.guiTextField.setCursorPositionEnd();
        super.handleInput();
    }

    public void method2249() {
        Class793 a;
        a.guiTextField = new GuiTextField(0, Minecraft.getMinecraft().standardGalacticFontRenderer, a.eventButton / 2 - 100, a.width / 6 + 20, 200, 20);
        a.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 6 + 55, "Save activated modules: No"));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 6 + 55 + 22, "Save settings: No"));
        a.buttonList.add(new GuiButton(2, a.eventButton / 2 - 100, a.width / 6 + 55 + 44, "Save binds: No"));
        a.buttonList.add(new GuiButton(3, a.eventButton / 2 - 100, a.width / 6 + 40 + 110, "Add"));
        a.buttonList.add(new GuiButton(4, a.eventButton / 2 - 100, a.width / 6 + 40 + 132, "Cancel"));
    }

    /*
     * WARNING - void declaration
     */
    public void method2250(int n, int n2, float f) {
        void a;
        void a2;
        Class793 a3;
        Class793 class793 = a3;
        Class793 class7932 = a3;
        class7932();
        Class793 class7933 = a3;
        class7933.drawCenteredString(class7932.fontRendererObj, "Name", class7933.eventButton / 2 - 89, a3.width / 6 + 10, 0xFFFFFF);
        class7932.guiTextField.drawTextBox();
        class793.drawCenteredString(class793.fontRendererObj, "Adding Preset", a3.eventButton / 2, 30, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }
}

