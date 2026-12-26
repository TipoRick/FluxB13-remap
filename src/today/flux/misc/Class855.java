/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.util.StringUtils;
import today.flux.misc.Class157;
import today.flux.misc.Class2813;
import today.flux.misc.Class3089;

public class Class855 {
    private static Map map = null;

    public static void method2266(ModelBiped a, AbstractClientPlayer a2, float a3, float a4) {
        Class3089 a5 = Class855.method2267(a2);
        if (a5 != null) {
            a5.method3290(a, a2, a3, a4);
        }
    }

    public static synchronized Class3089 method2267(AbstractClientPlayer a) {
        String a2 = Class855.method2269(a);
        Class3089 a3 = (Class3089)Class855.method2270().get(a2);
        if (a3 == null) {
            a3 = new Class3089();
            Class855.method2270().put(a2, a3);
            Class157 a4 = new Class157(a2);
            String a5 = new StringBuilder().insert(0, "http://s.optifine.net/users/").append(a2).append(".cfg").toString();
            new Class2813(a5, a4).start();
        }
        return a3;
    }

    public Class855() {
        Class855 a;
    }

    public static synchronized void method2268(String a, Class3089 a2) {
        Class855.method2270().put(a, a2);
    }

    public static String method2269(AbstractClientPlayer a) {
        String a2 = a.getName();
        if (a2 != null && !a2.isEmpty()) {
            a2 = StringUtils.stripControlCodes(a2);
        }
        return a2;
    }

    private static Map method2270() {
        if (map == null) {
            map = new HashMap();
        }
        return map;
    }
}

