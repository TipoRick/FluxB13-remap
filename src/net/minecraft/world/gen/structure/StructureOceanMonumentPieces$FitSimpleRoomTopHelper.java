/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.client.renderer.RenderGlobal$2;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$SimpleTopRoom;

public class StructureOceanMonumentPieces$FitSimpleRoomTopHelper
implements StructureOceanMonumentPieces$MonumentRoomFitHelper {
    @Override
    public StructureOceanMonumentPieces$Piece func_175968_a(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        a2.field_175964_e = true;
        return new StructureOceanMonumentPieces$SimpleTopRoom(a, a2, a3);
    }

    public StructureOceanMonumentPieces$FitSimpleRoomTopHelper(RenderGlobal$2 a) {
        a2();
        StructureOceanMonumentPieces$FitSimpleRoomTopHelper a2;
    }

    @Override
    public boolean func_175969_a(StructureOceanMonumentPieces$RoomDefinition a) {
        if (!(a.field_175966_c[EnumFacing.UP.getFrontOffsetY()] || a.field_175966_c[EnumFacing.EAST.getFrontOffsetY()] || a.field_175966_c[EnumFacing.WEST.getFrontOffsetY()] || a.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()] || a.field_175966_c[EnumFacing.DOWN.getFrontOffsetY()])) {
            return true;
        }
        return false;
    }

    private StructureOceanMonumentPieces$FitSimpleRoomTopHelper() {
        StructureOceanMonumentPieces$FitSimpleRoomTopHelper a;
    }
}

