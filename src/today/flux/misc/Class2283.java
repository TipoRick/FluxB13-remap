/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.block.material.Material;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.EmptyChunk;
import net.minecraft.world.chunk.IChunkProvider;
import today.flux.misc.Class2573;
import today.flux.misc.Class6;
import today.flux.utility.SystemInfo;

public class Class2283 {
    public static String method2796(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (3 << 2 ^ 1);
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ (3 ^ 5);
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

    public static void method2797(GameSettings a, World a2) {
        Entity a3;
        IChunkProvider a4;
        if (a != null) {
            int a5 = 3;
            if (a.flag4) {
                a5 = 1;
            }
            Class6.method2(Blocks.lava, a5);
            Class6.method2(Blocks.flowing_lava, a5);
        }
        if (a2 != null && (a4 = a2.createChunkProvider()) != null && (a3 = SystemInfo.method2588().getRenderViewEntity()) != null) {
            int a6;
            Entity entity = a3;
            int a7 = (int)entity.lastTickPosX / 16;
            int a8 = (int)entity.posZ / 16;
            int a9 = a7 - 512;
            int a10 = a7 + 512;
            int a11 = a8 - 512;
            int a12 = a8 + 512;
            int a13 = 0;
            int n = a6 = a9;
            while (n < a10) {
                int n2 = a11;
                while (n2 < a12) {
                    Chunk a14;
                    int a15;
                    if (a4.chunkExists(a6, a15) && (a14 = a4.provideChunk(a6, a15)) != null && !(a14 instanceof EmptyChunk)) {
                        int a16 = a6 << 4;
                        int a17 = a15 << 4;
                        int a18 = a16 + 16;
                        int a19 = a17 + 16;
                        Class2573 a20 = new Class2573(0, 0, 0);
                        Class2573 a21 = new Class2573(0, 0, 0);
                        int n3 = a16;
                        while (n3 < a18) {
                            int a22;
                            int n4 = a17;
                            while (n4 < a19) {
                                int a23;
                                int a24;
                                Class2573 class2573 = a20;
                                class2573.method2947(a22, 0, a24);
                                BlockPos a25 = a2.getPrecipitationHeight(class2573);
                                int n5 = a23 = 0;
                                while (n5 < a25.getX()) {
                                    Class2573 class25732 = a21;
                                    class25732.method2947(a22, a23, a24);
                                    if (a2.getBlockState(class25732).getBlock().getMaterial() == Material.coral) {
                                        ++a13;
                                        a2.markBlocksDirtyVertical(a22, a24, a21.getIntValue3(), a25.getX());
                                        break;
                                    }
                                    n5 = ++a23;
                                }
                                n4 = ++a24;
                            }
                            n3 = ++a22;
                        }
                    }
                    n2 = ++a15;
                }
                n = ++a6;
            }
            if (a13 > 0) {
                String a26 = "server";
                if (SystemInfo.method2492()) {
                    a26 = "client";
                }
                SystemInfo.method2513(new StringBuilder().insert(0, "ClearWater (").append(a26).append(") relighted ").append(a13).append(" chunks").toString());
            }
        }
    }

    public Class2283() {
        Class2283 a;
    }
}

