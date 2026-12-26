/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import today.flux.module.implement.Player.AutoFish;

public class Class621
extends Thread {
    public final AutoFish autoFish;

    /*
     * WARNING - void declaration
     */
    public Class621(AutoFish autoFish, String string) {
        Class621 a;
        void a2;
        a.autoFish = a2;
        super(string);
    }

    public void method2193() {
        Class621 class621;
        Class621 a;
        try {
            Thread.sleep(1500L);
            class621 = a;
        }
        catch (InterruptedException a2) {
            class621 = a;
            a2.printStackTrace();
        }
        AutoFish.method2082(class621.autoFish, false);
    }
}

