/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.texture;

import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.opengl.GL11;

public abstract class AbstractTexture
implements ITextureObject {
    public boolean blur;
    public boolean mipmap;
    public int glTextureId;
    public boolean blurLast;
    public boolean mipmapLast;

    /*
     * WARNING - void declaration
     */
    public void setBlurMipmapDirect(boolean bl, boolean bl2) {
        void a;
        void a2;
        AbstractTexture a3;
        AbstractTexture abstractTexture = a3;
        abstractTexture.blur = a2;
        abstractTexture.blurLast = a;
        int a4 = -1;
        int a5 = -1;
        if (a2 != false) {
            a4 = a != false ? 9987 : 9729;
            a5 = 9729;
        } else {
            a4 = a != false ? 9986 : 9728;
            a5 = 9728;
        }
        GL11.glTexParameteri((int)3553, (int)10241, (int)a4);
        GL11.glTexParameteri((int)3553, (int)10240, (int)a5);
    }

    public AbstractTexture() {
        AbstractTexture a;
        if (a.glTextureId != -1) {
            TextureUtil.deleteTexture(a.glTextureId);
            a.glTextureId = -1;
        }
    }

    @Override
    public void restoreLastBlurMipmap() {
        AbstractTexture a;
        a();
        a.glTextureId = -1;
    }

    public void deleteGlTexture() {
        AbstractTexture a;
        AbstractTexture abstractTexture = a;
        abstractTexture.setBlurMipmapDirect(this.mipmapLast, abstractTexture.mipmap);
    }

    @Override
    public int getGlTextureId() {
        AbstractTexture a;
        if (a.glTextureId == -1) {
            a.glTextureId = TextureUtil.glGenTextures();
        }
        return a.glTextureId;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setBlurMipmap(boolean bl, boolean bl2) {
        void a;
        AbstractTexture a2;
        AbstractTexture abstractTexture = a2;
        a2.mipmapLast = a2.blur;
        abstractTexture.mipmap = abstractTexture.blurLast;
        abstractTexture.setBlurMipmapDirect(bl, (boolean)a);
    }
}

