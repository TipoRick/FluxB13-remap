/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.FallbackResourceManager$InputStreamLeakedResourceLogger;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.SimpleResource;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FallbackResourceManager
implements IResourceManager {
    private static final Logger logger = LogManager.getLogger();
    public final List resourcePacks = Lists.newArrayList();
    private final IMetadataSerializer frmMetadataSerializer;

    /*
     * WARNING - void declaration
     */
    @Override
    public List getAllResources(ResourceLocation a) throws IOException {
        FallbackResourceManager a2;
        ArrayList a3 = Lists.newArrayList();
        ResourceLocation a4 = FallbackResourceManager.getLocationMcmeta(a);
        for (IResourcePack a5 : a2.resourcePacks) {
            void a6;
            if (!a5.resourceExists(a)) continue;
            InputStream inputStream = a5.resourceExists(a4) ? a2.getInputStream(a4, a5) : null;
            ResourceLocation resourceLocation = a;
            a3.add(new SimpleResource(a5.getPackName(), resourceLocation, a2.getInputStream(resourceLocation, a5), (InputStream)a6, a2.frmMetadataSerializer));
        }
        if (a3.isEmpty()) {
            throw new FileNotFoundException(a.getResourcePath());
        }
        return a3;
    }

    @Override
    public IResource getResource(ResourceLocation a) throws IOException {
        FallbackResourceManager a2;
        int a3;
        IResourcePack a4 = null;
        ResourceLocation a5 = FallbackResourceManager.getLocationMcmeta(a);
        int n = a3 = a2.resourcePacks.size() - 1;
        while (n >= 0) {
            IResourcePack a6 = (IResourcePack)a2.resourcePacks.get(a3);
            if (a4 == null && a6.resourceExists(a5)) {
                a4 = a6;
            }
            if (a6.resourceExists(a)) {
                InputStream a7 = null;
                if (a4 != null) {
                    a7 = a2.getInputStream(a5, a4);
                }
                ResourceLocation resourceLocation = a;
                return new SimpleResource(a6.getPackName(), resourceLocation, a2.getInputStream(resourceLocation, a6), a7, a2.frmMetadataSerializer);
            }
            n = --a3;
        }
        throw new FileNotFoundException(a.getResourcePath());
    }

    public InputStream getInputStream(ResourceLocation a, IResourcePack a2) throws IOException {
        InputStream a3 = a2.getInputStream(a);
        if (logger.isDebugEnabled()) {
            return new FallbackResourceManager$InputStreamLeakedResourceLogger(a3, a, a2.getPackName());
        }
        return a3;
    }

    public FallbackResourceManager(IMetadataSerializer iMetadataSerializer) {
        FallbackResourceManager a;
        a.frmMetadataSerializer = iMetadataSerializer;
    }

    public static Logger access$000() {
        return logger;
    }

    @Override
    public Set getResourceDomains() {
        return null;
    }

    public void addResourcePack(IResourcePack a) {
        FallbackResourceManager a2;
        a2.resourcePacks.add(a);
    }

    public static ResourceLocation getLocationMcmeta(ResourceLocation a) {
        return new ResourceLocation(a.toString(), new StringBuilder().insert(0, a.getResourceDomain()).append(".mcmeta").toString());
    }
}

