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
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$PieceWeight;
import net.minecraft.world.gen.structure.StructureVillagePieces$Church;
import net.minecraft.world.gen.structure.StructureVillagePieces$Field1;
import net.minecraft.world.gen.structure.StructureVillagePieces$Field2;
import net.minecraft.world.gen.structure.StructureVillagePieces$Hall;
import net.minecraft.world.gen.structure.StructureVillagePieces$House1;
import net.minecraft.world.gen.structure.StructureVillagePieces$House2;
import net.minecraft.world.gen.structure.StructureVillagePieces$House3;
import net.minecraft.world.gen.structure.StructureVillagePieces$House4Garden;
import net.minecraft.world.gen.structure.StructureVillagePieces$Path;
import net.minecraft.world.gen.structure.StructureVillagePieces$Start;
import net.minecraft.world.gen.structure.StructureVillagePieces$Torch;
import net.minecraft.world.gen.structure.StructureVillagePieces$Village;
import net.minecraft.world.gen.structure.StructureVillagePieces$Well;
import net.minecraft.world.gen.structure.StructureVillagePieces$WoodHut;

public class StructureVillagePieces {
    /*
     * WARNING - void declaration
     */
    public static List getStructureVillageWeightedPieceList(Random a, int a2) {
        void a3;
        ArrayList arrayList = Lists.newArrayList();
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$House4Garden.class, 4, MathHelper.getRandomIntegerInRange(a, 2 + a2, 4 + a2 * 2)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$Church.class, 20, MathHelper.getRandomIntegerInRange(a, 0 + a2, 1 + a2)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$House1.class, 20, MathHelper.getRandomIntegerInRange(a, 0 + a2, 2 + a2)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$WoodHut.class, 3, MathHelper.getRandomIntegerInRange(a, 2 + a2, 5 + a2 * 3)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$Hall.class, 15, MathHelper.getRandomIntegerInRange(a, 0 + a2, 2 + a2)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$Field1.class, 3, MathHelper.getRandomIntegerInRange(a, 1 + a2, 4 + a2)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$Field2.class, 3, MathHelper.getRandomIntegerInRange(a, 2 + a2, 4 + a2 * 2)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$House2.class, 15, MathHelper.getRandomIntegerInRange(a, 0, 1 + a2)));
        a3.add(new StructureStrongholdPieces$PieceWeight(StructureVillagePieces$House3.class, 8, MathHelper.getRandomIntegerInRange(a, 0 + a2, 3 + a2 * 2)));
        Iterator iterator = a3.iterator();
        block0: while (true) {
            void a4;
            void v0 = a4;
            while (v0.hasNext()) {
                if (((StructureStrongholdPieces$PieceWeight)a4.next()).instancesSpawned != 0) continue block0;
                void v1 = a4;
                v0 = v1;
                v1.remove();
            }
            break;
        }
        return a3;
    }

    public static StructureComponent func_176066_d(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        return StructureVillagePieces.func_176069_e(a, a2, a3, a4, a5, a6, a7, a8);
    }

    public static String method3076(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = 4 << 3 ^ 5;
        int n4 = n2;
        int n5 = 4 << 4;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public static void registerVillagePieces() {
        MapGenStructureIO.registerStructure(StructureVillagePieces$House1.class, "ViBH");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Field1.class, "ViDF");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Field2.class, "ViF");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Torch.class, "ViL");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Hall.class, "ViPH");
        MapGenStructureIO.registerStructure(StructureVillagePieces$House4Garden.class, "ViSH");
        MapGenStructureIO.registerStructure(StructureVillagePieces$WoodHut.class, "ViSmH");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Church.class, "ViST");
        MapGenStructureIO.registerStructure(StructureVillagePieces$House2.class, "ViS");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Start.class, "ViStart");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Path.class, "ViSR");
        MapGenStructureIO.registerStructure(StructureVillagePieces$House3.class, "ViTRH");
        MapGenStructureIO.registerStructure(StructureVillagePieces$Well.class, "ViW");
    }

    private static StructureComponent func_176069_e(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        if (a8 > 3 + a.terrainType) {
            return null;
        }
        if (Math.abs(a4 - a.getBoundingBox().maxY) <= 112) {
            if (Math.abs(a6 - a.getBoundingBox().minZ) <= 112) {
                StructureBoundingBox a9 = StructureVillagePieces$Path.func_175848_a(a, a2, a3, a4, a5, a6, a7);
                if (a9 != null) {
                    if (a9.maxZ > 10) {
                        StructureVillagePieces$Path a10;
                        StructureVillagePieces$Path structureVillagePieces$Path = a10 = new StructureVillagePieces$Path(a, a8, a3, a9, a7);
                        int a11 = (a10.boundingBox.maxY + structureVillagePieces$Path.boundingBox.minX) / 2;
                        int a12 = (a10.boundingBox.minZ + a10.boundingBox.maxX) / 2;
                        int a13 = structureVillagePieces$Path.boundingBox.minX - a10.boundingBox.maxY;
                        int a14 = a10.boundingBox.maxX - a10.boundingBox.minZ;
                        int a15 = a13 > a14 ? a13 : a14;
                        if (a.getWorldChunkManager().areBiomesViable(a11, a12, a15 / 2 + 4, MapGenVillage.villageSpawnBiomes)) {
                            StructureVillagePieces$Path structureVillagePieces$Path2 = a10;
                            a2.add(a10);
                            a.field_74932_i.add(structureVillagePieces$Path2);
                            return structureVillagePieces$Path2;
                        }
                    }
                }
                return null;
            }
        }
        return null;
    }

    private static int func_75079_a(List a) {
        Iterator iterator;
        boolean a2 = false;
        int a3 = 0;
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            StructureStrongholdPieces$PieceWeight a4 = (StructureStrongholdPieces$PieceWeight)iterator.next();
            if (a4.instancesSpawned > 0) {
                StructureStrongholdPieces$PieceWeight structureStrongholdPieces$PieceWeight = a4;
                if (structureStrongholdPieces$PieceWeight.pieceWeight < structureStrongholdPieces$PieceWeight.instancesSpawned) {
                    a2 = true;
                }
            }
            a3 += a4.instancesLimit;
            iterator2 = iterator;
        }
        if (a2) {
            return a3;
        }
        return -1;
    }

    private static StructureVillagePieces$Village method3077(StructureVillagePieces$Start a, StructureStrongholdPieces$PieceWeight a2, List a3, Random a4, int a5, int a6, int a7, EnumFacing a8, int a9) {
        Class a10 = a2.pieceClass;
        StructureVillagePieces$Village a11 = null;
        if (a10 == StructureVillagePieces$House4Garden.class) {
            a11 = StructureVillagePieces$House4Garden.func_175858_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$Church.class) {
            a11 = StructureVillagePieces$Church.func_175854_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$House1.class) {
            a11 = StructureVillagePieces$House1.func_175850_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$WoodHut.class) {
            a11 = StructureVillagePieces$WoodHut.func_175853_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$Hall.class) {
            a11 = StructureVillagePieces$Hall.func_175857_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$Field1.class) {
            a11 = StructureVillagePieces$Field1.func_175851_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$Field2.class) {
            a11 = StructureVillagePieces$Field2.func_175852_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$House2.class) {
            a11 = StructureVillagePieces$House2.func_175855_a(a, a3, a4, a5, a6, a7, a8, a9);
            return a11;
        }
        if (a10 == StructureVillagePieces$House3.class) {
            a11 = StructureVillagePieces$House3.func_175849_a(a, a3, a4, a5, a6, a7, a8, a9);
        }
        return a11;
    }

    private static StructureComponent access$000(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        if (a8 > 50) {
            return null;
        }
        if (Math.abs(a4 - a.getBoundingBox().maxY) <= 112) {
            if (Math.abs(a6 - a.getBoundingBox().minZ) <= 112) {
                StructureVillagePieces$Village a9 = StructureVillagePieces.func_176067_c(a, a2, a3, a4, a5, a6, a7, a8 + 1);
                if (a9 != null) {
                    StructureVillagePieces$Village structureVillagePieces$Village = a9;
                    StructureVillagePieces$Village structureVillagePieces$Village2 = a9;
                    int a10 = (structureVillagePieces$Village.boundingBox.maxY + structureVillagePieces$Village2.boundingBox.minX) / 2;
                    int a11 = (structureVillagePieces$Village.boundingBox.minZ + a9.boundingBox.maxX) / 2;
                    int a12 = structureVillagePieces$Village2.boundingBox.minX - a9.boundingBox.maxY;
                    int a13 = structureVillagePieces$Village.boundingBox.maxX - a9.boundingBox.minZ;
                    int a14 = a12 > a13 ? a12 : a13;
                    if (a.getWorldChunkManager().areBiomesViable(a10, a11, a14 / 2 + 4, MapGenVillage.villageSpawnBiomes)) {
                        StructureVillagePieces$Village structureVillagePieces$Village3 = a9;
                        a2.add(a9);
                        a.structureVillageWeightedPieceList.add(structureVillagePieces$Village3);
                        return structureVillagePieces$Village3;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public StructureVillagePieces() {
        StructureVillagePieces a;
    }

    public static StructureComponent access$100(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8) {
        return StructureVillagePieces.access$000(a, a2, a3, a4, a5, a6, a7, a8);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private static StructureVillagePieces$Village func_176067_c(StructureVillagePieces$Start a, List a, Random a, int a, int a, int a, EnumFacing a, int a) {
        a = StructureVillagePieces.func_75079_a(a.field_74930_j);
        if (a <= 0) {
            return null;
        }
        a = 0;
        block0: while (true) {
            if (a < 5) {
                ++a;
            } else {
                a = StructureVillagePieces$Torch.func_175856_a(a, a, a, a, a, a, a);
                if (a != null) {
                    return new StructureVillagePieces$Torch(a, a, a, a, a);
                }
                return null;
            }
            a = a.nextInt(a);
            var11_12 = a.field_74930_j.iterator();
            while (true) {
                if (!var11_12.hasNext()) continue block0;
                a = (StructureStrongholdPieces$PieceWeight)var11_12.next();
                if ((a -= a.instancesLimit) >= 0) continue;
                if (!a.canSpawnMoreStructuresOfType(a)) continue block0;
                if (a == a.structureStrongholdPieces$PieceWeight) {
                    if (a.field_74930_j.size() > 1) ** break;
                }
                if ((a = StructureVillagePieces.method3077(a, a, a, a, a, a, a, a, a)) != null) break block0;
            }
            break;
        }
        v0 = a;
        ++v0.pieceWeight;
        a.structureStrongholdPieces$PieceWeight = v0;
        if (!v0.canSpawnMoreStructures()) {
            a.field_74930_j.remove(a);
        }
        return a;
    }
}

