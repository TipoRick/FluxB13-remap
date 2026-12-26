/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.io.InputStream;
import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.util.ResourceLocation;

public interface IResource {
    public ResourceLocation getResourceLocation();

    public boolean hasMetadata();

    public String getResourcePackName();

    public InputStream getInputStream();

    public IMetadataSerializer$1 method2159(String var1);
}

