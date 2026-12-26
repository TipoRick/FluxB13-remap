/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.util.BlockPos;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$PortalRoom;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs;
import net.minecraft.world.gen.structure.StructureVillagePieces$PieceWeight;

public class StructureStrongholdPieces$Stairs2
extends StructureStrongholdPieces$Stairs {
    public List field_75026_c;
    public StructureVillagePieces$PieceWeight structureVillagePieces$PieceWeight;
    public StructureStrongholdPieces$PortalRoom strongholdPortalRoom;

    public StructureStrongholdPieces$Stairs2(int a, Random a2, int a3, int a4) {
        super(0, a2, a3, a4);
        StructureStrongholdPieces$Stairs2 a5;
        a5.field_75026_c = Lists.newArrayList();
    }

    @Override
    public BlockPos getBoundingBoxCenter() {
        StructureStrongholdPieces$Stairs2 a;
        if (a.strongholdPortalRoom != null) {
            return a.strongholdPortalRoom.getBoundingBoxCenter();
        }
        return super.getBoundingBoxCenter();
    }

    public StructureStrongholdPieces$Stairs2() {
        StructureStrongholdPieces$Stairs2 a;
        a.field_75026_c = Lists.newArrayList();
    }
}

