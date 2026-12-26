/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 */
package net.minecraft.client.resources;

import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.FileResourcePack;
import net.minecraft.client.resources.FolderResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.ResourcePackRepository$1;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class ResourcePackRepository$Entry {
    private BufferedImage texturePackIcon;
    private ResourceLocation locationTexturePackIcon;
    private final File resourcePackFile;
    private IResourcePack reResourcePack;
    private PackMetadataSection rePackMetadataSection;
    public final ResourcePackRepository field_110525_a;

    public void updateResourcePack() {
        ResourcePackRepository$Entry a;
        if (a.reResourcePack instanceof Closeable) {
            IOUtils.closeQuietly((Closeable)((Closeable)((Object)a.reResourcePack)));
        }
    }

    public int func_183027_f() {
        ResourcePackRepository$Entry a;
        return a.getResourcePackName().hashCode();
    }

    public void closeResourcePack() throws IOException {
        ResourcePackRepository$Entry resourcePackRepository$Entry;
        ResourcePackRepository$Entry a;
        a.reResourcePack = a.resourcePackFile.isDirectory() ? new FolderResourcePack(a.resourcePackFile) : new FileResourcePack(a.resourcePackFile);
        a.rePackMetadataSection = (PackMetadataSection)a.reResourcePack.method672(a.field_110525_a.rprMetadataSerializer, "pack");
        try {
            a.texturePackIcon = a.reResourcePack.getPackImage();
            resourcePackRepository$Entry = a;
        }
        catch (IOException iOException) {
            resourcePackRepository$Entry = a;
        }
        if (resourcePackRepository$Entry.texturePackIcon == null) {
            a.texturePackIcon = a.field_110525_a.rprDefaultResourcePack.getPackImage();
        }
        a.updateResourcePack();
    }

    public String getResourcePackName() {
        ResourcePackRepository$Entry a;
        Object[] objectArray = new Object[3];
        objectArray[0] = a.resourcePackFile.getName();
        objectArray[1] = a.resourcePackFile.isDirectory() ? "folder" : "zip";
        objectArray[2] = a.resourcePackFile.lastModified();
        return String.format("%s:%s:%d", objectArray);
    }

    public ResourcePackRepository$Entry(ResourcePackRepository a, File a2, ResourcePackRepository$1 a3) {
        a4(a, a2);
        ResourcePackRepository$Entry a4;
    }

    public String getTexturePackDescription() {
        ResourcePackRepository$Entry a;
        return a.reResourcePack.getPackName();
    }

    public IResourcePack getResourcePack() {
        ResourcePackRepository$Entry a;
        return a.reResourcePack;
    }

    public void bindTexturePackIcon(TextureManager a) {
        ResourcePackRepository$Entry a2;
        if (a2.locationTexturePackIcon == null) {
            a2.locationTexturePackIcon = a.getDynamicTextureLocation("texturepackicon", new DynamicTexture(a2.texturePackIcon));
        }
        a.deleteTexture(a2.locationTexturePackIcon);
    }

    public boolean equals(Object a) {
        ResourcePackRepository$Entry a2;
        if (a2 == a) {
            return true;
        }
        if (a instanceof ResourcePackRepository$Entry) {
            return a2.getResourcePackName().equals(a.toString());
        }
        return false;
    }

    public int hashCode() {
        ResourcePackRepository$Entry a;
        return a.rePackMetadataSection.getPackFormat();
    }

    /*
     * WARNING - void declaration
     */
    private ResourcePackRepository$Entry(ResourcePackRepository resourcePackRepository, File file) {
        ResourcePackRepository$Entry a;
        void a2;
        a.field_110525_a = a2;
        a.resourcePackFile = file;
    }

    public String toString() {
        ResourcePackRepository$Entry a;
        if (a.rePackMetadataSection == null) {
            return (Object)((Object)EnumChatFormatting.RED) + "Invalid pack.mcmeta (or missing 'pack' section)";
        }
        return a.rePackMetadataSection.getPackDescription().getUnformattedTextForChat();
    }
}

