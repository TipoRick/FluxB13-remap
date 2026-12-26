/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.ProfileLookupCallback
 */
package net.minecraft.server.management;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;

public final class PlayerProfileCache$1
implements ProfileLookupCallback {
    public final GameProfile[] field_152667_a;

    public void onProfileLookupSucceeded(GameProfile a) {
        a.field_152667_a[0] = a;
    }

    public PlayerProfileCache$1(GameProfile[] gameProfileArray) {
        PlayerProfileCache$1 a;
        a.field_152667_a = gameProfileArray;
    }

    public void onProfileLookupFailed(GameProfile a, Exception a2) {
        a.field_152667_a[0] = null;
    }
}

