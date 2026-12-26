/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package net.minecraft.client.resources;

import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.util.ResourceLocation;

public class DefaultResourcePack
implements IResourcePack {
    public static final Set defaultResourceDomains = ImmutableSet.of((Object)"minecraft", (Object)"realms");
    private final Map mapAssets;

    @Override
    public InputStream getInputStream(ResourceLocation a) throws IOException, FileNotFoundException {
        DefaultResourcePack a2;
        File a3 = (File)a2.mapAssets.get(a.getResourcePath());
        if (a3 != null && a3.isFile()) {
            return new FileInputStream(a3);
        }
        return null;
    }

    @Override
    public Set getResourceDomains() {
        return defaultResourceDomains;
    }

    public InputStream getInputStreamAssets(ResourceLocation a) throws IOException {
        DefaultResourcePack a2;
        InputStream a3 = a2.getResourceStream(a);
        if (a3 != null) {
            return a3;
        }
        InputStream a4 = a2.getInputStream(a);
        if (a4 != null) {
            return a4;
        }
        throw new FileNotFoundException(a.getResourceDomain());
    }

    @Override
    public String getPackName() {
        return "Default";
    }

    private InputStream getResourceStream(ResourceLocation a) {
        return DefaultResourcePack.class.getResourceAsStream(new StringBuilder().insert(0, "/assets/").append(a.toString()).append("/").append(a.getResourceDomain()).toString());
    }

    public DefaultResourcePack(Map map) {
        DefaultResourcePack a;
        a.mapAssets = map;
    }

    public IMetadataSerializer$1 method2430(IMetadataSerializer a, String a2) throws IOException {
        try {
            DefaultResourcePack a3;
            FileInputStream a4 = new FileInputStream((File)a3.mapAssets.get("pack.mcmeta"));
            return AbstractResourcePack.method2386(a, a4, a2);
        }
        catch (RuntimeException a5) {
            return null;
        }
        catch (FileNotFoundException a6) {
            return null;
        }
    }

    @Override
    public boolean resourceExists(ResourceLocation a) {
        DefaultResourcePack a2;
        if (a2.getResourceStream(a) != null || a2.mapAssets.containsKey(a.getResourcePath())) {
            return true;
        }
        return false;
    }

    @Override
    public BufferedImage getPackImage() throws IOException {
        return TextureUtil.readBufferedImage(DefaultResourcePack.class.getResourceAsStream(new StringBuilder().insert(0, "/").append(new ResourceLocation("pack.png").getResourceDomain()).toString()));
    }
}

