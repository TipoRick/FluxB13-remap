/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.event;

import net.minecraft.event.ClickEvent$Action;

public class ClickEvent {
    private final String value;
    private final ClickEvent$Action action;

    public int hashCode() {
        ClickEvent a;
        int a2 = a.action.hashCode();
        a2 = 31 * a2 + (a.value != null ? a.value.hashCode() : 0);
        return a2;
    }

    public ClickEvent$Action getAction() {
        ClickEvent a;
        return a.action;
    }

    public boolean equals(Object a) {
        ClickEvent a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            ClickEvent a3 = (ClickEvent)a;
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

    public static String method2165(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 1 << 1;
        int n4 = n2;
        int n5 = 4 << 3 ^ (3 ^ 5);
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

    public String getValue() {
        ClickEvent a;
        return new StringBuilder().insert(0, "ClickEvent{action=").append((Object)a.action).append(", value='").append(a.value).append('\'').append('}').toString();
    }

    /*
     * WARNING - void declaration
     */
    public ClickEvent(ClickEvent$Action clickEvent$Action, String string) {
        void a;
        ClickEvent a2;
        ClickEvent clickEvent = a2;
        clickEvent.action = a;
        clickEvent.value = string;
    }

    public String toString() {
        ClickEvent a;
        return a.value;
    }
}

