/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.awt.Component;
import java.awt.HeadlessException;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import today.flux.misc.Class1926;

public class Class1634
extends JFileChooser {
    public final Class1926 class1926;

    public JDialog method2400(Component a) throws HeadlessException {
        Class1634 a2;
        JDialog jDialog = super.createDialog(a);
        jDialog.setAlwaysOnTop(true);
        return jDialog;
    }

    public Class1634(Class1926 a) {
        Class1634 a2;
        a2.class1926 = a;
    }
}

