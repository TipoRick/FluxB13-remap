/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.lwjgl.util.vector.Vector3f
 */
package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockTripWireHook$1;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.ItemModelGenerator$Span;
import net.minecraft.client.renderer.block.model.ItemModelGenerator$SpanFacing;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.util.vector.Vector3f;

public class ItemModelGenerator {
    public static final List LAYERS;

    private void func_178395_a(List a, ItemModelGenerator$SpanFacing a2, int a3, int a4) {
        int a5;
        ItemModelGenerator$SpanFacing itemModelGenerator$SpanFacing;
        ItemModelGenerator$Span a6;
        block2: {
            a6 = null;
            for (ItemModelGenerator$Span a7 : a) {
                int a8;
                if (a7.func_178383_a() != a2) continue;
                int n = a8 = ItemModelGenerator$SpanFacing.access$000(a2) ? a4 : a3;
                if (a7.func_178385_b() != a8) continue;
                a6 = a7;
                itemModelGenerator$SpanFacing = a2;
                break block2;
            }
            itemModelGenerator$SpanFacing = a2;
        }
        int a9 = ItemModelGenerator$SpanFacing.access$000(itemModelGenerator$SpanFacing) ? a4 : a3;
        int n = a5 = ItemModelGenerator$SpanFacing.access$000(a2) ? a3 : a4;
        if (a6 == null) {
            a.add(new ItemModelGenerator$Span(a2, a5, a9));
            return;
        }
        a6.func_178382_a(a5);
    }

    public ModelBlock makeItemModel(TextureMap a, ModelBlock a2) {
        ArrayList arrayList;
        ArrayList a3;
        HashMap a4;
        block3: {
            int a5;
            a4 = Maps.newHashMap();
            a3 = Lists.newArrayList();
            int n = a5 = 0;
            while (n < LAYERS.size()) {
                ItemModelGenerator a6;
                String a7 = (String)LAYERS.get(a5);
                if (!a2.startsWithHash(a7)) {
                    arrayList = a3;
                    break block3;
                }
                String a8 = a2.resolveTextureName(a7);
                a4.put(a7, a8);
                TextureAtlasSprite a9 = a.method1981(new ResourceLocation(a8).getResourcePath());
                a3.addAll(a6.func_178394_a(a5++, a7, a9));
                n = a5;
            }
            arrayList = a3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        a4.put("particle", a2.startsWithHash("particle") ? a2.resolveTextureName("particle") : (String)a4.get("layer0"));
        return new ModelBlock(a3, (Map)a4, false, false, a2.func_181682_g());
    }

    private boolean func_178391_a(int[] a, int a2, int a3, int a4, int a5) {
        if (a2 >= 0 && a3 >= 0 && a2 < a4 && a3 < a5) {
            if ((a[a3 * a4 + a2] >> 24 & 0xFF) == 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private List func_178394_a(int a, String a2, TextureAtlasSprite a3) {
        ItemModelGenerator a4;
        void a5;
        HashMap a6 = Maps.newHashMap();
        float[] fArray = new float[4];
        fArray[0] = 0.0f;
        fArray[1] = 0.0f;
        fArray[2] = 16.0f;
        fArray[3] = 16.0f;
        a6.put(EnumFacing.NORTH, new BlockPartFace(null, a, a2, new BlockFaceUV(fArray, 0)));
        float[] fArray2 = new float[4];
        fArray2[0] = 16.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 16.0f;
        a6.put(EnumFacing.WEST, new BlockPartFace(null, a, a2, new BlockFaceUV(fArray2, 0)));
        ArrayList arrayList = Lists.newArrayList();
        a5.add(new BlockPart(new Vector3f(0.0f, 0.0f, 7.5f), new Vector3f(16.0f, 16.0f, 8.5f), a6, null, true));
        a5.addAll(a4.func_178397_a(a3, a2, a));
        return a5;
    }

    public ItemModelGenerator() {
        ItemModelGenerator a;
    }

    private List func_178393_a(TextureAtlasSprite a) {
        int a2;
        TextureAtlasSprite textureAtlasSprite = a;
        int a3 = textureAtlasSprite.getIconHeight();
        int a4 = textureAtlasSprite.getFrameCount();
        ArrayList a5 = Lists.newArrayList();
        int n = a2 = 0;
        while (n < a.method3195()) {
            int a6;
            int[] a7 = a.getFrameTextureData(a2)[0];
            int n2 = a6 = 0;
            while (n2 < a4) {
                int a8;
                int n3 = a8 = 0;
                while (n3 < a3) {
                    ItemModelGenerator a9;
                    boolean a10 = !a9.func_178391_a(a7, a8, a6, a3, a4);
                    ItemModelGenerator itemModelGenerator = a9;
                    itemModelGenerator.func_178396_a(ItemModelGenerator$SpanFacing.DOWN, a5, a7, a8, a6, a3, a4, a10);
                    itemModelGenerator.func_178396_a(ItemModelGenerator$SpanFacing.RIGHT, a5, a7, a8, a6, a3, a4, a10);
                    itemModelGenerator.func_178396_a(ItemModelGenerator$SpanFacing.UP, a5, a7, a8, a6, a3, a4, a10);
                    itemModelGenerator.func_178396_a(ItemModelGenerator$SpanFacing.LEFT, a5, a7, a8++, a6, a3, a4, a10);
                    n3 = a8;
                }
                n2 = ++a6;
            }
            n = ++a2;
        }
        return a5;
    }

    private void func_178396_a(ItemModelGenerator$SpanFacing a, List a2, int[] a3, int a4, int a5, int a6, int a7, boolean a8) {
        ItemModelGenerator a9;
        boolean a10 = a9.func_178391_a(a3, a4 + a.func_178372_b(), a5 + a.func_178371_c(), a6, a7) && a8;
        if (a10) {
            a9.func_178395_a(a2, a, a4, a5);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private List func_178397_a(TextureAtlasSprite a, String a2, int a3) {
        ItemModelGenerator a4;
        TextureAtlasSprite textureAtlasSprite = a;
        float a5 = textureAtlasSprite.getIconHeight();
        float a6 = textureAtlasSprite.getFrameCount();
        ArrayList a7 = Lists.newArrayList();
        Iterator iterator = a4.func_178393_a(a).iterator();
        while (iterator.hasNext()) {
            ItemModelGenerator$Span a8 = (ItemModelGenerator$Span)iterator.next();
            float a9 = 0.0f;
            float a10 = 0.0f;
            float a11 = 0.0f;
            float a12 = 0.0f;
            float a13 = 0.0f;
            float a14 = 0.0f;
            float a15 = 0.0f;
            float a16 = 0.0f;
            float a17 = 0.0f;
            float a18 = 0.0f;
            ItemModelGenerator$Span itemModelGenerator$Span = a8;
            float a19 = itemModelGenerator$Span.func_178381_d();
            float a20 = itemModelGenerator$Span.func_178384_c();
            float a21 = itemModelGenerator$Span.func_178385_b();
            ItemModelGenerator$SpanFacing a22 = itemModelGenerator$Span.func_178383_a();
            switch (BlockTripWireHook$1.field_177056_a[a22.ordinal()]) {
                case 1: {
                    a13 = a19;
                    a9 = a19;
                    a11 = a14 = a20 + 1.0f;
                    a15 = a21;
                    a10 = a21;
                    a16 = a21;
                    a12 = a21;
                    a17 = 16.0f / a5;
                    a18 = 16.0f / (a6 - 1.0f);
                    break;
                }
                case 2: {
                    a16 = a21;
                    a15 = a21;
                    a13 = a19;
                    a9 = a19;
                    a11 = a14 = a20 + 1.0f;
                    a10 = a21 + 1.0f;
                    a12 = a21 + 1.0f;
                    a17 = 16.0f / a5;
                    a18 = 16.0f / (a6 - 1.0f);
                    break;
                }
                case 3: {
                    a13 = a21;
                    a9 = a21;
                    a14 = a21;
                    a11 = a21;
                    a16 = a19;
                    a10 = a19;
                    a12 = a15 = a20 + 1.0f;
                    a17 = 16.0f / (a5 - 1.0f);
                    a18 = 16.0f / a6;
                    break;
                }
                case 4: {
                    a14 = a21;
                    a13 = a21;
                    a9 = a21 + 1.0f;
                    a11 = a21 + 1.0f;
                    a16 = a19;
                    a10 = a19;
                    a12 = a15 = a20 + 1.0f;
                    a17 = 16.0f / (a5 - 1.0f);
                    a18 = 16.0f / a6;
                    break;
                }
            }
            float a23 = 16.0f / a5;
            float a24 = 16.0f / a6;
            a9 *= a23;
            a11 *= a23;
            a10 *= a24;
            a12 *= a24;
            a10 = 16.0f - a10;
            a12 = 16.0f - a12;
            a13 *= a17;
            a14 *= a17;
            a15 *= a18;
            a16 *= a18;
            HashMap a25 = Maps.newHashMap();
            float[] fArray = new float[4];
            fArray[0] = a13;
            fArray[1] = a15;
            fArray[2] = a14;
            fArray[3] = a16;
            a25.put(a22.getFacing(), new BlockPartFace(null, a3, a2, new BlockFaceUV(fArray, 0)));
            switch (BlockTripWireHook$1.field_177056_a[a22.ordinal()]) {
                case 1: {
                    a7.add(new BlockPart(new Vector3f(a9, a10, 7.5f), new Vector3f(a11, a10, 8.5f), a25, null, true));
                    break;
                }
                case 2: {
                    a7.add(new BlockPart(new Vector3f(a9, a12, 7.5f), new Vector3f(a11, a12, 8.5f), a25, null, true));
                    break;
                }
                case 3: {
                    a7.add(new BlockPart(new Vector3f(a9, a10, 7.5f), new Vector3f(a9, a12, 8.5f), a25, null, true));
                    break;
                }
                case 4: {
                    a7.add(new BlockPart(new Vector3f(a11, a10, 7.5f), new Vector3f(a11, a12, 8.5f), a25, null, true));
                    break;
                }
            }
        }
        return a7;
    }

    static {
        Object[] objectArray = new String[5];
        objectArray[0] = "layer0";
        objectArray[1] = "layer1";
        objectArray[2] = "layer2";
        objectArray[3] = "layer3";
        objectArray[4] = "layer4";
        LAYERS = Lists.newArrayList((Object[])objectArray);
    }
}

