/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class Class1636 {
    private static String text;
    public static Session session;
    private static String text2;

    public static void method1552(String string, String string2) {
        String a;
        text = a;
        text2 = string2;
    }

    static {
        session = null;
    }

    public static boolean method1553() {
        if (text != null) {
            return true;
        }
        return false;
    }

    public Class1636() {
        Class1636 a;
    }

    public static void method1554() {
        text = null;
        text2 = null;
    }

    public static String method1555() {
        return text;
    }

    public static String method1556() {
        String a = new StringBuilder().insert(0, "\u00a76No Token redeemed. Using \u00a7e").append(Minecraft.getMinecraft().getSession().getUsername()).append("\u00a76 to login!").toString();
        if (text != null) {
            a = new StringBuilder().insert(0, "\u00a72Token active. Using \u00a73").append(text2).append("\u00a72 to login!").toString();
        }
        return a;
    }

    public static String method1557() {
        return text2;
    }
}

