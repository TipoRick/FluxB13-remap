/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.network;

import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LanServerDetector {
    private static final Logger logger;
    private static final AtomicInteger field_148551_a;

    static {
        field_148551_a = new AtomicInteger(0);
        logger = LogManager.getLogger();
    }

    public static Logger access$100() {
        return logger;
    }

    public static AtomicInteger access$000() {
        return field_148551_a;
    }

    public LanServerDetector() {
        LanServerDetector a;
    }
}

