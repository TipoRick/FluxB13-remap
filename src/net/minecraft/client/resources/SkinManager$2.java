/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.minecraft.client.resources;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.SkinManager$SkinAvailableCallback;
import net.minecraft.util.ResourceLocation;

public class SkinManager$2
implements IImageBuffer {
    public final ResourceLocation field_152638_d;
    public final IImageBuffer field_152635_a;
    public final SkinManager$SkinAvailableCallback field_152636_b;
    public final MinecraftProfileTexture field_177249_e;
    public final SkinManager field_152639_e;
    public final MinecraftProfileTexture.Type field_152637_c;

    @Override
    public BufferedImage parseUserSkin(BufferedImage a) {
        SkinManager$2 a2;
        if (a2.field_152635_a != null) {
            a = a2.field_152635_a.parseUserSkin(a);
        }
        return a;
    }

    @Override
    public void skinAvailable() {
        SkinManager$2 a;
        if (a.field_152635_a != null) {
            a.field_152635_a.skinAvailable();
        }
        if (a.field_152636_b != null) {
            SkinManager$2 skinManager$2 = a;
            SkinManager$2 skinManager$22 = a;
            skinManager$2.field_152636_b.skinAvailable(skinManager$2.field_152637_c, skinManager$22.field_152638_d, skinManager$22.field_177249_e);
        }
    }

    /*
     * WARNING - void declaration
     */
    public SkinManager$2(SkinManager skinManager, IImageBuffer iImageBuffer, SkinManager$SkinAvailableCallback skinManager$SkinAvailableCallback, MinecraftProfileTexture.Type type, ResourceLocation resourceLocation, MinecraftProfileTexture minecraftProfileTexture) {
        void a;
        SkinManager$2 a2;
        SkinManager$2 skinManager$2 = a2;
        SkinManager$2 skinManager$22 = a2;
        skinManager$22.field_152639_e = a;
        skinManager$22.field_152635_a = iImageBuffer;
        skinManager$2.field_152636_b = skinManager$SkinAvailableCallback;
        skinManager$2.field_152637_c = type;
        a2.field_152638_d = resourceLocation;
        a2.field_177249_e = minecraftProfileTexture;
    }
}

