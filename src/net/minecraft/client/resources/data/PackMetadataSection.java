/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.data;

import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.util.IChatComponent;

public class PackMetadataSection
implements IMetadataSerializer$1 {
    private final IChatComponent packDescription;
    private final int packFormat;

    public int getPackFormat() {
        PackMetadataSection a;
        return a.packFormat;
    }

    /*
     * WARNING - void declaration
     */
    public PackMetadataSection(IChatComponent iChatComponent, int n) {
        void a;
        PackMetadataSection a2;
        PackMetadataSection packMetadataSection = a2;
        packMetadataSection.packDescription = a;
        packMetadataSection.packFormat = n;
    }

    public IChatComponent getPackDescription() {
        PackMetadataSection a;
        return a.packDescription;
    }
}

