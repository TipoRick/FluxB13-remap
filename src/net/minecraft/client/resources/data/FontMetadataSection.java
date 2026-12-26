/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.data;

import net.minecraft.client.resources.data.IMetadataSerializer$1;

public class FontMetadataSection
implements IMetadataSerializer$1 {
    private final float[] charWidths;
    private final float[] charLefts;
    private final float[] charSpacings;

    /*
     * WARNING - void declaration
     */
    public FontMetadataSection(float[] fArray, float[] fArray2, float[] fArray3) {
        void a;
        void a2;
        FontMetadataSection a3;
        FontMetadataSection fontMetadataSection = a3;
        a3.charSpacings = a2;
        fontMetadataSection.charWidths = a;
        fontMetadataSection.charLefts = fArray3;
    }
}

