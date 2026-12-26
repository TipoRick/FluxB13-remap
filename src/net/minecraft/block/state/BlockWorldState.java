/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block.state;

import com.google.common.base.Predicate;
import net.minecraft.block.state.BlockWorldState$1;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockWorldState {
    private TileEntity tileEntity;
    private final BlockPos pos;
    private boolean field_181628_c;
    private IBlockState state;
    private final boolean tileEntityInitialized;
    private final World world;

    public IBlockState getBlockState() {
        BlockWorldState a;
        block2: {
            block3: {
                if (a.state != null) break block2;
                if (a.tileEntityInitialized) break block3;
                BlockWorldState blockWorldState = a;
                if (!blockWorldState.world.isWater(blockWorldState.pos)) break block2;
            }
            BlockWorldState blockWorldState = a;
            blockWorldState.state = blockWorldState.world.getBlockState(blockWorldState.pos);
        }
        return a.state;
    }

    public static String method2326(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = 5 << 4 ^ 5;
        int n4 = n2;
        int n5 = 4 << 4 ^ 3;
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

    public TileEntity getTileEntity() {
        BlockWorldState a;
        if (a.tileEntity == null && !a.field_181628_c) {
            a.tileEntity = a.world.getTileEntity(a.pos);
            a.field_181628_c = true;
        }
        return a.tileEntity;
    }

    public static Predicate hasState(Predicate a) {
        return new BlockWorldState$1(a);
    }

    /*
     * WARNING - void declaration
     */
    public BlockWorldState(World world, BlockPos blockPos, boolean bl) {
        void a;
        void a2;
        BlockWorldState a3;
        BlockWorldState blockWorldState = a3;
        a3.world = a2;
        blockWorldState.pos = a;
        blockWorldState.tileEntityInitialized = bl;
    }

    public BlockPos getPos() {
        BlockWorldState a;
        return a.pos;
    }
}

