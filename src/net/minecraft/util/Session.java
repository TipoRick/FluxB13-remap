/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.util.UUIDTypeAdapter
 */
package net.minecraft.util;

import com.mojang.authlib.GameProfile;
import com.mojang.util.UUIDTypeAdapter;
import java.util.UUID;
import net.minecraft.util.Session$Type;

public class Session {
    private final Session$Type sessionType;
    private final String username;
    private final String playerID;
    private final String token;

    public String getSessionID() {
        Session a;
        return new StringBuilder().insert(0, "token:").append(a.playerID).append(":").append(a.token).toString();
    }

    public GameProfile getProfile() {
        Session a;
        try {
            UUID a2 = UUIDTypeAdapter.fromString((String)a.getPlayerID());
            return new GameProfile(a2, a.getUsername());
        }
        catch (IllegalArgumentException a3) {
            return new GameProfile((UUID)null, a.getUsername());
        }
    }

    public static String method2399(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 3 ^ 1;
        int cfr_ignored_0 = 4 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 << 2 ^ 3);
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

    /*
     * WARNING - void declaration
     */
    public Session(String string, String string2, String string3, String string4) {
        void a;
        void a2;
        void a3;
        Session a4;
        Session session = a4;
        Session session2 = a4;
        session2.username = a3;
        session2.token = a2;
        session.playerID = a;
        session.sessionType = Session$Type.setSessionType(string4);
    }

    public String getPlayerID() {
        Session a;
        return a.token;
    }

    public String getUsername() {
        Session a;
        return a.username;
    }

    public Session$Type getSessionType() {
        Session a;
        return a.sessionType;
    }

    public String getToken() {
        Session a;
        return a.playerID;
    }
}

