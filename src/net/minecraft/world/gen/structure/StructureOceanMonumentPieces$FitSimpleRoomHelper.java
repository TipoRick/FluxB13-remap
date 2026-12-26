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
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$SimpleRoom;

public class StructureOceanMonumentPieces$FitSimpleRoomHelper
implements StructureOceanMonumentPieces$MonumentRoomFitHelper {
    @Override
    public boolean func_175969_a(StructureOceanMonumentPieces$RoomDefinition a) {
        return true;
    }

    private StructureOceanMonumentPieces$FitSimpleRoomHelper() {
        StructureOceanMonumentPieces$FitSimpleRoomHelper a;
    }

    public StructureOceanMonumentPieces$FitSimpleRoomHelper(RenderGlobal$2 a) {
        a2();
        StructureOceanMonumentPieces$FitSimpleRoomHelper a2;
    }

    @Override
    public StructureOceanMonumentPieces$Piece func_175968_a(EnumFacing a, StructureOceanMonumentPieces$RoomDefinition a2, Random a3) {
        a2.field_175964_e = true;
        return new StructureOceanMonumentPieces$SimpleRoom(a, a2, a3);
    }
}

