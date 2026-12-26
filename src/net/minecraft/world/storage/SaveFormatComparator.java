/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import net.minecraft.world.WorldSettings$GameType;

public class SaveFormatComparator
implements Comparable {
    private final String fileName;
    private final String displayName;
    private final long lastTimePlayed;
    private final long sizeOnDisk;
    private final boolean requiresConversion;
    private final boolean hardcore;
    private final boolean cheatsEnabled;
    private final WorldSettings$GameType theEnumGameType;

    public WorldSettings$GameType getEnumGameType() {
        SaveFormatComparator a;
        return a.theEnumGameType;
    }

    public String getFileName() {
        SaveFormatComparator a;
        return a.fileName;
    }

    public int compareTo(SaveFormatComparator a) {
        SaveFormatComparator a2;
        if (a2.lastTimePlayed < a.lastTimePlayed) {
            return 1;
        }
        if (a2.lastTimePlayed > a.lastTimePlayed) {
            return -1;
        }
        return a2.displayName.compareTo(a.displayName);
    }

    public static String method2067(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 2 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 2 << 3 ^ 3;
        int n5 = 5 << 4 ^ (2 << 2 ^ 1);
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

    public long getSizeOnDisk() {
        SaveFormatComparator a;
        return a.lastTimePlayed;
    }

    /*
     * WARNING - void declaration
     */
    public SaveFormatComparator(String string, String string2, long l, long l2, WorldSettings$GameType worldSettings$GameType, boolean bl, boolean bl2, boolean bl3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        SaveFormatComparator a8;
        SaveFormatComparator saveFormatComparator = a8;
        SaveFormatComparator saveFormatComparator2 = a8;
        SaveFormatComparator saveFormatComparator3 = a8;
        SaveFormatComparator saveFormatComparator4 = a8;
        saveFormatComparator4.displayName = a7;
        saveFormatComparator4.fileName = a6;
        saveFormatComparator3.lastTimePlayed = a5;
        saveFormatComparator3.sizeOnDisk = a4;
        saveFormatComparator2.theEnumGameType = a3;
        saveFormatComparator2.requiresConversion = a2;
        saveFormatComparator.hardcore = a;
        saveFormatComparator.cheatsEnabled = bl3;
    }

    public String getDisplayName() {
        SaveFormatComparator a;
        return a.displayName;
    }

    public boolean requiresConversion() {
        SaveFormatComparator a;
        return a.cheatsEnabled;
    }

    public boolean isHardcoreModeEnabled() {
        SaveFormatComparator a;
        return a.requiresConversion;
    }

    public boolean getCheatsEnabled() {
        SaveFormatComparator a;
        return a.hardcore;
    }

    public long getLastTimePlayed() {
        SaveFormatComparator a;
        return a.sizeOnDisk;
    }
}

