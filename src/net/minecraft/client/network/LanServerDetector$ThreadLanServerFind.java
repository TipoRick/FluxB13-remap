/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.network;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import net.minecraft.client.network.LanServerDetector;
import net.minecraft.client.network.LanServerDetector$LanServerList;

public class LanServerDetector$ThreadLanServerFind
extends Thread {
    private final MulticastSocket socket;
    private final LanServerDetector$LanServerList localServerList;
    private final InetAddress broadcastAddress;

    public LanServerDetector$ThreadLanServerFind(LanServerDetector$LanServerList a) throws IOException {
        super("LanServerDetector #" + LanServerDetector.access$000().incrementAndGet());
        LanServerDetector$ThreadLanServerFind a2;
        a2.localServerList = a;
        a2.setDaemon(true);
        LanServerDetector$ThreadLanServerFind lanServerDetector$ThreadLanServerFind = a2;
        a2.socket = new MulticastSocket(4445);
        a2.broadcastAddress = InetAddress.getByName("224.0.2.60");
        a2.socket.setSoTimeout(5000);
        a2.socket.joinGroup(a2.broadcastAddress);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void run() {
        a = new byte[1024];
        v0 = a;
        while (!v0.isInterrupted()) {
            a = new DatagramPacket(a, a.length);
            try {
                a.socket.receive(a);
            }
            catch (SocketTimeoutException a) {
                v0 = a;
                continue;
            }
            catch (IOException a) {
                LanServerDetector.access$100().error("Couldn't ping server", (Throwable)a);
                v1 = a;
                ** GOTO lbl27
            }
            a = new String(a.getData(), a.getOffset(), a.getLength());
            LanServerDetector.access$100().debug(a.getAddress() + ": " + a);
            v2 = a;
            v0 = v2;
            v2.localServerList.func_77551_a(a, a.getAddress());
        }
        try {
            v1 = a;
lbl27:
            // 2 sources

            v1.socket.leaveGroup(a.broadcastAddress);
            v3 = a;
        }
        catch (IOException var2_3) {
            v3 = a;
        }
        v3.socket.close();
    }
}

