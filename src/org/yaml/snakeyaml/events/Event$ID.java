/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

public final class Event$ID
extends Enum {
    private static final Event$ID[] $VALUES;
    public static final /* enum */ Event$ID Alias;
    public static final /* enum */ Event$ID DocumentEnd;
    public static final /* enum */ Event$ID DocumentStart;
    public static final /* enum */ Event$ID MappingEnd;
    public static final /* enum */ Event$ID MappingStart;
    public static final /* enum */ Event$ID Scalar;
    public static final /* enum */ Event$ID SequenceEnd;
    public static final /* enum */ Event$ID SequenceStart;
    public static final /* enum */ Event$ID StreamEnd;
    public static final /* enum */ Event$ID StreamStart;

    public static Event$ID[] values() {
        return (Event$ID[])$VALUES.clone();
    }

    public static Event$ID valueOf(String a) {
        return Enum.valueOf(Event$ID.class, a);
    }

    static {
        Alias = new Event$ID("Alias", 0);
        Scalar = new Event$ID("DocumentEnd", 1);
        StreamEnd = new Event$ID("DocumentStart", 2);
        SequenceEnd = new Event$ID("MappingEnd", 3);
        StreamStart = new Event$ID("MappingStart", 4);
        SequenceStart = new Event$ID("Scalar", 5);
        MappingStart = new Event$ID("SequenceEnd", 6);
        MappingEnd = new Event$ID("SequenceStart", 7);
        DocumentEnd = new Event$ID("StreamEnd", 8);
        DocumentStart = new Event$ID("StreamStart", 9);
        Event$ID[] event$IDArray = new Event$ID[10];
        event$IDArray[0] = Alias;
        event$IDArray[1] = Scalar;
        event$IDArray[2] = StreamEnd;
        event$IDArray[3] = SequenceEnd;
        event$IDArray[4] = StreamStart;
        event$IDArray[5] = SequenceStart;
        event$IDArray[6] = MappingStart;
        event$IDArray[7] = MappingEnd;
        event$IDArray[8] = DocumentEnd;
        event$IDArray[9] = DocumentStart;
        $VALUES = event$IDArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Event$ID() {
        void var2_-1;
        void var1_-1;
        Event$ID a;
    }
}

