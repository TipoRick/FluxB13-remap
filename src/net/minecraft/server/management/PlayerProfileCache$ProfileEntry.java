/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.server.management;

import com.mojang.authlib.GameProfile;
import java.util.Date;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.server.management.PlayerProfileCache$2;

public class PlayerProfileCache$ProfileEntry {
    private final GameProfile gameProfile;
    private final Date expirationDate;
    public final PlayerProfileCache field_152671_a;

    public Date getExpirationDate() {
        PlayerProfileCache$ProfileEntry a;
        return a.expirationDate;
    }

    public static Date access$200(PlayerProfileCache$ProfileEntry a) {
        return a.expirationDate;
    }

    public PlayerProfileCache$ProfileEntry(PlayerProfileCache a, GameProfile a2, Date a3, PlayerProfileCache$2 a4) {
        a5(a, a2, a3);
        PlayerProfileCache$ProfileEntry a5;
    }

    public GameProfile getGameProfile() {
        PlayerProfileCache$ProfileEntry a;
        return a.gameProfile;
    }

    /*
     * WARNING - void declaration
     */
    private PlayerProfileCache$ProfileEntry(PlayerProfileCache playerProfileCache, GameProfile gameProfile, Date date) {
        void a;
        void a2;
        PlayerProfileCache$ProfileEntry a3;
        PlayerProfileCache$ProfileEntry playerProfileCache$ProfileEntry = a3;
        a3.field_152671_a = a2;
        playerProfileCache$ProfileEntry.gameProfile = a;
        playerProfileCache$ProfileEntry.expirationDate = date;
    }
}

