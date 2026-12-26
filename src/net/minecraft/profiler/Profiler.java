/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.profiler;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.profiler.Profiler$Result;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class1305;
import today.flux.utility.SystemInfo;

public class Profiler {
    private static final String profilingSection;
    private static final String text;
    public boolean profilingEnabled;
    private static final int intValue;
    private final List sectionList;
    private boolean flag;
    private static final int intValue2;
    private static final int intValue3;
    private String text2;
    private static final String text3;
    private static final String text4;
    private final List timestampList;
    private static final Logger logger;
    private static final int intValue4;
    private final Map profilingMap;
    public boolean flag2;
    private static final String text5;
    private static final int intValue5;

    public void startSection(String a) {
        Profiler a2;
        if (a2.flag) {
            Profiler profiler = a2;
            profiler.<clinit>();
            profiler.endStartSection(a);
        }
    }

    /*
     * Unable to fully structure code
     */
    public void endStartSection(String a) {
        if (Class1305.method2371()) {
            a = a.hashCode();
            if (a == Profiler.intValue && a.equals("scheduledExecutables")) {
                Class1305.class4717.method244();
            } else if (a == Profiler.intValue5 && a.equals("tick") && SystemInfo.method2492()) {
                Class1305.class4717.method245();
                Class1305.class4713.method244();
            } else if (a == Profiler.intValue4 && a.equals("preRenderErrors")) {
                Class1305.class4713.method245();
            }
        }
        if (!SystemInfo.method2530()) ** GOTO lbl24
        a = a.hashCode();
        if (a == Profiler.intValue3 && a.equals("render")) {
            GlStateManager.flag = false;
            v0 = a;
        } else {
            if (a == Profiler.intValue2 && a.equals("display")) {
                GlStateManager.flag = true;
            }
lbl24:
            // 4 sources

            v0 = a;
        }
        if (v0.flag && a.profilingEnabled) {
            if (a.text2.length() > 0) {
                v1 = a;
                a.text2 = a.text2 + ".";
            }
            a.text2 = new StringBuilder().insert(0, a.text2).append(a).toString();
            a.timestampList.add(a.text2);
            a.sectionList.add(System.nanoTime());
        }
    }

    public Profiler() {
        Profiler a;
        Profiler profiler = a;
        Profiler profiler2 = a;
        profiler2.timestampList = Lists.newArrayList();
        profiler2.sectionList = Lists.newArrayList();
        profiler2.text2 = "";
        a.profilingMap = Maps.newHashMap();
        profiler.flag2 = true;
        profiler.flag = a.flag2;
    }

    public static void clearProfiling() {
        text = "scheduledExecutables";
        text5 = "tick";
        text4 = "preRenderErrors";
        profilingSection = "render";
        text3 = "display";
        logger = LogManager.getLogger();
        intValue = "scheduledExecutables".hashCode();
        intValue5 = "tick".hashCode();
        intValue4 = "preRenderErrors".hashCode();
        intValue3 = "render".hashCode();
        intValue2 = "display".hashCode();
    }

    public String getNameOfLastSection() {
        Profiler a;
        if (a.timestampList.size() == 0) {
            return "[UNKNOWN]";
        }
        Profiler profiler = a;
        return (String)profiler.timestampList.get(profiler.timestampList.size() - 1);
    }

    /*
     * WARNING - void declaration
     */
    public List getProfilingData(String a) {
        Profiler a2;
        Profiler profiler = a2;
        profiler.flag = profiler.flag2;
        if (!profiler.flag) {
            Profiler$Result[] profiler$ResultArray = new Profiler$Result[1];
            profiler$ResultArray[0] = new Profiler$Result("root", 0.0, 0.0);
            return new ArrayList<Profiler$Result>(Arrays.asList(profiler$ResultArray));
        }
        if (!a2.profilingEnabled) {
            return null;
        }
        long a3 = a2.profilingMap.containsKey("root") ? (Long)a2.profilingMap.get("root") : 0L;
        long a4 = a2.profilingMap.containsKey(a) ? (Long)a2.profilingMap.get(a) : -1L;
        ArrayList a5 = Lists.newArrayList();
        if (a.length() > 0) {
            a = new StringBuilder().insert(0, a).append(".").toString();
        }
        long a6 = 0L;
        for (Object a7 : a2.profilingMap.keySet()) {
            if (((String)a7).length() <= a.length() || !((String)a7).startsWith(a)) continue;
            if (((String)a7).indexOf(".", a.length() + 1) >= 0) continue;
            a6 += ((Long)a2.profilingMap.get(a7)).longValue();
        }
        float a8 = a6;
        if (a6 < a4) {
            a6 = a4;
        }
        if (a3 < a6) {
            a3 = a6;
        }
        for (Object a9 : a2.profilingMap.keySet()) {
            void a10;
            String a11 = (String)a9;
            if (a11.length() <= a.length() || !a11.startsWith(a)) continue;
            if (a11.indexOf(".", a.length() + 1) >= 0) continue;
            long a12 = (Long)a2.profilingMap.get(a11);
            double a13 = (double)a12 * 100.0 / (double)a6;
            double a14 = (double)a12 * 100.0 / (double)a3;
            String string = a11.substring(a.length());
            a5.add(new Profiler$Result((String)a10, a13, a14));
        }
        Iterator iterator = a2.profilingMap.keySet().iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            Object a9;
            a9 = iterator.next();
            Profiler profiler2 = a2;
            Object k = a9;
            profiler2.profilingMap.put(k, (Long)profiler2.profilingMap.get(k) * 950L / 1000L);
            iterator2 = iterator;
        }
        if ((float)a6 > a8) {
            a5.add(new Profiler$Result("unspecified", (double)((float)a6 - a8) * 100.0 / (double)a6, (double)((float)a6 - a8) * 100.0 / (double)a3));
        }
        ArrayList arrayList = a5;
        Collections.sort(arrayList);
        arrayList.add(0, new Profiler$Result(a, 100.0, (double)a6 * 100.0 / (double)a3));
        return a5;
    }

    public void endSection() {
        Profiler a;
        Profiler profiler = a;
        profiler.profilingMap.clear();
        a.text2 = "";
        profiler.timestampList.clear();
        a.flag = a.flag2;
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

