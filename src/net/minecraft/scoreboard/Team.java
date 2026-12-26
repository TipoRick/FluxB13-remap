/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.scoreboard;

import java.util.Collection;
import net.minecraft.scoreboard.Team$EnumVisible;

public abstract class Team {
    public abstract String getRegisteredName();

    public abstract Collection getMembershipCollection();

    public abstract boolean getSeeFriendlyInvisiblesEnabled();

    public Team() {
        Team a;
    }

    public static String formatString(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 4 << 1;
        int cfr_ignored_0 = 3 << 3 ^ 3;
        int n5 = (3 ^ 5) << 3 ^ 2;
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

    public abstract EnumVisible getNameTagVisibility();

    public abstract boolean getAllowFriendlyFire();

    public boolean isSameTeam(Team a) {
        Team a2;
        if (a == null) {
            return false;
        }
        if (a2 == a) {
            return true;
        }
        return false;
    }

    public abstract String method152(String var1);

    public abstract EnumVisible getDeathMessageVisibility();
}

