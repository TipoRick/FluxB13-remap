/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.data;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.resources.data.IMetadataSerializer$1;

public class TextureMetadataSection
implements IMetadataSerializer$1 {
    private final List listMipmaps;
    private final boolean textureBlur;
    private final boolean textureClamp;

    public boolean getTextureBlur() {
        TextureMetadataSection a;
        return a.textureBlur;
    }

    public boolean getTextureClamp() {
        TextureMetadataSection a;
        return a.textureClamp;
    }

    public List getListMipmaps() {
        TextureMetadataSection a;
        return Collections.unmodifiableList(a.listMipmaps);
    }

    /*
     * WARNING - void declaration
     */
    public TextureMetadataSection(boolean bl, boolean bl2, List list) {
        void a;
        void a2;
        TextureMetadataSection a3;
        TextureMetadataSection textureMetadataSection = a3;
        a3.textureBlur = a2;
        textureMetadataSection.textureClamp = a;
        textureMetadataSection.listMipmaps = list;
    }
}

