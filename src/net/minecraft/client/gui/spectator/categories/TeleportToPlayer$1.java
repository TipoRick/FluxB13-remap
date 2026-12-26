/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ComparisonChain
 */
package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.ComparisonChain;
import java.util.Comparator;
import net.minecraft.client.network.NetworkPlayerInfo;

public final class TeleportToPlayer$1
implements Comparator {
    public int compare(NetworkPlayerInfo a, NetworkPlayerInfo a2) {
        return ComparisonChain.start().compare((Comparable)a.getGameProfile().getId(), (Comparable)a2.getGameProfile().getId()).result();
    }

    public TeleportToPlayer$1() {
        TeleportToPlayer$1 a;
    }
}

