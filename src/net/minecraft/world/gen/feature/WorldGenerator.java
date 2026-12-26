/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public abstract class WorldGenerator {
    private final boolean doBlockNotify;

    public void setBlockAndNotifyAdequately(World a, BlockPos a2, IBlockState a3) {
        WorldGenerator a4;
        if (a4.doBlockNotify) {
            a.setBlockState(a2, a3, 3);
            return;
        }
        a.setBlockState(a2, a3, 2);
    }

    public WorldGenerator() {
    }

    public abstract boolean generate(World var1, Random var2, BlockPos var3);

    public static String method1896(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 3 << 1;
        int cfr_ignored_0 = 4 << 3;
        int n5 = (2 ^ 5) << 3 ^ 1;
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

    public WorldGenerator(boolean bl) {
        WorldGenerator a;
        a.doBlockNotify = bl;
    }

    public void func_175904_e() {
        WorldGenerator a;
        a(false);
    }
}

