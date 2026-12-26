/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.server.management;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.management.PlayerManager$PlayerInstance;
import net.minecraft.util.BlockPos;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.WorldServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PlayerManager {
    private static final Logger pmLogger;
    private final WorldServer theWorldServer;
    private final List players;
    private final int[][] xzDirectionsConst;
    private final List playerInstancesToUpdate;
    private final List playerInstanceList;
    private int playerViewRadius;
    private final LongHashMap playerInstances;
    private long previousTotalWorldTime;

    public static Logger access$000() {
        return pmLogger;
    }

    public static void updatePlayerInstances() {
        pmLogger = LogManager.getLogger();
    }

    private boolean overlaps(int a, int a2, int a3, int a4, int a5) {
        int a6 = a - a3;
        int a7 = a2 - a4;
        if (a6 >= -a5 && a6 <= a5) {
            if (a7 >= -a5 && a7 <= a5) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void addPlayer(EntityPlayerMP a) {
        int a2;
        PlayerManager a3;
        EntityPlayerMP entityPlayerMP = a;
        ArrayList a4 = Lists.newArrayList((Iterable)entityPlayerMP.loadedChunks);
        int a5 = 0;
        int a6 = a3.playerViewRadius;
        int a7 = (int)entityPlayerMP.mcServer >> 4;
        int a8 = (int)entityPlayerMP.loadedChunks >> 4;
        int a9 = 0;
        int a10 = 0;
        ChunkCoordIntPair a11 = PlayerManager$PlayerInstance.access$500(a3.getPlayerInstance(a7, a8, true));
        entityPlayerMP.loadedChunks.clear();
        if (a4.contains(a11)) {
            a.loadedChunks.add(a11);
        }
        int n = a2 = 1;
        while (true) {
            int a12;
            if (n > a6 * 2) break;
            int n2 = a12 = 0;
            while (true) {
                int a13;
                if (n2 >= 2) break;
                int n3 = a5++;
                int[] a14 = a3.xzDirectionsConst[n3 % 4];
                int n4 = a13 = 0;
                while (n4 < a2) {
                    a9 += a14[0];
                    a11 = PlayerManager$PlayerInstance.access$500(a3.getPlayerInstance(a7 + a9, a8 + (a10 += a14[1]), true));
                    if (a4.contains(a11)) {
                        a.loadedChunks.add(a11);
                    }
                    n4 = ++a13;
                }
                n2 = ++a12;
            }
            n = ++a2;
        }
        a5 %= 4;
        int n5 = a2 = 0;
        while (true) {
            if (n5 >= a6 * 2) break;
            a9 += a3.xzDirectionsConst[a5][0];
            a11 = PlayerManager$PlayerInstance.access$500(a3.getPlayerInstance(a7 + a9, a8 + (a10 += a3.xzDirectionsConst[a5][1]), true));
            if (a4.contains(a11)) {
                a.loadedChunks.add(a11);
            }
            n5 = ++a2;
        }
    }

    private PlayerManager$PlayerInstance getPlayerInstance(int a, int a2, boolean a3) {
        PlayerManager a4;
        long a5 = (long)a + Integer.MAX_VALUE | (long)a2 + Integer.MAX_VALUE << 32;
        PlayerManager$PlayerInstance a6 = (PlayerManager$PlayerInstance)a4.playerInstances.remove(a5);
        if (a6 == null && a3) {
            a6 = new PlayerManager$PlayerInstance(a4, a, a2);
            PlayerManager playerManager = a4;
            playerManager.playerInstances.add(a5, a6);
            playerManager.playerInstanceList.add(a6);
        }
        return a6;
    }

    public WorldServer getWorldServer() {
        PlayerManager a;
        return a.theWorldServer;
    }

    /*
     * WARNING - void declaration
     */
    public PlayerManager(WorldServer worldServer) {
        void a;
        PlayerManager a2;
        PlayerManager playerManager = a2;
        a2.players = Lists.newArrayList();
        PlayerManager playerManager2 = a2;
        playerManager2.playerInstances = new LongHashMap();
        playerManager.playerInstancesToUpdate = Lists.newArrayList();
        playerManager.playerInstanceList = Lists.newArrayList();
        int[][] nArrayArray = new int[4][];
        int[] nArray = new int[2];
        nArray[0] = 1;
        nArray[1] = 0;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[2];
        nArray2[0] = 0;
        nArray2[1] = 1;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[2];
        nArray3[0] = -1;
        nArray3[1] = 0;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[2];
        nArray4[0] = 0;
        nArray4[1] = -1;
        nArrayArray[3] = nArray4;
        playerManager.xzDirectionsConst = nArrayArray;
        a2.theWorldServer = a;
        a2.setPlayerViewRadius(a.getMinecraftServer().ap().getCurrentPlayerCount());
    }

    public static List access$300(PlayerManager a) {
        return a.playerInstanceList;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static int getFurthestViewableBlock(int a) {
        return a * 16 - 16;
    }

    public void setPlayerViewRadius(int a) {
        PlayerManager a2;
        if ((a = MathHelper.clamp_int(a, 3, 32)) != a2.playerViewRadius) {
            int a3 = a - a2.playerViewRadius;
            for (EntityPlayerMP a4 : Lists.newArrayList((Iterable)a2.players)) {
                int a5;
                int a6;
                int a7 = (int)a4.mcServer >> 4;
                int a8 = (int)a4.loadedChunks >> 4;
                if (a3 > 0) {
                    int n = a7 - a;
                    while (n <= a7 + a) {
                        int n2 = a8 - a;
                        while (n2 <= a8 + a) {
                            PlayerManager$PlayerInstance a9 = a2.getPlayerInstance(a6, a5, true);
                            if (!PlayerManager$PlayerInstance.access$600(a9).contains(a4)) {
                                a9.addPlayer(a4);
                            }
                            n2 = ++a5;
                        }
                        n = ++a6;
                    }
                    continue;
                }
                int n = a7 - a2.playerViewRadius;
                while (n <= a7 + a2.playerViewRadius) {
                    int n3 = a8 - a2.playerViewRadius;
                    while (n3 <= a8 + a2.playerViewRadius) {
                        if (!a2.overlaps(a6, a5, a7, a8, a)) {
                            a2.getPlayerInstance(a6, a5, true).removePlayer(a4);
                        }
                        n3 = ++a5;
                    }
                    n = ++a6;
                }
            }
            a2.playerViewRadius = a;
        }
    }

    public static List access$400(PlayerManager a) {
        return a.playerInstancesToUpdate;
    }

    public void filterChunkLoadQueue(EntityPlayerMP a) {
        PlayerManager a2;
        int a3;
        EntityPlayerMP entityPlayerMP = a;
        int a4 = (int)entityPlayerMP.mcServer >> 4;
        int a5 = (int)entityPlayerMP.loadedChunks >> 4;
        entityPlayerMP.managedPosZ = (double)entityPlayerMP.mcServer;
        entityPlayerMP.managedPosX = (double)entityPlayerMP.loadedChunks;
        int n = a3 = a4 - a2.playerViewRadius;
        while (n <= a4 + a2.playerViewRadius) {
            int n2 = a5 - a2.playerViewRadius;
            while (n2 <= a5 + a2.playerViewRadius) {
                int a6;
                a2.getPlayerInstance(a3, a6++, true).addPlayer(a);
                n2 = a6;
            }
            n = ++a3;
        }
        a2.players.add(a);
        a2.addPlayer(a);
    }

    public boolean hasPlayerInstance(int a, int a2) {
        PlayerManager a3;
        long a4 = (long)a + Integer.MAX_VALUE | (long)a2 + Integer.MAX_VALUE << 32;
        if (a3.playerInstances.remove(a4) != null) {
            return true;
        }
        return false;
    }

    public boolean isPlayerWatchingChunk(EntityPlayerMP a, int a2, int a3) {
        PlayerManager a4;
        PlayerManager$PlayerInstance a5 = a4.getPlayerInstance(a2, a3, false);
        if (a5 != null && PlayerManager$PlayerInstance.access$600(a5).contains(a) && !a.loadedChunks.contains(PlayerManager$PlayerInstance.access$500(a5))) {
            return true;
        }
        return false;
    }

    public static WorldServer access$100(PlayerManager a) {
        return a.theWorldServer;
    }

    public static LongHashMap access$200(PlayerManager a) {
        return a.playerInstances;
    }

    /*
     * WARNING - void declaration
     */
    public void markBlockForUpdate(BlockPos blockPos) {
        void a;
        void v0 = a;
        int a2 = v0.getY() >> 4;
        int a3 = v0.getZ() >> 4;
        PlayerManager$PlayerInstance a4 = this.getPlayerInstance(a2, a3, false);
        if (a4 != null) {
            a4.flagChunkForUpdate(a.getY() & 0xF, a.getX(), a.getZ() & 0xF);
        }
    }

    public void removePlayer(EntityPlayerMP a) {
        EntityPlayerMP entityPlayerMP = a;
        int a2 = (int)entityPlayerMP.mcServer >> 4;
        int a3 = (int)entityPlayerMP.loadedChunks >> 4;
        double a4 = entityPlayerMP.managedPosZ - a.mcServer;
        double a5 = entityPlayerMP.managedPosX - a.loadedChunks;
        double d = a4;
        double d2 = a5;
        if (d * d + d2 * d2 >= 64.0) {
            PlayerManager a6;
            EntityPlayerMP entityPlayerMP2 = a;
            int a7 = (int)entityPlayerMP2.managedPosZ >> 4;
            int a8 = (int)entityPlayerMP2.managedPosX >> 4;
            int a9 = a6.playerViewRadius;
            int a10 = a2 - a7;
            int a11 = a3 - a8;
            if (a10 != 0 || a11 != 0) {
                int a12;
                int n = a12 = a2 - a9;
                while (n <= a2 + a9) {
                    int n2 = a3 - a9;
                    while (n2 <= a3 + a9) {
                        int a13;
                        if (!a6.overlaps(a12, a13, a7, a8, a9)) {
                            a6.getPlayerInstance(a12, a13, true).addPlayer(a);
                        }
                        if (!a6.overlaps(a12 - a10, a13 - a11, a2, a3, a9)) {
                            PlayerManager$PlayerInstance a14 = a6.getPlayerInstance(a12 - a10, a13 - a11, false);
                            if (a14 != null) {
                                a14.removePlayer(a);
                            }
                        }
                        n2 = ++a13;
                    }
                    n = ++a12;
                }
                a6.addPlayer(a);
                EntityPlayerMP entityPlayerMP3 = a;
                entityPlayerMP3.managedPosZ = (double)entityPlayerMP3.mcServer;
                entityPlayerMP3.managedPosX = (double)entityPlayerMP3.loadedChunks;
            }
        }
    }

    public void updateMountedMovingPlayer(EntityPlayerMP a) {
        PlayerManager a2;
        int a3;
        EntityPlayerMP entityPlayerMP = a;
        int a4 = (int)entityPlayerMP.managedPosZ >> 4;
        int a5 = (int)entityPlayerMP.managedPosX >> 4;
        int n = a3 = a4 - a2.playerViewRadius;
        while (n <= a4 + a2.playerViewRadius) {
            int n2 = a5 - a2.playerViewRadius;
            while (n2 <= a5 + a2.playerViewRadius) {
                int a6;
                PlayerManager$PlayerInstance a7 = a2.getPlayerInstance(a3, a6, false);
                if (a7 != null) {
                    a7.removePlayer(a);
                }
                n2 = ++a6;
            }
            n = ++a3;
        }
        a2.players.remove(a);
    }
}

