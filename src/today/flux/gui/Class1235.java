/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package today.flux.gui;

import java.io.IOException;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;
import today.flux.Flux;
import today.flux.misc.Class840;

public class Class1235
extends GuiScreen {
    private GuiTextField guiTextField;
    private String text;
    public static HashMap map = new HashMap();
    private GuiTextField guiTextField2;
    private GuiScreen guiScreen;
    public static Class840 class840 = Class840.class8402;
    private GuiTextField guiTextField3;

    public void method2350(char a, int a2) throws IOException {
        Class1235 a3;
        int n = a2;
        a3.guiTextField2.textboxKeyTyped(a, n);
        a3.guiTextField.textboxKeyTyped(a, a2);
        a3.guiTextField3.textboxKeyTyped(a, a2);
        if (n == 1) {
            Class1235 class1235 = a3;
            ((Minecraft)((Object)class1235.text)).displayGuiScreen(class1235.guiScreen);
        }
    }

    public void method2351(GuiButton a) throws IOException {
        switch (a.width) {
            case 0: {
                while (false) {
                }
                if (class840 == Class840.class8402) {
                    class840 = Class840.class8402;
                    return;
                }
                if (class840 == Class840.class840) {
                    class840 = Class840.class8402;
                    return;
                }
                if (class840 != Class840.class8403) break;
                class840 = Class840.class8402;
                return;
            }
            case 1: {
                Class1235 a2;
                if (!a2.guiTextField2.getText().isEmpty() && !a2.guiTextField.getText().isEmpty()) {
                    if (map.containsKey((Object)Class840.class8402)) {
                        map.remove((Object)Class840.class8402);
                    }
                    String[] stringArray = new String[2];
                    stringArray[0] = a2.guiTextField2.getText();
                    stringArray[1] = a2.guiTextField.getText();
                    map.put(Class840.class8402, stringArray);
                }
                if (!a2.guiTextField3.getText().isEmpty()) {
                    if (map.containsKey((Object)Class840.class840)) {
                        map.remove((Object)Class840.class840);
                    }
                    String[] stringArray = new String[2];
                    stringArray[0] = a2.guiTextField3.getText();
                    stringArray[1] = "empty";
                    map.put(Class840.class840, stringArray);
                }
                Class1235 class1235 = a2;
                ((Minecraft)((Object)class1235.text)).displayGuiScreen(class1235.guiScreen);
                Flux.fluxClient.getAltStorage().method2768();
            }
        }
    }

    public void method2352() {
        Class1235 a;
        Class1235 class1235 = a;
        class1235.buttonList.clear();
        class1235.guiTextField2 = new GuiTextField(0, Minecraft.getMinecraft().standardGalacticFontRenderer, a.eventButton / 2 - 100, a.width / 4 + 20, 200, 20);
        a.guiTextField2.moveCursorBy(250);
        Class1235 class12352 = a;
        class1235.guiTextField = new GuiTextField(0, Minecraft.getMinecraft().standardGalacticFontRenderer, a.eventButton / 2 - 100, a.width / 4 + 40, 200, 20);
        class1235.guiTextField.moveCursorBy(250);
        Class1235 class12353 = a;
        class1235.guiTextField3 = new GuiTextField(0, Minecraft.getMinecraft().standardGalacticFontRenderer, a.eventButton / 2 - 100, a.width / 4 + 80, 200, 20);
        class1235.guiTextField3.moveCursorBy(1000);
        class1235.guiTextField3.setCanLoseFocus(false);
        if (map.containsKey((Object)Class840.class8402)) {
            a.guiTextField2.writeText(((String[])map.get((Object)Class840.class8402))[0]);
            a.guiTextField.writeText(((String[])map.get((Object)Class840.class8402))[1]);
        }
        if (map.containsKey((Object)Class840.class840)) {
            a.guiTextField3.writeText(((String[])map.get((Object)Class840.class840))[0]);
        }
        a.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 170, new StringBuilder().insert(0, "Mode: ").append(class840.name()).toString()));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 4 + 200, "Done"));
        Keyboard.enableRepeatEvents((boolean)true);
    }

    public void method2353(int a, int a2, float a3) {
        Class1235 a4;
        Class1235 class1235 = a4;
        class1235();
        Class1235 class12352 = a4;
        class12352.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, "Set account information of alt generators.", class12352.eventButton / 2, a4.width / 4 - 40, -1);
        class1235.guiTextField2.drawTextBox();
        class1235.guiTextField.drawTextBox();
        class1235.guiTextField3.drawTextBox();
        class1235.drawString(Minecraft.getMinecraft().standardGalacticFontRenderer, "FastAlts (Username, Password)", a4.eventButton / 2 - 100, a4.width / 4 + 8, -1);
        ((GuiButton)class1235.buttonList.get((int)0)).displayString = new StringBuilder().insert(0, "Mode: ").append(class840.name()).toString();
        if (a4.text != null) {
            Class1235 class12353 = a4;
            class12353.drawCenteredString(Minecraft.getMinecraft().standardGalacticFontRenderer, a4.text, class12353.eventButton / 2, 24, -1);
        }
        super.drawScreen(a, a2, a3);
    }

    /*
     * WARNING - void declaration
     */
    public void method2354(int n, int n2, int n3) throws IOException {
        void a;
        void a2;
        void a3;
        Class1235 a4;
        Class1235 class1235 = a4;
        a4.guiTextField2.mouseClicked((int)a3, (int)a2, (int)a);
        class1235.guiTextField.mouseClicked((int)a3, (int)a2, (int)a);
        class1235.guiTextField3.mouseClicked((int)a3, (int)a2, (int)a);
        super.mouseClicked(n, (int)a2, (int)a);
    }

    public void method2355() {
        Class1235 a;
        Class1235 class1235 = a;
        class1235.guiTextField2.setCursorPositionEnd();
        class1235.guiTextField.setCursorPositionEnd();
        class1235.guiTextField3.setCursorPositionEnd();
        super.handleInput();
    }

    public Class1235(GuiScreen guiScreen) {
        Class1235 a;
        a.guiScreen = guiScreen;
    }
}

