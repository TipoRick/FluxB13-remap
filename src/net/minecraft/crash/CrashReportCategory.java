/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.crash;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.Callable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory$1;
import net.minecraft.crash.CrashReportCategory$2;
import net.minecraft.crash.CrashReportCategory$3;
import net.minecraft.crash.CrashReportCategory$6;
import net.minecraft.crash.CrashReportCategory$7;
import net.minecraft.crash.CrashReportCategory$Entry;
import net.minecraft.util.BlockPos;

public class CrashReportCategory {
    private StackTraceElement[] stackTrace;
    private final List children = Lists.newArrayList();
    private final String name;
    private final CrashReport crashReport;

    /*
     * WARNING - void declaration
     */
    public static void addBlockInfo(CrashReportCategory crashReportCategory, BlockPos blockPos, IBlockState iBlockState) {
        void a;
        void a2;
        CrashReportCategory a3;
        CrashReportCategory crashReportCategory2 = a3;
        crashReportCategory2.addCrashSectionCallable("Block", new CrashReportCategory$6((IBlockState)a2));
        crashReportCategory2.addCrashSectionCallable("Block location", new CrashReportCategory$7((BlockPos)a));
    }

    /*
     * WARNING - void declaration
     */
    public static void addBlockInfo(CrashReportCategory a, BlockPos a2, Block a3, int a4) {
        void a5;
        int n = Block.getIdFromBlock(a3);
        CrashReportCategory crashReportCategory = a;
        a.addCrashSectionCallable("Block type", new CrashReportCategory$1((int)a5, a3));
        crashReportCategory.addCrashSectionCallable("Block data value", new CrashReportCategory$2(a4));
        crashReportCategory.addCrashSectionCallable("Block location", new CrashReportCategory$3(a2));
    }

    /*
     * WARNING - void declaration
     */
    public CrashReportCategory(CrashReport crashReport, String string) {
        void a;
        void a2;
        CrashReportCategory a3;
        a3.stackTrace = new StackTraceElement[0];
        CrashReportCategory crashReportCategory = a3;
        crashReportCategory.crashReport = a2;
        crashReportCategory.name = a;
    }

    public int getPrunedStackTrace(int a) {
        CrashReportCategory a2;
        StackTraceElement[] a3 = Thread.currentThread().getStackTrace();
        if (a3.length <= 0) {
            return 0;
        }
        a2.stackTrace = new StackTraceElement[a3.length - 3 - a];
        System.arraycopy(a3, 3 + a, a2.stackTrace, 0, a2.stackTrace.length);
        return a2.stackTrace.length;
    }

    public void addCrashSectionThrowable(String a, Throwable a2) {
        CrashReportCategory a3;
        a3.addCrashSection(a, a2);
    }

    public static String method2298(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ 1;
        int cfr_ignored_0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public static String getCoordinateInfo(double a, double a2, double a3) {
        Object[] objectArray = new Object[4];
        objectArray[0] = a;
        objectArray[1] = a2;
        objectArray[2] = a3;
        objectArray[3] = CrashReportCategory.getCoordinateInfo(new BlockPos(a, a2, a3));
        return String.format("%.2f,%.2f,%.2f - %s", objectArray);
    }

    public void appendToStringBuilder(StringBuilder a) {
        CrashReportCategory a2;
        a.append("-- ").append(a2.name).append(" --\n");
        a.append("Details:");
        StackTraceElement[] stackTraceElementArray = a2.children.iterator();
        StackTraceElement[] stackTraceElementArray2 = stackTraceElementArray;
        while (stackTraceElementArray2.hasNext()) {
            CrashReportCategory$Entry a3 = (CrashReportCategory$Entry)stackTraceElementArray.next();
            stackTraceElementArray2 = stackTraceElementArray;
            a.append("\n\t");
            a.append(a3.getKey());
            a.append(": ");
            a.append(a3.getValue());
        }
        if (a2.stackTrace != null && a2.stackTrace.length > 0) {
            int n;
            a.append("\nStacktrace:");
            stackTraceElementArray = a2.stackTrace;
            int n2 = stackTraceElementArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                StackTraceElement a4 = stackTraceElementArray[n];
                a.append("\n\tat ");
                a.append(a4.toString());
                n3 = ++n;
            }
        }
    }

    public static String getCoordinateInfo(BlockPos a) {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        StringBuilder stringBuilder3;
        BlockPos blockPos = a;
        int a10 = blockPos.getY();
        int a11 = blockPos.getX();
        int a12 = blockPos.getZ();
        StringBuilder a13 = new StringBuilder();
        try {
            Object[] objectArray = new Object[3];
            objectArray[0] = a10;
            objectArray[1] = a11;
            objectArray[2] = a12;
            a13.append(String.format("World: (%d,%d,%d)", objectArray));
            stringBuilder3 = a13;
        }
        catch (Throwable a14) {
            StringBuilder stringBuilder4 = a13;
            stringBuilder3 = stringBuilder4;
            stringBuilder4.append("(Error finding world loc)");
        }
        stringBuilder3.append(", ");
        try {
            int a15 = a10 >> 4;
            a9 = a12 >> 4;
            a8 = a10 & 0xF;
            a7 = a11 >> 4;
            a6 = a12 & 0xF;
            a5 = a15 << 4;
            a4 = a9 << 4;
            a3 = (a15 + 1 << 4) - 1;
            a2 = (a9 + 1 << 4) - 1;
            Object[] objectArray = new Object[9];
            objectArray[0] = a8;
            objectArray[1] = a7;
            objectArray[2] = a6;
            objectArray[3] = a15;
            objectArray[4] = a9;
            objectArray[5] = a5;
            objectArray[6] = a4;
            objectArray[7] = a3;
            objectArray[8] = a2;
            a13.append(String.format("Chunk: (at %d,%d,%d in %d,%d; contains blocks %d,0,%d to %d,255,%d)", objectArray));
            stringBuilder2 = a13;
        }
        catch (Throwable a16) {
            StringBuilder stringBuilder5 = a13;
            stringBuilder2 = stringBuilder5;
            stringBuilder5.append("(Error finding chunk loc)");
        }
        stringBuilder2.append(", ");
        try {
            int a17 = a10 >> 9;
            a9 = a12 >> 9;
            a8 = a17 << 5;
            a7 = a9 << 5;
            a6 = (a17 + 1 << 5) - 1;
            a5 = (a9 + 1 << 5) - 1;
            a4 = a17 << 9;
            a3 = a9 << 9;
            a2 = (a17 + 1 << 9) - 1;
            int a18 = (a9 + 1 << 9) - 1;
            Object[] objectArray = new Object[10];
            objectArray[0] = a17;
            objectArray[1] = a9;
            objectArray[2] = a8;
            objectArray[3] = a7;
            objectArray[4] = a6;
            objectArray[5] = a5;
            objectArray[6] = a4;
            objectArray[7] = a3;
            objectArray[8] = a2;
            objectArray[9] = a18;
            a13.append(String.format("Region: (%d,%d; contains chunks %d,%d to %d,%d, blocks %d,0,%d to %d,255,%d)", objectArray));
            stringBuilder = a13;
        }
        catch (Throwable a19) {
            StringBuilder stringBuilder6 = a13;
            stringBuilder = stringBuilder6;
            stringBuilder6.append("(Error finding world loc)");
        }
        return stringBuilder.toString();
    }

    public void addCrashSectionCallable(String a, Callable a2) {
        CrashReportCategory a3;
        try {
            a3.addCrashSection(a, a2.call());
            return;
        }
        catch (Throwable a4) {
            a3.addCrashSectionThrowable(a, a4);
            return;
        }
    }

    public StackTraceElement[] getStackTrace() {
        CrashReportCategory a;
        return a.stackTrace;
    }

    public void trimStackTraceEntriesFromBottom(int a) {
        CrashReportCategory a2;
        StackTraceElement[] a3 = new StackTraceElement[a2.stackTrace.length - a];
        System.arraycopy(a2.stackTrace, 0, a3, 0, a3.length);
        a2.stackTrace = a3;
    }

    public void addCrashSection(String a, Object a2) {
        CrashReportCategory a3;
        a3.children.add(new CrashReportCategory$Entry(a, a2));
    }

    public boolean firstTwoElementsOfStackTraceMatch(StackTraceElement a, StackTraceElement a2) {
        CrashReportCategory a3;
        if (a3.stackTrace.length != 0 && a != null) {
            StackTraceElement a4 = a3.stackTrace[0];
            if (a4.isNativeMethod() == a.isNativeMethod() && a4.getClassName().equals(a.getClassName()) && a4.getFileName().equals(a.getFileName()) && a4.getMethodName().equals(a.getMethodName())) {
                CrashReportCategory crashReportCategory;
                boolean bl;
                if (a2 != null) {
                    bl = true;
                    crashReportCategory = a3;
                } else {
                    bl = false;
                    crashReportCategory = a3;
                }
                if (bl != crashReportCategory.stackTrace.length > 1) {
                    return false;
                }
                if (a2 != null) {
                    if (!a3.stackTrace[1].equals(a2)) {
                        return false;
                    }
                }
                a3.stackTrace[0] = a;
                return true;
            }
            return false;
        }
        return false;
    }
}

