/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.altMgr;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import today.flux.Flux;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.gui.altMgr.AltScreen;
import today.flux.misc.Class1156;
import today.flux.misc.Class2588;
import today.flux.misc.Class483;

public class EditAltScreen
extends AltScreen {
    private Class483 class483;

    /*
     * WARNING - void declaration
     */
    public EditAltScreen(GuiScreen guiScreen, Class483 class483) {
        super((GuiScreen)a);
        void a;
        EditAltScreen a2;
        a2.class483 = class483;
    }

    public String method2017() {
        return "Edit this Alt";
    }

    public String method2018() {
        return "Save";
    }

    public String method2019() {
        EditAltScreen a;
        return new StringBuilder().insert(0, a.class483.getText3()).append(":").append(a.class483.method2133()).toString();
    }

    public void method2020(GuiButton a) {
        EditAltScreen editAltScreen;
        EditAltScreen a2;
        if (((Class2588)((Object)a2.class483)).getText().split(":").length <= 1) {
            AltManagerScreen.list.set(AltManagerScreen.list.indexOf(a2.class483), new Class483(((Class2588)((Object)a2.class483)).getText(), null, null, a2.class483.isFlag3()));
            a2.text = null;
            editAltScreen = a2;
        } else {
            EditAltScreen editAltScreen2 = a2;
            String a3 = ((Class2588)((Object)editAltScreen2.class483)).getText().split(":")[0];
            String a4 = ((Class2588)((Object)editAltScreen2.class483)).getText().split(":")[1];
            editAltScreen2.text = Class1156.method443(a3, a4);
            if (editAltScreen2.text == null) {
                AltManagerScreen.list.set(AltManagerScreen.list.indexOf(a2.class483), new Class483(a3, a4, a2.mc.getSession().getUsername(), a2.class483.isFlag3()));
            }
            editAltScreen = a2;
        }
        if (editAltScreen.text == null) {
            AltManagerScreen.method278();
            Flux.fluxClient.getAltStorage().method2759();
            EditAltScreen editAltScreen3 = a2;
            editAltScreen3.mc.displayGuiScreen(editAltScreen3.guiScreen);
        }
    }
}

