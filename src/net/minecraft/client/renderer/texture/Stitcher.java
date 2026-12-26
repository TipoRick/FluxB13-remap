/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.StitcherException;
import net.minecraft.client.renderer.texture.Stitcher$Holder;
import net.minecraft.client.renderer.texture.Stitcher$Slot;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.MathHelper;

public class Stitcher {
    private final List stitchSlots;
    private final int mipmapLevelStitcher;
    private final boolean forcePowerOf2;
    private final int currentWidth;
    private int currentHeight;
    private final Set setStitchHolders;
    private final int maxWidth;
    private final int maxHeight;
    private int maxTileDimension;

    private static int getMipmapDimension(int a, int a2) {
        return (a >> a2) + ((a & (1 << a2) - 1) == 0 ? 0 : 1) << a2;
    }

    public int getCurrentWidth() {
        Stitcher a;
        return a.currentHeight;
    }

    public static int access$000(int a, int a2) {
        return Stitcher.getMipmapDimension(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public Stitcher(int n, int n2, boolean bl, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        Stitcher a5;
        Stitcher stitcher = a5;
        Stitcher stitcher2 = a5;
        Stitcher stitcher3 = a5;
        a5.setStitchHolders = Sets.newHashSetWithExpectedSize((int)256);
        stitcher3.stitchSlots = Lists.newArrayListWithCapacity((int)256);
        stitcher3.mipmapLevelStitcher = a4;
        stitcher2.maxHeight = a3;
        stitcher2.maxWidth = a2;
        stitcher.forcePowerOf2 = a;
        stitcher.currentWidth = n3;
    }

    private boolean allocateSlot(Stitcher$Holder a) {
        Stitcher a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.stitchSlots.size()) {
            if (((Stitcher$Slot)a2.stitchSlots.get(a3)).addSlot(a)) {
                return true;
            }
            a.rotate();
            if (((Stitcher$Slot)a2.stitchSlots.get(a3)).addSlot(a)) {
                return true;
            }
            a.rotate();
            n = ++a3;
        }
        return a2.expandAndAllocateSlot(a);
    }

    /*
     * Unable to fully structure code
     */
    private boolean expandAndAllocateSlot(Stitcher$Holder var1_1) {
        block12: {
            block11: {
                a = Math.min(a.getWidth(), a.getHeight());
                a = this.currentHeight == 0 && a.maxTileDimension == 0;
                if (!a.forcePowerOf2) break block11;
                v0 = a;
                a = MathHelper.calculateLogBaseTwoDeBruijn(v0.currentHeight);
                a = MathHelper.calculateLogBaseTwoDeBruijn(v0.maxTileDimension);
                a = MathHelper.calculateLogBaseTwoDeBruijn(v0.currentHeight + a);
                a = MathHelper.calculateLogBaseTwoDeBruijn(v0.maxTileDimension + a);
                a = a <= a.maxHeight;
                a = a <= a.maxWidth;
                if (!a && !a) {
                    return false;
                }
                a = a != a;
                a = a != a;
                a = a ^ a ? !a : a && a <= a;
                break block12;
            }
            a = a.currentHeight + a <= a.maxHeight ? 1 : 0;
            a = a.maxTileDimension + a <= a.maxWidth ? 1 : 0;
            if (a == 0 && a == 0) {
                return false;
            }
            if (a == 0) ** GOTO lbl-1000
            if (a) ** GOTO lbl-1000
            v1 = a;
            if (v1.currentHeight <= v1.maxTileDimension) lbl-1000:
            // 2 sources

            {
                v2 = true;
            } else lbl-1000:
            // 2 sources

            {
                v2 = false;
            }
            a = v2;
        }
        a = Math.max(a.getWidth(), a.getHeight());
        v3 = a;
        if (!a) {
            v4 = v3.maxTileDimension;
            v5 = a;
        } else {
            v4 = v3.currentHeight;
            v5 = a;
        }
        v6 = a;
        if (MathHelper.calculateLogBaseTwoDeBruijn(v4 + v5) > (a == false ? v6.maxWidth : v6.maxHeight)) {
            return false;
        }
        if (a) {
            if (a.getWidth() > a.getHeight()) {
                a.rotate();
            }
            if (a.maxTileDimension == 0) {
                a.maxTileDimension = a.getHeight();
            }
            v7 = a = new Stitcher$Slot(a.currentHeight, 0, a.getWidth(), a.maxTileDimension);
            a.currentHeight += a.getWidth();
        } else {
            v8 = a;
            v7 = a = new Stitcher$Slot(0, v8.maxTileDimension, v8.currentHeight, a.getHeight());
            a.maxTileDimension += a.getHeight();
        }
        v7.addSlot((Stitcher$Holder)a);
        a.stitchSlots.add(a);
        return true;
    }

    public void doStitch() {
        int n;
        Stitcher a;
        Stitcher stitcher = a;
        Stitcher$Holder[] a2 = stitcher.setStitchHolders.toArray(new Stitcher$Holder[stitcher.setStitchHolders.size()]);
        Arrays.sort(a2);
        Stitcher$Holder[] stitcher$HolderArray = a2;
        int n2 = a2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Stitcher$Holder a3 = stitcher$HolderArray[n];
            if (!a.allocateSlot(a3)) {
                Object[] objectArray = new Object[7];
                objectArray[0] = a3.getAtlasSprite().getIconName();
                objectArray[1] = a3.getAtlasSprite().getIconHeight();
                objectArray[2] = a3.getAtlasSprite().getFrameCount();
                objectArray[3] = a.currentHeight;
                objectArray[4] = a.maxTileDimension;
                objectArray[5] = a.maxHeight;
                objectArray[6] = a.maxWidth;
                String a4 = String.format("Unable to fit: %s, size: %dx%d, atlas: %dx%d, atlasMax: %dx%d - Maybe try a lower resolution resourcepack?", objectArray);
                throw new StitcherException(a3, a4);
            }
            n3 = ++n;
        }
        if (a.forcePowerOf2) {
            Stitcher stitcher2 = a;
            stitcher2.currentHeight = MathHelper.calculateLogBaseTwoDeBruijn(stitcher2.currentHeight);
            stitcher2.maxTileDimension = MathHelper.calculateLogBaseTwoDeBruijn(stitcher2.maxTileDimension);
        }
    }

    public void addSprite(TextureAtlasSprite a) {
        Stitcher a2;
        Stitcher$Holder a3 = new Stitcher$Holder(a, a2.mipmapLevelStitcher);
        if (a2.currentWidth > 0) {
            a3.setNewDimension(a2.currentWidth);
        }
        a2.setStitchHolders.add(a3);
    }

    public int getCurrentHeight() {
        Stitcher a;
        return a.maxTileDimension;
    }

    /*
     * WARNING - void declaration
     */
    public List getStichSlots() {
        Iterator iterator;
        Stitcher a;
        Iterator iterator2;
        ArrayList a2 = Lists.newArrayList();
        Iterator iterator3 = iterator2 = a.stitchSlots.iterator();
        while (iterator3.hasNext()) {
            Object a3 = iterator2.next();
            ((Stitcher$Slot)a3).getAllStitchSlots(a2);
            iterator3 = iterator2;
        }
        ArrayList a4 = Lists.newArrayList();
        Iterator iterator4 = iterator = a2.iterator();
        while (iterator4.hasNext()) {
            void a5;
            Stitcher$Slot a6 = (Stitcher$Slot)iterator.next();
            Stitcher$Holder a7 = a6.getStitchHolder();
            TextureAtlasSprite textureAtlasSprite = a7.getAtlasSprite();
            iterator4 = iterator;
            void v2 = a5;
            Stitcher stitcher = a;
            v2.initSprite(stitcher.currentHeight, stitcher.maxTileDimension, a6.getOriginY(), a6.getOriginX(), a7.isRotated());
            a4.add(v2);
        }
        return a4;
    }

    public static String method2734(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 << 3 ^ 5;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int n4 = n2;
        int n5 = 1 << 3 ^ (3 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }
}

