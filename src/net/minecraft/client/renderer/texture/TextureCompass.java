/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class TextureCompass
extends TextureAtlasSprite {
    public double currentAngle;
    public double angleDelta;
    public static String field_176608_l;

    @Override
    public void updateAnimation() {
        TextureCompass a;
        Minecraft a2 = Minecraft.getMinecraft();
        if (a2.theWorld != null && a2.thePlayer != null) {
            Minecraft minecraft = a2;
            a.updateCompass(minecraft.theWorld, (double)minecraft.thePlayer.statWriter, a2.thePlayer.limbSwingAmount, (double)a2.thePlayer.clientBrand, false, false);
            return;
        }
        a.updateCompass(null, 0.0, 0.0, 0.0, true, false);
    }

    public void updateCompass(World a, double a2, double a3, double a4, boolean a5, boolean a6) {
        TextureCompass a7;
        if (!a7.currentAngle.isEmpty()) {
            int a8;
            TextureCompass textureCompass;
            double a9 = 0.0;
            if (a != null && !a5) {
                World world = a;
                BlockPos a10 = world.getSpawnPoint();
                double a11 = (double)a10.getY() - a2;
                double a12 = (double)a10.getZ() - a3;
                a9 = -(((a4 %= 360.0) - 90.0) * Math.PI / 180.0 - Math.atan2(a12, a11));
                if (!world.provider.canRespawnHere()) {
                    a9 = Math.random() * Math.PI * 2.0;
                }
            }
            if (a6) {
                textureCompass = a7;
                a7.angleDelta = a9;
            } else {
                double a13;
                double d = a13 = a9 - a7.angleDelta;
                while (d < -Math.PI) {
                    d = a13 + Math.PI * 2;
                }
                double d2 = a13;
                while (d2 >= Math.PI) {
                    d2 = a13 - Math.PI * 2;
                }
                a13 = MathHelper.func_181160_c(a13, -1.0, 1.0);
                TextureCompass textureCompass2 = a7;
                textureCompass = textureCompass2;
                textureCompass2.currentAngle += a13 * 0.1;
                textureCompass2.currentAngle *= 0.8;
                textureCompass2.angleDelta += a7.currentAngle;
            }
            int n = a8 = (int)((textureCompass.angleDelta / (Math.PI * 2) + 1.0) * (double)a7.currentAngle.size()) % a7.currentAngle.size();
            while (n < 0) {
                n = (a8 + a7.currentAngle.size()) % a7.currentAngle.size();
            }
            if (a8 != a7.intValue) {
                a7.intValue = a8;
                TextureCompass textureCompass3 = a7;
                TextureCompass textureCompass4 = a7;
                TextureUtil.uploadTextureMipmap((int[][])a7.currentAngle.get(a7.intValue), textureCompass3.originX, (int)textureCompass3.field_176608_l, textureCompass4.intValue3, textureCompass4.frameCounter, false, false);
            }
        }
    }

    public TextureCompass(String a) {
        TextureCompass a2;
        String string = a;
        super.setLocationNameCompass(string);
        field_176608_l = string;
    }
}

