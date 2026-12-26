/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.StructureStrongholdPieces;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;

public class MapGenStronghold$Start
extends StructureStart {
    public MapGenStronghold$Start() {
        MapGenStronghold$Start a;
    }

    /*
     * WARNING - void declaration
     */
    public MapGenStronghold$Start(World a, Random a2, int a3, int a4) {
        void a5;
        MapGenStronghold$Start a6;
        MapGenStronghold$Start mapGenStronghold$Start = a6;
        super(a3, a4);
        StructureStrongholdPieces.prepareStructurePieces();
        StructureStrongholdPieces$Stairs2 a7 = new StructureStrongholdPieces$Stairs2(0, a2, (a3 << 4) + 2, (a4 << 4) + 2);
        mapGenStronghold$Start.components.add(a7);
        StructureStrongholdPieces$Stairs2 structureStrongholdPieces$Stairs2 = a7;
        structureStrongholdPieces$Stairs2.buildComponent(structureStrongholdPieces$Stairs2, a6.components, a2);
        List list = structureStrongholdPieces$Stairs2.field_75026_c;
        void v2 = a5;
        while (!v2.isEmpty()) {
            void v3 = a5;
            ((StructureComponent)v3.remove(a2.nextInt(v3.size()))).buildComponent(a7, a6.components, a2);
            v2 = a5;
        }
        a6();
        a6.markAvailableHeight(a, a2, 10);
    }
}

