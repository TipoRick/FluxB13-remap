/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.IOUtils
 */
package net.minecraft.client.resources;

import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Map;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class SimpleResource
implements IResource {
    private final InputStream resourceInputStream;
    private JsonObject mcmetaJson;
    private final Map mapMetadataSections;
    private final ResourceLocation srResourceLocation;
    private final String resourcePackName;
    private final IMetadataSerializer srMetadataSerializer;
    private boolean mcmetaJsonChecked;
    private final InputStream mcmetaInputStream;

    @Override
    public boolean hasMetadata() {
        SimpleResource a;
        if (a.mcmetaInputStream != null) {
            return true;
        }
        return false;
    }

    @Override
    public ResourceLocation getResourceLocation() {
        SimpleResource a;
        return a.srResourceLocation;
    }

    /*
     * WARNING - void declaration
     */
    public SimpleResource(String string, ResourceLocation resourceLocation, InputStream inputStream, InputStream inputStream2, IMetadataSerializer iMetadataSerializer) {
        void a;
        void a2;
        void a3;
        void a4;
        SimpleResource a5;
        SimpleResource simpleResource = a5;
        SimpleResource simpleResource2 = a5;
        a5.mapMetadataSections = Maps.newHashMap();
        a5.resourcePackName = a4;
        simpleResource2.srResourceLocation = a3;
        simpleResource2.resourceInputStream = a2;
        simpleResource.mcmetaInputStream = a;
        simpleResource.srMetadataSerializer = iMetadataSerializer;
    }

    public IMetadataSerializer$1 method2892(String a) {
        SimpleResource simpleResource;
        Object a2;
        SimpleResource a3;
        block5: {
            block4: {
                if (!a3.hasMetadata()) {
                    return null;
                }
                if (a3.mcmetaJson != null || a3.mcmetaJsonChecked) break block4;
                a3.mcmetaJsonChecked = true;
                a2 = null;
                try {
                    a2 = new BufferedReader(new InputStreamReader(a3.mcmetaInputStream));
                    SimpleResource simpleResource2 = a3;
                    simpleResource2.mcmetaJson = new JsonParser().parse((Reader)a2).getAsJsonObject();
                    simpleResource = a3;
                }
                catch (Throwable throwable) {
                    IOUtils.closeQuietly((Reader)a2);
                    throw throwable;
                }
                IOUtils.closeQuietly((Reader)a2);
                break block5;
            }
            simpleResource = a3;
        }
        a2 = (IMetadataSerializer$1)simpleResource.mapMetadataSections.get(a);
        if (a2 == null) {
            a2 = a3.srMetadataSerializer.method1856(a, a3.mcmetaJson);
        }
        return a2;
    }

    public boolean equals(Object a) {
        SimpleResource a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof SimpleResource)) {
            return false;
        }
        SimpleResource a3 = (SimpleResource)a;
        if (a2.srResourceLocation != null ? !a2.srResourceLocation.equals(a3.srResourceLocation) : a3.srResourceLocation != null) {
            return false;
        }
        if (a2.resourcePackName != null ? !a2.resourcePackName.equals(a3.resourcePackName) : a3.resourcePackName != null) {
            return false;
        }
        return true;
    }

    @Override
    public String getResourcePackName() {
        SimpleResource a;
        return a.resourcePackName;
    }

    @Override
    public InputStream getInputStream() {
        SimpleResource a;
        return a.resourceInputStream;
    }

    public int hashCode() {
        SimpleResource a;
        int a2 = a.resourcePackName != null ? a.resourcePackName.hashCode() : 0;
        a2 = 31 * a2 + (a.srResourceLocation != null ? a.srResourceLocation.hashCode() : 0);
        return a2;
    }
}

