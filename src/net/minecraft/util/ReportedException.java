/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.crash.CrashReport;

public class ReportedException
extends RuntimeException {
    private final CrashReport theReportedExceptionCrashReport;

    public CrashReport getCrashReport() {
        ReportedException a;
        return a.theReportedExceptionCrashReport;
    }

    public ReportedException(CrashReport crashReport) {
        ReportedException a;
        a.theReportedExceptionCrashReport = crashReport;
    }

    @Override
    public Throwable getCause() {
        ReportedException a;
        return a.theReportedExceptionCrashReport.getCrashCause();
    }

    @Override
    public String getMessage() {
        ReportedException a;
        return a.theReportedExceptionCrashReport.getWittyComment();
    }

    public static String method1911(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 5;
        int cfr_ignored_0 = 5 << 4 ^ 1 << 1;
        int n5 = (2 ^ 5) << 4 ^ 3 << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}

