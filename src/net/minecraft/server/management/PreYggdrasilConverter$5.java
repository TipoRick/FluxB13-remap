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
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PreYggdrasilConverter;

public final class PreYggdrasilConverter$5
implements ProfileLookupCallback {
    public final MinecraftServer field_152741_a;
    public final List field_152742_b;

    public void onProfileLookupFailed(GameProfile a, Exception a2) {
        PreYggdrasilConverter.access$000().warn(new StringBuilder().insert(0, "Could not lookup user whitelist entry for ").append(a.getName()).toString(), (Throwable)a2);
    }

    public void onProfileLookupSucceeded(GameProfile a) {
        PreYggdrasilConverter$5 a2;
        PreYggdrasilConverter$5 preYggdrasilConverter$5 = a2;
        preYggdrasilConverter$5.field_152741_a.aF().addEntry(a);
        preYggdrasilConverter$5.field_152742_b.add(a);
    }

    public PreYggdrasilConverter$5(MinecraftServer minecraftServer, List list) {
        PreYggdrasilConverter$5 a;
        a.field_152741_a = minecraftServer;
        a.field_152742_b = list;
    }
}

