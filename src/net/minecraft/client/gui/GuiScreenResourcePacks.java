/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.Sys
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiResourcePackAvailable;
import net.minecraft.client.gui.GuiResourcePackSelected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.ResourcePackListEntryDefault;
import net.minecraft.client.resources.ResourcePackListEntryFound;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.ResourcePackRepository$Entry;
import net.minecraft.util.Util;
import net.minecraft.util.Util$EnumOS;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;

public class GuiScreenResourcePacks
extends GuiScreen {
    private List availableResourcePacks;
    private GuiResourcePackSelected selectedResourcePacksList;
    private List selectedResourcePacks;
    private final GuiScreen parentScreen;
    private static final Logger logger;
    private GuiResourcePackAvailable availableResourcePacksList;
    private boolean changed;

    public List getAvailableResourcePacks() {
        GuiScreenResourcePacks a;
        return a.availableResourcePacks;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiScreenResourcePacks a2;
            if (a.width == 2) {
                boolean bl;
                File a3 = ((Minecraft)((Object)a2.selectedResourcePacks)).getResourcePackRepository().getDirResourcepacks();
                String a4 = a3.getAbsolutePath();
                if (Util.getOSType() == Util$EnumOS.OSX) {
                    try {
                        logger.info(a4);
                        String[] stringArray = new String[2];
                        stringArray[0] = "/usr/bin/open";
                        stringArray[1] = a4;
                        Runtime.getRuntime().exec(stringArray);
                        return;
                    }
                    catch (IOException a5) {
                        logger.error("Couldn't open file", (Throwable)a5);
                    }
                } else if (Util.getOSType() == Util$EnumOS.SOLARIS) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a4;
                    String a6 = String.format("cmd.exe /C start \"Open file\" \"%s\"", objectArray);
                    try {
                        Runtime.getRuntime().exec(a6);
                        return;
                    }
                    catch (IOException a7) {
                        logger.error("Couldn't open file", (Throwable)a7);
                    }
                }
                boolean a8 = false;
                try {
                    Class<?> a9 = Class.forName("java.awt.Desktop");
                    Object a10 = a9.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
                    Class[] classArray = new Class[1];
                    classArray[0] = URI.class;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a3.toURI();
                    a9.getMethod("browse", classArray).invoke(a10, objectArray);
                    bl = a8;
                }
                catch (Throwable a11) {
                    logger.error("Couldn't open link", a11);
                    bl = a8 = true;
                }
                if (bl) {
                    logger.info("Opening via system class!");
                    Sys.openURL((String)new StringBuilder().insert(0, "file://").append(a4).toString());
                    return;
                }
            } else if (a.width == 1) {
                if (a2.changed) {
                    ArrayList a12 = Lists.newArrayList();
                    for (Object a13 : a2.selectedResourcePacks) {
                        if (!(a13 instanceof ResourcePackListEntryFound)) continue;
                        a12.add(((ResourcePackListEntryFound)a13).func_148318_i());
                    }
                    Collections.reverse(a12);
                    GuiScreenResourcePacks guiScreenResourcePacks = a2;
                    ((Minecraft)((Object)guiScreenResourcePacks.selectedResourcePacks)).getResourcePackRepository().setRepositories(a12);
                    ((Minecraft)((Object)a2.selectedResourcePacks)).gameSettings.resourcePacks.clear();
                    ((Minecraft)((Object)guiScreenResourcePacks.selectedResourcePacks)).gameSettings.incompatibleResourcePacks.clear();
                    Iterator iterator = a12.iterator();
                    while (iterator.hasNext()) {
                        Object a13;
                        Object object = a13 = (ResourcePackRepository$Entry)iterator.next();
                        ((Minecraft)((Object)a2.selectedResourcePacks)).gameSettings.resourcePacks.add(((ResourcePackRepository$Entry)object).getTexturePackDescription());
                        if (((ResourcePackRepository$Entry)object).hashCode() == 1) continue;
                        ((Minecraft)((Object)a2.selectedResourcePacks)).gameSettings.incompatibleResourcePacks.add(((ResourcePackRepository$Entry)a13).getTexturePackDescription());
                    }
                    GuiScreenResourcePacks guiScreenResourcePacks2 = a2;
                    ((Minecraft)((Object)guiScreenResourcePacks2.selectedResourcePacks)).gameSettings.loadOptions();
                    ((Minecraft)((Object)guiScreenResourcePacks2.selectedResourcePacks)).updateDisplayMode();
                }
                GuiScreenResourcePacks guiScreenResourcePacks = a2;
                ((Minecraft)((Object)guiScreenResourcePacks.selectedResourcePacks)).displayGuiScreen(guiScreenResourcePacks.parentScreen);
            }
        }
    }

    public static void initGui() {
        logger = LogManager.getLogger();
    }

    public List getListContaining(ResourcePackListEntry a) {
        GuiScreenResourcePacks a2;
        if (a2.hasResourcePackEntry(a)) {
            return a2.selectedResourcePacks;
        }
        return a2.availableResourcePacks;
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiScreenResourcePacks a4;
        GuiScreenResourcePacks guiScreenResourcePacks = a4;
        super.mouseClicked(a, a2, a3);
        guiScreenResourcePacks.availableResourcePacksList.method305(a, a2, a3);
        a4.selectedResourcePacksList.method305(a, a2, a3);
    }

    @Override
    public void handleMouseInput() {
        GuiScreenResourcePacks a;
        a.buttonList.add(new GuiOptionButton(2, a.eventButton / 2 - 154, a.width - 48, I18n.format("resourcePack.openFolder", new Object[0])));
        a.buttonList.add(new GuiOptionButton(1, a.eventButton / 2 + 4, a.width - 48, I18n.format("gui.done", new Object[0])));
        if (!a.changed) {
            ResourcePackRepository$Entry a2;
            a.availableResourcePacks = Lists.newArrayList();
            a.selectedResourcePacks = Lists.newArrayList();
            ResourcePackRepository a3 = ((Minecraft)((Object)a.selectedResourcePacks)).getResourcePackRepository();
            a3.func_183028_i();
            ArrayList a4 = Lists.newArrayList((Iterable)a3.getResourcePackFiles());
            a4.removeAll(a3.getRepositoryEntriesAll());
            Iterator iterator = a4.iterator();
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                ResourcePackRepository$Entry resourcePackRepository$Entry = (ResourcePackRepository$Entry)iterator.next();
                iterator2 = iterator;
                a.availableResourcePacks.add(new ResourcePackListEntryFound(a, a2));
            }
            iterator = Lists.reverse((List)a3.getRepositoryEntriesAll()).iterator();
            Iterator iterator3 = iterator;
            while (iterator3.hasNext()) {
                a2 = (ResourcePackRepository$Entry)iterator.next();
                iterator3 = iterator;
                a.selectedResourcePacks.add(new ResourcePackListEntryFound(a, a2));
            }
            a.selectedResourcePacks.add(new ResourcePackListEntryDefault(a));
        }
        GuiScreenResourcePacks guiScreenResourcePacks = a;
        GuiScreenResourcePacks guiScreenResourcePacks2 = a;
        a.availableResourcePacksList = new GuiResourcePackAvailable((Minecraft)((Object)a.selectedResourcePacks), 200, guiScreenResourcePacks2.width, guiScreenResourcePacks2.availableResourcePacks);
        GuiScreenResourcePacks guiScreenResourcePacks3 = a;
        guiScreenResourcePacks.availableResourcePacksList.scrollBy(guiScreenResourcePacks3.eventButton / 2 - 4 - 200);
        guiScreenResourcePacks3.availableResourcePacksList.func_148132_a(7, 8);
        GuiScreenResourcePacks guiScreenResourcePacks4 = a;
        GuiScreenResourcePacks guiScreenResourcePacks5 = a;
        guiScreenResourcePacks.selectedResourcePacksList = new GuiResourcePackSelected((Minecraft)((Object)a.selectedResourcePacks), 200, guiScreenResourcePacks5.width, guiScreenResourcePacks5.selectedResourcePacks);
        guiScreenResourcePacks.selectedResourcePacksList.scrollBy(a.eventButton / 2 + 4);
        guiScreenResourcePacks.selectedResourcePacksList.func_148132_a(7, 8);
        a.allowUserInput = true;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiScreenResourcePacks a4;
        GuiScreenResourcePacks guiScreenResourcePacks = a4;
        guiScreenResourcePacks.drawWorldBackground(0);
        guiScreenResourcePacks.availableResourcePacksList.drawScreen(a, a2, a3);
        guiScreenResourcePacks.selectedResourcePacksList.drawScreen(a, a2, a3);
        guiScreenResourcePacks.drawCenteredString(guiScreenResourcePacks.fontRendererObj, I18n.format("resourcePack.title", new Object[0]), a4.eventButton / 2, 16, 0xFFFFFF);
        GuiScreenResourcePacks guiScreenResourcePacks2 = a4;
        guiScreenResourcePacks2.drawCenteredString(guiScreenResourcePacks2.fontRendererObj, I18n.format("resourcePack.folderInfo", new Object[0]), a4.eventButton / 2 - 77, a4.width - 26, 0x808080);
        super.drawScreen(a, a2, a3);
    }

    public List getSelectedResourcePacks() {
        GuiScreenResourcePacks a;
        return a.selectedResourcePacks;
    }

    public void markChanged() {
        a.changed = true;
    }

    public GuiScreenResourcePacks(GuiScreen guiScreen) {
        GuiScreenResourcePacks a;
        GuiScreenResourcePacks guiScreenResourcePacks = a;
        guiScreenResourcePacks.changed = false;
        guiScreenResourcePacks.parentScreen = guiScreen;
    }

    public boolean hasResourcePackEntry(ResourcePackListEntry a) {
        GuiScreenResourcePacks a2;
        return a2.selectedResourcePacks.contains(a);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3) {
        GuiScreenResourcePacks a4;
        super.mouseReleased(a, a2, a3);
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
}

