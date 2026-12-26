/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityChest$1;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import org.yaml.snakeyaml.events.ImplicitTuple;

public abstract class ComponentScatteredFeaturePieces$Feature
extends StructureComponent {
    public int scatteredFeatureSizeX;
    public int scatteredFeatureSizeY;
    public int scatteredFeatureSizeZ;
    public int field_74936_d;

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        ComponentScatteredFeaturePieces$Feature a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        v1.setInteger(ImplicitTuple.method711("roArM"), a.scatteredFeatureSizeZ);
        v1.setInteger("Height", a.scatteredFeatureSizeX);
        v0.setInteger(ImplicitTuple.method711("acUrM"), a.scatteredFeatureSizeY);
        v0.setInteger("HPos", a.field_74936_d);
    }

    public ComponentScatteredFeaturePieces$Feature() {
        ComponentScatteredFeaturePieces$Feature a;
        a.field_74936_d = -1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        ComponentScatteredFeaturePieces$Feature a2;
        ComponentScatteredFeaturePieces$Feature componentScatteredFeaturePieces$Feature = a2;
        void v1 = a;
        a2.scatteredFeatureSizeZ = a.getInteger(ImplicitTuple.method711("roArM"));
        a2.scatteredFeatureSizeX = v1.getInteger("Height");
        componentScatteredFeaturePieces$Feature.scatteredFeatureSizeY = v1.getInteger(ImplicitTuple.method711("acUrM"));
        componentScatteredFeaturePieces$Feature.field_74936_d = nBTTagCompound.getInteger("HPos");
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public ComponentScatteredFeaturePieces$Feature(Random random, int n, int n2, int n3, int n4, int n5, int n6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        ComponentScatteredFeaturePieces$Feature a8;
        ComponentScatteredFeaturePieces$Feature componentScatteredFeaturePieces$Feature = a8;
        ComponentScatteredFeaturePieces$Feature componentScatteredFeaturePieces$Feature2 = a8;
        super(0);
        componentScatteredFeaturePieces$Feature2.field_74936_d = -1;
        componentScatteredFeaturePieces$Feature2.scatteredFeatureSizeZ = a7;
        componentScatteredFeaturePieces$Feature.scatteredFeatureSizeX = a6;
        componentScatteredFeaturePieces$Feature.scatteredFeatureSizeY = n6;
        componentScatteredFeaturePieces$Feature.scatteredFeatureSizeZ = (int)EnumFacing$Plane.VERTICAL.random((Random)a5);
        switch (TileEntityChest$1.field_177366_a[a8.scatteredFeatureSizeZ.ordinal()]) {
            case 1: 
            case 2: {
                void v2 = a4;
                a8.field_74936_d = (int)new StructureBoundingBox((int)v2, (int)a3, (int)a2, (int)(v2 + a7 - true), (int)(a3 + a6 - true), (int)(a2 + a - true));
                return;
            }
        }
        void v3 = a4;
        a8.field_74936_d = (int)new StructureBoundingBox((int)v3, (int)a3, (int)a2, (int)(v3 + a - true), (int)(a3 + a6 - true), (int)(a2 + a7 - true));
    }

    public boolean func_74935_a(World a, StructureBoundingBox a2, int a3) {
        int a4;
        ComponentScatteredFeaturePieces$Feature a5;
        if (a5.field_74936_d >= 0) {
            return true;
        }
        int a6 = 0;
        int a7 = 0;
        BlockPos$MutableBlockPos a8 = new BlockPos$MutableBlockPos();
        int n = a4 = a5.field_74936_d.minZ;
        while (n <= a5.field_74936_d.maxX) {
            int n2 = a5.field_74936_d.maxY;
            while (n2 <= a5.field_74936_d.minX) {
                int a9;
                BlockPos$MutableBlockPos blockPos$MutableBlockPos = a8;
                blockPos$MutableBlockPos.set(a9, 64, a4);
                if (a2.isVecInside(blockPos$MutableBlockPos)) {
                    ++a7;
                    a6 += Math.max(a.getTopSolidOrLiquidBlock(a8).getX(), a.provider.getDimensionId());
                }
                n2 = ++a9;
            }
            n = ++a4;
        }
        if (a7 == 0) {
            return false;
        }
        a5.field_74936_d = a6 / a7;
        ComponentScatteredFeaturePieces$Feature componentScatteredFeaturePieces$Feature = a5;
        a5.field_74936_d.offset(0, componentScatteredFeaturePieces$Feature.field_74936_d - componentScatteredFeaturePieces$Feature.field_74936_d.maxZ + a3, 0);
        return true;
    }
}

