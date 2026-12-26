/*
 * Decompiled with CFR 0.152.
 */
package today.flux.utility;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;

public class ChatUtils {
    private static boolean flag;

    public static void method1043(long a) {
        ChatUtils.method1048(String.valueOf(a));
    }

    public static void method1044(String a) {
        Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText(new StringBuilder().insert(0, "\u00a78Flux:\u00a7r ").append(a).toString()));
    }

    public static void method1045(int a) {
        ChatUtils.method1048(String.valueOf(a));
    }

    public static void method1046(double a) {
        ChatUtils.method1048(String.valueOf(a));
    }

    public static void method1047(float a) {
        ChatUtils.method1048(String.valueOf(a));
    }

    public ChatUtils() {
        ChatUtils a;
    }

    public static void method1048(String a) {
    }

    public static void method1049(boolean a) {
        ChatUtils.method1048(String.valueOf(a));
    }

    public static String method1050(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        int n5 = 4 << 3;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}

