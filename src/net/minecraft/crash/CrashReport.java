/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.crash;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.client.Minecraft$7;
import net.minecraft.crash.CrashReport$1;
import net.minecraft.crash.CrashReport$2;
import net.minecraft.crash.CrashReport$3;
import net.minecraft.crash.CrashReport$4;
import net.minecraft.crash.CrashReport$5;
import net.minecraft.crash.CrashReport$6;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.yaml.snakeyaml.Yaml$EventIterable;
import today.flux.misc.Class1739;
import today.flux.utility.ReflectionUtil;

public class CrashReport {
    private final Throwable cause;
    private boolean field_85059_f;
    private StackTraceElement[] stacktrace;
    private final String description;
    private final CrashReportCategory theReportCategory;
    private final List crashReportSections;
    private boolean flag;
    private static final Logger logger = LogManager.getLogger();
    private File crashReportFile;

    private void populateEnvironment() {
        CrashReport a;
        CrashReport crashReport = a;
        crashReport.theReportCategory.addCrashSectionCallable("Minecraft Version", new CrashReport$1(a));
        crashReport.theReportCategory.addCrashSectionCallable("Operating System", new CrashReport$2(a));
        crashReport.theReportCategory.addCrashSectionCallable("CPU", new Minecraft$7(a));
        crashReport.theReportCategory.addCrashSectionCallable("Java Version", new CrashReport$3(a));
        crashReport.theReportCategory.addCrashSectionCallable("Java VM Version", new CrashReport$4(a));
        crashReport.theReportCategory.addCrashSectionCallable("Memory", new CrashReport$5(a));
        crashReport.theReportCategory.addCrashSectionCallable("JVM Flags", new CrashReport$6(a));
        crashReport.theReportCategory.addCrashSectionCallable("IntCache", new Yaml$EventIterable(a));
        if (ReflectionUtil.class70851.method311()) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a;
            objectArray[1] = a.theReportCategory;
            ReflectionUtil.method2666(ReflectionUtil.method2655(ReflectionUtil.class7088, new Object[0]), ReflectionUtil.class70851, objectArray);
        }
    }

    public CrashReportCategory getCategory() {
        CrashReport a;
        return a.theReportCategory;
    }

    /*
     * WARNING - void declaration
     */
    public String getDescription() {
        void a;
        CrashReport a2;
        if (!a2.flag) {
            a2.flag = true;
            Class1739.method1785(a2);
        }
        StringBuilder a3 = new StringBuilder();
        a3.append("---- Minecraft Crash Report ----\n");
        a3.append("// ");
        a3.append(CrashReport.getCauseStackTraceOrString());
        a3.append("\n\n");
        a3.append("Time: ");
        a3.append(new SimpleDateFormat().format(new Date()));
        a3.append("\n");
        a3.append("Description: ");
        a3.append(a2.description);
        a3.append("\n\n");
        a3.append(a2.getCompleteReport());
        a3.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");
        boolean bl = false;
        void v0 = a;
        while (true) {
            if (v0 >= 87) break;
            a3.append("-");
            v0 = ++a;
        }
        StringBuilder stringBuilder = a3;
        stringBuilder.append("\n\n");
        a2.getSectionsInStringBuilder(a3);
        return stringBuilder.toString();
    }

    private static String getCauseStackTraceOrString() {
        String[] stringArray = new String[34];
        stringArray[0] = "Who set us up the TNT?";
        stringArray[1] = "Everything's going to plan. No, really, that was supposed to happen.";
        stringArray[2] = "Uh... Did I do that?";
        stringArray[3] = "Oops.";
        stringArray[4] = "Why did you do that?";
        stringArray[5] = "I feel sad now :(";
        stringArray[6] = "My bad.";
        stringArray[7] = "I'm sorry, Dave.";
        stringArray[8] = "I let you down. Sorry :(";
        stringArray[9] = "On the bright side, I bought you a teddy bear!";
        stringArray[10] = "Daisy, daisy...";
        stringArray[11] = "Oh - I know what I did wrong!";
        stringArray[12] = "Hey, that tickles! Hehehe!";
        stringArray[13] = "I blame Dinnerbone.";
        stringArray[14] = "You should try our sister game, Minceraft!";
        stringArray[15] = "Don't be sad. I'll do better next time, I promise!";
        stringArray[16] = "Don't be sad, have a hug! <3";
        stringArray[17] = "I just don't know what went wrong :(";
        stringArray[18] = "Shall we play a game?";
        stringArray[19] = "Quite honestly, I wouldn't worry myself about that.";
        stringArray[20] = "I bet Cylons wouldn't have this problem.";
        stringArray[21] = "Sorry :(";
        stringArray[22] = "Surprise! Haha. Well, this is awkward.";
        stringArray[23] = "Would you like a cupcake?";
        stringArray[24] = "Hi. I'm Minecraft, and I'm a crashaholic.";
        stringArray[25] = "Ooh. Shiny.";
        stringArray[26] = "This doesn't make any sense!";
        stringArray[27] = "Why is it breaking :(";
        stringArray[28] = "Don't do that.";
        stringArray[29] = "Ouch. That hurt :(";
        stringArray[30] = "You're mean.";
        stringArray[31] = "This is a token for 1 free hug. Redeem at your nearest Mojangsta: [~~HUG~~]";
        stringArray[32] = "There are four lights!";
        stringArray[33] = "But it works on my machine.";
        String[] a = stringArray;
        try {
            return a[(int)(System.nanoTime() % (long)a.length)];
        }
        catch (Throwable a2) {
            return "Witty comment unavailable :(";
        }
    }

    public static CrashReport makeCrashReport(Throwable a, String a2) {
        if (a instanceof ReportedException) {
            CrashReport a3 = ((ReportedException)a).getCrashReport();
            return a3;
        }
        CrashReport a4 = new CrashReport(a2, a);
        return a4;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String getCompleteReport() {
        CrashReport a;
        StringWriter a2 = null;
        PrintWriter a3 = null;
        Throwable a4 = a.cause;
        if (a4.getMessage() == null) {
            Throwable throwable;
            if (a4 instanceof NullPointerException) {
                a4 = new NullPointerException(a.description);
                throwable = a4;
            } else if (a4 instanceof StackOverflowError) {
                a4 = new StackOverflowError(a.description);
                throwable = a4;
            } else {
                if (a4 instanceof OutOfMemoryError) {
                    a4 = new OutOfMemoryError(a.description);
                }
                throwable = a4;
            }
            ((Throwable)throwable).setStackTrace(a.cause.getStackTrace());
        }
        String a5 = a4.toString();
        try {
            a2 = new StringWriter();
            a3 = new PrintWriter(a2);
            a4.printStackTrace(a3);
            a5 = a2.toString();
        }
        catch (Throwable throwable) {
            IOUtils.closeQuietly((Writer)a2);
            IOUtils.closeQuietly(a3);
            throw throwable;
        }
        IOUtils.closeQuietly((Writer)a2);
        IOUtils.closeQuietly((Writer)a3);
        return a5;
    }

    public File getFile() {
        CrashReport a;
        return a.crashReportFile;
    }

    /*
     * Unable to fully structure code
     */
    public CrashReportCategory makeCategoryDepth(String a, int a) {
        block7: {
            block6: {
                a = new CrashReportCategory(a, a);
                if (!a.field_85059_f) ** GOTO lbl45
                a = a.getPrunedStackTrace(a);
                a = a.cause.getStackTrace();
                a = null;
                a = null;
                a = a.length - a;
                if (a < 0) {
                    System.out.println(new StringBuilder().insert(0, "Negative index in crash report handler (").append(a.length).append("/").append(a).append(")").toString());
                }
                if (a != null) {
                    if (0 <= a && a < a.length) {
                        a = a[a];
                        if (a.length + 1 - a < a.length) {
                            a = a[a.length + 1 - a];
                        }
                    }
                }
                a.field_85059_f = a.firstTwoElementsOfStackTraceMatch(a, a);
                if (a <= 0 || a.crashReportSections.isEmpty()) break block6;
                v0 = a;
                ((CrashReportCategory)v0.crashReportSections.get(v0.crashReportSections.size() - 1)).trimStackTraceEntriesFromBottom(a);
                v1 = a;
                break block7;
            }
            if (a == null || a.length < a) ** GOTO lbl-1000
            if (0 <= a && a < a.length) {
                a.stacktrace = new StackTraceElement[a];
                System.arraycopy(a, 0, a.stacktrace, 0, a.stacktrace.length);
                v1 = a;
            } else lbl-1000:
            // 2 sources

            {
                a.field_85059_f = false;
lbl45:
                // 2 sources

                v1 = a;
            }
        }
        v1.crashReportSections.add(a);
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public CrashReport(String string, Throwable throwable) {
        void a;
        void a2;
        CrashReport a3;
        CrashReport crashReport = a3;
        CrashReport crashReport2 = a3;
        a3.theReportCategory = new CrashReportCategory(a3, "System Details");
        crashReport2.crashReportSections = Lists.newArrayList();
        crashReport.field_85059_f = true;
        crashReport.stacktrace = new StackTraceElement[0];
        a3.flag = false;
        a3.description = a2;
        a3.cause = a;
        a3.populateEnvironment();
    }

    public String getWittyComment() {
        CrashReport a;
        return a.description;
    }

    /*
     * WARNING - void declaration
     */
    public boolean saveToFile(File a) {
        boolean bl;
        CrashReport a2;
        if (a2.crashReportFile != null) {
            return false;
        }
        if (a.getParentFile() != null) {
            a.getParentFile().mkdirs();
        }
        try {
            void a3;
            FileWriter fileWriter = new FileWriter(a);
            void v0 = a3;
            v0.write(a2.getDescription());
            v0.close();
            a2.crashReportFile = a;
            bl = true;
        }
        catch (Throwable a4) {
            logger.error(new StringBuilder().insert(0, "Could not save crash report to ").append(a).toString(), a4);
            return false;
        }
        return bl;
    }

    public Throwable getCrashCause() {
        CrashReport a;
        return a.cause;
    }

    public void getSectionsInStringBuilder(StringBuilder a) {
        StackTraceElement[] stackTraceElementArray;
        CrashReport a2;
        if ((a2.stacktrace == null || a2.stacktrace.length <= 0) && a2.crashReportSections.size() > 0) {
            a2.stacktrace = (StackTraceElement[])ArrayUtils.subarray((Object[])((CrashReportCategory)a2.crashReportSections.get(0)).getStackTrace(), (int)0, (int)1);
        }
        if (a2.stacktrace != null && a2.stacktrace.length > 0) {
            int n;
            a.append("-- Head --\n");
            a.append("Stacktrace:\n");
            stackTraceElementArray = a2.stacktrace;
            int n2 = stackTraceElementArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                StackTraceElement a3 = stackTraceElementArray[n];
                a.append("\t").append("at ").append(a3.toString());
                a.append("\n");
                n3 = ++n;
            }
            a.append("\n");
        }
        StackTraceElement[] stackTraceElementArray2 = stackTraceElementArray = a2.crashReportSections.iterator();
        while (stackTraceElementArray2.hasNext()) {
            Object a4 = stackTraceElementArray.next();
            ((CrashReportCategory)a4).appendToStringBuilder(a);
            stackTraceElementArray2 = stackTraceElementArray;
            a.append("\n\n");
        }
        a2.theReportCategory.appendToStringBuilder(a);
    }

    public CrashReportCategory makeCategory(String a) {
        CrashReport a2;
        return a2.makeCategoryDepth(a, 1);
    }
}

