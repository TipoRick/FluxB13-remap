/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.util;

import java.io.OutputStream;
import java.io.PrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggingPrintStream
extends PrintStream {
    private final String domain;
    private static final Logger LOGGER = LogManager.getLogger();

    @Override
    public void println(Object a) {
        LoggingPrintStream a2;
        a2.logString(String.valueOf(a));
    }

    @Override
    public void println(String a) {
        LoggingPrintStream a2;
        a2.logString(a);
    }

    /*
     * WARNING - void declaration
     */
    private void logString(String a) {
        LoggingPrintStream a2;
        void a3;
        StackTraceElement[] stackTraceElementArray = Thread.currentThread().getStackTrace();
        void v0 = a3;
        void a4 = v0[Math.min(3, ((void)v0).length)];
        Object[] objectArray = new Object[4];
        objectArray[0] = a2.domain;
        objectArray[1] = a4.getFileName();
        objectArray[2] = a4.getLineNumber();
        objectArray[3] = a;
        LOGGER.info("[{}]@.({}:{}): {}", objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public LoggingPrintStream(String string, OutputStream outputStream) {
        super((OutputStream)a);
        void a;
        LoggingPrintStream a2;
        a2.domain = string;
    }
}

