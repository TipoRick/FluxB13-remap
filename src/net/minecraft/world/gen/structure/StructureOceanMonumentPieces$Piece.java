/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.RenderGlobal$2;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public abstract class StructureOceanMonumentPieces$Piece
extends StructureComponent {
    public static final int field_175823_g;
    public static final IBlockState field_175828_a;
    public static final int field_175831_h;
    public static final IBlockState field_175826_b;
    public static final int field_175832_i;
    public static final IBlockState field_175827_c;
    public StructureOceanMonumentPieces$RoomDefinition field_175830_k;
    public static final IBlockState field_175824_d;
    public static final IBlockState field_175825_e;
    public static final IBlockState field_175822_f;
    public static final int field_175829_j;

    public void func_175821_a(World a, StructureBoundingBox a2, int a3, int a4, boolean a5) {
        StructureOceanMonumentPieces$Piece a6;
        if (a5) {
            StructureOceanMonumentPieces$Piece structureOceanMonumentPieces$Piece = a6;
            World world = a;
            StructureBoundingBox structureBoundingBox = a2;
            StructureOceanMonumentPieces$Piece structureOceanMonumentPieces$Piece2 = a6;
            World world2 = a;
            StructureBoundingBox structureBoundingBox2 = a2;
            a6.fillWithBlocks(a, structureBoundingBox2, a3 + 0, 0, a4 + 0, a3 + 2, 0, a4 + 8 - 1, field_175825_e, field_175825_e, false);
            a6.fillWithBlocks(world2, structureBoundingBox2, a3 + 5, 0, a4 + 0, a3 + 8 - 1, 0, a4 + 8 - 1, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$Piece2.fillWithBlocks(world2, a2, a3 + 3, 0, a4 + 0, a3 + 4, 0, a4 + 2, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$Piece2.fillWithBlocks(a, a2, a3 + 3, 0, a4 + 5, a3 + 4, 0, a4 + 8 - 1, field_175825_e, field_175825_e, false);
            a6.fillWithBlocks(a, structureBoundingBox, a3 + 3, 0, a4 + 2, a3 + 4, 0, a4 + 2, field_175824_d, field_175824_d, false);
            a6.fillWithBlocks(world, structureBoundingBox, a3 + 3, 0, a4 + 5, a3 + 4, 0, a4 + 5, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$Piece.fillWithBlocks(world, a2, a3 + 2, 0, a4 + 3, a3 + 2, 0, a4 + 4, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$Piece.fillWithBlocks(a, a2, a3 + 5, 0, a4 + 3, a3 + 5, 0, a4 + 4, field_175824_d, field_175824_d, false);
            return;
        }
        a6.fillWithBlocks(a, a2, a3 + 0, 0, a4 + 0, a3 + 8 - 1, 0, a4 + 8 - 1, field_175825_e, field_175825_e, false);
    }

    public static final int func_175820_a(int a, int a2, int a3) {
        return a2 * 25 + a3 * 5 + a;
    }

    public static StructureOceanMonumentPieces$Piece() {
        field_175825_e = Blocks.command_block.getStateById(BlockPrismarine.BRICKS_META);
        field_175824_d = Blocks.command_block.getStateById(BlockPrismarine.ROUGH_META);
        field_175827_c = Blocks.command_block.getStateById(BlockPrismarine.DARK_META);
        field_175828_a = field_175824_d;
        field_175826_b = Blocks.glowstone.getDefaultState();
        field_175822_f = Blocks.lava.getDefaultState();
        field_175829_j = StructureOceanMonumentPieces$Piece.func_175820_a(2, 0, 0);
        field_175832_i = StructureOceanMonumentPieces$Piece.func_175820_a(2, 2, 0);
        field_175831_h = StructureOceanMonumentPieces$Piece.func_175820_a(0, 1, 0);
        field_175823_g = StructureOceanMonumentPieces$Piece.func_175820_a(4, 1, 0);
    }

    public void func_175819_a(World a, StructureBoundingBox a2, int a3, int a4, int a5, int a6, int a7, int a8, IBlockState a9) {
        int a10;
        int n = a10 = a4;
        while (n <= a7) {
            int n2 = a3;
            while (n2 <= a6) {
                int a11;
                int n3 = a5;
                while (n3 <= a8) {
                    int a12;
                    StructureOceanMonumentPieces$Piece a13;
                    if (a13.getBlockStateFromPos(a, a11, a10, a12, a2) == field_175822_f) {
                        a13.replaceAirAndLiquidDownwards(a, a9, a11, a10, a12, a2);
                    }
                    n3 = ++a12;
                }
                n2 = ++a11;
            }
            n = ++a10;
        }
    }

    /*
     * WARNING - void declaration
     */
    public boolean func_175817_a(World a, StructureBoundingBox a2, int a3, int a4, int a5) {
        void a6;
        StructureOceanMonumentPieces$Piece a7;
        StructureOceanMonumentPieces$Piece structureOceanMonumentPieces$Piece = a7;
        int a8 = structureOceanMonumentPieces$Piece.getXWithOffset(a3, a5);
        int a9 = structureOceanMonumentPieces$Piece.getYWithOffset(a4);
        int n = structureOceanMonumentPieces$Piece.getZWithOffset(a3, a5);
        if (a2.isVecInside(new BlockPos(a8, a9, (int)a6))) {
            void a10;
            EntityGuardian entityGuardian = new EntityGuardian(a);
            void v1 = a10;
            void v2 = a10;
            v2.func_175476_l(true);
            v2.damageArmor(v2.getAIMoveSpeed());
            v1.setLocationAndAngles((double)a8 + 0.5, a9, (double)a6 + 0.5, 0.0f, 0.0f);
            World world = a;
            v1.method2868(a.getDifficultyForLocation(new BlockPos((Entity)a10)), null);
            a.spawnEntityInWorld((Entity)a10);
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public StructureOceanMonumentPieces$Piece(int a) {
        super(a);
        StructureOceanMonumentPieces$Piece a2;
    }

    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
    }

    /*
     * WARNING - void declaration
     */
    public StructureOceanMonumentPieces$Piece(EnumFacing enumFacing, StructureBoundingBox structureBoundingBox) {
        void a;
        StructureOceanMonumentPieces$Piece a2;
        StructureOceanMonumentPieces$Piece structureOceanMonumentPieces$Piece = a2;
        super(1);
        structureOceanMonumentPieces$Piece.field_175822_f = a;
        structureOceanMonumentPieces$Piece.field_175829_j = (int)structureBoundingBox;
    }

    /*
     * WARNING - void declaration
     */
    public boolean func_175818_a(StructureBoundingBox structureBoundingBox, int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        StructureOceanMonumentPieces$Piece a5;
        StructureOceanMonumentPieces$Piece structureOceanMonumentPieces$Piece = a5;
        int a6 = structureOceanMonumentPieces$Piece.getXWithOffset((int)a4, (int)a3);
        int a7 = structureOceanMonumentPieces$Piece.getZWithOffset((int)a4, (int)a3);
        int a8 = structureOceanMonumentPieces$Piece.getXWithOffset((int)a2, (int)a);
        int a9 = structureOceanMonumentPieces$Piece.getZWithOffset((int)a2, (int)a);
        return structureBoundingBox.intersectsWith(Math.min(a6, a8), Math.min(a7, a9), Math.max(a6, a8), Math.max(a7, a9));
    }

    public void func_181655_a(World a, StructureBoundingBox a2, int a3, int a4, int a5, int a6, int a7, int a8, boolean a9) {
        int a10;
        int n = a10 = a4;
        while (n <= a7) {
            int n2 = a3;
            while (n2 <= a6) {
                int a11;
                int n3 = a5;
                while (n3 <= a8) {
                    int a12;
                    StructureOceanMonumentPieces$Piece a13;
                    if (!a9 || a13.getBlockStateFromPos(a, a11, a10, a12, a2).getBlock().getMaterial() != Material.clay) {
                        if (a13.getYWithOffset(a10) >= a.getSkylightSubtracted()) {
                            a13.replaceAirAndLiquidDownwards(a, Blocks.obsidian.getDefaultState(), a11, a10, a12, a2);
                        } else {
                            a13.replaceAirAndLiquidDownwards(a, field_175822_f, a11, a10, a12, a2);
                        }
                    }
                    n3 = ++a12;
                }
                n2 = ++a11;
            }
            n = ++a10;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public StructureOceanMonumentPieces$Piece(int n, EnumFacing enumFacing, StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition, int n2, int n3, int n4) {
        super((int)a6);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        StructureOceanMonumentPieces$Piece a7;
        a7.field_175822_f = a5;
        a7.field_175830_k = a4;
        int a8 = a7.field_175830_k.field_175967_a;
        int a9 = a8 % 5;
        int a10 = a8 / 5 % 5;
        int a11 = a8 / 25;
        if (enumFacing != EnumFacing.WEST && a5 != EnumFacing.NORTH) {
            StructureOceanMonumentPieces$Piece structureOceanMonumentPieces$Piece = a7;
            structureOceanMonumentPieces$Piece.field_175829_j = (int)new StructureBoundingBox(0, 0, 0, (int)(a3 * 8 - true), (int)(a2 * 4 - true), (int)(a * 8 - true));
        } else {
            a7.field_175829_j = (int)new StructureBoundingBox(0, 0, 0, (int)(a * 8 - true), (int)(a2 * 4 - true), (int)(a3 * 8 - true));
        }
        switch (RenderGlobal$2.field_178037_a[a5.ordinal()]) {
            case 1: {
                a7.field_175829_j.offset(a9 * 8, a11 * 4, -(a10 + a3) * 8 + 1);
                return;
            }
            case 2: {
                a7.field_175829_j.offset(a9 * 8, a11 * 4, a10 * 8);
                return;
            }
            case 3: {
                a7.field_175829_j.offset(-(a10 + a3) * 8 + 1, a11 * 4, a9 * 8);
                return;
            }
        }
        a7.field_175829_j.offset(a10 * 8, a11 * 4, a9 * 8);
    }

    @Override
    public void readStructureFromNBT(NBTTagCompound a) {
    }
}

