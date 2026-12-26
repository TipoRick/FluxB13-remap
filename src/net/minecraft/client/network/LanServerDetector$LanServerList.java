/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.network;

import com.google.common.collect.Lists;
import java.net.InetAddress;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.multiplayer.ThreadLanServerPing;
import net.minecraft.client.network.LanServerDetector$LanServer;

public class LanServerDetector$LanServerList {
    private List listOfLanServers;
    public boolean wasUpdated = false;

    public synchronized void func_77551_a(String a, InetAddress a2) {
        String string = a;
        String a3 = ThreadLanServerPing.getAdFromPingResponse(string);
        String a4 = ThreadLanServerPing.getMotdFromPingResponse(string);
        if (a4 != null) {
            boolean bl;
            LanServerDetector$LanServerList a5;
            block3: {
                a4 = new StringBuilder().insert(0, a2.getHostAddress()).append(":").append(a4).toString();
                boolean a6 = false;
                for (LanServerDetector$LanServer a7 : a5.listOfLanServers) {
                    if (!a7.getServerMotd().equals(a4)) continue;
                    a7.updateLastSeen();
                    bl = a6 = true;
                    break block3;
                }
                bl = a6;
            }
            if (!bl) {
                a5.listOfLanServers.add(new LanServerDetector$LanServer(a3, a4));
                a5.wasUpdated = true;
            }
        }
    }

    public synchronized List getLanServers() {
        LanServerDetector$LanServerList a;
        return Collections.unmodifiableList(a.listOfLanServers);
    }

    public void setWasNotUpdated() {
        LanServerDetector$LanServerList a;
        ((Object)a)();
        a.listOfLanServers = Lists.newArrayList();
    }

    public synchronized boolean getWasUpdated() {
        LanServerDetector$LanServerList a;
        return a.wasUpdated;
    }
}

