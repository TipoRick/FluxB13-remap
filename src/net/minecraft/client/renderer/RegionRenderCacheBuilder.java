/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.util.EnumWorldBlockLayer;

public class RegionRenderCacheBuilder {
    private final WorldRenderer[] worldRenderers = new WorldRenderer[EnumWorldBlockLayer.values().length];

    public WorldRenderer getWorldRendererByLayerId(int a) {
        RegionRenderCacheBuilder a2;
        return a2.worldRenderers[a];
    }

    public RegionRenderCacheBuilder() {
        RegionRenderCacheBuilder a;
        RegionRenderCacheBuilder regionRenderCacheBuilder = a;
        regionRenderCacheBuilder.worldRenderers[EnumWorldBlockLayer.CUTOUT.ordinal()] = new WorldRenderer(0x200000);
        regionRenderCacheBuilder.worldRenderers[EnumWorldBlockLayer.SOLID.ordinal()] = new WorldRenderer(131072);
        regionRenderCacheBuilder.worldRenderers[EnumWorldBlockLayer.CUTOUT_MIPPED.ordinal()] = new WorldRenderer(131072);
        regionRenderCacheBuilder.worldRenderers[EnumWorldBlockLayer.TRANSLUCENT.ordinal()] = new WorldRenderer(262144);
    }

    public static String method379(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 3;
        int cfr_ignored_0 = 3 << 3 ^ 2;
        int n5 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public WorldRenderer getWorldRendererByLayer(EnumWorldBlockLayer a) {
        RegionRenderCacheBuilder a2;
        return a2.worldRenderers[a.ordinal()];
    }
}

