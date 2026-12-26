/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

public class RealmsServerPing {
    public volatile String nrOfPlayers;
    public volatile long lastPingSnapshot;
    public volatile String playerList;

    public static String method2014(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 3 ^ 2;
        int cfr_ignored_0 = 3 << 3;
        int n4 = n2;
        int n5 = 4 << 4 ^ 3;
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

    public RealmsServerPing() {
        RealmsServerPing a;
        RealmsServerPing realmsServerPing = a;
        a.playerList = "0";
        realmsServerPing.lastPingSnapshot = 0L;
        realmsServerPing.nrOfPlayers = "";
    }
}

