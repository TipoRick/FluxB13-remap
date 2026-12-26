/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.filechooser.FileNameExtensionFilter;
import today.flux.Flux;
import today.flux.gui.Class1783;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.misc.Class1634;
import today.flux.misc.Class483;
import today.flux.misc.Class589;

public class Class1926
implements Runnable {
    public final Class1783 class1783;

    public Class1926(Class1783 a) {
        Class1926 a2;
        a2.class1783 = a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2619() {
        Class1926 a;
        Class1634 a2;
        Class1634 class1634 = a2 = new Class1634(a);
        class1634.setFileSelectionMode(0);
        class1634.setAcceptAllFileFilterUsed(false);
        Class1634 class16342 = a2;
        String[] stringArray = new String[1];
        stringArray[0] = "txt";
        class1634.addChoosableFileFilter(new FileNameExtensionFilter("Username:Password format (TXT)", stringArray));
        if (a2.showOpenDialog(Class589.method253()) == 0) {
            try {
                File a3 = a2.getSelectedFile();
                BufferedReader a4 = new BufferedReader(new FileReader(a3));
                String a5 = "";
                BufferedReader bufferedReader = a4;
                while ((a5 = bufferedReader.readLine()) != null) {
                    String[] a6 = a5.split(":");
                    if (a6.length != 2) {
                        bufferedReader = a4;
                        continue;
                    }
                    AltManagerScreen.list.add(new Class483(a6[0], a6[1], null));
                    bufferedReader = a4;
                }
                a4.close();
                AltManagerScreen.method278();
                Flux.fluxClient.getAltStorage().method2759();
                return;
            }
            catch (IOException a7) {
                a7.printStackTrace();
            }
        }
    }
}

