/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheLoader
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.client.resources;

import com.google.common.cache.CacheLoader;
import com.mojang.authlib.GameProfile;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.SkinManager;

public class SkinManager$1
extends CacheLoader {
    public final SkinManager field_152787_a;

    public Map load(GameProfile a) throws Exception {
        return Minecraft.getMinecraft().getSessionService().getTextures(a, false);
    }

    public SkinManager$1(SkinManager a) {
        SkinManager$1 a2;
        a2.field_152787_a = a;
    }
}

