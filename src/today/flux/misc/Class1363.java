/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.lwjgl.opengl.GL11;

@Deprecated
public class Class1363 {
    private static Map map = new HashMap();

    public static void method827(int a) {
        Boolean a2 = (Boolean)map.get(a);
        if (a2 != null) {
            if (a2.booleanValue()) {
                GL11.glEnable((int)a);
                return;
            }
            GL11.glDisable((int)a);
        }
    }

    public static void method828(int a, boolean a2) {
        map.put(a, GL11.glGetBoolean((int)a));
        if (a2) {
            GL11.glEnable((int)a);
            return;
        }
        GL11.glDisable((int)a);
    }

    public Class1363() {
        Class1363 a;
    }

    public static void method829(int a) {
        Class1363.method828(a, false);
    }

    public static void method830() {
        Iterator a;
        Iterator iterator = a = map.keySet().iterator();
        while (iterator.hasNext()) {
            Class1363.method827((Integer)a.next());
            iterator = a;
        }
    }

    public static void method831(int a) {
        Class1363.method828(a, true);
    }
}

