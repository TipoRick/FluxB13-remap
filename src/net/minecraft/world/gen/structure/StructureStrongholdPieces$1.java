/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.world.gen.structure.StructureVillagePieces$PieceWeight;

public final class StructureStrongholdPieces$1
extends StructureVillagePieces$PieceWeight {
    public StructureStrongholdPieces$1(Class a, int a2, int a3) {
        super(a, a2, a3);
        StructureStrongholdPieces$1 a4;
    }

    public boolean canSpawnMoreStructuresOfType(int a) {
        StructureStrongholdPieces$1 a2;
        if (super.canSpawnMoreVillagePiecesOfType(a)) {
            if (a > 4) {
                return true;
            }
        }
        return false;
    }
}

