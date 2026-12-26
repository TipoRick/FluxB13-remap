/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.broadcast.IStatCallbacks
 *  tv.twitch.broadcast.RTMPState
 *  tv.twitch.broadcast.StatType
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.IngestServerTester;
import tv.twitch.broadcast.IStatCallbacks;
import tv.twitch.broadcast.RTMPState;
import tv.twitch.broadcast.StatType;

public class IngestServerTester$2
implements IStatCallbacks {
    public final IngestServerTester field_176001_a;

    /*
     * Enabled aggressive block sorting
     */
    public void statCallback(StatType a, long a2) {
        switch (a) {
            case TTV_ST_RTMPSTATE: {
                a.field_176001_a.field_153051_i = RTMPState.lookupValue((int)((int)a2));
                return;
            }
            case TTV_ST_RTMPDATASENT: {
                a.field_176001_a.field_153064_v = a2;
                return;
            }
        }
    }

    public IngestServerTester$2(IngestServerTester a) {
        IngestServerTester$2 a2;
        a2.field_176001_a = a;
    }
}

