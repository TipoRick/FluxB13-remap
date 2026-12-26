/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

public class StructureVillagePieces$PieceWeight {
    public int villagePieceWeight;
    public Class villagePieceClass;
    public int villagePiecesSpawned;
    public final int villagePiecesLimit;

    /*
     * WARNING - void declaration
     */
    public StructureVillagePieces$PieceWeight(Class clazz, int n, int n2) {
        void a;
        void a2;
        StructureVillagePieces$PieceWeight a3;
        StructureVillagePieces$PieceWeight structureVillagePieces$PieceWeight = a3;
        a3.villagePieceClass = a2;
        structureVillagePieces$PieceWeight.villagePiecesLimit = a;
        structureVillagePieces$PieceWeight.villagePieceWeight = n2;
    }

    public boolean canSpawnMoreVillagePiecesOfType(int a) {
        block3: {
            block2: {
                StructureVillagePieces$PieceWeight a2;
                if (a2.villagePieceWeight == 0) break block2;
                StructureVillagePieces$PieceWeight structureVillagePieces$PieceWeight = a2;
                if (structureVillagePieces$PieceWeight.villagePiecesSpawned >= structureVillagePieces$PieceWeight.villagePieceWeight) break block3;
            }
            return true;
        }
        return false;
    }

    public boolean canSpawnMoreVillagePieces() {
        block3: {
            block2: {
                StructureVillagePieces$PieceWeight a;
                if (a.villagePieceWeight == 0) break block2;
                StructureVillagePieces$PieceWeight structureVillagePieces$PieceWeight = a;
                if (structureVillagePieces$PieceWeight.villagePiecesSpawned >= structureVillagePieces$PieceWeight.villagePieceWeight) break block3;
            }
            return true;
        }
        return false;
    }
}

