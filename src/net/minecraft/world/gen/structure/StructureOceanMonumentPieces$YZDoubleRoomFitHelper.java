/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.client.renderer.RenderGlobal$2;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleYZRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$YZDoubleRoomFitHelper
implements StructureOceanMonumentPieces$MonumentRoomFitHelper {
    private StructureOceanMonumentPieces$YZDoubleRoomFitHelper() {
        StructureOceanMonumentPieces$YZDoubleRoomFitHelper a;
    }

    @Override
    public boolean func_175969_a(StructureOceanMonumentPieces$RoomDefinition a) {
        if (a.field_175966_c[EnumFacing.WEST.getFrontOffsetY()] && !a.field_175965_b[EnumFacing.WEST.getFrontOffsetY()].field_175964_e && a.field_175966_c[EnumFacing.DOWN.getFrontOffsetY()] && !a.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()].field_175964_e) {
            StructureOceanMonumentPieces$RoomDefinition a2 = a.field_175965_b[EnumFacing.WEST.getFrontOffsetY()];
            if (a2.field_175966_c[EnumFacing.DOWN.getFrontOffsetY()] && !a2.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()].field_175964_e) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public StructureOceanMonumentPieces$Piece func_175968_a(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition = a2;
        structureOceanMonumentPieces$RoomDefinition.field_175964_e = true;
        structureOceanMonumentPieces$RoomDefinition.field_175965_b[EnumFacing.WEST.getFrontOffsetY()].field_175964_e = true;
        structureOceanMonumentPieces$RoomDefinition.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()].field_175964_e = true;
        structureOceanMonumentPieces$RoomDefinition.field_175965_b[EnumFacing.WEST.getFrontOffsetY()].field_175965_b[EnumFacing.DOWN.getFrontOffsetY()].field_175964_e = true;
        return new StructureOceanMonumentPieces$DoubleYZRoom(a, a2, a3);
    }

    public StructureOceanMonumentPieces$YZDoubleRoomFitHelper(RenderGlobal$2 a) {
        a2();
        StructureOceanMonumentPieces$YZDoubleRoomFitHelper a2;
    }
}

