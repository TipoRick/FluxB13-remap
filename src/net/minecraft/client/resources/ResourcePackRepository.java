/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.google.common.hash.Hashing
 *  com.google.common.io.Files
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.SettableFuture
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.io.comparator.LastModifiedFileComparator
 *  org.apache.commons.io.filefilter.IOFileFilter
 *  org.apache.commons.io.filefilter.TrueFileFilter
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenWorking;
import net.minecraft.client.resources.FileResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository$1;
import net.minecraft.client.resources.ResourcePackRepository$2;
import net.minecraft.client.resources.ResourcePackRepository$3;
import net.minecraft.client.resources.ResourcePackRepository$Entry;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.HttpUtil;
import net.minecraft.util.IProgressUpdate;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourcePackRepository {
    public final IResourcePack rprDefaultResourcePack;
    private final File dirResourcepacks;
    private final ReentrantLock lock;
    private static final Logger logger;
    private ListenableFuture field_177322_i;
    private IResourcePack resourcePackInstance;
    private List repositoryEntriesAll;
    private final File dirServerResourcepacks;
    private static final FileFilter resourcePackFilter;
    private List repositoryEntries;
    public final IMetadataSerializer rprMetadataSerializer;

    public IResourcePack getResourcePackInstance() {
        ResourcePackRepository a;
        return a.resourcePackInstance;
    }

    private void fixDirResourcepacks() {
        ResourcePackRepository a;
        ArrayList a2;
        ArrayList arrayList = a2 = Lists.newArrayList((Iterable)FileUtils.listFiles((File)a.dirServerResourcepacks, (IOFileFilter)TrueFileFilter.TRUE, (IOFileFilter)null));
        Collections.sort(arrayList, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
        int a3 = 0;
        for (File a4 : arrayList) {
            int n = a3++;
            if (n < 10) continue;
            logger.info(new StringBuilder().insert(0, "Deleting old server resource pack ").append(a4.getName()).toString());
            FileUtils.deleteQuietly((File)a4);
        }
    }

    public List getResourcePackFiles() {
        ResourcePackRepository a;
        return ImmutableList.copyOf((Collection)a.repositoryEntriesAll);
    }

    public void setRepositories(List a) {
        ResourcePackRepository a2;
        ResourcePackRepository resourcePackRepository = a2;
        resourcePackRepository.repositoryEntries.clear();
        resourcePackRepository.repositoryEntries.addAll(a);
    }

    public List getRepositoryEntriesAll() {
        ResourcePackRepository a;
        return ImmutableList.copyOf((Collection)a.repositoryEntries);
    }

    private void updateRepositoryEntriesAll() {
        ResourcePackRepository a;
        if (a.dirResourcepacks.exists()) {
            if (!(a.dirResourcepacks.isDirectory() || a.dirResourcepacks.delete() && a.dirResourcepacks.mkdirs())) {
                logger.warn(new StringBuilder().insert(0, "Unable to recreate resourcepack folder, it exists but is not a directory: ").append(a.dirResourcepacks).toString());
                return;
            }
        } else if (!a.dirResourcepacks.mkdirs()) {
            logger.warn(new StringBuilder().insert(0, "Unable to create resourcepack folder: ").append(a.dirResourcepacks).toString());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public ListenableFuture downloadResourcePack(String a, String a2) {
        ResourcePackRepository a3;
        String a4 = a2.matches("^[a-f0-9]{40}$") ? a2 : "legacy";
        File a5 = new File(a3.dirServerResourcepacks, a4);
        a3.lock.lock();
        try {
            void a6;
            GuiScreenWorking guiScreenWorking;
            ResourcePackRepository resourcePackRepository;
            Object a7;
            block10: {
                a3.<clinit>();
                if (a5.exists()) {
                    if (a2.length() == 40) {
                        block9: {
                            ListenableFuture a8;
                            a7 = Hashing.sha1().hashBytes(Files.toByteArray((File)a5)).toString();
                            if (!((String)a7).equals(a2)) break block9;
                            ListenableFuture listenableFuture = a8 = a3.setResourcePackInstance(a5);
                            return listenableFuture;
                        }
                        try {
                            logger.warn(new StringBuilder().insert(0, "File ").append(a5).append(" had wrong hash (expected ").append(a2).append(", found ").append((String)a7).append("). Deleting it.").toString());
                            FileUtils.deleteQuietly((File)a5);
                            resourcePackRepository = a3;
                            break block10;
                        }
                        catch (IOException a9) {
                            logger.warn(new StringBuilder().insert(0, "File ").append(a5).append(" couldn't be hashed. Deleting it.").toString(), (Throwable)a9);
                            FileUtils.deleteQuietly((File)a5);
                        }
                    }
                }
                resourcePackRepository = a3;
            }
            resourcePackRepository.fixDirResourcepacks();
            guiScreenWorking.setDoneWorking();
            a7 = guiScreenWorking;
            Map a10 = Minecraft.getSessionInfo();
            Minecraft minecraft = Minecraft.getMinecraft();
            Futures.getUnchecked((Future)a6.addScheduledTask(new ResourcePackRepository$2(a3, (Minecraft)a6, (GuiScreenWorking)a7)));
            SettableFuture a11 = SettableFuture.create();
            a3.field_177322_i = HttpUtil.downloadResourcePack(a5, a, a10, 0x3200000, (IProgressUpdate)a7, a6.getProxy());
            Futures.addCallback((ListenableFuture)a3.field_177322_i, (FutureCallback)new ResourcePackRepository$3(a3, a5, a11));
            ListenableFuture listenableFuture = a3.field_177322_i;
            return listenableFuture;
        }
        finally {
            a3.lock.unlock();
        }
    }

    public void func_183028_i() {
        ResourcePackRepository a;
        ArrayList a2 = Lists.newArrayList();
        for (Object a3 : a.getRepositoryEntries()) {
            ResourcePackRepository$Entry a4 = new ResourcePackRepository$Entry(a, (File)a3, null);
            if (!a.repositoryEntriesAll.contains(a4)) {
                try {
                    a4.closeResourcePack();
                    a2.add(a4);
                }
                catch (Exception a5) {
                    a2.remove(a4);
                }
                continue;
            }
            int a6 = a.repositoryEntriesAll.indexOf(a4);
            if (a6 <= -1 || a6 >= a.repositoryEntriesAll.size()) continue;
            a2.add(a.repositoryEntriesAll.get(a6));
        }
        a.repositoryEntriesAll.removeAll(a2);
        Iterator iterator = a.repositoryEntriesAll.iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            Object a3;
            a3 = (ResourcePackRepository$Entry)iterator.next();
            iterator2 = iterator;
            ((ResourcePackRepository$Entry)a3).updateResourcePack();
        }
        a.repositoryEntriesAll = a2;
    }

    public File getDirResourcepacks() {
        ResourcePackRepository a;
        return a.dirResourcepacks;
    }

    /*
     * WARNING - void declaration
     */
    public ResourcePackRepository(File file, File file2, IResourcePack iResourcePack, IMetadataSerializer iMetadataSerializer, GameSettings gameSettings) {
        void a;
        void a2;
        void a3;
        void a4;
        ResourcePackRepository a5;
        ResourcePackRepository resourcePackRepository = a5;
        ResourcePackRepository resourcePackRepository2 = a5;
        a5.lock = new ReentrantLock();
        resourcePackRepository2.repositoryEntriesAll = Lists.newArrayList();
        a5.repositoryEntries = Lists.newArrayList();
        resourcePackRepository.dirResourcepacks = a4;
        resourcePackRepository.dirServerResourcepacks = a3;
        a5.rprDefaultResourcePack = a2;
        a5.rprMetadataSerializer = a;
        a5.updateRepositoryEntriesAll();
        a5.func_183028_i();
        Iterator a6 = gameSettings.resourcePacks.iterator();
        block0: while (a6.hasNext()) {
            String a7 = (String)a6.next();
            for (ResourcePackRepository$Entry a8 : a5.repositoryEntriesAll) {
                void a9;
                if (!a8.getTexturePackDescription().equals(a7)) continue;
                if (a8.hashCode() == 1 || a9.incompatibleResourcePacks.contains(a8.getTexturePackDescription())) {
                    a5.repositoryEntries.add(a8);
                    continue block0;
                }
                a6.remove();
                Object[] objectArray = new Object[1];
                objectArray[0] = a8.getTexturePackDescription();
                logger.warn("Removed selected resource pack {} because it's no longer compatible", objectArray);
            }
        }
    }

    public static void clearResourcePack() {
        logger = LogManager.getLogger();
        resourcePackFilter = new ResourcePackRepository$1();
    }

    private List getRepositoryEntries() {
        ResourcePackRepository a;
        if (a.dirResourcepacks.isDirectory()) {
            return Arrays.asList(a.dirResourcepacks.listFiles(resourcePackFilter));
        }
        return Collections.emptyList();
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

    /*
     * WARNING - void declaration
     */
    public ListenableFuture setResourcePackInstance(File file) {
        void a;
        ResourcePackRepository a2;
        ResourcePackRepository resourcePackRepository = a2;
        resourcePackRepository.resourcePackInstance = new FileResourcePack((File)a);
        return Minecraft.getMinecraft().scheduleResourcesRefresh();
    }
}

