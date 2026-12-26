/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$1;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$2;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$ChestCorridor;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Corridor;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Crossing;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$LeftTurn;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Library;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$PortalRoom;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Prison;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$RightTurn;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$RoomCrossing;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$StairsStraight;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stones;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Straight;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold;
import net.minecraft.world.gen.structure.StructureVillagePieces$PieceWeight;

public class StructureStrongholdPieces {
    private static Class strongComponentType;
    private static List structurePieceList;
    private static final StructureVillagePieces$PieceWeight[] array;
    public static int totalWeight;
    private static final StructureStrongholdPieces$Stones strongholdStones;

    private static StructureStrongholdPieces$Stronghold func_175954_a(Class a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        StructureStrongholdPieces$Stronghold a9 = null;
        if (a == StructureStrongholdPieces$Straight.class) {
            a9 = StructureStrongholdPieces$Straight.func_175862_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$Prison.class) {
            a9 = StructureStrongholdPieces$Prison.func_175860_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$LeftTurn.class) {
            a9 = StructureStrongholdPieces$LeftTurn.func_175867_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$RightTurn.class) {
            a9 = StructureStrongholdPieces$RightTurn.func_175867_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$RoomCrossing.class) {
            a9 = StructureStrongholdPieces$RoomCrossing.func_175859_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$StairsStraight.class) {
            a9 = StructureStrongholdPieces$StairsStraight.func_175861_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$Stairs.class) {
            a9 = StructureStrongholdPieces$Stairs.func_175863_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$Crossing.class) {
            a9 = StructureStrongholdPieces$Crossing.func_175866_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$ChestCorridor.class) {
            a9 = StructureStrongholdPieces$ChestCorridor.func_175868_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$Library.class) {
            a9 = StructureStrongholdPieces$Library.func_175864_a(a2, a3, a4, a5, a6, a7, a8);
            return a9;
        }
        if (a == StructureStrongholdPieces$PortalRoom.class) {
            a9 = StructureStrongholdPieces$PortalRoom.func_175865_a(a2, a3, a4, a5, a6, a7, a8);
        }
        return a9;
    }

    public void registerStrongholdPieces() {
        StructureStrongholdPieces a;
        a();
    }

    private static boolean canAddStructurePieces() {
        Iterator iterator;
        boolean a = false;
        totalWeight = 0;
        Iterator iterator2 = iterator = structurePieceList.iterator();
        while (iterator2.hasNext()) {
            StructureVillagePieces$PieceWeight a2 = (StructureVillagePieces$PieceWeight)iterator.next();
            if (a2.villagePieceWeight > 0) {
                StructureVillagePieces$PieceWeight structureVillagePieces$PieceWeight = a2;
                if (structureVillagePieces$PieceWeight.villagePiecesSpawned < structureVillagePieces$PieceWeight.villagePieceWeight) {
                    a = true;
                }
            }
            totalWeight += a2.villagePiecesLimit;
            iterator2 = iterator;
        }
        return a;
    }

    private static StructureComponent func_175953_c(StructureStrongholdPieces$Stairs2 a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        if (a8 > 50) {
            return null;
        }
        if (Math.abs(a4 - a.getBoundingBox().maxY) <= 112) {
            if (Math.abs(a6 - a.getBoundingBox().minZ) <= 112) {
                StructureStrongholdPieces$Stronghold a9 = StructureStrongholdPieces.func_175955_b(a, a2, a3, a4, a5, a6, a7, a8 + 1);
                if (a9 != null) {
                    a2.add(a9);
                    a.field_75026_c.add(a9);
                }
                return a9;
            }
        }
        return null;
    }

    public static void prepareStructurePieces() {
        int n;
        structurePieceList = Lists.newArrayList();
        StructureVillagePieces$PieceWeight[] structureVillagePieces$PieceWeightArray = array;
        int n2 = array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            StructureVillagePieces$PieceWeight a = structureVillagePieces$PieceWeightArray[n];
            structureVillagePieces$PieceWeightArray[n].villagePiecesSpawned = 0;
            structurePieceList.add(a);
            n3 = ++n;
        }
        strongComponentType = null;
    }

    static {
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$ChestCorridor.class, "SHCC");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$Corridor.class, "SHFC");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$Crossing.class, "SH5C");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$LeftTurn.class, "SHLT");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$Library.class, "SHLi");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$PortalRoom.class, "SHPR");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$Prison.class, "SHPH");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$RightTurn.class, "SHRT");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$RoomCrossing.class, "SHRC");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$Stairs.class, "SHSD");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$Stairs2.class, "SHStart");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$Straight.class, "SHS");
        MapGenStructureIO.registerStructure(StructureStrongholdPieces$StairsStraight.class, "SHSSD");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private static StructureStrongholdPieces$Stronghold func_175955_b(StructureStrongholdPieces$Stairs2 a, List a, Random a, int a, int a, int a, EnumFacing a, int a) {
        if (!StructureStrongholdPieces.canAddStructurePieces()) {
            return null;
        }
        if (StructureStrongholdPieces.strongComponentType != null) {
            a = StructureStrongholdPieces.func_175954_a(StructureStrongholdPieces.strongComponentType, a, a, a, a, a, a, a);
            StructureStrongholdPieces.strongComponentType = null;
            if (a != null) {
                return a;
            }
        }
        a = 0;
        block0: while (true) {
            if (a < 5) {
                ++a;
            } else {
                a = StructureStrongholdPieces$Corridor.func_175869_a(a, a, a, a, a, a);
                if (a != null) {
                    if (a.maxZ > 1) {
                        return new StructureStrongholdPieces$Corridor(a, a, a, a);
                    }
                }
                return null;
            }
            a = a.nextInt(StructureStrongholdPieces.totalWeight);
            var10_12 = StructureStrongholdPieces.structurePieceList.iterator();
            while (true) {
                if (!var10_12.hasNext()) continue block0;
                a = (StructureVillagePieces$PieceWeight)var10_12.next();
                if ((a -= a.villagePiecesLimit) >= 0) continue;
                if (!a.canSpawnMoreVillagePiecesOfType(a) || a == a.structureVillagePieces$PieceWeight) ** break;
                a = StructureStrongholdPieces.func_175954_a(a.villagePieceClass, a, a, a, a, a, a, a);
                if (a != null) break block0;
            }
            break;
        }
        v0 = a;
        ++v0.villagePiecesSpawned;
        a.structureVillagePieces$PieceWeight = v0;
        if (!v0.canSpawnMoreVillagePieces()) {
            StructureStrongholdPieces.structurePieceList.remove(a);
        }
        return a;
    }

    public static Class access$102(Class a) {
        strongComponentType = a;
        return strongComponentType;
    }

    public static StructureStrongholdPieces$Stones access$200() {
        return strongholdStones;
    }

    public static StructureComponent access$000(StructureStrongholdPieces$Stairs2 a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        return StructureStrongholdPieces.func_175953_c(a, a2, a3, a4, a5, a6, a7, a8);
    }

    static {
        StructureVillagePieces$PieceWeight[] structureVillagePieces$PieceWeightArray = new StructureVillagePieces$PieceWeight[11];
        structureVillagePieces$PieceWeightArray[0] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$Straight.class, 40, 0);
        structureVillagePieces$PieceWeightArray[1] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$Prison.class, 5, 5);
        structureVillagePieces$PieceWeightArray[2] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$LeftTurn.class, 20, 0);
        structureVillagePieces$PieceWeightArray[3] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$RightTurn.class, 20, 0);
        structureVillagePieces$PieceWeightArray[4] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$RoomCrossing.class, 10, 6);
        structureVillagePieces$PieceWeightArray[5] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$StairsStraight.class, 5, 5);
        structureVillagePieces$PieceWeightArray[6] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$Stairs.class, 5, 5);
        structureVillagePieces$PieceWeightArray[7] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$Crossing.class, 5, 4);
        structureVillagePieces$PieceWeightArray[8] = new StructureVillagePieces$PieceWeight(StructureStrongholdPieces$ChestCorridor.class, 5, 4);
        structureVillagePieces$PieceWeightArray[9] = new StructureStrongholdPieces$1(StructureStrongholdPieces$Library.class, 10, 2);
        structureVillagePieces$PieceWeightArray[10] = new StructureStrongholdPieces$2(StructureStrongholdPieces$PortalRoom.class, 20, 1);
        array = structureVillagePieces$PieceWeightArray;
        strongholdStones = new StructureStrongholdPieces$Stones(null);
    }
}

