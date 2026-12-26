/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.client.renderer.RenderGlobal$2;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleZRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$ZDoubleRoomFitHelper
implements StructureOceanMonumentPieces$MonumentRoomFitHelper {
    public StructureOceanMonumentPieces$ZDoubleRoomFitHelper(RenderGlobal$2 a) {
        a2();
        StructureOceanMonumentPieces$ZDoubleRoomFitHelper a2;
    }

    @Override
    public StructureOceanMonumentPieces$Piece func_175968_a(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        StructureOceanMonumentPieces$RoomDefinition a4 = a2;
        if (!a4.field_175966_c[EnumFacing.WEST.getFrontOffsetY()] || a2.field_175965_b[EnumFacing.WEST.getFrontOffsetY()].field_175964_e) {
            a4 = a2.field_175965_b[EnumFacing.NORTH.getFrontOffsetY()];
        }
        StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition = a4;
        structureOceanMonumentPieces$RoomDefinition.field_175964_e = true;
        structureOceanMonumentPieces$RoomDefinition.field_175965_b[EnumFacing.WEST.getFrontOffsetY()].field_175964_e = true;
        return new StructureOceanMonumentPieces$DoubleZRoom(a, a4, a3);
    }

    @Override
    public boolean func_175969_a(StructureOceanMonumentPieces$RoomDefinition a) {
        if (a.field_175966_c[EnumFacing.WEST.getFrontOffsetY()] && !a.field_175965_b[EnumFacing.WEST.getFrontOffsetY()].field_175964_e) {
            return true;
        }
        return false;
    }

    private StructureOceanMonumentPieces$ZDoubleRoomFitHelper() {
        StructureOceanMonumentPieces$ZDoubleRoomFitHelper a;
    }
}

