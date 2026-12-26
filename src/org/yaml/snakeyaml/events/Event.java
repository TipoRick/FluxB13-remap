/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event$ID;

public abstract class Event {
    private final Mark startMark;
    private final Mark endMark;

    public abstract boolean is(Event$ID var1);

    public static String method1707(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 5 << 3 ^ 4;
        int n4 = n2;
        int n5 = 4 << 4;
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

    public Mark getStartMark() {
        Event a;
        return a.startMark;
    }

    /*
     * WARNING - void declaration
     */
    public Event(Mark mark, Mark mark2) {
        void a;
        Event a2;
        Event event = a2;
        event.endMark = a;
        event.startMark = mark2;
    }

    public String toString() {
        return "";
    }

    public int hashCode() {
        Event a;
        return a.getArguments().hashCode();
    }

    public String getArguments() {
        Event a;
        return new StringBuilder().insert(0, "<").append(a.getClass().getName()).append("(").append(a.toString()).append(")>").toString();
    }

    public boolean equals(Object a) {
        if (a instanceof Event) {
            Event a2;
            return a2.getArguments().equals(a.toString());
        }
        return false;
    }

    public Mark getEndMark() {
        Event a;
        return a.endMark;
    }
}

