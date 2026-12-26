/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class Stitcher$Holder
implements Comparable {
    private final TextureAtlasSprite theTexture;
    private boolean rotated;
    private final int width;
    private float scaleFactor;
    private final int height;
    private final int mipmapLevelHolder;

    public void setNewDimension(int a) {
        Stitcher$Holder a2;
        if (a2.width > a && a2.mipmapLevelHolder > a) {
            a2.scaleFactor = (float)a / (float)Math.min(a2.width, a2.mipmapLevelHolder);
        }
    }

    public int compareTo(Object a) {
        Stitcher$Holder a2;
        return a2.compareTo((Stitcher$Holder)a);
    }

    /*
     * WARNING - void declaration
     */
    public Stitcher$Holder(TextureAtlasSprite textureAtlasSprite, int n) {
        void a;
        Stitcher$Holder a2;
        TextureAtlasSprite textureAtlasSprite2 = textureAtlasSprite;
        Stitcher$Holder stitcher$Holder = this;
        stitcher$Holder.scaleFactor = 1.0f;
        stitcher$Holder.theTexture = textureAtlasSprite;
        this.width = textureAtlasSprite2.getIconHeight();
        this.mipmapLevelHolder = textureAtlasSprite2.getFrameCount();
        this.height = n;
        a2.rotated = Stitcher.access$000(this.mipmapLevelHolder, n) > Stitcher.access$000(a2.width, (int)a);
    }

    public void rotate() {
        Stitcher$Holder a;
        a.rotated = !a.rotated;
    }

    public int getWidth() {
        Stitcher$Holder a;
        if (a.rotated) {
            return Stitcher.access$000((int)((float)a.mipmapLevelHolder * a.scaleFactor), a.height);
        }
        return Stitcher.access$000((int)((float)a.width * a.scaleFactor), a.height);
    }

    public String toString() {
        Stitcher$Holder a;
        return new StringBuilder().insert(0, "Holder{width=").append(a.width).append(", height=").append(a.mipmapLevelHolder).append('}').toString();
    }

    public boolean isRotated() {
        Stitcher$Holder a;
        return a.rotated;
    }

    public TextureAtlasSprite getAtlasSprite() {
        Stitcher$Holder a;
        return a.theTexture;
    }

    public int getHeight() {
        Stitcher$Holder a;
        if (a.rotated) {
            return Stitcher.access$000((int)((float)a.width * a.scaleFactor), a.height);
        }
        return Stitcher.access$000((int)((float)a.mipmapLevelHolder * a.scaleFactor), a.height);
    }

    public int compareTo(Stitcher$Holder a) {
        Stitcher$Holder a2;
        if (a2.getHeight() == a.getHeight()) {
            if (a2.getWidth() == a.getWidth()) {
                if (a2.theTexture.getIconName() == null) {
                    if (a.theTexture.getIconName() == null) {
                        return 0;
                    }
                    return -1;
                }
                return a2.theTexture.getIconName().compareTo(a.theTexture.getIconName());
            }
            int a3 = a2.getWidth() < a.getWidth() ? 1 : -1;
            return a3;
        }
        int a4 = a2.getHeight() < a.getHeight() ? 1 : -1;
        return a4;
    }
}

