/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.world.gen.structure.StructureVillagePieces$PieceWeight;

public final class StructureStrongholdPieces$2
extends StructureVillagePieces$PieceWeight {
    public boolean canSpawnMoreStructuresOfType(int a) {
        StructureStrongholdPieces$2 a2;
        if (super.canSpawnMoreVillagePiecesOfType(a)) {
            if (a > 5) {
                return true;
            }
        }
        return false;
    }

    public StructureStrongholdPieces$2(Class a, int a2, int a3) {
        super(a, a2, a3);
        StructureStrongholdPieces$2 a4;
    }
}

