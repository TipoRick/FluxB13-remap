/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.renderer.RenderGlobal$2;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$EntryRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$FitSimpleRoomHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$FitSimpleRoomTopHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentCoreRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Penthouse;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$WingRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$XDoubleRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$XYDoubleRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$YDoubleRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$YZDoubleRoomFitHelper;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$ZDoubleRoomFitHelper;

public class StructureOceanMonumentPieces$MonumentBuilding
extends StructureOceanMonumentPieces$Piece {
    private List field_175843_q;
    private StructureOceanMonumentPieces$RoomDefinition field_175845_o;
    private StructureOceanMonumentPieces$RoomDefinition field_175844_p;

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        void a5;
        StructureOceanMonumentPieces$MonumentBuilding a6;
        int n = Math.max(a.getSkylightSubtracted(), 64) - ((StructureBoundingBox)((Object)a6.field_175845_o)).maxZ;
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a6;
        World world = a;
        Random random = a2;
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding2 = a6;
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding3 = a6;
        a6.func_181655_a(a, a3, 0, 0, 0, 58, (int)a5, 58, false);
        structureOceanMonumentPieces$MonumentBuilding3.func_175840_a(false, 0, a, a2, a3);
        structureOceanMonumentPieces$MonumentBuilding3.func_175840_a(true, 33, a, a2, a3);
        structureOceanMonumentPieces$MonumentBuilding2.func_175835_e(a, a2, a3);
        structureOceanMonumentPieces$MonumentBuilding2.func_175842_f(a, a2, a3);
        a6.func_175839_b(a, random, a3);
        a6.func_175838_g(world, random, a3);
        structureOceanMonumentPieces$MonumentBuilding.func_175837_c(world, a2, a3);
        structureOceanMonumentPieces$MonumentBuilding.func_175841_d(a, a2, a3);
        int n2 = a4 = 0;
        block0: while (true) {
            if (n2 >= 7) {
                int n3 = a4 = 0;
                while (n3 < 5) {
                    StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding4 = a6;
                    World world2 = a;
                    StructureBoundingBox structureBoundingBox = a3;
                    a6.func_181655_a(a, structureBoundingBox, -1 - a4, 0 + a4 * 2, -1 - a4, -1 - a4, 23, 58 + a4, false);
                    a6.func_181655_a(world2, structureBoundingBox, 58 + a4, 0 + a4 * 2, -1 - a4, 58 + a4, 23, 58 + a4, false);
                    structureOceanMonumentPieces$MonumentBuilding4.func_181655_a(world2, a3, 0 - a4, 0 + a4 * 2, -1 - a4, 57 + a4, 23, -1 - a4, false);
                    int n4 = 0 - a4;
                    int n5 = 0 + a4 * 2;
                    int n6 = 58 + a4;
                    int n7 = 57 + a4;
                    int n8 = 58 + a4;
                    structureOceanMonumentPieces$MonumentBuilding4.func_181655_a(a, a3, n4, n5, n6, n7, 23, n8, false);
                    n3 = ++a4;
                }
                Iterator a7 = a6.field_175843_q.iterator();
                while (true) {
                    void var5_6;
                    if (!var5_6.hasNext()) {
                        return true;
                    }
                    StructureOceanMonumentPieces$Piece a8 = (StructureOceanMonumentPieces$Piece)var5_6.next();
                    if (!a8.getBoundingBox().intersectsWith(a3)) continue;
                    a8.addComponentParts(a, a2, a3);
                }
            }
            int a9 = 0;
            while (true) {
                int n9;
                int a10;
                int a11;
                int a12;
                if (a9 < 7) {
                    if (a9 == 0) {
                        if (a4 == 3) {
                            a9 = 6;
                        }
                    }
                    a12 = a4 * 9;
                    a11 = a9 * 9;
                    n9 = a10 = 0;
                } else {
                    n2 = ++a4;
                    continue block0;
                }
                while (n9 < 4) {
                    int a13;
                    int n10 = a13 = 0;
                    while (n10 < 4) {
                        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding5 = a6;
                        structureOceanMonumentPieces$MonumentBuilding5.replaceAirAndLiquidDownwards(a, field_175824_d, a12 + a10, 0, a11 + a13, a3);
                        structureOceanMonumentPieces$MonumentBuilding5.setBlockState(a, field_175824_d, a12 + a10, -1, a11 + a13++, a3);
                        n10 = a13;
                    }
                    n9 = ++a10;
                }
                if (a4 != 0) {
                    if (a4 != 6) {
                        a9 += 6;
                        continue;
                    }
                }
                ++a9;
            }
            break;
        }
    }

    private void func_175839_b(World a, Random a2, StructureBoundingBox a3) {
        StructureOceanMonumentPieces$MonumentBuilding a4;
        if (a4.func_175818_a(a3, 21, 21, 36, 36)) {
            int a5;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a4;
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 21, 0, 22, 36, 0, 36, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.func_181655_a(a, a3, 21, 1, 22, 36, 23, 36, false);
            int n = a5 = 0;
            while (true) {
                if (n >= 4) break;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding2 = a4;
                World world = a;
                StructureBoundingBox structureBoundingBox = a3;
                a4.fillWithBlocks(a, structureBoundingBox, 21 + a5, 13 + a5, 21 + a5, 36 - a5, 13 + a5, 21 + a5, field_175824_d, field_175824_d, false);
                a4.fillWithBlocks(world, structureBoundingBox, 21 + a5, 13 + a5, 36 - a5, 36 - a5, 13 + a5, 36 - a5, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$MonumentBuilding2.fillWithBlocks(world, a3, 21 + a5, 13 + a5, 22 + a5, 21 + a5, 13 + a5, 35 - a5, field_175824_d, field_175824_d, false);
                int n2 = 36 - a5;
                int n3 = 13 + a5;
                int n4 = 22 + a5;
                int n5 = 36 - a5;
                int n6 = 13 + a5;
                int n7 = 35 - a5;
                structureOceanMonumentPieces$MonumentBuilding2.fillWithBlocks(a, a3, n2, n3, n4, n5, n6, n7, field_175824_d, field_175824_d, false);
                n = ++a5;
            }
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding3 = a4;
            World world2 = a;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding4 = a4;
            World world3 = a;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding5 = a4;
            World world4 = a;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding6 = a4;
            World world5 = a;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding7 = a4;
            World world6 = a;
            StructureBoundingBox structureBoundingBox2 = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding8 = a4;
            structureOceanMonumentPieces$MonumentBuilding8.fillWithBlocks(a, a3, 25, 16, 25, 32, 16, 32, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding8.fillWithBlocks(a, a3, 25, 17, 25, 25, 19, 25, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(a, structureBoundingBox2, 32, 17, 25, 32, 19, 25, field_175824_d, field_175824_d, false);
            a4.fillWithBlocks(world6, structureBoundingBox2, 25, 17, 32, 25, 19, 32, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$MonumentBuilding7.fillWithBlocks(world6, a3, 32, 17, 32, 32, 19, 32, field_175824_d, field_175824_d, false);
            structureOceanMonumentPieces$MonumentBuilding7.replaceAirAndLiquidDownwards(a, field_175824_d, 26, 20, 26, a3);
            a4.replaceAirAndLiquidDownwards(world5, field_175824_d, 27, 21, 27, a3);
            structureOceanMonumentPieces$MonumentBuilding6.replaceAirAndLiquidDownwards(world5, field_175826_b, 27, 20, 27, a3);
            structureOceanMonumentPieces$MonumentBuilding6.replaceAirAndLiquidDownwards(a, field_175824_d, 26, 20, 31, a3);
            a4.replaceAirAndLiquidDownwards(world4, field_175824_d, 27, 21, 30, a3);
            structureOceanMonumentPieces$MonumentBuilding5.replaceAirAndLiquidDownwards(world4, field_175826_b, 27, 20, 30, a3);
            structureOceanMonumentPieces$MonumentBuilding5.replaceAirAndLiquidDownwards(a, field_175824_d, 31, 20, 31, a3);
            a4.replaceAirAndLiquidDownwards(world3, field_175824_d, 30, 21, 30, a3);
            structureOceanMonumentPieces$MonumentBuilding4.replaceAirAndLiquidDownwards(world3, field_175826_b, 30, 20, 30, a3);
            structureOceanMonumentPieces$MonumentBuilding4.replaceAirAndLiquidDownwards(a, field_175824_d, 31, 20, 26, a3);
            a4.replaceAirAndLiquidDownwards(world2, field_175824_d, 30, 21, 27, a3);
            structureOceanMonumentPieces$MonumentBuilding3.replaceAirAndLiquidDownwards(world2, field_175826_b, 30, 20, 27, a3);
            structureOceanMonumentPieces$MonumentBuilding3.fillWithBlocks(a, a3, 28, 21, 27, 29, 21, 27, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(a, structureBoundingBox, 27, 21, 28, 27, 21, 29, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(world, structureBoundingBox, 28, 21, 30, 29, 21, 30, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(world, a3, 30, 21, 28, 30, 21, 29, field_175825_e, field_175825_e, false);
        }
    }

    private void func_175840_a(boolean a, int a2, World a3, Random a4, StructureBoundingBox a5) {
        StructureOceanMonumentPieces$MonumentBuilding a6;
        int a7 = 24;
        int n = a2;
        if (a6.func_175818_a(a5, n, 0, n + 23, 20)) {
            int a8;
            int a9;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a6;
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a3, a5, a2 + 0, 0, 0, a2 + 24, 0, 20, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.func_181655_a(a3, a5, a2 + 0, 1, 0, a2 + 24, 10, 20, false);
            int n2 = a9 = 0;
            while (true) {
                if (n2 >= 4) break;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding2 = a6;
                World world = a3;
                StructureBoundingBox structureBoundingBox = a5;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding3 = a6;
                int n3 = a9;
                structureOceanMonumentPieces$MonumentBuilding3.fillWithBlocks(a3, a5, a2 + a9, a9 + 1, n3, a2 + a9, n3 + 1, 20, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$MonumentBuilding3.fillWithBlocks(a3, a5, a2 + a9 + 7, a9 + 5, a9 + 7, a2 + a9 + 7, a9 + 5, 20, field_175824_d, field_175824_d, false);
                a6.fillWithBlocks(a3, structureBoundingBox, a2 + 17 - a9, a9 + 5, a9 + 7, a2 + 17 - a9, a9 + 5, 20, field_175824_d, field_175824_d, false);
                int n4 = a9;
                a6.fillWithBlocks(world, structureBoundingBox, a2 + 24 - a9, a9 + 1, n4, a2 + 24 - a9, n4 + 1, 20, field_175824_d, field_175824_d, false);
                int n5 = a9;
                structureOceanMonumentPieces$MonumentBuilding2.fillWithBlocks(world, a5, a2 + a9 + 1, a9 + 1, n5, a2 + 23 - a9, a9 + 1, n5, field_175824_d, field_175824_d, false);
                int n6 = a2 + a9 + 8;
                int n7 = a9 + 5;
                int n8 = a9 + 7;
                int n9 = a2 + 16 - a9;
                int n10 = a9 + 5;
                int n11 = a9 + 7;
                structureOceanMonumentPieces$MonumentBuilding2.fillWithBlocks(a3, a5, n6, n7, n8, n9, n10, n11, field_175824_d, field_175824_d, false);
                n2 = ++a9;
            }
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding4 = a6;
            World world = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding5 = a6;
            World world2 = a3;
            StructureBoundingBox structureBoundingBox = a5;
            a6.fillWithBlocks(a3, a5, a2 + 4, 4, 4, a2 + 6, 4, 20, field_175825_e, field_175825_e, false);
            a6.fillWithBlocks(a3, structureBoundingBox, a2 + 7, 4, 4, a2 + 17, 4, 6, field_175825_e, field_175825_e, false);
            a6.fillWithBlocks(world2, structureBoundingBox, a2 + 18, 4, 4, a2 + 20, 4, 20, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding5.fillWithBlocks(world2, a5, a2 + 11, 8, 11, a2 + 13, 8, 20, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding5.replaceAirAndLiquidDownwards(a3, field_175828_a, a2 + 12, 9, 12, a5);
            structureOceanMonumentPieces$MonumentBuilding4.replaceAirAndLiquidDownwards(world, field_175828_a, a2 + 12, 9, 15, a5);
            structureOceanMonumentPieces$MonumentBuilding4.replaceAirAndLiquidDownwards(world, field_175828_a, a2 + 12, 9, 18, a5);
            a9 = a ? a2 + 19 : a2 + 5;
            int n12 = a2;
            int a10 = a ? n12 + 5 : n12 + 19;
            int n13 = a8 = 20;
            while (true) {
                if (n13 < 5) break;
                int n14 = a8;
                a6.replaceAirAndLiquidDownwards(a3, field_175828_a, a9, 5, n14, a5);
                n13 = a8 -= 3;
            }
            int n15 = a8 = 19;
            while (true) {
                if (n15 < 7) break;
                int n16 = a8;
                a6.replaceAirAndLiquidDownwards(a3, field_175828_a, a10, 5, n16, a5);
                n15 = a8 -= 3;
            }
            int n17 = a8 = 0;
            while (true) {
                if (n17 >= 4) break;
                int n18 = a2;
                int a11 = a ? n18 + (24 - (17 - a8 * 3)) : n18 + 17 - a8 * 3;
                a6.replaceAirAndLiquidDownwards(a3, field_175828_a, a11, 5, 5, a5);
                n17 = ++a8;
            }
            World world3 = a3;
            a6.replaceAirAndLiquidDownwards(a3, field_175828_a, a10, 5, 5, a5);
            a6.fillWithBlocks(world3, a5, a2 + 11, 1, 12, a2 + 13, 7, 12, field_175825_e, field_175825_e, false);
            a6.fillWithBlocks(world3, a5, a2 + 12, 1, 11, a2 + 12, 7, 13, field_175825_e, field_175825_e, false);
        }
    }

    private void func_175837_c(World a, Random a2, StructureBoundingBox a3) {
        block11: {
            int a4;
            StructureOceanMonumentPieces$MonumentBuilding a5;
            if (a5.func_175818_a(a3, 7, 21, 13, 50)) {
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
                World world = a;
                a5.fillWithBlocks(world, a3, 7, 0, 21, 13, 0, 50, field_175825_e, field_175825_e, false);
                structureOceanMonumentPieces$MonumentBuilding.func_181655_a(world, a3, 7, 1, 21, 13, 10, 50, false);
                structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 11, 8, 21, 13, 8, 53, field_175825_e, field_175825_e, false);
                int n = a4 = 0;
                while (true) {
                    if (n >= 4) break;
                    int n2 = a4 + 7;
                    int n3 = a4 + 5;
                    int n4 = a4 + 7;
                    int n5 = a4 + 5;
                    a5.fillWithBlocks(a, a3, n2, n3, 21, n4, n5, 54, field_175824_d, field_175824_d, false);
                    n = ++a4;
                }
                int n6 = a4 = 21;
                while (true) {
                    if (n6 > 45) break;
                    int n7 = a4;
                    a5.replaceAirAndLiquidDownwards(a, field_175828_a, 12, 9, n7, a3);
                    n6 = a4 += 3;
                }
            }
            if (a5.func_175818_a(a3, 44, 21, 50, 54)) {
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
                World world = a;
                a5.fillWithBlocks(world, a3, 44, 0, 21, 50, 0, 50, field_175825_e, field_175825_e, false);
                structureOceanMonumentPieces$MonumentBuilding.func_181655_a(world, a3, 44, 1, 21, 50, 10, 50, false);
                structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 44, 8, 21, 46, 8, 53, field_175825_e, field_175825_e, false);
                int n = a4 = 0;
                while (true) {
                    if (n >= 4) break;
                    int n8 = 50 - a4;
                    int n9 = a4 + 5;
                    int n10 = 50 - a4;
                    int n11 = a4 + 5;
                    a5.fillWithBlocks(a, a3, n8, n9, 21, n10, n11, 54, field_175824_d, field_175824_d, false);
                    n = ++a4;
                }
                int n12 = a4 = 21;
                while (true) {
                    if (n12 > 45) break;
                    int n13 = a4;
                    a5.replaceAirAndLiquidDownwards(a, field_175828_a, 45, 9, n13, a3);
                    n12 = a4 += 3;
                }
            }
            if (!a5.func_175818_a(a3, 8, 44, 49, 54)) break block11;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 14, 0, 44, 43, 0, 50, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.func_181655_a(a, a3, 14, 1, 44, 43, 10, 50, false);
            int n = a4 = 12;
            while (true) {
                block13: {
                    block12: {
                        if (n > 45) break;
                        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding2 = a5;
                        structureOceanMonumentPieces$MonumentBuilding2.replaceAirAndLiquidDownwards(a, field_175828_a, a4, 9, 45, a3);
                        structureOceanMonumentPieces$MonumentBuilding2.replaceAirAndLiquidDownwards(a, field_175828_a, a4, 9, 52, a3);
                        if (a4 == 12) break block12;
                        if (a4 == 18) break block12;
                        if (a4 == 24) break block12;
                        if (a4 == 33) break block12;
                        if (a4 == 39) break block12;
                        if (a4 != 45) break block13;
                    }
                    StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding3 = a5;
                    World world = a;
                    StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding4 = a5;
                    World world2 = a;
                    StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding5 = a5;
                    World world3 = a;
                    StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding6 = a5;
                    structureOceanMonumentPieces$MonumentBuilding6.replaceAirAndLiquidDownwards(a, field_175828_a, a4, 9, 47, a3);
                    structureOceanMonumentPieces$MonumentBuilding6.replaceAirAndLiquidDownwards(a, field_175828_a, a4, 9, 50, a3);
                    a5.replaceAirAndLiquidDownwards(world3, field_175828_a, a4, 10, 45, a3);
                    structureOceanMonumentPieces$MonumentBuilding5.replaceAirAndLiquidDownwards(world3, field_175828_a, a4, 10, 46, a3);
                    structureOceanMonumentPieces$MonumentBuilding5.replaceAirAndLiquidDownwards(a, field_175828_a, a4, 10, 51, a3);
                    a5.replaceAirAndLiquidDownwards(world2, field_175828_a, a4, 10, 52, a3);
                    structureOceanMonumentPieces$MonumentBuilding4.replaceAirAndLiquidDownwards(world2, field_175828_a, a4, 11, 47, a3);
                    structureOceanMonumentPieces$MonumentBuilding4.replaceAirAndLiquidDownwards(a, field_175828_a, a4, 11, 50, a3);
                    structureOceanMonumentPieces$MonumentBuilding3.replaceAirAndLiquidDownwards(world, field_175828_a, a4, 12, 48, a3);
                    structureOceanMonumentPieces$MonumentBuilding3.replaceAirAndLiquidDownwards(world, field_175828_a, a4, 12, 49, a3);
                }
                n = a4 += 3;
            }
            int n14 = a4 = 0;
            while (true) {
                if (n14 >= 3) break;
                a5.fillWithBlocks(a, a3, 8 + a4, 5 + a4, 54, 49 - ++a4, 5 + a4, 54, field_175825_e, field_175825_e, false);
                n14 = a4;
            }
            World world = a;
            a5.fillWithBlocks(world, a3, 11, 8, 54, 46, 8, 54, field_175824_d, field_175824_d, false);
            a5.fillWithBlocks(world, a3, 14, 8, 44, 43, 8, 53, field_175825_e, field_175825_e, false);
        }
    }

    private void func_175841_d(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureOceanMonumentPieces$MonumentBuilding a5;
        if (a5.func_175818_a(a3, 14, 21, 20, 43)) {
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            a5.fillWithBlocks(a, structureBoundingBox, 14, 0, 21, 20, 0, 43, field_175825_e, field_175825_e, false);
            a5.func_181655_a(world, structureBoundingBox, 14, 1, 22, 20, 14, 43, false);
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(world, a3, 18, 12, 22, 20, 12, 39, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 18, 12, 21, 20, 12, 21, field_175824_d, field_175824_d, false);
            int n = a4 = 0;
            while (true) {
                if (n >= 4) break;
                int n2 = a4 + 14;
                int n3 = a4 + 9;
                int n4 = a4 + 14;
                int n5 = a4 + 9;
                int n6 = 43 - a4;
                a5.fillWithBlocks(a, a3, n2, n3, 21, n4, n5, n6, field_175824_d, field_175824_d, false);
                n = ++a4;
            }
            int n7 = a4 = 23;
            while (true) {
                if (n7 > 39) break;
                int n8 = a4;
                a5.replaceAirAndLiquidDownwards(a, field_175828_a, 19, 13, n8, a3);
                n7 = a4 += 3;
            }
        }
        if (a5.func_175818_a(a3, 37, 21, 43, 43)) {
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
            World world = a;
            StructureBoundingBox structureBoundingBox = a3;
            a5.fillWithBlocks(a, structureBoundingBox, 37, 0, 21, 43, 0, 43, field_175825_e, field_175825_e, false);
            a5.func_181655_a(world, structureBoundingBox, 37, 1, 22, 43, 14, 43, false);
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(world, a3, 37, 12, 22, 39, 12, 39, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 37, 12, 21, 39, 12, 21, field_175824_d, field_175824_d, false);
            int n = a4 = 0;
            while (true) {
                if (n >= 4) break;
                int n9 = 43 - a4;
                int n10 = a4 + 9;
                int n11 = 43 - a4;
                int n12 = a4 + 9;
                int n13 = 43 - a4;
                a5.fillWithBlocks(a, a3, n9, n10, 21, n11, n12, n13, field_175824_d, field_175824_d, false);
                n = ++a4;
            }
            int n14 = a4 = 23;
            while (true) {
                if (n14 > 39) break;
                int n15 = a4;
                a5.replaceAirAndLiquidDownwards(a, field_175828_a, 38, 13, n15, a3);
                n14 = a4 += 3;
            }
        }
        if (a5.func_175818_a(a3, 15, 37, 42, 43)) {
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
            World world = a;
            a5.fillWithBlocks(world, a3, 21, 0, 37, 36, 0, 43, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.func_181655_a(world, a3, 21, 1, 37, 36, 14, 43, false);
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 21, 12, 37, 36, 12, 39, field_175825_e, field_175825_e, false);
            int n = a4 = 0;
            while (true) {
                if (n >= 4) break;
                int n16 = 15 + a4;
                int n17 = a4 + 9;
                int n18 = 43 - a4;
                int n19 = 42 - a4;
                int n20 = a4 + 9;
                int n21 = 43 - a4;
                a5.fillWithBlocks(a, a3, n16, n17, n18, n19, n20, n21, field_175824_d, field_175824_d, false);
                n = ++a4;
            }
            int n22 = a4 = 21;
            while (true) {
                if (n22 > 36) break;
                int n23 = a4;
                a5.replaceAirAndLiquidDownwards(a, field_175828_a, n23, 13, 38, a3);
                n22 = a4 += 3;
            }
        }
    }

    private void func_175835_e(World a, Random a2, StructureBoundingBox a3) {
        StructureOceanMonumentPieces$MonumentBuilding a4;
        if (a4.func_175818_a(a3, 22, 5, 35, 17)) {
            int a5;
            a4.func_181655_a(a, a3, 25, 0, 0, 32, 8, 20, false);
            int n = a5 = 0;
            while (true) {
                if (n >= 4) break;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a4;
                World world = a;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding2 = a4;
                World world2 = a;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding3 = a4;
                World world3 = a;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding4 = a4;
                structureOceanMonumentPieces$MonumentBuilding4.fillWithBlocks(a, a3, 24, 2, 5 + a5 * 4, 24, 4, 5 + a5 * 4, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$MonumentBuilding4.fillWithBlocks(a, a3, 22, 4, 5 + a5 * 4, 23, 4, 5 + a5 * 4, field_175824_d, field_175824_d, false);
                a4.replaceAirAndLiquidDownwards(world3, field_175824_d, 25, 5, 5 + a5 * 4, a3);
                structureOceanMonumentPieces$MonumentBuilding3.replaceAirAndLiquidDownwards(world3, field_175824_d, 26, 6, 5 + a5 * 4, a3);
                structureOceanMonumentPieces$MonumentBuilding3.replaceAirAndLiquidDownwards(a, field_175826_b, 26, 5, 5 + a5 * 4, a3);
                a4.fillWithBlocks(world2, a3, 33, 2, 5 + a5 * 4, 33, 4, 5 + a5 * 4, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$MonumentBuilding2.fillWithBlocks(world2, a3, 34, 4, 5 + a5 * 4, 35, 4, 5 + a5 * 4, field_175824_d, field_175824_d, false);
                structureOceanMonumentPieces$MonumentBuilding2.replaceAirAndLiquidDownwards(a, field_175824_d, 32, 5, 5 + a5 * 4, a3);
                a4.replaceAirAndLiquidDownwards(world, field_175824_d, 31, 6, 5 + a5 * 4, a3);
                structureOceanMonumentPieces$MonumentBuilding.replaceAirAndLiquidDownwards(world, field_175826_b, 31, 5, 5 + a5 * 4, a3);
                structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 27, 6, 5 + ++a5 * 4, 30, 6, 5 + a5 * 4, field_175825_e, field_175825_e, false);
                n = a5;
            }
        }
    }

    /*
     * Exception decompiling
     */
    private List func_175836_a(Random a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.IfStatement
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private void func_175842_f(World a, Random a2, StructureBoundingBox a3) {
        StructureOceanMonumentPieces$MonumentBuilding a4;
        if (a4.func_175818_a(a3, 15, 20, 42, 21)) {
            int a5;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a4;
            World world = a;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding2 = a4;
            World world2 = a;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding3 = a4;
            World world3 = a;
            StructureBoundingBox structureBoundingBox = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding4 = a4;
            World world4 = a;
            StructureBoundingBox structureBoundingBox2 = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding5 = a4;
            World world5 = a;
            StructureBoundingBox structureBoundingBox3 = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding6 = a4;
            structureOceanMonumentPieces$MonumentBuilding6.fillWithBlocks(a, a3, 15, 0, 21, 42, 0, 21, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding6.func_181655_a(a, a3, 26, 1, 21, 31, 3, 21, false);
            a4.fillWithBlocks(a, structureBoundingBox3, 21, 12, 21, 36, 12, 21, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(world5, structureBoundingBox3, 17, 11, 21, 40, 11, 21, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding5.fillWithBlocks(world5, a3, 16, 10, 21, 41, 10, 21, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding5.fillWithBlocks(a, a3, 15, 7, 21, 42, 9, 21, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(a, structureBoundingBox2, 16, 6, 21, 41, 6, 21, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(world4, structureBoundingBox2, 17, 5, 21, 40, 5, 21, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding4.fillWithBlocks(world4, a3, 21, 4, 21, 36, 4, 21, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding4.fillWithBlocks(a, a3, 22, 3, 21, 26, 3, 21, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(a, structureBoundingBox, 31, 3, 21, 35, 3, 21, field_175825_e, field_175825_e, false);
            a4.fillWithBlocks(world3, structureBoundingBox, 23, 2, 21, 25, 2, 21, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding3.fillWithBlocks(world3, a3, 32, 2, 21, 34, 2, 21, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding3.fillWithBlocks(a, a3, 28, 4, 20, 29, 4, 21, field_175824_d, field_175824_d, false);
            a4.replaceAirAndLiquidDownwards(world2, field_175824_d, 27, 3, 21, a3);
            structureOceanMonumentPieces$MonumentBuilding2.replaceAirAndLiquidDownwards(world2, field_175824_d, 30, 3, 21, a3);
            structureOceanMonumentPieces$MonumentBuilding2.replaceAirAndLiquidDownwards(a, field_175824_d, 26, 2, 21, a3);
            a4.replaceAirAndLiquidDownwards(world, field_175824_d, 31, 2, 21, a3);
            structureOceanMonumentPieces$MonumentBuilding.replaceAirAndLiquidDownwards(world, field_175824_d, 25, 1, 21, a3);
            structureOceanMonumentPieces$MonumentBuilding.replaceAirAndLiquidDownwards(a, field_175824_d, 32, 1, 21, a3);
            int n = a5 = 0;
            while (true) {
                if (n >= 7) break;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding7 = a4;
                structureOceanMonumentPieces$MonumentBuilding7.replaceAirAndLiquidDownwards(a, field_175827_c, 28 - a5, 6 + a5, 21, a3);
                int n2 = 29 + a5;
                int n3 = 6 + a5;
                structureOceanMonumentPieces$MonumentBuilding7.replaceAirAndLiquidDownwards(a, field_175827_c, n2, n3, 21, a3);
                n = ++a5;
            }
            int n4 = a5 = 0;
            while (true) {
                if (n4 >= 4) break;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding8 = a4;
                structureOceanMonumentPieces$MonumentBuilding8.replaceAirAndLiquidDownwards(a, field_175827_c, 28 - a5, 9 + a5, 21, a3);
                int n5 = 29 + a5;
                int n6 = 9 + a5;
                structureOceanMonumentPieces$MonumentBuilding8.replaceAirAndLiquidDownwards(a, field_175827_c, n5, n6, 21, a3);
                n4 = ++a5;
            }
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding9 = a4;
            World world6 = a;
            structureOceanMonumentPieces$MonumentBuilding9.replaceAirAndLiquidDownwards(world6, field_175827_c, 28, 12, 21, a3);
            structureOceanMonumentPieces$MonumentBuilding9.replaceAirAndLiquidDownwards(world6, field_175827_c, 29, 12, 21, a3);
            int n7 = a5 = 0;
            while (true) {
                if (n7 >= 3) break;
                StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding10 = a4;
                World world7 = a;
                a4.replaceAirAndLiquidDownwards(a, field_175827_c, 22 - a5 * 2, 8, 21, a3);
                a4.replaceAirAndLiquidDownwards(world7, field_175827_c, 22 - a5 * 2, 9, 21, a3);
                structureOceanMonumentPieces$MonumentBuilding10.replaceAirAndLiquidDownwards(world7, field_175827_c, 35 + a5 * 2, 8, 21, a3);
                int n8 = 35 + a5 * 2;
                structureOceanMonumentPieces$MonumentBuilding10.replaceAirAndLiquidDownwards(a, field_175827_c, n8, 9, 21, a3);
                n7 = ++a5;
            }
            World world8 = a;
            StructureBoundingBox structureBoundingBox4 = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding11 = a4;
            World world9 = a;
            StructureBoundingBox structureBoundingBox5 = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding12 = a4;
            World world10 = a;
            StructureBoundingBox structureBoundingBox6 = a3;
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding13 = a4;
            structureOceanMonumentPieces$MonumentBuilding13.func_181655_a(a, a3, 15, 13, 21, 42, 15, 21, false);
            structureOceanMonumentPieces$MonumentBuilding13.func_181655_a(a, a3, 15, 1, 21, 15, 6, 21, false);
            a4.func_181655_a(a, structureBoundingBox6, 16, 1, 21, 16, 5, 21, false);
            a4.func_181655_a(world10, structureBoundingBox6, 17, 1, 21, 20, 4, 21, false);
            structureOceanMonumentPieces$MonumentBuilding12.func_181655_a(world10, a3, 21, 1, 21, 21, 3, 21, false);
            structureOceanMonumentPieces$MonumentBuilding12.func_181655_a(a, a3, 22, 1, 21, 22, 2, 21, false);
            a4.func_181655_a(a, structureBoundingBox5, 23, 1, 21, 24, 1, 21, false);
            a4.func_181655_a(world9, structureBoundingBox5, 42, 1, 21, 42, 6, 21, false);
            structureOceanMonumentPieces$MonumentBuilding11.func_181655_a(world9, a3, 41, 1, 21, 41, 5, 21, false);
            structureOceanMonumentPieces$MonumentBuilding11.func_181655_a(a, a3, 37, 1, 21, 40, 4, 21, false);
            a4.func_181655_a(a, structureBoundingBox4, 36, 1, 21, 36, 3, 21, false);
            a4.func_181655_a(world8, structureBoundingBox4, 33, 1, 21, 34, 1, 21, false);
            a4.func_181655_a(world8, a3, 35, 1, 21, 35, 2, 21, false);
        }
    }

    private void func_175838_g(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureOceanMonumentPieces$MonumentBuilding a5;
        if (a5.func_175818_a(a3, 0, 21, 6, 58)) {
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
            World world = a;
            a5.fillWithBlocks(world, a3, 0, 0, 21, 6, 0, 57, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.func_181655_a(world, a3, 0, 1, 21, 6, 7, 57, false);
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 4, 4, 21, 6, 4, 53, field_175825_e, field_175825_e, false);
            int n = a4 = 0;
            while (true) {
                if (n >= 4) break;
                int n2 = a4;
                a5.fillWithBlocks(a, a3, n2, ++a4 + 1, 21, n2, a4 + 1, 57 - a4, field_175824_d, field_175824_d, false);
                n = a4;
            }
            int n3 = a4 = 23;
            while (true) {
                if (n3 >= 53) break;
                int n4 = a4;
                a5.replaceAirAndLiquidDownwards(a, field_175828_a, 5, 5, n4, a3);
                n3 = a4 += 3;
            }
            a5.replaceAirAndLiquidDownwards(a, field_175828_a, 5, 5, 52, a3);
            int n5 = a4 = 0;
            while (true) {
                if (n5 >= 4) break;
                int n6 = a4;
                a5.fillWithBlocks(a, a3, n6, ++a4 + 1, 21, n6, a4 + 1, 57 - a4, field_175824_d, field_175824_d, false);
                n5 = a4;
            }
            World world2 = a;
            a5.fillWithBlocks(world2, a3, 4, 1, 52, 6, 3, 52, field_175825_e, field_175825_e, false);
            a5.fillWithBlocks(world2, a3, 5, 1, 51, 5, 3, 53, field_175825_e, field_175825_e, false);
        }
        if (a5.func_175818_a(a3, 51, 21, 58, 58)) {
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
            World world = a;
            a5.fillWithBlocks(world, a3, 51, 0, 21, 57, 0, 57, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.func_181655_a(world, a3, 51, 1, 21, 57, 7, 57, false);
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 51, 4, 21, 53, 4, 53, field_175825_e, field_175825_e, false);
            int n = a4 = 0;
            while (true) {
                if (n >= 4) break;
                int n7 = 57 - a4;
                int n8 = a4 + 1;
                int n9 = 57 - a4;
                int n10 = a4 + 1;
                int n11 = 57 - a4;
                a5.fillWithBlocks(a, a3, n7, n8, 21, n9, n10, n11, field_175824_d, field_175824_d, false);
                n = ++a4;
            }
            int n12 = a4 = 23;
            while (true) {
                if (n12 >= 53) break;
                int n13 = a4;
                a5.replaceAirAndLiquidDownwards(a, field_175828_a, 52, 5, n13, a3);
                n12 = a4 += 3;
            }
            World world3 = a;
            a5.replaceAirAndLiquidDownwards(a, field_175828_a, 52, 5, 52, a3);
            a5.fillWithBlocks(world3, a3, 51, 1, 52, 53, 3, 52, field_175825_e, field_175825_e, false);
            a5.fillWithBlocks(world3, a3, 52, 1, 51, 52, 3, 53, field_175825_e, field_175825_e, false);
        }
        if (a5.func_175818_a(a3, 0, 51, 57, 57)) {
            StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding = a5;
            structureOceanMonumentPieces$MonumentBuilding.fillWithBlocks(a, a3, 7, 0, 51, 50, 0, 57, field_175825_e, field_175825_e, false);
            structureOceanMonumentPieces$MonumentBuilding.func_181655_a(a, a3, 7, 1, 51, 50, 10, 57, false);
            int n = a4 = 0;
            while (true) {
                if (n >= 4) break;
                int n14 = a4 + 1;
                int n15 = a4 + 1;
                int n16 = 57 - a4;
                int n17 = 56 - a4;
                int n18 = a4 + 1;
                int n19 = 57 - a4;
                a5.fillWithBlocks(a, a3, n14, n15, n16, n17, n18, n19, field_175824_d, field_175824_d, false);
                n = ++a4;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public StructureOceanMonumentPieces$MonumentBuilding(Random random, int n, int n2, EnumFacing enumFacing) {
        super(0);
        StructureBoundingBox a;
        Object a2;
        void a3;
        void a4;
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding;
        StructureOceanMonumentPieces$MonumentBuilding a5;
        a5.field_175843_q = Lists.newArrayList();
        a5.field_175843_q = enumFacing;
        switch (RenderGlobal$2.field_178037_a[((Enum)((Object)a5.field_175843_q)).ordinal()]) {
            case 1: 
            case 2: {
                void a6;
                void a7;
                while (false) {
                }
                structureOceanMonumentPieces$MonumentBuilding = a5;
                void v1 = a7;
                a5.field_175845_o = new StructureBoundingBox((int)v1, 39, (int)a6, (int)(v1 + 58 - true), 61, (int)(a6 + 58 - true));
                break;
            }
            default: {
                void a6;
                void a7;
                structureOceanMonumentPieces$MonumentBuilding = a5;
                void v2 = a7;
                a5.field_175845_o = new StructureBoundingBox((int)v2, 39, (int)a6, (int)(v2 + 58 - true), 61, (int)(a6 + 58 - true));
            }
        }
        List a8 = structureOceanMonumentPieces$MonumentBuilding.func_175836_a((Random)a4);
        a5.field_175844_p.field_175964_e = true;
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding2 = a5;
        a5.field_175843_q.add(new StructureOceanMonumentPieces$EntryRoom((EnumFacing)((Object)structureOceanMonumentPieces$MonumentBuilding2.field_175843_q), structureOceanMonumentPieces$MonumentBuilding2.field_175844_p));
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding3 = a5;
        a5.field_175843_q.add(new StructureOceanMonumentPieces$MonumentCoreRoom((EnumFacing)((Object)structureOceanMonumentPieces$MonumentBuilding3.field_175843_q), structureOceanMonumentPieces$MonumentBuilding3.field_175845_o, (Random)a4));
        ArrayList arrayList = Lists.newArrayList();
        a3.add(new StructureOceanMonumentPieces$XYDoubleRoomFitHelper(null));
        a3.add(new StructureOceanMonumentPieces$YZDoubleRoomFitHelper(null));
        a3.add(new StructureOceanMonumentPieces$ZDoubleRoomFitHelper(null));
        a3.add(new StructureOceanMonumentPieces$XDoubleRoomFitHelper(null));
        a3.add(new StructureOceanMonumentPieces$YDoubleRoomFitHelper(null));
        a3.add(new StructureOceanMonumentPieces$FitSimpleRoomTopHelper(null));
        a3.add(new StructureOceanMonumentPieces$FitSimpleRoomHelper(null));
        Iterator iterator = a8.iterator();
        block4: while (true) {
            Iterator iterator2 = iterator;
            block5: while (iterator2.hasNext()) {
                StructureOceanMonumentPieces$RoomDefinition a9 = (StructureOceanMonumentPieces$RoomDefinition)iterator.next();
                if (a9.field_175964_e || a9.func_175961_b()) continue block4;
                Iterator a10 = a3.iterator();
                do {
                    if (a10.hasNext()) continue;
                    iterator2 = iterator;
                    continue block5;
                } while (!(a2 = (StructureOceanMonumentPieces$MonumentRoomFitHelper)a10.next()).func_175969_a(a9));
                a5.field_175843_q.add(a2.func_175968_a((EnumFacing)((Object)a5.field_175843_q), a9, (Random)a4));
                continue block4;
            }
            break;
        }
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding4 = a5;
        int a11 = ((StructureBoundingBox)((Object)structureOceanMonumentPieces$MonumentBuilding4.field_175845_o)).maxZ;
        int a12 = structureOceanMonumentPieces$MonumentBuilding4.getXWithOffset(9, 22);
        int a13 = structureOceanMonumentPieces$MonumentBuilding4.getZWithOffset(9, 22);
        Object object = a2 = structureOceanMonumentPieces$MonumentBuilding4.field_175843_q.iterator();
        while (object.hasNext()) {
            StructureOceanMonumentPieces$Piece structureOceanMonumentPieces$Piece = (StructureOceanMonumentPieces$Piece)a2.next();
            object = a2;
            ((StructureComponent)((Object)a)).getBoundingBox().offset(a12, a11, a13);
        }
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding5 = a5;
        StructureOceanMonumentPieces$MonumentBuilding structureOceanMonumentPieces$MonumentBuilding6 = a5;
        a2 = StructureBoundingBox.func_175899_a(structureOceanMonumentPieces$MonumentBuilding5.getXWithOffset(1, 1), structureOceanMonumentPieces$MonumentBuilding6.getYWithOffset(1), a5.getZWithOffset(1, 1), a5.getXWithOffset(23, 21), a5.getYWithOffset(8), a5.getZWithOffset(23, 21));
        a = StructureBoundingBox.func_175899_a(structureOceanMonumentPieces$MonumentBuilding5.getXWithOffset(34, 1), a5.getYWithOffset(1), a5.getZWithOffset(34, 1), a5.getXWithOffset(56, 21), a5.getYWithOffset(8), a5.getZWithOffset(56, 21));
        StructureBoundingBox a14 = StructureBoundingBox.func_175899_a(structureOceanMonumentPieces$MonumentBuilding6.getXWithOffset(22, 22), a5.getYWithOffset(13), a5.getZWithOffset(22, 22), a5.getXWithOffset(35, 35), a5.getYWithOffset(17), a5.getZWithOffset(35, 35));
        int a15 = a4.nextInt();
        structureOceanMonumentPieces$MonumentBuilding5.field_175843_q.add(new StructureOceanMonumentPieces$WingRoom((EnumFacing)((Object)a5.field_175843_q), (StructureBoundingBox)a2, a15));
        a5.field_175843_q.add(new StructureOceanMonumentPieces$WingRoom((EnumFacing)((Object)a5.field_175843_q), a, ++a15));
        ++a15;
        a5.field_175843_q.add(new StructureOceanMonumentPieces$Penthouse((EnumFacing)((Object)a5.field_175843_q), a14));
    }

    public StructureOceanMonumentPieces$MonumentBuilding() {
        StructureOceanMonumentPieces$MonumentBuilding a;
        a.field_175843_q = Lists.newArrayList();
    }
}

