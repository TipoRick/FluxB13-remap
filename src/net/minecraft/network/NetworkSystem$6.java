/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import java.util.concurrent.Callable;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.NetworkSystem;

public class NetworkSystem$6
implements Callable {
    public final NetworkManager field_151284_a;
    public final NetworkSystem field_180228_c;

    /*
     * WARNING - void declaration
     */
    public NetworkSystem$6(NetworkSystem networkSystem, NetworkManager networkManager) {
        NetworkSystem$6 a;
        void a2;
        a.field_180228_c = a2;
        a.field_151284_a = networkManager;
    }

    public String call() throws Exception {
        NetworkSystem$6 a;
        return ((Object)((Object)a.field_151284_a)).toString();
    }
}

