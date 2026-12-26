/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.minecraft.util.IRegistry;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RegistrySimple
implements IRegistry {
    public final Map registryObjects;
    private static final Logger logger;

    public static RegistrySimple() {
        logger = LogManager.getLogger();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void putObject(Object object, Object object2) {
        RegistrySimple a;
        void a2;
        void a3;
        Validate.notNull((Object)a3);
        Validate.notNull((Object)a2);
        if (this.registryObjects.containsKey(a3)) {
            logger.debug(new StringBuilder().insert(0, "Adding duplicate key '").append(a3).append("' to registry").toString());
        }
        a.registryObjects.put(a3, a2);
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

    public boolean containsKey(Object a) {
        RegistrySimple a2;
        return a2.registryObjects.containsKey(a);
    }

    public Set getKeys() {
        RegistrySimple a;
        return Collections.unmodifiableSet(a.registryObjects.keySet());
    }

    public Map createUnderlyingMap() {
        return Maps.newHashMap();
    }

    public Iterator iterator() {
        RegistrySimple a;
        return a.registryObjects.values().iterator();
    }

    @Override
    public Object getObject(Object a) {
        RegistrySimple a2;
        return a2.registryObjects.get(a);
    }
}

