/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;
import net.minecraft.world.gen.structure.StructureStart;

public class MapGenNetherBridge$Start
extends StructureStart {
    /*
     * WARNING - void declaration
     */
    public MapGenNetherBridge$Start(World a, Random a2, int a3, int a4) {
        void a5;
        MapGenNetherBridge$Start a6;
        MapGenNetherBridge$Start mapGenNetherBridge$Start = a6;
        super(a3, a4);
        StructureNetherBridgePieces$Start a7 = new StructureNetherBridgePieces$Start(a2, (a3 << 4) + 2, (a4 << 4) + 2);
        mapGenNetherBridge$Start.components.add(a7);
        StructureNetherBridgePieces$Start structureNetherBridgePieces$Start = a7;
        structureNetherBridgePieces$Start.buildComponent(structureNetherBridgePieces$Start, a6.components, a2);
        List list = structureNetherBridgePieces$Start.field_74967_d;
        void v2 = a5;
        while (!v2.isEmpty()) {
            void v3 = a5;
            ((StructureComponent)v3.remove(a2.nextInt(v3.size()))).buildComponent(a7, a6.components, a2);
            v2 = a5;
        }
        a6();
        a6.setRandomHeight(a, a2, 48, 70);
    }

    public MapGenNetherBridge$Start() {
        MapGenNetherBridge$Start a;
    }
}

