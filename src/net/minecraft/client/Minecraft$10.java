/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold$Door;

public class Minecraft$10 {
    public static final int[] field_183016_a;
    public static final int[] field_183017_b;

    static {
        field_183017_b = new int[StructureStrongholdPieces$Stronghold$Door.values().length];
        try {
            Minecraft$10.field_183017_b[StructureStrongholdPieces$Stronghold$Door.GRATES.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Minecraft$10.field_183017_b[StructureStrongholdPieces$Stronghold$Door.WOOD_DOOR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Minecraft$10.field_183017_b[StructureStrongholdPieces$Stronghold$Door.IRON_DOOR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Minecraft$10.field_183017_b[StructureStrongholdPieces$Stronghold$Door.OPENING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_183016_a = new int[EnumFacing.values().length];
        try {
            Minecraft$10.field_183016_a[EnumFacing.NORTH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Minecraft$10.field_183016_a[EnumFacing.UP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Minecraft$10.field_183016_a[EnumFacing.EAST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Minecraft$10.field_183016_a[EnumFacing.WEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

