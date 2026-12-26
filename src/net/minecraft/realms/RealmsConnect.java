/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.realms;

import net.minecraft.network.NetworkManager;
import net.minecraft.realms.Realms;
import net.minecraft.realms.RealmsConnect$1;
import net.minecraft.realms.RealmsScreen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RealmsConnect {
    private static final Logger LOGGER = LogManager.getLogger();
    private volatile boolean aborted;
    private NetworkManager connection;
    private final RealmsScreen onlineScreen;

    public static RealmsScreen access$200(RealmsConnect a) {
        return a.onlineScreen;
    }

    public RealmsConnect(RealmsScreen realmsScreen) {
        RealmsConnect a;
        RealmsConnect realmsConnect = a;
        realmsConnect.aborted = false;
        realmsConnect.onlineScreen = realmsScreen;
    }

    public void abort() {
        a.aborted = true;
    }

    public static Logger access$300() {
        return LOGGER;
    }

    public void tick() {
        RealmsConnect a;
        if (a.connection != null) {
            if (a.connection.getIsencrypted()) {
                a.connection.disableAutoRead();
                return;
            }
            a.connection.processReceivedPackets();
        }
    }

    public static NetworkManager access$100(RealmsConnect a) {
        return a.connection;
    }

    public void connect(String a, int a2) {
        RealmsConnect a3;
        Realms.setConnectedToRealms(true);
        new RealmsConnect$1(a3, "Realms-connect-task", a, a2).start();
    }

    public static boolean access$000(RealmsConnect a) {
        return a.aborted;
    }

    public static NetworkManager access$102(RealmsConnect a, NetworkManager a2) {
        a.connection = a2;
        return a.connection;
    }
}

