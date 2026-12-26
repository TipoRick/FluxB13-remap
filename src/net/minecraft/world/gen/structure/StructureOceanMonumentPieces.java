/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleXRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleXYRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleYRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleYZRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$DoubleZRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$EntryRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentBuilding;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$MonumentCoreRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Penthouse;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$SimpleRoom;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$SimpleTopRoom;

public class StructureOceanMonumentPieces {
    public static void registerOceanMonumentPieces() {
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$MonumentBuilding.class, "OMB");
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$MonumentCoreRoom.class, "OMCR");
        MapGenStructureIO.registerStructure(DoubleXRoom.class, "OMDXR");
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$DoubleXYRoom.class, "OMDXYR");
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$DoubleYRoom.class, "OMDYR");
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$DoubleYZRoom.class, "OMDYZR");
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$DoubleZRoom.class, "OMDZR");
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$EntryRoom.class, "OMEntry");
        MapGenStructureIO.registerStructure(StructureOceanMonumentPieces$Penthouse.class, "OMPenthouse");
        MapGenStructureIO.registerStructure(SimpleRoom.class, "OMSimple");
        MapGenStructureIO.registerStructure(SimpleTopRoom.class, "OMSimpleT");
    }

    public StructureOceanMonumentPieces() {
        StructureOceanMonumentPieces a;
    }

    public static String method1827(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 5 << 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int n5 = 4 << 4 ^ (2 << 2 ^ 1);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}

