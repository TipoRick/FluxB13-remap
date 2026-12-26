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
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Crossing3;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$PieceWeight;

public class StructureNetherBridgePieces$Start
extends StructureNetherBridgePieces$Crossing3 {
    public List primaryWeights;
    public List secondaryWeights;
    public List field_74967_d;
    public StructureNetherBridgePieces$PieceWeight theNetherBridgePieceWeight;

    @Override
    public void readStructureFromNBT(NBTTagCompound a) {
        StructureNetherBridgePieces$Start a2;
        super.writeStructureToNBT(a);
    }

    public StructureNetherBridgePieces$Start() {
        StructureNetherBridgePieces$Start a;
        a.field_74967_d = Lists.newArrayList();
    }

    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
        StructureNetherBridgePieces$Start a2;
        super.readStructureFromNBT(a);
    }

    public StructureNetherBridgePieces$Start(Random a, int a2, int a3) {
        super(a, a2, a3);
        StructureNetherBridgePieces$PieceWeight a4;
        int n;
        StructureNetherBridgePieces$Start a5;
        a5.field_74967_d = Lists.newArrayList();
        a5.primaryWeights = Lists.newArrayList();
        StructureNetherBridgePieces$PieceWeight[] structureNetherBridgePieces$PieceWeightArray = StructureNetherBridgePieces.access$200();
        int n2 = structureNetherBridgePieces$PieceWeightArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            StructureNetherBridgePieces$PieceWeight structureNetherBridgePieces$PieceWeight = structureNetherBridgePieces$PieceWeightArray[n];
            a4.field_78827_c = 0;
            a5.primaryWeights.add(a4);
            n3 = ++n;
        }
        a5.secondaryWeights = Lists.newArrayList();
        structureNetherBridgePieces$PieceWeightArray = StructureNetherBridgePieces.access$100();
        n2 = structureNetherBridgePieces$PieceWeightArray.length;
        int n4 = n = 0;
        while (n4 < n2) {
            a4 = structureNetherBridgePieces$PieceWeightArray[n];
            a4.field_78827_c = 0;
            a5.secondaryWeights.add(a4);
            n4 = ++n;
        }
    }
}

