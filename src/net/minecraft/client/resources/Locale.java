/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Maps
 *  org.apache.commons.io.Charsets
 *  org.apache.commons.io.IOUtils
 */
package net.minecraft.client.resources;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class Locale {
    public Map properties;
    private static final Splitter splitter;
    private static final Pattern pattern;
    private boolean unicode;

    /*
     * WARNING - void declaration
     */
    public synchronized void loadLocaleDataFiles(IResourceManager iResourceManager, List list) {
        Locale a;
        a.properties.clear();
        for (String a2 : list) {
            void a3;
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            String a4 = String.format("lang/%s.lang", objectArray);
            for (String a5 : a3.getResourceDomains()) {
                try {
                    a.loadLocaleData(a3.getAllResources(new ResourceLocation(a5, a4)));
                }
                catch (IOException iOException) {}
            }
        }
        a.<clinit>();
    }

    public boolean isUnicode() {
        Locale a;
        return a.unicode;
    }

    private void loadLocaleData(InputStream a) throws IOException {
        for (String a2 : IOUtils.readLines((InputStream)a, (Charset)Charsets.UTF_8)) {
            Locale a3;
            String[] a4;
            if (a2.isEmpty()) continue;
            if (a2.charAt(0) == '#' || (a4 = (String[])Iterables.toArray((Iterable)splitter.split((CharSequence)a2), String.class)) == null) continue;
            if (a4.length != 2) continue;
            String a5 = a4[0];
            String a6 = pattern.matcher(a4[1]).replaceAll("%$1s");
            a3.properties.put(a5, a6);
        }
    }

    public String formatMessage(String a, Object[] a2) {
        Locale a3;
        String a4 = a3.translateKeyPrivate(a);
        try {
            return String.format(a4, a2);
        }
        catch (IllegalFormatException a5) {
            return new StringBuilder().insert(0, "Format error: ").append(a4).toString();
        }
    }

    private String translateKeyPrivate(String a) {
        Locale a2;
        String a3 = (String)a2.properties.get(a);
        if (a3 == null) {
            return a;
        }
        return a3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void loadLocaleData(List a) throws IOException {
        Iterator iterator = a.iterator();
        while (iterator.hasNext()) {
            InputStream a2 = ((IResource)iterator.next()).getInputStream();
            try {
                Locale a3;
                a3.loadLocaleData(a2);
            }
            finally {
                IOUtils.closeQuietly((InputStream)a2);
            }
        }
    }

    public static Locale() {
        splitter = Splitter.on((char)'=').limit(2);
        pattern = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    }

    public void checkUnicode() {
        Locale a;
        ((Object)a)();
        a.properties = Maps.newHashMap();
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

