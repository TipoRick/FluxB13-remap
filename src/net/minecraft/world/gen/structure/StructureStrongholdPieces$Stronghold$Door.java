/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

public final class StructureStrongholdPieces$Stronghold$Door
extends Enum {
    public static final /* enum */ StructureStrongholdPieces$Stronghold$Door OPENING;
    public static final /* enum */ StructureStrongholdPieces$Stronghold$Door WOOD_DOOR;
    public static final /* enum */ StructureStrongholdPieces$Stronghold$Door GRATES;
    public static final /* enum */ StructureStrongholdPieces$Stronghold$Door IRON_DOOR;
    private static final StructureStrongholdPieces$Stronghold$Door[] $VALUES;

    public static StructureStrongholdPieces$Stronghold$Door valueOf(String a) {
        return Enum.valueOf(StructureStrongholdPieces$Stronghold$Door.class, a);
    }

    public static StructureStrongholdPieces$Stronghold$Door[] values() {
        return (StructureStrongholdPieces$Stronghold$Door[])$VALUES.clone();
    }

    static {
        GRATES = new StructureStrongholdPieces$Stronghold$Door("OPENING", 0);
        WOOD_DOOR = new StructureStrongholdPieces$Stronghold$Door("WOOD_DOOR", 1);
        IRON_DOOR = new StructureStrongholdPieces$Stronghold$Door("GRATES", 2);
        OPENING = new StructureStrongholdPieces$Stronghold$Door("IRON_DOOR", 3);
        StructureStrongholdPieces$Stronghold$Door[] structureStrongholdPieces$Stronghold$DoorArray = new StructureStrongholdPieces$Stronghold$Door[4];
        structureStrongholdPieces$Stronghold$DoorArray[0] = GRATES;
        structureStrongholdPieces$Stronghold$DoorArray[1] = WOOD_DOOR;
        structureStrongholdPieces$Stronghold$DoorArray[2] = IRON_DOOR;
        structureStrongholdPieces$Stronghold$DoorArray[3] = OPENING;
        $VALUES = structureStrongholdPieces$Stronghold$DoorArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StructureStrongholdPieces$Stronghold$Door() {
        void var2_-1;
        void var1_-1;
        StructureStrongholdPieces$Stronghold$Door a;
    }
}

