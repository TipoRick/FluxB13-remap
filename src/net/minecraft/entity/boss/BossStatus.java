/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.boss;

import net.minecraft.entity.boss.IBossDisplayData;

public final class BossStatus {
    public static boolean hasColorModifier;
    public static int statusBarTime;
    public static float healthScale;
    public static String bossName;

    public BossStatus() {
        BossStatus a;
    }

    public static void setBossStatus(IBossDisplayData iBossDisplayData, boolean bl) {
        IBossDisplayData a;
        IBossDisplayData iBossDisplayData2 = a;
        healthScale = iBossDisplayData.getMaxHealth() / iBossDisplayData2.getHealth();
        statusBarTime = 100;
        bossName = iBossDisplayData2.getDisplayName().getUnformattedTextForChat();
        hasColorModifier = bl;
    }

    public static String method2939(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 3 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 5 << 3 ^ 4;
        int n5 = 5 << 3;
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

