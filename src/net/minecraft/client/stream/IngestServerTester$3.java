/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.broadcast.StatType
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.IngestServerTester$IngestTestState;
import tv.twitch.broadcast.StatType;

public class IngestServerTester$3 {
    public static final int[] field_176003_a = new int[IngestServerTester$IngestTestState.values().length];
    public static final int[] field_176002_b;

    static {
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.Uninitalized.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.Failed.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.DoneTestingServer.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.TestingServer.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.Cancelling.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.Cancelled.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.Starting.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.ConnectingToServer.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176003_a[IngestServerTester$IngestTestState.Finished.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_176002_b = new int[StatType.values().length];
        try {
            IngestServerTester$3.field_176002_b[StatType.TTV_ST_RTMPSTATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IngestServerTester$3.field_176002_b[StatType.TTV_ST_RTMPDATASENT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

