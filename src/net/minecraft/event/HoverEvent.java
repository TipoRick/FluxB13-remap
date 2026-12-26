/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.event;

import net.minecraft.event.HoverEvent$Action;
import net.minecraft.util.IChatComponent;

public class HoverEvent {
    private final IChatComponent value;
    private final HoverEvent$Action action;

    public String toString() {
        HoverEvent a;
        return new StringBuilder().insert(0, "HoverEvent{action=").append((Object)a.action).append(", value='").append(a.value).append('\'').append('}').toString();
    }

    public static String method3289(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ 5;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 3;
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

    public HoverEvent$Action getAction() {
        HoverEvent a;
        return a.action;
    }

    /*
     * WARNING - void declaration
     */
    public HoverEvent(HoverEvent$Action hoverEvent$Action, IChatComponent iChatComponent) {
        void a;
        HoverEvent a2;
        HoverEvent hoverEvent = a2;
        hoverEvent.action = a;
        hoverEvent.value = iChatComponent;
    }

    public boolean equals(Object a) {
        HoverEvent a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            HoverEvent a3 = (HoverEvent)a;
            if (a2.action != a3.action) {
                return false;
            }
            if (a2.value != null ? !a2.value.equals(a3.value) : a3.value != null) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        HoverEvent a;
        int a2 = a.action.hashCode();
        a2 = 31 * a2 + (a.value != null ? a.value.hashCode() : 0);
        return a2;
    }

    public IChatComponent getValue() {
        HoverEvent a;
        return a.value;
    }
}

