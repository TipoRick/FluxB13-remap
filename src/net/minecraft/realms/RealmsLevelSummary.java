/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.world.storage.SaveFormatComparator;

public class RealmsLevelSummary
implements Comparable {
    private SaveFormatComparator levelSummary;

    public boolean hasCheats() {
        RealmsLevelSummary a;
        return a.levelSummary.requiresConversion();
    }

    public static String method3288(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1;
        int cfr_ignored_0 = 5 << 4 ^ 5 << 1;
        int n5 = 4 << 4 ^ 2 << 1;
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

    public int compareTo(SaveFormatComparator a) {
        RealmsLevelSummary a2;
        return a2.levelSummary.compareTo(a);
    }

    public RealmsLevelSummary(SaveFormatComparator saveFormatComparator) {
        RealmsLevelSummary a;
        a.levelSummary = saveFormatComparator;
    }

    public String getLevelId() {
        RealmsLevelSummary a;
        return a.levelSummary.getDisplayName();
    }

    public String getLevelName() {
        RealmsLevelSummary a;
        return a.levelSummary.getFileName();
    }

    public boolean isHardcore() {
        RealmsLevelSummary a;
        return a.levelSummary.isHardcoreModeEnabled();
    }

    public long getLastPlayed() {
        RealmsLevelSummary a;
        return a.levelSummary.getSizeOnDisk();
    }

    public int getGameMode() {
        RealmsLevelSummary a;
        return a.levelSummary.getEnumGameType().getID();
    }

    public int compareTo(RealmsLevelSummary a) {
        RealmsLevelSummary a2;
        if (a2.levelSummary.getSizeOnDisk() < a.getLastPlayed()) {
            return 1;
        }
        if (a2.levelSummary.getSizeOnDisk() > a.getLastPlayed()) {
            return -1;
        }
        return a2.levelSummary.getDisplayName().compareTo(a.getLevelId());
    }

    public boolean isRequiresConversion() {
        RealmsLevelSummary a;
        return a.levelSummary.getCheatsEnabled();
    }

    public long getSizeOnDisk() {
        RealmsLevelSummary a;
        return a.levelSummary.getLastTimePlayed();
    }
}

