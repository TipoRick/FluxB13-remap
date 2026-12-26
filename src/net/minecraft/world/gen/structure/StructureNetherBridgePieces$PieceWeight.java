/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

public class StructureNetherBridgePieces$PieceWeight {
    public boolean field_78825_e;
    public Class weightClass;
    public final int field_78826_b;
    public int field_78827_c;
    public int field_78824_d;

    public boolean func_78823_a() {
        block3: {
            block2: {
                StructureNetherBridgePieces$PieceWeight a;
                if (a.field_78824_d == 0) break block2;
                StructureNetherBridgePieces$PieceWeight structureNetherBridgePieces$PieceWeight = a;
                if (structureNetherBridgePieces$PieceWeight.field_78827_c >= structureNetherBridgePieces$PieceWeight.field_78824_d) break block3;
            }
            return true;
        }
        return false;
    }

    public StructureNetherBridgePieces$PieceWeight(Class a, int a2, int a3) {
        a4(a, a2, a3, false);
        StructureNetherBridgePieces$PieceWeight a4;
    }

    public boolean func_78822_a(int a) {
        block3: {
            block2: {
                StructureNetherBridgePieces$PieceWeight a2;
                if (a2.field_78824_d == 0) break block2;
                StructureNetherBridgePieces$PieceWeight structureNetherBridgePieces$PieceWeight = a2;
                if (structureNetherBridgePieces$PieceWeight.field_78827_c >= structureNetherBridgePieces$PieceWeight.field_78824_d) break block3;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$PieceWeight(Class clazz, int n, int n2, boolean bl) {
        void a;
        void a2;
        void a3;
        StructureNetherBridgePieces$PieceWeight a4;
        StructureNetherBridgePieces$PieceWeight structureNetherBridgePieces$PieceWeight = a4;
        StructureNetherBridgePieces$PieceWeight structureNetherBridgePieces$PieceWeight2 = a4;
        structureNetherBridgePieces$PieceWeight2.weightClass = a3;
        structureNetherBridgePieces$PieceWeight2.field_78826_b = a2;
        structureNetherBridgePieces$PieceWeight.field_78824_d = a;
        structureNetherBridgePieces$PieceWeight.field_78825_e = bl;
    }
}

