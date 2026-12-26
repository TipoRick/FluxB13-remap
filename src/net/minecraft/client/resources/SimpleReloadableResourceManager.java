/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.resources.FallbackResourceManager;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.SimpleReloadableResourceManager$1;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class1750;
import today.flux.utility.Wrapper;

public class SimpleReloadableResourceManager
implements IReloadableResourceManager {
    private static boolean flag;
    private static final Logger logger;
    private static final Joiner joinerResourcePacks;
    private final List reloadListeners;
    private final Map domainResourceManagers;
    private final Set setResourceDomains;
    private final IMetadataSerializer rmMetadataSerializer;

    @Override
    public List getAllResources(ResourceLocation a) throws IOException {
        SimpleReloadableResourceManager a2;
        IResourceManager a3 = (IResourceManager)a2.domainResourceManagers.get(a.toString());
        if (a3 != null) {
            return a3.getAllResources(a);
        }
        throw new FileNotFoundException(a.getResourcePath());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void reloadResources(List list) {
        Iterator iterator;
        void a;
        SimpleReloadableResourceManager a2;
        a2.clearResources();
        logger.info(new StringBuilder().insert(0, MovementInput.method163("T\u0004j\u000eg\u0005o\u000faAT\u0004u\u000es\u0013e\u0004K\u0000h\u0000a\u0004t[&")).append(joinerResourcePacks.join(Iterables.transform((Iterable)a, (Function)new SimpleReloadableResourceManager$1(a2)))).toString());
        Iterator iterator2 = iterator = list.iterator();
        while (iterator2.hasNext()) {
            IResourcePack a3 = (IResourcePack)iterator.next();
            iterator2 = iterator;
            a2.reloadResourcePack(a3);
        }
        a2.<clinit>();
    }

    private void clearResources() {
        SimpleReloadableResourceManager a;
        SimpleReloadableResourceManager simpleReloadableResourceManager = a;
        simpleReloadableResourceManager.domainResourceManagers.clear();
        simpleReloadableResourceManager.setResourceDomains.clear();
    }

    public SimpleReloadableResourceManager(IMetadataSerializer iMetadataSerializer) {
        SimpleReloadableResourceManager a;
        SimpleReloadableResourceManager simpleReloadableResourceManager = a;
        a.domainResourceManagers = Maps.newHashMap();
        simpleReloadableResourceManager.reloadListeners = Lists.newArrayList();
        simpleReloadableResourceManager.setResourceDomains = Sets.newLinkedHashSet();
        simpleReloadableResourceManager.rmMetadataSerializer = iMetadataSerializer;
    }

    @Override
    public Set getResourceDomains() {
        SimpleReloadableResourceManager a;
        return a.setResourceDomains;
    }

    public Map getDomainResourceManagers() {
        SimpleReloadableResourceManager a;
        return a.domainResourceManagers;
    }

    @Override
    public void registerReloadListener(IResourceManagerReloadListener a) {
        SimpleReloadableResourceManager a2;
        if (!flag) {
            if (!Class1750.method1800()) {
                Wrapper.mc.setFramebufferMc(null);
            }
            flag = true;
        }
        a2.reloadListeners.add(a);
        a.onResourceManagerReload(a2);
    }

    public static void notifyReloadListeners() {
        logger = LogManager.getLogger();
        joinerResourcePacks = Joiner.on((String)", ");
    }

    @Override
    public IResource getResource(ResourceLocation a) throws IOException {
        SimpleReloadableResourceManager a2;
        IResourceManager a3 = (IResourceManager)a2.domainResourceManagers.get(a.toString());
        if (a3 != null) {
            return a3.getResource(a);
        }
        throw new FileNotFoundException(a.getResourcePath());
    }

    public void reloadResourcePack(IResourcePack a) {
        Iterator iterator;
        Iterator iterator2 = iterator = a.getResourceDomains().iterator();
        while (iterator2.hasNext()) {
            SimpleReloadableResourceManager a2;
            String a3 = (String)iterator.next();
            SimpleReloadableResourceManager simpleReloadableResourceManager = a2;
            simpleReloadableResourceManager.setResourceDomains.add(a3);
            FallbackResourceManager a4 = (FallbackResourceManager)simpleReloadableResourceManager.domainResourceManagers.get(a3);
            if (a4 == null) {
                a4 = new FallbackResourceManager(a2.rmMetadataSerializer);
                a2.domainResourceManagers.put(a3, a4);
            }
            a4.addResourcePack(a);
            iterator2 = iterator;
        }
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

