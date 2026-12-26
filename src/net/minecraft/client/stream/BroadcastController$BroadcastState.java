/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

public final class BroadcastController$BroadcastState
extends Enum {
    private static final BroadcastController$BroadcastState[] $VALUES;
    public static final /* enum */ BroadcastController$BroadcastState Uninitialized;
    public static final /* enum */ BroadcastController$BroadcastState Initialized;
    public static final /* enum */ BroadcastController$BroadcastState Authenticating;
    public static final /* enum */ BroadcastController$BroadcastState Authenticated;
    public static final /* enum */ BroadcastController$BroadcastState LoggingIn;
    public static final /* enum */ BroadcastController$BroadcastState LoggedIn;
    public static final /* enum */ BroadcastController$BroadcastState FindingIngestServer;
    public static final /* enum */ BroadcastController$BroadcastState ReceivedIngestServers;
    public static final /* enum */ BroadcastController$BroadcastState ReadyToBroadcast;
    public static final /* enum */ BroadcastController$BroadcastState Starting;
    public static final /* enum */ BroadcastController$BroadcastState Broadcasting;
    public static final /* enum */ BroadcastController$BroadcastState Stopping;
    public static final /* enum */ BroadcastController$BroadcastState Paused;
    public static final /* enum */ BroadcastController$BroadcastState IngestTesting;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BroadcastController$BroadcastState() {
        void var2_-1;
        void var1_-1;
        BroadcastController$BroadcastState a;
    }

    public static BroadcastController$BroadcastState valueOf(String a) {
        return Enum.valueOf(BroadcastController$BroadcastState.class, a);
    }

    public static BroadcastController$BroadcastState[] values() {
        return (BroadcastController$BroadcastState[])$VALUES.clone();
    }

    static {
        Starting = new BroadcastController$BroadcastState("Uninitialized", 0);
        Uninitialized = new BroadcastController$BroadcastState("Initialized", 1);
        Authenticated = new BroadcastController$BroadcastState("Authenticating", 2);
        FindingIngestServer = new BroadcastController$BroadcastState("Authenticated", 3);
        Paused = new BroadcastController$BroadcastState("LoggingIn", 4);
        Stopping = new BroadcastController$BroadcastState("LoggedIn", 5);
        LoggedIn = new BroadcastController$BroadcastState("FindingIngestServer", 6);
        ReadyToBroadcast = new BroadcastController$BroadcastState("ReceivedIngestServers", 7);
        Broadcasting = new BroadcastController$BroadcastState("ReadyToBroadcast", 8);
        IngestTesting = new BroadcastController$BroadcastState("Starting", 9);
        Authenticating = new BroadcastController$BroadcastState("Broadcasting", 10);
        LoggingIn = new BroadcastController$BroadcastState("Stopping", 11);
        ReceivedIngestServers = new BroadcastController$BroadcastState("Paused", 12);
        Initialized = new BroadcastController$BroadcastState("IngestTesting", 13);
        BroadcastController$BroadcastState[] broadcastController$BroadcastStateArray = new BroadcastController$BroadcastState[14];
        broadcastController$BroadcastStateArray[0] = Starting;
        broadcastController$BroadcastStateArray[1] = Uninitialized;
        broadcastController$BroadcastStateArray[2] = Authenticated;
        broadcastController$BroadcastStateArray[3] = FindingIngestServer;
        broadcastController$BroadcastStateArray[4] = Paused;
        broadcastController$BroadcastStateArray[5] = Stopping;
        broadcastController$BroadcastStateArray[6] = LoggedIn;
        broadcastController$BroadcastStateArray[7] = ReadyToBroadcast;
        broadcastController$BroadcastStateArray[8] = Broadcasting;
        broadcastController$BroadcastStateArray[9] = IngestTesting;
        broadcastController$BroadcastStateArray[10] = Authenticating;
        broadcastController$BroadcastStateArray[11] = LoggingIn;
        broadcastController$BroadcastStateArray[12] = ReceivedIngestServers;
        broadcastController$BroadcastStateArray[13] = Initialized;
        $VALUES = broadcastController$BroadcastStateArray;
    }
}

