/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.client.renderer.RenderGlobal$2;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleXRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$XDoubleRoomFitHelper
implements StructureOceanMonumentPieces$MonumentRoomFitHelper {
    @Override
    public boolean func_175969_a(StructureOceanMonumentPieces$RoomDefinition a) {
        if (a.field_175966_c[EnumFacing.EAST.getFrontOffsetY()] && !a.field_175965_b[EnumFacing.EAST.getFrontOffsetY()].field_175964_e) {
            return true;
        }
        return false;
    }

    @Override
    public StructureOceanMonumentPieces$Piece func_175968_a(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition = a2;
        structureOceanMonumentPieces$RoomDefinition.field_175964_e = true;
        structureOceanMonumentPieces$RoomDefinition.field_175965_b[EnumFacing.EAST.getFrontOffsetY()].field_175964_e = true;
        return new StructureOceanMonumentPieces$DoubleXRoom(a, a2, a3);
    }

    public StructureOceanMonumentPieces$XDoubleRoomFitHelper(RenderGlobal$2 a) {
        a2();
        StructureOceanMonumentPieces$XDoubleRoomFitHelper a2;
    }

    private StructureOceanMonumentPieces$XDoubleRoomFitHelper() {
        StructureOceanMonumentPieces$XDoubleRoomFitHelper a;
    }
}

