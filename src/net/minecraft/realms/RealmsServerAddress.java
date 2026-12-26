/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.multiplayer.ServerAddress;

public class RealmsServerAddress {
    private final int port;
    private final String host;

    /*
     * WARNING - void declaration
     */
    public RealmsServerAddress(String string, int n) {
        void a;
        RealmsServerAddress a2;
        RealmsServerAddress realmsServerAddress = a2;
        realmsServerAddress.host = a;
        realmsServerAddress.port = n;
    }

    public String getHost() {
        RealmsServerAddress a;
        return a.host;
    }

    public int getPort() {
        RealmsServerAddress a;
        return a.port;
    }

    public static String method2807(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3;
        int cfr_ignored_0 = 2 << 3 ^ 3;
        int n5 = 4 << 4 ^ (2 << 2 ^ 1);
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

    public static RealmsServerAddress parseString(String a) {
        ServerAddress a2 = ServerAddress.fromString(a);
        return new RealmsServerAddress(a2.getIP(), a2.getPort());
    }
}

