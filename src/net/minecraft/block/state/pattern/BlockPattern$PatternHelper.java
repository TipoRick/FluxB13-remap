/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.google.common.cache.LoadingCache
 */
package net.minecraft.block.state.pattern;

import com.google.common.base.Objects;
import com.google.common.cache.LoadingCache;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class BlockPattern$PatternHelper {
    private final EnumFacing finger;
    private final int field_181120_e;
    private final int field_181121_f;
    private final EnumFacing thumb;
    private final BlockPos pos;
    private final int field_181122_g;
    private final LoadingCache lcache;

    public int func_181118_d() {
        BlockPattern$PatternHelper a;
        return a.field_181122_g;
    }

    public BlockWorldState translateOffset(int a, int a2, int a3) {
        BlockPattern$PatternHelper a4;
        BlockPattern$PatternHelper blockPattern$PatternHelper = a4;
        return (BlockWorldState)blockPattern$PatternHelper.lcache.getUnchecked((Object)BlockPattern.translateOffset(blockPattern$PatternHelper.pos, a4.getFinger(), a4.getThumb(), a, a2, a3));
    }

    public int func_181119_e() {
        BlockPattern$PatternHelper a;
        return a.field_181120_e;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPattern$PatternHelper(BlockPos blockPos, EnumFacing enumFacing, EnumFacing enumFacing2, LoadingCache loadingCache, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        BlockPattern$PatternHelper a7;
        BlockPattern$PatternHelper blockPattern$PatternHelper = a7;
        BlockPattern$PatternHelper blockPattern$PatternHelper2 = a7;
        BlockPattern$PatternHelper blockPattern$PatternHelper3 = a7;
        a7.pos = a6;
        blockPattern$PatternHelper3.thumb = a5;
        blockPattern$PatternHelper3.finger = a4;
        blockPattern$PatternHelper2.lcache = a3;
        blockPattern$PatternHelper2.field_181120_e = a2;
        blockPattern$PatternHelper.field_181122_g = a;
        blockPattern$PatternHelper.field_181121_f = n3;
    }

    public EnumFacing getFinger() {
        BlockPattern$PatternHelper a;
        return a.thumb;
    }

    public String toString() {
        BlockPattern$PatternHelper a;
        return Objects.toStringHelper((Object)a).add("up", (Object)a.finger).add("forwards", (Object)a.thumb).add("frontTopLeft", (Object)a.pos).toString();
    }

    public BlockPos func_181117_a() {
        BlockPattern$PatternHelper a;
        return a.pos;
    }

    public EnumFacing getThumb() {
        BlockPattern$PatternHelper a;
        return a.finger;
    }
}

