/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.EnumChatFormatting;
import today.flux.Flux;
import today.flux.module.Module;

public class Class317
extends GuiScreen {
    private final Module module;
    private final GuiScreen guiScreen;

    /*
     * WARNING - void declaration
     */
    public void method2121(int n, int n2, float f) {
        void a;
        void a2;
        Class317 a3;
        Class317 class317 = a3;
        Class317 class3172 = a3;
        class3172();
        Class317 class3173 = a3;
        class3173.drawCenteredString(class3172.fontRendererObj, new StringBuilder().insert(0, "Press any key to bind ").append((Object)EnumChatFormatting.DARK_GRAY).append(class3173.module.getName()).toString(), a3.eventButton / 2, 150, 0xFFFFFF);
        class317.drawCenteredString(class317.fontRendererObj, "Press Delete key to remove the bind.", a3.eventButton / 2, 170, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }

    public void method2122(char a, int a2) throws IOException {
        Class317 a3;
        int n = a2;
        super.keyTyped(a, n);
        if (n == 1) {
            Class317 class317 = a3;
            class317.mc.displayGuiScreen(class317.guiScreen);
        }
        if (a2 != 1) {
            if (a2 != 211) {
                Class317 class317 = a3;
                class317.module.setKey(a2);
                Flux.fluxClient.getAltStorage().method2763();
                class317.mc.displayGuiScreen(a3.guiScreen);
            }
        }
        if (a2 == 211) {
            Class317 class317 = a3;
            class317.module.setKey(0);
            Flux.fluxClient.getAltStorage().method2763();
            class317.mc.displayGuiScreen(a3.guiScreen);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Class317(Module module, GuiScreen guiScreen) {
        void a;
        Class317 a2;
        Class317 class317 = a2;
        class317.module = a;
        class317.guiScreen = guiScreen;
    }
}

