/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 */
package net.minecraft.block.state.pattern;

import com.google.common.base.Predicate;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import net.minecraft.block.state.pattern.BlockPattern$CacheLoader;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public class BlockPattern {
    private final int fingerLength;
    private final int thumbLength;
    private final Predicate[][][] blockMatches;
    private final int palmLength;

    public int getThumbLength() {
        BlockPattern a;
        return a.fingerLength;
    }

    private BlockPattern$PatternHelper checkPatternAt(BlockPos a, EnumFacing a2, EnumFacing a3, LoadingCache a4) {
        BlockPattern a5;
        int a6;
        int n = a6 = 0;
        while (n < a5.fingerLength) {
            int a7;
            int n2 = a7 = 0;
            while (n2 < a5.thumbLength) {
                int a8;
                int n3 = a8 = 0;
                while (n3 < a5.palmLength) {
                    if (!a5.blockMatches[a8][a7][a6].apply(a4.getUnchecked((Object)BlockPattern.translateOffset(a, a2, a3, a6, a7, a8)))) {
                        return null;
                    }
                    n3 = ++a8;
                }
                n2 = ++a7;
            }
            n = ++a6;
        }
        BlockPattern blockPattern = a5;
        return new BlockPattern$PatternHelper(a, a2, a3, a4, blockPattern.fingerLength, blockPattern.thumbLength, a5.palmLength);
    }

    public static String method2356(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 3 << 1;
        int n5 = 3 << 3 ^ 5;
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

    /*
     * WARNING - void declaration
     */
    public BlockPattern(Predicate[][][] predicateArray) {
        void a;
        BlockPattern a2;
        BlockPattern blockPattern = a2;
        blockPattern.blockMatches = a;
        blockPattern.palmLength = predicateArray.length;
        if (a2.palmLength > 0) {
            a2.thumbLength = ((void)a[0]).length;
            if (a2.thumbLength > 0) {
                a2.fingerLength = ((void)a[0][0]).length;
                return;
            }
            a2.fingerLength = 0;
            return;
        }
        a2.thumbLength = 0;
        a2.fingerLength = 0;
    }

    public static LoadingCache func_181627_a(World a, boolean a2) {
        return CacheBuilder.newBuilder().build((CacheLoader)new BlockPattern$CacheLoader(a, a2));
    }

    public int getPalmLength() {
        BlockPattern a;
        return a.thumbLength;
    }

    public static BlockPos translateOffset(BlockPos a, EnumFacing a2, EnumFacing a3, int a4, int a5, int a6) {
        if (a2 != a3 && a2 != a3.rotateX()) {
            Vec3i a7 = new Vec3i(a2.getHorizontalIndex(), a2.getFrontOffsetX(), a2.getFrontOffsetZ());
            Vec3i a8 = new Vec3i(a3.getHorizontalIndex(), a3.getFrontOffsetX(), a3.getFrontOffsetZ());
            Vec3i a9 = a7.crossProduct(a8);
            return a.add(a8.getY() * -a5 + a9.getY() * a4 + a7.getY() * a6, a8.getX() * -a5 + a9.getX() * a4 + a7.getX() * a6, a8.getZ() * -a5 + a9.getZ() * a4 + a7.getZ() * a6);
        }
        throw new IllegalArgumentException("Invalid forwards & up combination");
    }

    public BlockPattern$PatternHelper match(World a, BlockPos a2) {
        BlockPattern a3;
        LoadingCache a4 = BlockPattern.func_181627_a(a, false);
        BlockPattern blockPattern = a3;
        int a5 = Math.max(Math.max(blockPattern.fingerLength, blockPattern.thumbLength), a3.palmLength);
        for (BlockPos a6 : BlockPos.getAllInBoxMutable(a2, a2.add(a5 - 1, a5 - 1, a5 - 1))) {
            int n;
            EnumFacing[] enumFacingArray = EnumFacing.values();
            int n2 = enumFacingArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                int n4;
                EnumFacing a7 = enumFacingArray[n];
                EnumFacing[] enumFacingArray2 = EnumFacing.values();
                int n5 = enumFacingArray2.length;
                int n6 = n4 = 0;
                while (n6 < n5) {
                    BlockPattern$PatternHelper a8;
                    EnumFacing a9 = enumFacingArray2[n4];
                    if (a9 != a7 && a9 != a7.rotateX() && (a8 = a3.checkPatternAt(a6, a7, a9, a4)) != null) {
                        return a8;
                    }
                    n6 = ++n4;
                }
                n3 = ++n;
            }
        }
        return null;
    }
}

