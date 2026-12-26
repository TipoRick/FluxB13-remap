/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.block.material.MapColor;
import net.minecraft.client.gui.MapItemRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.statemap.StateMap$1;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec4b;
import net.minecraft.world.storage.MapData;

public class MapItemRenderer$Instance {
    private final DynamicTexture mapTexture;
    private final int[] mapTextureData;
    public final MapItemRenderer field_148244_a;
    private final MapData mapData;
    private final ResourceLocation location;

    public static void access$100(MapItemRenderer$Instance a, boolean a2) {
        a.render(a2);
    }

    public static void access$000(MapItemRenderer$Instance a) {
        a.updateMapTexture();
    }

    private void updateMapTexture() {
        MapItemRenderer$Instance a;
        int a2;
        int n = a2 = 0;
        while (true) {
            if (n >= 16384) break;
            int a3 = a.mapData.colors[a2] & 0xFF;
            if (a3 / 4 == 0) {
                int n2 = a2;
                a.mapTextureData[n2] = (n2 + n2 / 128 & 1) * 8 + 16 << 24;
            } else {
                a.mapTextureData[a2] = MapColor.mapColorArray[a3 / 4].func_151643_b(a3 & 3);
            }
            n = ++a2;
        }
        a.mapTexture.updateDynamicTexture();
    }

    public static ResourceLocation access$300(MapItemRenderer$Instance a) {
        return a.location;
    }

    /*
     * WARNING - void declaration
     */
    private MapItemRenderer$Instance(MapItemRenderer mapItemRenderer, MapData mapData) {
        int a;
        void a2;
        MapItemRenderer$Instance a3;
        void a4;
        a3.field_148244_a = a4;
        a3.mapData = a2;
        MapItemRenderer$Instance mapItemRenderer$Instance = a3;
        a3.mapTexture = new DynamicTexture(128, 128);
        a3.mapTextureData = a3.mapTexture.getTextureData();
        a3.location = MapItemRenderer.access$400((MapItemRenderer)a4).getDynamicTextureLocation(new StringBuilder().insert(0, "map/").append((String)((Object)a2.playersHashMap)).toString(), a3.mapTexture);
        int n = a = 0;
        while (n < a3.mapTextureData.length) {
            a3.mapTextureData[a++] = 0;
            n = a;
        }
    }

    public MapItemRenderer$Instance(MapItemRenderer a, MapData a2, StateMap$1 a3) {
        a4(a, a2);
        MapItemRenderer$Instance a4;
    }

    private void render(boolean a) {
        MapItemRenderer$Instance a2;
        int a3 = 0;
        int a4 = 0;
        Tessellator a5 = Tessellator.getInstance();
        WorldRenderer a6 = a5.getWorldRenderer();
        float a7 = 0.0f;
        MapItemRenderer.access$400(a2.field_148244_a).deleteTexture(a2.location);
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(1, 771, 0, 1);
        GlStateManager.enableTexture2D();
        WorldRenderer worldRenderer = a6;
        int n = a3;
        WorldRenderer worldRenderer2 = a6;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos((float)(a3 + 0) + a7, (float)(a4 + 128) - a7, -0.01f).tex(0.0, 1.0).noColor();
        a6.pos((float)(n + 128) - a7, (float)(a4 + 128) - a7, -0.01f).tex(1.0, 1.0).noColor();
        worldRenderer.pos((float)(n + 128) - a7, (float)(a4 + 0) + a7, -0.01f).tex(1.0, 0.0).noColor();
        worldRenderer.pos((float)(a3 + 0) + a7, (float)(a4 + 0) + a7, -0.01f).tex(0.0, 0.0).noColor();
        a5.<clinit>();
        GlStateManager.disableTexture2D();
        GlStateManager.<clinit>();
        MapItemRenderer$Instance mapItemRenderer$Instance = a2;
        MapItemRenderer.access$400(mapItemRenderer$Instance.field_148244_a).deleteTexture(MapItemRenderer.access$500());
        int a8 = 0;
        for (Vec4b a9 : mapItemRenderer$Instance.mapData.mapDecorations.values()) {
            if (a) {
                if (a9.func_176113_c() != 1) continue;
            }
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate((float)a3 + (float)a9.func_176112_b() / 2.0f + 64.0f, (float)a4 + (float)a9.func_176110_a() / 2.0f + 64.0f, -0.02f);
            Vec4b vec4b = a9;
            GlStateManager.clearColor((float)(vec4b.func_176111_d() * 360) / 16.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.scale(4.0f, 4.0f, 3.0f);
            GlStateManager.translate(-0.125f, 0.125f, 0.0f);
            byte a10 = vec4b.func_176113_c();
            float a11 = (float)(a10 % 4 + 0) / 4.0f;
            float a12 = (float)(a10 / 4 + 0) / 4.0f;
            float a13 = (float)(a10 % 4 + 1) / 4.0f;
            float a14 = (float)(a10 / 4 + 1) / 4.0f;
            WorldRenderer worldRenderer3 = a6;
            a6.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
            float a15 = -0.001f;
            worldRenderer3.pos(-1.0, 1.0, (float)a8 * -0.001f).tex(a11, a12).noColor();
            worldRenderer3.pos(1.0, 1.0, (float)a8 * -0.001f).tex(a13, a12).noColor();
            worldRenderer3.pos(1.0, -1.0, (float)a8 * -0.001f).tex(a13, a14).noColor();
            WorldRenderer worldRenderer4 = worldRenderer3.pos(-1.0, -1.0, (float)a8 * -0.001f).tex(a11, a14);
            ++a8;
            worldRenderer4.noColor();
            a5.<clinit>();
            GlStateManager.pushMatrix();
        }
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(0.0f, 0.0f, -0.04f);
        GlStateManager.scale(1.0f, 1.0f, 1.0f);
        GlStateManager.pushMatrix();
    }
}

