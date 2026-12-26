/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import org.yaml.snakeyaml.emitter.Emitable;
import today.flux.gui.Class379;
import today.flux.misc.Class1636;
import today.flux.misc.Class96;

public class Class20
implements Emitable {
    public final Class379 class379;
    public final GuiButton guiButton;

    public void method3(Object a) {
        Class20 a2;
        if (a instanceof String) {
            Class379.method202(a2.class379, (String)a);
            return;
        }
        if (Class1636.session == null) {
            Class1636.session = Minecraft.getMinecraft().getSession();
        }
        Class96 a3 = (Class96)a;
        Class1636.method1552(a3.getText(), a3.getText2());
        Class379.method202(a2.class379, "Your token was redeemed successfully!");
        Class20 class20 = a2;
        class20.guiButton.enabled = true;
        class20.guiButton.displayString = "Redeem Token";
    }

    /*
     * WARNING - void declaration
     */
    public Class20(Class379 class379, GuiButton guiButton) {
        Class20 a;
        void a2;
        a.class379 = a2;
        a.guiButton = guiButton;
    }
}

