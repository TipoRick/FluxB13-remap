/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.altMgr;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import today.flux.Flux;
import today.flux.gui.altMgr.AltScreen;
import today.flux.misc.Class1156;

public class DirectLoginScreen
extends AltScreen {
    private GuiScreen guiScreen;

    public String method2791() {
        return "Direct Login";
    }

    /*
     * WARNING - void declaration
     */
    public DirectLoginScreen(GuiScreen guiScreen) {
        super((GuiScreen)a);
        void a;
        DirectLoginScreen a2;
        a2.guiScreen = guiScreen;
    }

    public String method2792() {
        return "Login";
    }

    public void method2793(GuiButton a) {
        DirectLoginScreen directLoginScreen;
        DirectLoginScreen a2;
        if (a2.class2588.getText().split(":").length <= 1) {
            DirectLoginScreen directLoginScreen2 = a2;
            directLoginScreen = directLoginScreen2;
            Class1156.method447(directLoginScreen2.class2588.getText());
            directLoginScreen2.text = null;
        } else {
            DirectLoginScreen directLoginScreen3 = a2;
            directLoginScreen = directLoginScreen3;
            String a3 = directLoginScreen3.class2588.getText().split(":")[0];
            String a4 = directLoginScreen3.class2588.getText().split(":")[1];
            directLoginScreen3.text = Class1156.method443(a3, a4);
        }
        if (directLoginScreen.text == null) {
            DirectLoginScreen directLoginScreen4 = a2;
            directLoginScreen4.mc.displayGuiScreen(directLoginScreen4.guiScreen);
        }
    }

    public String method2794() {
        if (Flux.array == null) {
            return Minecraft.getMinecraft().getSession().getUsername();
        }
        return new StringBuilder().insert(0, Flux.array[0]).append(":").append(Flux.array[1]).toString();
    }
}

