/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.altMgr;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import today.flux.Flux;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.gui.altMgr.AltScreen;
import today.flux.misc.Class1156;
import today.flux.misc.Class483;

public class AddAltScreen
extends AltScreen {
    public String method1806() {
        return "Add an Alt";
    }

    public void method1807(GuiButton a) {
        AddAltScreen addAltScreen;
        AddAltScreen a2;
        if (a2.class2588.getText().split(":").length <= 1) {
            AltManagerScreen.list.add(0, new Class483(a2.class2588.getText(), null, null));
            addAltScreen = a2;
            a2.text = null;
        } else {
            AddAltScreen addAltScreen2 = a2;
            String a3 = addAltScreen2.class2588.getText().split(":")[0];
            String a4 = addAltScreen2.class2588.getText().split(":")[1];
            addAltScreen2.text = Class1156.method443(a3, a4);
            if (addAltScreen2.text == null) {
                AltManagerScreen.list.add(0, new Class483(a3, a4, a2.mc.getSession().getUsername()));
            }
            addAltScreen = a2;
        }
        if (addAltScreen.text == null) {
            AltManagerScreen.method278();
            Flux.fluxClient.getAltStorage().method2759();
            AddAltScreen addAltScreen3 = a2;
            addAltScreen3.mc.displayGuiScreen(addAltScreen3.guiScreen);
        }
    }

    public AddAltScreen(GuiScreen a) {
        super(a);
        AddAltScreen a2;
    }

    public String method1808() {
        return Minecraft.getMinecraft().getSession().getUsername();
    }

    public String method1809() {
        return "Add";
    }
}

