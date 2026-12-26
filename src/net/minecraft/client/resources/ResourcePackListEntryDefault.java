/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.gson.JsonParseException;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourcePackListEntryDefault
extends ResourcePackListEntry {
    private static final Logger logger;
    private final ResourceLocation resourcePackIcon;
    private final IResourcePack field_148320_d;

    @Override
    public String func_148311_a() {
        return "Default";
    }

    public static void func_148313_c() {
        logger = LogManager.getLogger();
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public int func_183019_a() {
        return 1;
    }

    @Override
    public String func_148312_b() {
        try {
            ResourcePackListEntryDefault a;
            ResourcePackListEntryDefault resourcePackListEntryDefault = a;
            PackMetadataSection a2 = (PackMetadataSection)resourcePackListEntryDefault.field_148320_d.method672(((Minecraft)((Object)resourcePackListEntryDefault.field_148320_d)).getResourcePackRepository().rprMetadataSerializer, "pack");
            if (a2 != null) {
                return a2.getPackDescription().getUnformattedTextForChat();
            }
        }
        catch (JsonParseException a) {
            logger.error("Couldn't load metadata info", (Throwable)a);
        }
        catch (IOException a) {
            logger.error("Couldn't load metadata info", (Throwable)a);
        }
        return (Object)((Object)EnumChatFormatting.RED) + "Missing pack.mcmeta :(";
    }

    @Override
    public boolean func_148309_e() {
        return false;
    }

    @Override
    public boolean func_148308_f() {
        return false;
    }

    @Override
    public boolean func_148314_g() {
        return false;
    }

    @Override
    public boolean func_148307_h() {
        return false;
    }

    @Override
    public boolean func_148310_d() {
        return false;
    }

    public ResourcePackListEntryDefault(GuiScreenResourcePacks a) {
        ResourcePackListEntryDefault resourcePackListEntryDefault;
        DynamicTexture a2;
        ResourcePackListEntryDefault a3;
        ResourcePackListEntryDefault resourcePackListEntryDefault2 = a3;
        super(a);
        resourcePackListEntryDefault2.field_148320_d = ((Minecraft)((Object)resourcePackListEntryDefault2.field_148320_d)).getResourcePackRepository().rprDefaultResourcePack;
        try {
            a2 = new DynamicTexture(a3.field_148320_d.getPackImage());
            resourcePackListEntryDefault = a3;
        }
        catch (IOException a4) {
            a2 = TextureUtil.missingTexture;
            resourcePackListEntryDefault = a3;
        }
        resourcePackListEntryDefault.resourcePackIcon = ((Minecraft)((Object)a3.field_148320_d)).getTextureManager().getDynamicTextureLocation("texturepackicon", a2);
    }
}

