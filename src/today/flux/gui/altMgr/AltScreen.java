/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package today.flux.gui.altMgr;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;
import today.flux.misc.Class2588;

public abstract class AltScreen
extends GuiScreen {
    public String text;
    public GuiScreen guiScreen;
    public Class2588 class2588;

    public void method559() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    public void method560(int a, int a2, float a3) {
        AltScreen a4;
        AltScreen altScreen = a4;
        altScreen();
        AltScreen altScreen2 = a4;
        altScreen2.drawCenteredString(altScreen.fontRendererObj, a4.method561(), altScreen2.eventButton / 2, 20, 0xFFFFFF);
        if (altScreen.text != null) {
            AltScreen altScreen3 = a4;
            altScreen3.drawCenteredString(a4.fontRendererObj, new StringBuilder().insert(0, "\u00a7c").append(altScreen3.text).toString(), a4.eventButton / 2, 45, 0xFFFFFF);
        }
        AltScreen altScreen4 = a4;
        AltScreen altScreen5 = a4;
        altScreen5.drawString(altScreen4.fontRendererObj, "Name / E-Mail:Password", altScreen5.eventButton / 2 - 100, 70, 0xA0A0A0);
        altScreen4.class2588.method2974();
        super.drawScreen(a, a2, a3);
    }

    public abstract String method561();

    public abstract String method562();

    public void method563(GuiButton a) {
        if (a.enabled) {
            AltScreen a2;
            if (a.width == 1) {
                AltScreen altScreen = a2;
                altScreen.mc.displayGuiScreen(altScreen.guiScreen);
                return;
            }
            if (a.width == 0) {
                a2.method568(a);
            }
        }
    }

    public abstract String method564();

    public void method565() {
        AltScreen a;
        a.class2588.method2968();
    }

    public void method566(int a, int a2, int a3) throws IOException {
        AltScreen a4;
        AltScreen altScreen = a4;
        super.mouseClicked(a, a2, a3);
        altScreen.class2588.method2967(a, a2, a3);
    }

    public void method567(char a, int a2) {
        block3: {
            AltScreen a3;
            block2: {
                int n = a2;
                a3.class2588.method2957(a, n);
                if (n == 28) break block2;
                if (a2 != 156) break block3;
            }
            AltScreen altScreen = a3;
            altScreen.method563((GuiButton)altScreen.buttonList.get(0));
        }
    }

    public abstract void method568(GuiButton var1);

    public AltScreen(GuiScreen guiScreen) {
        AltScreen a;
        a.guiScreen = guiScreen;
    }

    public void method569() {
        AltScreen a;
        Keyboard.enableRepeatEvents((boolean)true);
        AltScreen altScreen = a;
        altScreen.buttonList.clear();
        altScreen.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 72 + 12, a.method562()));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 4 + 110, "Cancel"));
        AltScreen altScreen2 = a;
        AltScreen altScreen3 = a;
        altScreen2.class2588 = new Class2588(0, altScreen3.fontRendererObj, altScreen3.eventButton / 2 - 100, 85, 200, 20);
        a.class2588.method2965(true);
        altScreen2.class2588.method2962(Integer.MAX_VALUE);
        altScreen2.class2588.method2982(a.method564());
    }
}

