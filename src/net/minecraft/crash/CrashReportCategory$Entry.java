/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.crash;

public class CrashReportCategory$Entry {
    private final String key;
    private final String value;

    public String getKey() {
        CrashReportCategory$Entry a;
        return a.value;
    }

    public String getValue() {
        CrashReportCategory$Entry a;
        return a.key;
    }

    /*
     * WARNING - void declaration
     */
    public CrashReportCategory$Entry(String string, Object object) {
        void a;
        void a2;
        CrashReportCategory$Entry a3;
        a3.value = a2;
        if (object == null) {
            a3.key = "~~NULL~~";
            return;
        }
        if (a instanceof Throwable) {
            void a4;
            Throwable throwable = (Throwable)a;
            CrashReportCategory$Entry crashReportCategory$Entry = a3;
            crashReportCategory$Entry.key = "~~ERROR~~ " + a4.getClass().getSimpleName() + ": " + a4.getMessage();
            return;
        }
        a3.key = a.toString();
    }
}

