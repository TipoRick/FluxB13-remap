/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.util.EnumFacing;

public class StructureOceanMonumentPieces$RoomDefinition {
    public int field_175967_a;
    public StructureOceanMonumentPieces$RoomDefinition[] field_175965_b = new StructureOceanMonumentPieces$RoomDefinition[6];
    public boolean[] field_175966_c;
    public boolean field_175963_d;
    public int field_175962_f;
    public boolean field_175964_e;

    /*
     * WARNING - void declaration
     */
    public StructureOceanMonumentPieces$RoomDefinition(int n) {
        void a;
        StructureOceanMonumentPieces$RoomDefinition a2;
        StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition = a2;
        structureOceanMonumentPieces$RoomDefinition.field_175966_c = new boolean[6];
        structureOceanMonumentPieces$RoomDefinition.field_175967_a = a;
    }

    public void func_175957_a(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2) {
        StructureOceanMonumentPieces$RoomDefinition a3;
        StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition = a2;
        a3.field_175965_b[a.getFrontOffsetY()] = structureOceanMonumentPieces$RoomDefinition;
        structureOceanMonumentPieces$RoomDefinition.field_175965_b[a.rotateX().getFrontOffsetY()] = a3;
    }

    public boolean func_175959_a(int a) {
        int a2;
        StructureOceanMonumentPieces$RoomDefinition a3;
        if (a3.field_175963_d) {
            return true;
        }
        a3.field_175962_f = a;
        int n = a2 = 0;
        while (true) {
            if (n >= 6) break;
            if (a3.field_175965_b[a2] != null && a3.field_175966_c[a2] && a3.field_175965_b[a2].field_175962_f != a && a3.field_175965_b[a2].func_175959_a(a)) {
                return true;
            }
            n = ++a2;
        }
        return false;
    }

    public int func_175960_c() {
        int a;
        int a2 = 0;
        int n = a = 0;
        while (true) {
            StructureOceanMonumentPieces$RoomDefinition a3;
            if (n >= 6) break;
            if (a3.field_175966_c[a]) {
                ++a2;
            }
            n = ++a;
        }
        return a2;
    }

    public void func_175958_a() {
        int a;
        int n = a = 0;
        while (true) {
            StructureOceanMonumentPieces$RoomDefinition a2;
            if (n >= 6) break;
            StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition = a2;
            int n2 = a;
            structureOceanMonumentPieces$RoomDefinition.field_175966_c[n2] = structureOceanMonumentPieces$RoomDefinition.field_175965_b[n2] != null;
            n = ++a;
        }
    }

    public boolean func_175961_b() {
        StructureOceanMonumentPieces$RoomDefinition a;
        if (a.field_175967_a >= 75) {
            return true;
        }
        return false;
    }
}

