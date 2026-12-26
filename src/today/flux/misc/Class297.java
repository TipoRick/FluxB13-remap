/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.DisplayMode
 */
package today.flux.misc;

import java.util.Comparator;
import org.lwjgl.opengl.DisplayMode;

public final class Class297
implements Comparator {
    public Class297() {
        Class297 a;
    }

    public int method2119(Object a, Object a2) {
        DisplayMode a3 = (DisplayMode)a;
        DisplayMode a4 = (DisplayMode)a2;
        if (a3.getWidth() != a4.getWidth()) {
            return a4.getWidth() - a3.getWidth();
        }
        if (a3.getHeight() != a4.getHeight()) {
            return a4.getHeight() - a3.getHeight();
        }
        return 0;
    }
}

