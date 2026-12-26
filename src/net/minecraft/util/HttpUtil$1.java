/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.io.File;
import java.net.Proxy;
import java.util.Map;
import net.minecraft.util.IProgressUpdate;

public final class HttpUtil$1
implements Runnable {
    public final String field_151197_b;
    public final IProgressUpdate field_151199_a;
    public final Map field_151195_d;
    public final File field_151196_e;
    public final int field_151194_g;
    public final Proxy field_151198_c;

    /*
     * Exception decompiling
     */
    @Override
    public void run() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 11[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public HttpUtil$1(IProgressUpdate iProgressUpdate, String string, Proxy proxy, Map map, File file, int n) {
        HttpUtil$1 a;
        HttpUtil$1 httpUtil$1 = a;
        HttpUtil$1 httpUtil$12 = a;
        httpUtil$12.field_151199_a = iProgressUpdate;
        httpUtil$12.field_151197_b = string;
        httpUtil$1.field_151198_c = proxy;
        httpUtil$1.field_151195_d = map;
        a.field_151196_e = file;
        a.field_151194_g = n;
    }
}

