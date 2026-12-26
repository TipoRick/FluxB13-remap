/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

public final class IngestServerTester$IngestTestState
extends Enum {
    public static final /* enum */ IngestServerTester$IngestTestState Uninitalized;
    public static final /* enum */ IngestServerTester$IngestTestState Starting;
    public static final /* enum */ IngestServerTester$IngestTestState ConnectingToServer;
    public static final /* enum */ IngestServerTester$IngestTestState TestingServer;
    public static final /* enum */ IngestServerTester$IngestTestState DoneTestingServer;
    public static final /* enum */ IngestServerTester$IngestTestState Finished;
    private static final IngestServerTester$IngestTestState[] $VALUES;
    public static final /* enum */ IngestServerTester$IngestTestState Cancelling;
    public static final /* enum */ IngestServerTester$IngestTestState Cancelled;
    public static final /* enum */ IngestServerTester$IngestTestState Failed;

    public static IngestServerTester$IngestTestState[] values() {
        return (IngestServerTester$IngestTestState[])$VALUES.clone();
    }

    public static IngestServerTester$IngestTestState valueOf(String a) {
        return Enum.valueOf(IngestServerTester$IngestTestState.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IngestServerTester$IngestTestState() {
        void var2_-1;
        void var1_-1;
        IngestServerTester$IngestTestState a;
    }

    static {
        Cancelled = new IngestServerTester$IngestTestState("Uninitalized", 0);
        Uninitalized = new IngestServerTester$IngestTestState("Starting", 1);
        DoneTestingServer = new IngestServerTester$IngestTestState("ConnectingToServer", 2);
        TestingServer = new IngestServerTester$IngestTestState("TestingServer", 3);
        Failed = new IngestServerTester$IngestTestState("DoneTestingServer", 4);
        Starting = new IngestServerTester$IngestTestState("Finished", 5);
        Cancelling = new IngestServerTester$IngestTestState("Cancelling", 6);
        ConnectingToServer = new IngestServerTester$IngestTestState("Cancelled", 7);
        Finished = new IngestServerTester$IngestTestState("Failed", 8);
        IngestServerTester$IngestTestState[] ingestServerTester$IngestTestStateArray = new IngestServerTester$IngestTestState[9];
        ingestServerTester$IngestTestStateArray[0] = Cancelled;
        ingestServerTester$IngestTestStateArray[1] = Uninitalized;
        ingestServerTester$IngestTestStateArray[2] = DoneTestingServer;
        ingestServerTester$IngestTestStateArray[3] = TestingServer;
        ingestServerTester$IngestTestStateArray[4] = Failed;
        ingestServerTester$IngestTestStateArray[5] = Starting;
        ingestServerTester$IngestTestStateArray[6] = Cancelling;
        ingestServerTester$IngestTestStateArray[7] = ConnectingToServer;
        ingestServerTester$IngestTestStateArray[8] = Finished;
        $VALUES = ingestServerTester$IngestTestStateArray;
    }
}

