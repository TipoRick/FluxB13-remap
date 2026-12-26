/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.BroadcastController$BroadcastState;

public class BroadcastController$3 {
    public static final int[] field_177773_a = new int[BroadcastController$BroadcastState.values().length];

    static {
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.FindingIngestServer.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.Stopping.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.ReadyToBroadcast.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.IngestTesting.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.LoggingIn.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.LoggedIn.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.Authenticated.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.Uninitialized.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.Starting.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.Initialized.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.ReceivedIngestServers.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BroadcastController$3.field_177773_a[BroadcastController$BroadcastState.Authenticating.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

