/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.base.Charsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class AbstractResourcePack
implements IResourcePack {
    private static final Logger resourceLog = LogManager.getLogger();
    public final File resourcePackFile;

    public AbstractResourcePack(File file) {
        AbstractResourcePack a;
        a.resourcePackFile = file;
    }

    public static IMetadataSerializer$1 method2386(IMetadataSerializer a, InputStream a2, String a3) {
        JsonObject a4 = null;
        BufferedReader a5 = null;
        try {
            a5 = new BufferedReader(new InputStreamReader(a2, Charsets.UTF_8));
            a4 = new JsonParser().parse((Reader)a5).getAsJsonObject();
        }
        catch (RuntimeException a6) {
            try {
                throw new JsonParseException((Throwable)a6);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(a5);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((Reader)a5);
        return a.method1856(a3, a4);
    }

    public abstract InputStream getInputStreamByName(String var1) throws IOException;

    public void logNameNotLowercase(String a) {
        AbstractResourcePack a2;
        Object[] objectArray = new Object[2];
        objectArray[0] = a;
        objectArray[1] = a2.resourcePackFile;
        resourceLog.warn("ResourcePack: ignored non-lowercase namespace: %s in %s", objectArray);
    }

    @Override
    public String getPackName() {
        AbstractResourcePack a;
        return a.resourcePackFile.getName();
    }

    public abstract boolean hasResourceName(String var1);

    private static String locationToName(ResourceLocation a) {
        Object[] objectArray = new Object[3];
        objectArray[0] = "assets";
        objectArray[1] = a.toString();
        objectArray[2] = a.getResourceDomain();
        return String.format("%s/%s/%s", objectArray);
    }

    @Override
    public InputStream getInputStream(ResourceLocation a) throws IOException {
        AbstractResourcePack a2;
        return a2.getInputStreamByName(AbstractResourcePack.locationToName(a));
    }

    public IMetadataSerializer$1 method2387(IMetadataSerializer a, String a2) throws IOException {
        AbstractResourcePack a3;
        return AbstractResourcePack.method2386(a, a3.getInputStreamByName("pack.mcmeta"), a2);
    }

    public static String getRelativeName(File a, File a2) {
        return a.toURI().relativize(a2.toURI()).getPath();
    }

    @Override
    public boolean resourceExists(ResourceLocation a) {
        AbstractResourcePack a2;
        return a2.hasResourceName(AbstractResourcePack.locationToName(a));
    }

    @Override
    public BufferedImage getPackImage() throws IOException {
        AbstractResourcePack a;
        return TextureUtil.readBufferedImage(a.getInputStreamByName("pack.png"));
    }
}

