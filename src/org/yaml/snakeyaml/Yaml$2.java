/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelRenderer$AmbientOcclusionFace;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import today.flux.misc.Class2573;
import today.flux.utility.SystemInfo;

public class Yaml$2 {
    private IBlockState iBlockState;
    private int intValue;
    private GameSettings gameSettings;
    private BlockPos blockPos;
    private int intValue2;
    private int intValue3;
    private IBlockAccess iBlockAccess;
    private BitSet bitSet;
    private Class2573 class2573;
    private boolean[] array;
    private float[] array2;
    private static ThreadLocal threadLocal = new ThreadLocal();
    private BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace;

    public static Yaml$2 method1866(IBlockAccess a, IBlockState a2, BlockPos a3) {
        Yaml$2 a4 = (Yaml$2)threadLocal.get();
        if (a4 == null) {
            a4 = new Yaml$2(a, a2, a3);
            threadLocal.set(a4);
            return a4;
        }
        Yaml$2 yaml$2 = a4;
        yaml$2.method1874(a, a2, a3);
        return yaml$2;
    }

    public int method1867() {
        Yaml$2 a;
        if (a.intValue3 < 0) {
            a.intValue3 = Block.getIdFromBlock(a.iBlockState.getBlock());
        }
        return a.intValue3;
    }

    /*
     * Unable to fully structure code
     */
    public boolean method1868(List a) {
        if (a.intValue >= 0 || a.size() <= 0) ** GOTO lbl11
        if (a.get(0) instanceof BreakingFour) {
            v0 = a;
            a.intValue = 1;
        } else {
            a.intValue = 0;
lbl11:
            // 2 sources

            v0 = a;
        }
        if (v0.intValue == 1) {
            return true;
        }
        return false;
    }

    public float[] getArray2() {
        Yaml$2 a;
        return a.array2;
    }

    /*
     * Unable to fully structure code
     */
    public boolean method1870(BakedQuad a) {
        if (a.intValue >= 0) ** GOTO lbl9
        if (a instanceof BreakingFour) {
            v0 = a;
            a.intValue = 1;
        } else {
            a.intValue = 0;
lbl9:
            // 2 sources

            v0 = a;
        }
        if (v0.intValue == 1) {
            return true;
        }
        return false;
    }

    public BlockModelRenderer$AmbientOcclusionFace getBlockModelRenderer$AmbientOcclusionFace() {
        Yaml$2 a;
        return a.blockModelRenderer$AmbientOcclusionFace;
    }

    public Class2573 method1872() {
        Yaml$2 a;
        if (a.class2573 == null) {
            Yaml$2 yaml$2 = a;
            yaml$2.class2573 = new Class2573(0, 0, 0);
        }
        return a.class2573;
    }

    public boolean[] method1873() {
        Yaml$2 a;
        if (a.array == null) {
            a.array = new boolean[4];
        }
        return a.array;
    }

    /*
     * WARNING - void declaration
     */
    private void method1874(IBlockAccess iBlockAccess, IBlockState iBlockState, BlockPos blockPos) {
        void a;
        void a2;
        void a3;
        Yaml$2 a4;
        Yaml$2 yaml$2 = a4;
        Yaml$2 yaml$22 = a4;
        yaml$22.iBlockAccess = a3;
        yaml$22.iBlockState = a2;
        yaml$2.blockPos = a;
        yaml$2.intValue3 = -1;
        a4.intValue2 = -1;
        a4.intValue = -1;
        a4.bitSet.clear();
    }

    public IBlockState getIBlockState() {
        Yaml$2 a;
        return a.iBlockState;
    }

    public BitSet getBitSet() {
        Yaml$2 a;
        return a.bitSet;
    }

    public boolean method1877() {
        Yaml$2 a;
        if (a.intValue == 1) {
            return true;
        }
        return false;
    }

    public int method1878() {
        Yaml$2 a;
        if (a.intValue2 < 0) {
            a.intValue2 = a.iBlockState.getBlock().getStateId(a.iBlockState);
        }
        return a.intValue2;
    }

    /*
     * WARNING - void declaration
     */
    private Yaml$2(IBlockAccess iBlockAccess, IBlockState iBlockState, BlockPos blockPos) {
        void a;
        void a2;
        void a3;
        Yaml$2 a4;
        Yaml$2 yaml$2 = a4;
        a4.intValue3 = -1;
        yaml$2.intValue2 = -1;
        yaml$2.intValue = -1;
        yaml$2.array2 = new float[EnumFacing.array.length * 2];
        Yaml$2 yaml$22 = a4;
        Yaml$2 yaml$23 = a4;
        Yaml$2 yaml$24 = a4;
        Yaml$2 yaml$25 = a4;
        yaml$24.bitSet = new BitSet(3);
        Yaml$2 yaml$26 = a4;
        yaml$24.blockModelRenderer$AmbientOcclusionFace = new BlockModelRenderer$AmbientOcclusionFace();
        yaml$24.class2573 = null;
        yaml$23.array = null;
        yaml$23.iBlockAccess = a3;
        yaml$22.iBlockState = a2;
        yaml$22.blockPos = a;
        yaml$22.gameSettings = SystemInfo.method2585();
    }
}

