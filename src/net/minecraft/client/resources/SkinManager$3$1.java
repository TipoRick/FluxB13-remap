/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.minecraft.client.resources;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.util.Map;
import net.minecraft.client.resources.SkinManager$3;

public class SkinManager$3$1
implements Runnable {
    public final Map field_152803_a;
    public final SkinManager$3 field_152804_b;

    /*
     * WARNING - void declaration
     */
    public SkinManager$3$1(SkinManager$3 skinManager$3, Map map) {
        SkinManager$3$1 a;
        void a2;
        a.field_152804_b = a2;
        a.field_152803_a = map;
    }

    @Override
    public void run() {
        SkinManager$3$1 a;
        if (a.field_152803_a.containsKey(MinecraftProfileTexture.Type.SKIN)) {
            a.field_152804_b.field_152802_d.loadSkin((MinecraftProfileTexture)a.field_152803_a.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN, a.field_152804_b.field_152801_c);
        }
        if (a.field_152803_a.containsKey(MinecraftProfileTexture.Type.CAPE)) {
            a.field_152804_b.field_152802_d.loadSkin((MinecraftProfileTexture)a.field_152803_a.get(MinecraftProfileTexture.Type.CAPE), MinecraftProfileTexture.Type.CAPE, a.field_152804_b.field_152801_c);
        }
    }
}

