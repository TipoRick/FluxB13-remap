/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import java.net.IDN;
import java.util.Hashtable;
import javax.naming.directory.InitialDirContext;

public class ServerAddress {
    private final int serverPort;
    private final String ipAddress;

    public static String method2005(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 2 << 1;
        int cfr_ignored_0 = 2 << 3 ^ 5;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ (3 ^ 5);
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

    public String getIP() {
        ServerAddress a;
        return IDN.toASCII(a.ipAddress);
    }

    /*
     * WARNING - void declaration
     */
    private ServerAddress(String string, int n) {
        void a;
        ServerAddress a2;
        ServerAddress serverAddress = a2;
        serverAddress.ipAddress = a;
        serverAddress.serverPort = n;
    }

    public int getPort() {
        ServerAddress a;
        return a.serverPort;
    }

    private static int parseIntWithDefault(String a, int a2) {
        try {
            return Integer.parseInt(a.trim());
        }
        catch (Exception a3) {
            return a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static String[] getServerAddress(String a) {
        try {
            void a2;
            String a3 = "com.sun.jndi.dns.DnsContextFactory";
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            Hashtable<String, String> a4 = new Hashtable<String, String>();
            a4.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
            a4.put("java.naming.provider.url", "dns:");
            a4.put("com.sun.jndi.dns.timeout.retries", "1");
            InitialDirContext initialDirContext = new InitialDirContext(a4);
            String[] stringArray = new String[1];
            stringArray[0] = "SRV";
            String[] a5 = a2.getAttributes("_minecraft._tcp." + a, stringArray).get("srv").get().toString().split(" ", 4);
            String[] stringArray2 = new String[2];
            stringArray2[0] = a5[3];
            stringArray2[1] = a5[2];
            return stringArray2;
        }
        catch (Throwable a6) {
            String[] stringArray = new String[2];
            stringArray[0] = a;
            stringArray[1] = Integer.toString(25565);
            return stringArray;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static ServerAddress fromString(String a) {
        if (a == null) {
            return null;
        }
        v0 = a;
        a = v0.split(":");
        if (!v0.startsWith("[") || (a = a.indexOf("]")) <= 0) ** GOTO lbl37
        v1 = a;
        a = v1.substring(1, a);
        a /* !! */  = v1.substring(a + 1).trim();
        if (a /* !! */ .startsWith(":") && a /* !! */ .length() > 0) {
            a /* !! */  = a /* !! */ .substring(1);
            v2 = new String[2];
            v2[0] = a;
            v2[1] = a /* !! */ ;
            v3 = a = v2;
        } else {
            v4 = new String[1];
            v4[0] = a;
            a = v4;
lbl37:
            // 2 sources

            v3 = a;
        }
        if (v3.length > 2) {
            v5 = new String[1];
            v5[0] = a;
            a = v5;
        }
        a = a[0];
        a = a.length > 1 ? ServerAddress.parseIntWithDefault(a[1], 25565) : 25565;
        if (a == 25565) {
            a /* !! */  = ServerAddress.getServerAddress(a);
            a = a /* !! */ [0];
            a = ServerAddress.parseIntWithDefault(a /* !! */ [1], 25565);
        }
        return new ServerAddress(a, a);
    }
}

