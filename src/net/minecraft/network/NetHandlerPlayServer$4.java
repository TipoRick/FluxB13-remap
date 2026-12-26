/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network;

import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.network.play.client.C0BPacketEntityAction$Action;
import net.minecraft.network.play.client.C16PacketClientStatus$EnumState;

public class NetHandlerPlayServer$4 {
    public static final int[] field_180224_a = new int[C16PacketClientStatus$EnumState.values().length];
    public static final int[] field_180222_b;
    public static final int[] field_180223_c;

    static {
        try {
            NetHandlerPlayServer$4.field_180224_a[C16PacketClientStatus$EnumState.PERFORM_RESPAWN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180224_a[C16PacketClientStatus$EnumState.REQUEST_STATS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180224_a[C16PacketClientStatus$EnumState.OPEN_INVENTORY_ACHIEVEMENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_180223_c = new int[C0BPacketEntityAction$Action.values().length];
        try {
            NetHandlerPlayServer$4.field_180223_c[C0BPacketEntityAction$Action.STOP_SNEAKING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180223_c[C0BPacketEntityAction$Action.START_SNEAKING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180223_c[C0BPacketEntityAction$Action.STOP_SPRINTING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180223_c[C0BPacketEntityAction$Action.START_SPRINTING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180223_c[C0BPacketEntityAction$Action.OPEN_INVENTORY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180223_c[C0BPacketEntityAction$Action.STOP_SLEEPING.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180223_c[C0BPacketEntityAction$Action.RIDING_JUMP.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_180222_b = new int[C07PacketPlayerDigging$Action.values().length];
        try {
            NetHandlerPlayServer$4.field_180222_b[C07PacketPlayerDigging$Action.DROP_ITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180222_b[C07PacketPlayerDigging$Action.STOP_DESTROY_BLOCK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180222_b[C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180222_b[C07PacketPlayerDigging$Action.DROP_ALL_ITEMS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180222_b[C07PacketPlayerDigging$Action.RELEASE_USE_ITEM.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerPlayServer$4.field_180222_b[C07PacketPlayerDigging$Action.START_DESTROY_BLOCK.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

