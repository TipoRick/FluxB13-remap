/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.util.ResourceLocation;

public interface IResourcePack {
    public IMetadataSerializer$1 method672(IMetadataSerializer var1, String var2) throws IOException;

    public InputStream getInputStream(ResourceLocation var1) throws IOException;

    public String getPackName();

    public BufferedImage getPackImage() throws IOException;

    public boolean resourceExists(ResourceLocation var1);

    public Set getResourceDomains();
}

