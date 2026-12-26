/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import java.util.concurrent.Callable;
import net.minecraft.block.Block;
import net.minecraft.world.World;

public class World$2
implements Callable {
    public final Block field_151300_a;
    public final World field_77405_a;

    /*
     * WARNING - void declaration
     */
    public World$2(World world, Block block) {
        World$2 a;
        void a2;
        a.field_77405_a = a2;
        a.field_151300_a = block;
    }

    public String call() throws Exception {
        World$2 a;
        try {
            Object[] objectArray = new Object[3];
            objectArray[0] = Block.getIdFromBlock(a.field_151300_a);
            objectArray[1] = a.field_151300_a.getLocalizedName();
            objectArray[2] = a.field_151300_a.getClass().getCanonicalName();
            return String.format("ID #%d (%s // %s)", objectArray);
        }
        catch (Throwable a2) {
            return new StringBuilder().insert(0, "ID #").append(Block.getIdFromBlock(a.field_151300_a)).toString();
        }
    }
}

