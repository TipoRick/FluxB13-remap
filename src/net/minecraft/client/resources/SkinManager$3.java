/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.InsecureTextureException
 */
package net.minecraft.client.resources;

import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.InsecureTextureException;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.SkinManager$3$1;
import net.minecraft.client.resources.SkinManager$SkinAvailableCallback;

public class SkinManager$3
implements Runnable {
    public final SkinManager$SkinAvailableCallback field_152801_c;
    public final GameProfile field_152799_a;
    public final boolean field_152800_b;
    public final SkinManager field_152802_d;

    /*
     * WARNING - void declaration
     */
    public SkinManager$3(SkinManager skinManager, GameProfile gameProfile, boolean bl, SkinManager$SkinAvailableCallback skinManager$SkinAvailableCallback) {
        void a;
        SkinManager$3 a2;
        SkinManager$3 skinManager$3 = a2;
        skinManager$3.field_152802_d = a;
        skinManager$3.field_152799_a = gameProfile;
        a2.field_152800_b = bl;
        a2.field_152801_c = skinManager$SkinAvailableCallback;
    }

    @Override
    public void run() {
        HashMap hashMap;
        SkinManager$3 a;
        HashMap a2 = Maps.newHashMap();
        try {
            SkinManager$3 skinManager$3 = a;
            a2.putAll(SkinManager.access$000(a.field_152802_d).getTextures(skinManager$3.field_152799_a, skinManager$3.field_152800_b));
            hashMap = a2;
        }
        catch (InsecureTextureException insecureTextureException) {
            hashMap = a2;
        }
        if (hashMap.isEmpty() && a.field_152799_a.getId().equals(Minecraft.getMinecraft().getSession().getProfile().getId())) {
            SkinManager$3 skinManager$3 = a;
            skinManager$3.field_152799_a.getProperties().clear();
            skinManager$3.field_152799_a.getProperties().putAll((Multimap)Minecraft.getMinecraft().getTwitchDetails());
            a2.putAll(SkinManager.access$000(a.field_152802_d).getTextures(a.field_152799_a, false));
        }
        Minecraft.getMinecraft().addScheduledTask(new SkinManager$3$1(a, a2));
    }
}

