/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.util.IChatComponent;

public class ChatLine {
    private final int updateCounterCreated;
    private final int chatLineID;
    private final IChatComponent lineString;

    public int getUpdatedCounter() {
        ChatLine a;
        return a.updateCounterCreated;
    }

    public int getChatLineID() {
        ChatLine a;
        return a.chatLineID;
    }

    /*
     * WARNING - void declaration
     */
    public ChatLine(int n, IChatComponent iChatComponent, int n2) {
        void a;
        void a2;
        ChatLine a3;
        ChatLine chatLine = a3;
        a3.lineString = a2;
        chatLine.updateCounterCreated = a;
        chatLine.chatLineID = n2;
    }

    public static String method367(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 5 << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = 4 << 4 ^ 1;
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

    public IChatComponent getChatComponent() {
        ChatLine a;
        return a.lineString;
    }
}

