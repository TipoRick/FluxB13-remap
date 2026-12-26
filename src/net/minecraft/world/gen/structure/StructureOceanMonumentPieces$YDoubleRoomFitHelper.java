/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.client.renderer.RenderGlobal$2;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleYRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$YDoubleRoomFitHelper
implements StructureOceanMonumentPieces$MonumentRoomFitHelper {
    private StructureOceanMonumentPieces$YDoubleRoomFitHelper() {
        StructureOceanMonumentPieces$YDoubleRoomFitHelper a;
    }

    @Override
    public StructureOceanMonumentPieces$Piece func_175968_a(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition = a2;
        structureOceanMonumentPieces$RoomDefinition.field_175964_e = true;
        structureOceanMonumentPieces$RoomDefinition.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()].field_175964_e = true;
        return new StructureOceanMonumentPieces$DoubleYRoom(a, a2, a3);
    }

    public StructureOceanMonumentPieces$YDoubleRoomFitHelper(RenderGlobal$2 a) {
        a2();
        StructureOceanMonumentPieces$YDoubleRoomFitHelper a2;
    }

    @Override
    public boolean func_175969_a(StructureOceanMonumentPieces$RoomDefinition a) {
        if (a.field_175966_c[EnumFacing.DOWN.getFrontOffsetY()] && !a.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()].field_175964_e) {
            return true;
        }
        return false;
    }
}

