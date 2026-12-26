/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module;

import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumChatFormatting;
import today.flux.utility.ChatUtils;

public abstract class Command {
    private String text;
    private String text2;
    private String[] array;
    public Minecraft mc;

    public final void method2859() {
        Command a;
        ChatUtils.method1044((Object)((Object)EnumChatFormatting.RED) + "Invalid arguments." + (Object)((Object)EnumChatFormatting.BOLD) + a.method2860());
    }

    public String method2860() {
        Command a;
        StringBuilder a2 = new StringBuilder(new StringBuilder().insert(0, "\n.").append(a.getText()).toString());
        if (a.getArray().length > 0) {
            int a3;
            a2 = new StringBuilder();
            int n = a3 = 0;
            while (n < a.getArray().length) {
                a2.append("\n").append((Object)EnumChatFormatting.GOLD).append(".").append(a.getText()).append(" ").append(a.getArray()[a3++]);
                n = a3;
            }
        }
        return a2.toString();
    }

    public abstract void method2861(String[] var1);

    /*
     * WARNING - void declaration
     */
    public Command(String string, String string2, String string3) {
        void a;
        void a2;
        void a3;
        Command a4;
        Command command = a4;
        a4.mc = Minecraft.getMinecraft();
        a4.text = a3;
        command.text2 = a2;
        String[] stringArray = new String[1];
        stringArray[0] = a;
        command.array = stringArray;
    }

    public final String getText() {
        Command a;
        return a.text;
    }

    public static String method2863(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public Command(String string, String string2, String[] stringArray) {
        void a;
        void a2;
        Command a3;
        Command command = a3;
        a3.mc = Minecraft.getMinecraft();
        a3.text = a2;
        command.text2 = a;
        command.array = stringArray;
    }

    public final String getText2() {
        Command a;
        return a.text2;
    }

    public final String[] getArray() {
        Command a;
        return a.array;
    }
}

