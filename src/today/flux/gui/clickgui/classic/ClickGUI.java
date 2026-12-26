/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic;

import today.flux.Flux;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.utility.Wrapper;

public class ClickGUI
extends Module {
    public void method857() {
        ClickGUI a;
        Wrapper.mc.displayGuiScreen(Flux.fluxClient.getClass359());
        a.disable();
    }

    public ClickGUI() {
        super("ClickGUI", Category.category5, false, new SubModule[0]);
        ClickGUI a;
        a.setKey(54);
        a.silent = true;
    }
}

