/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.MathHelper;

public class TextureClock
extends TextureAtlasSprite {
    private double field_94239_h;
    private double field_94240_i;

    @Override
    public void updateAnimation() {
        TextureClock a;
        if (!a.framesTextureData.isEmpty()) {
            int a2;
            double a3;
            Minecraft a4 = Minecraft.getMinecraft();
            double a5 = 0.0;
            if (a4.theWorld != null && a4.thePlayer != null) {
                Minecraft minecraft = a4;
                a5 = minecraft.theWorld.getCelestialAngleRadians(1.0f);
                if (!minecraft.theWorld.provider.canRespawnHere()) {
                    a5 = Math.random();
                }
            }
            double d = a3 = a5 - a.field_94239_h;
            while (d < -0.5) {
                d = a3 + 1.0;
            }
            double d2 = a3;
            while (d2 >= 0.5) {
                d2 = a3 - 1.0;
            }
            a3 = MathHelper.func_181160_c(a3, -1.0, 1.0);
            TextureClock textureClock = a;
            textureClock.field_94240_i += a3 * 0.1;
            textureClock.field_94240_i *= 0.8;
            textureClock.field_94239_h += a.field_94240_i;
            int n = a2 = (int)((textureClock.field_94239_h + 1.0) * (double)a.framesTextureData.size()) % a.framesTextureData.size();
            while (n < 0) {
                n = (a2 + a.framesTextureData.size()) % a.framesTextureData.size();
            }
            if (a2 != a.intValue) {
                a.intValue = a2;
                TextureClock textureClock2 = a;
                TextureClock textureClock3 = a;
                TextureUtil.uploadTextureMipmap((int[][])a.framesTextureData.get(a.intValue), textureClock2.originX, (int)textureClock2.field_94240_i, textureClock3.intValue3, textureClock3.frameCounter, false, false);
            }
        }
    }

    public TextureClock(String a) {
        super.setLocationNameCompass(a);
        TextureClock a2;
    }
}

