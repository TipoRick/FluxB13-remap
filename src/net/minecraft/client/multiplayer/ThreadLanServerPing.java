/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.multiplayer;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ThreadLanServerPing
extends Thread {
    private static final AtomicInteger field_148658_a = new AtomicInteger(0);
    private final String motd;
    private final DatagramSocket socket;
    private static final Logger logger = LogManager.getLogger();
    private boolean isStopping;
    private final String address;

    /*
     * WARNING - void declaration
     */
    public ThreadLanServerPing(String string, String string2) throws IOException {
        void a;
        void a2;
        ThreadLanServerPing a3;
        ThreadLanServerPing threadLanServerPing = a3;
        super("LanServerPinger #" + field_148658_a.incrementAndGet());
        threadLanServerPing.isStopping = true;
        threadLanServerPing.address = a2;
        a3.motd = a;
        a3.setDaemon(true);
        ThreadLanServerPing threadLanServerPing2 = a3;
        a3.socket = new DatagramSocket();
    }

    public static String getMotdFromPingResponse(String a) {
        int a2 = a.indexOf("[/MOTD]");
        if (a2 < 0) {
            return null;
        }
        if (a.indexOf("[/MOTD]", a2 + "[/MOTD]".length()) >= 0) {
            return null;
        }
        int a3 = a.indexOf("[AD]", a2 + "[/MOTD]".length());
        if (a3 < 0) {
            return null;
        }
        int a4 = a.indexOf("[/AD]", a3 + "[AD]".length());
        if (a4 < a3) {
            return null;
        }
        return a.substring(a3 + "[AD]".length(), a4);
    }

    public static String getPingResponse(String a, String a2) {
        return new StringBuilder().insert(0, "[MOTD]").append(a).append("[/MOTD][AD]").append(a2).append("[/AD]").toString();
    }

    @Override
    public void interrupt() {
        ThreadLanServerPing a;
        super.interrupt();
        a.isStopping = false;
    }

    public static String getAdFromPingResponse(String a) {
        int a2 = a.indexOf("[MOTD]");
        if (a2 < 0) {
            return "missing no";
        }
        int a3 = a.indexOf("[/MOTD]", a2 + "[MOTD]".length());
        if (a3 < a2) {
            return "missing no";
        }
        return a.substring(a2 + "[MOTD]".length(), a3);
    }

    @Override
    public void run() {
        ThreadLanServerPing a;
        ThreadLanServerPing threadLanServerPing = a;
        ThreadLanServerPing threadLanServerPing2 = threadLanServerPing;
        byte[] a2 = ThreadLanServerPing.getPingResponse(this.address, threadLanServerPing.motd).getBytes();
        while (!threadLanServerPing2.isInterrupted() && a.isStopping) {
            try {
                InetAddress a3 = InetAddress.getByName("224.0.2.60");
                DatagramPacket a4 = new DatagramPacket(a2, a2.length, a3, 4445);
                a.socket.send(a4);
            }
            catch (IOException a5) {
                logger.warn(new StringBuilder().insert(0, "LanServerPinger: ").append(a5.getMessage()).toString());
                return;
            }
            try {
                ThreadLanServerPing.sleep(1500L);
                threadLanServerPing2 = a;
            }
            catch (InterruptedException a5) {
                threadLanServerPing2 = a;
            }
        }
    }
}

