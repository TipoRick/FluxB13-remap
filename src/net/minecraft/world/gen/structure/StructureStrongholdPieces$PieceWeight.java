/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

public class StructureStrongholdPieces$PieceWeight {
    public int pieceWeight;
    public int instancesSpawned;
    public Class pieceClass;
    public final int instancesLimit;

    public boolean canSpawnMoreStructuresOfType(int a) {
        block3: {
            block2: {
                StructureStrongholdPieces$PieceWeight a2;
                if (a2.instancesSpawned == 0) break block2;
                StructureStrongholdPieces$PieceWeight structureStrongholdPieces$PieceWeight = a2;
                if (structureStrongholdPieces$PieceWeight.pieceWeight >= structureStrongholdPieces$PieceWeight.instancesSpawned) break block3;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$PieceWeight(Class clazz, int n, int n2) {
        void a;
        void a2;
        StructureStrongholdPieces$PieceWeight a3;
        StructureStrongholdPieces$PieceWeight structureStrongholdPieces$PieceWeight = a3;
        a3.pieceClass = a2;
        structureStrongholdPieces$PieceWeight.instancesLimit = a;
        structureStrongholdPieces$PieceWeight.instancesSpawned = n2;
    }

    public boolean canSpawnMoreStructures() {
        block3: {
            block2: {
                StructureStrongholdPieces$PieceWeight a;
                if (a.instancesSpawned == 0) break block2;
                StructureStrongholdPieces$PieceWeight structureStrongholdPieces$PieceWeight = a;
                if (structureStrongholdPieces$PieceWeight.pieceWeight >= structureStrongholdPieces$PieceWeight.instancesSpawned) break block3;
            }
            return true;
        }
        return false;
    }
}

