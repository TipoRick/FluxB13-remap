/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureMineshaftPieces$Room;
import net.minecraft.world.gen.structure.StructureStart;

public class StructureMineshaftStart
extends StructureStart {
    public StructureMineshaftStart() {
        StructureMineshaftStart a;
    }

    public StructureMineshaftStart(World a, Random a2, int a3, int a4) {
        StructureMineshaftStart a5;
        StructureMineshaftStart structureMineshaftStart = a5;
        super(a3, a4);
        StructureMineshaftPieces$Room a6 = new StructureMineshaftPieces$Room(0, a2, (a3 << 4) + 2, (a4 << 4) + 2);
        structureMineshaftStart.components.add(a6);
        StructureMineshaftPieces$Room structureMineshaftPieces$Room = a6;
        structureMineshaftPieces$Room.buildComponent(structureMineshaftPieces$Room, a5.components, a2);
        StructureMineshaftStart structureMineshaftStart2 = a5;
        structureMineshaftStart2();
        structureMineshaftStart2.markAvailableHeight(a, a2, 10);
    }
}

