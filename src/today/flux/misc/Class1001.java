/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.gui.GuiButton;
import today.flux.Flux;
import today.flux.gui.Class1235;
import today.flux.gui.Class1783;
import today.flux.misc.Class1156;
import today.flux.misc.Class1876;

public class Class1001
implements Runnable {
    public final Class1783 class1783;
    public final Class1783 class17832;

    /*
     * WARNING - void declaration
     */
    public Class1001(Class1783 class1783, Class1783 class17832) {
        Class1001 a;
        void a2;
        a.class1783 = a2;
        a.class17832 = class17832;
    }

    public void method371() {
        block5: {
            String[] a3;
            block4: {
                Class1001 a2;
                a3 = Class1876.method2437();
                if (a3 != null) break block4;
                Class1783.method2407(a2.class1783).displayGuiScreen(new Class1235(a2.class17832));
                break block5;
            }
            try {
                if (Class1156.method443(a3[0], a3[1]) == null) {
                    Flux.fluxClient.getAltStorage().method2759();
                }
            }
            catch (Exception a3) {
                // empty catch block
            }
        }
        ((GuiButton)Class1783.method2408((Class1783)a2.class1783).get((int)2)).enabled = true;
    }
}

