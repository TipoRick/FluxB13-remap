/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class ViewFrustum {
    public final World world;
    public int countChunksY;
    public int countChunksX;
    public RenderChunk[] renderChunks;
    public final RenderGlobal renderGlobal;
    public int countChunksZ;

    private int func_178157_a(int a, int a2, int a3) {
        int a4 = a3 * 16;
        int a5 = a4 - a + a2 / 2;
        if (a5 < 0) {
            a5 -= a2 - 1;
        }
        return a4 - a5 / a2 * a2;
    }

    public void deleteGlResources() {
        int n;
        ViewFrustum a;
        RenderChunk[] renderChunkArray = a.renderChunks;
        int n2 = a.renderChunks.length;
        int n3 = n = 0;
        while (n3 < n2) {
            renderChunkArray[n++].method909();
            n3 = n;
        }
    }

    public void updateChunkPositions(double a, double a2) {
        int a3;
        ViewFrustum a4;
        int a5 = MathHelper.floor_double(a) - 8;
        int a6 = MathHelper.floor_double(a2) - 8;
        int a7 = a4.countChunksZ * 16;
        int n = a3 = 0;
        while (n < a4.countChunksZ) {
            int a8;
            int a9 = a4.func_178157_a(a5, a7, a3);
            int n2 = a8 = 0;
            while (n2 < a4.countChunksX) {
                int a10;
                int a11 = a4.func_178157_a(a6, a7, a8);
                int n3 = a10 = 0;
                while (n3 < a4.countChunksY) {
                    int a12 = a10 * 16;
                    BlockPos a13 = new BlockPos(a9, a12, a11);
                    RenderChunk a14 = a4.renderChunks[(a8 * a4.countChunksY + a10) * a4.countChunksZ + a3];
                    if (!a13.equals(a14.getPosition())) {
                        a14.setPosition(a13);
                    }
                    n3 = ++a10;
                }
                n2 = ++a8;
            }
            n = ++a3;
        }
    }

    public void setCountChunksXYZ(int a) {
        ViewFrustum a2;
        int a3 = a * 2 + 1;
        ViewFrustum viewFrustum = a2;
        a2.countChunksZ = a3;
        viewFrustum.countChunksY = 16;
        viewFrustum.countChunksX = a3;
    }

    public RenderChunk getRenderChunk(BlockPos a) {
        ViewFrustum a2;
        BlockPos blockPos = a;
        int a3 = MathHelper.roundUp(blockPos.getY(), 16);
        int a4 = MathHelper.roundUp(blockPos.getX(), 16);
        int a5 = MathHelper.roundUp(blockPos.getZ(), 16);
        if (a4 >= 0 && a4 < a2.countChunksY) {
            if ((a3 %= a2.countChunksZ) < 0) {
                a3 += a2.countChunksZ;
            }
            if ((a5 %= a2.countChunksX) < 0) {
                a5 += a2.countChunksX;
            }
            int a6 = (a5 * a2.countChunksY + a4) * a2.countChunksZ + a3;
            return a2.renderChunks[a6];
        }
        return null;
    }

    public static String method2021(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 3 ^ 2;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ 4;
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

    /*
     * WARNING - void declaration
     */
    public ViewFrustum(World world, int n, RenderGlobal renderGlobal, IRenderChunkFactory iRenderChunkFactory) {
        void a;
        void a2;
        void a3;
        ViewFrustum a4;
        ViewFrustum viewFrustum = a4;
        ViewFrustum viewFrustum2 = a4;
        viewFrustum2.renderGlobal = a3;
        viewFrustum2.world = a2;
        viewFrustum.setCountChunksXYZ((int)a);
        viewFrustum.createRenderChunks(iRenderChunkFactory);
    }

    public void markBlocksForUpdate(int a, int a2, int a3, int a4, int a5, int a6) {
        int a7;
        int a8 = MathHelper.roundUp(a, 16);
        int a9 = MathHelper.roundUp(a2, 16);
        int a10 = MathHelper.roundUp(a3, 16);
        int a11 = MathHelper.roundUp(a4, 16);
        int a12 = MathHelper.roundUp(a5, 16);
        int a13 = MathHelper.roundUp(a6, 16);
        int n = a7 = a8;
        while (n <= a11) {
            ViewFrustum a14;
            int a15 = a7 % a14.countChunksZ;
            if (a15 < 0) {
                a15 += a14.countChunksZ;
            }
            int n2 = a9;
            while (n2 <= a12) {
                int a16;
                int a17 = a16 % a14.countChunksY;
                if (a17 < 0) {
                    a17 += a14.countChunksY;
                }
                int n3 = a10;
                while (n3 <= a13) {
                    int a18;
                    int a19 = a18 % a14.countChunksX;
                    if (a19 < 0) {
                        a19 += a14.countChunksX;
                    }
                    int a20 = (a19 * a14.countChunksY + a17) * a14.countChunksZ + a15;
                    a14.renderChunks[a20].setNeedsUpdate(true);
                    n3 = ++a18;
                }
                n2 = ++a16;
            }
            n = ++a7;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void createRenderChunks(IRenderChunkFactory iRenderChunkFactory) {
        int a;
        ViewFrustum a2;
        ViewFrustum viewFrustum = this;
        a2.renderChunks = new RenderChunk[viewFrustum.countChunksZ * viewFrustum.countChunksY * a2.countChunksX];
        int a3 = 0;
        int n = a = 0;
        while (n < a2.countChunksZ) {
            int a4;
            int n2 = a4 = 0;
            while (n2 < a2.countChunksY) {
                int a5;
                int n3 = a5 = 0;
                while (n3 < a2.countChunksX) {
                    void a6;
                    int a7 = (a5 * a2.countChunksY + a4) * a2.countChunksZ + a;
                    BlockPos a8 = new BlockPos(a * 16, a4 * 16, a5 * 16);
                    ViewFrustum viewFrustum2 = a2;
                    RenderChunk renderChunk = a6.makeRenderChunk(viewFrustum2.world, viewFrustum2.renderGlobal, a8, a3);
                    ++a3;
                    a2.renderChunks[a7] = renderChunk;
                    n3 = ++a5;
                }
                n2 = ++a4;
            }
            n = ++a;
        }
    }
}

