/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.entity;

import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.EntityTracker$1;
import net.minecraft.entity.EntityTrackerEntry;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.network.Packet;
import net.minecraft.util.Cartesian$1;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.ReportedException;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityTracker {
    private Set trackedEntities;
    private IntHashMap trackedEntityHashTable;
    private int maxTrackingDistanceThreshold;
    private static final Logger logger;
    private final WorldServer theWorld;

    public void trackEntity(Entity a) {
        EntityTracker a2;
        if (a instanceof EntityPlayerMP) {
            Entity entity = a;
            a2.trackEntity(entity, 512, 2);
            EntityPlayerMP a3 = (EntityPlayerMP)entity;
            for (EntityTrackerEntry a4 : a2.trackedEntities) {
                if (a4.trackedEntity == a3) continue;
                a4.removeFromTrackedPlayers(a3);
            }
        } else {
            if (a instanceof EntityFishHook) {
                a2.addEntityToTracker(a, 64, 5, true);
                return;
            }
            if (a instanceof EntityArrow) {
                a2.addEntityToTracker(a, 64, 20, false);
                return;
            }
            if (a instanceof EntitySmallFireball) {
                a2.addEntityToTracker(a, 64, 10, false);
                return;
            }
            if (a instanceof EntityFireball) {
                a2.addEntityToTracker(a, 64, 10, false);
                return;
            }
            if (a instanceof EntitySnowball) {
                a2.addEntityToTracker(a, 64, 10, true);
                return;
            }
            if (a instanceof EntityEnderPearl) {
                a2.addEntityToTracker(a, 64, 10, true);
                return;
            }
            if (a instanceof EntityEnderEye) {
                a2.addEntityToTracker(a, 64, 4, true);
                return;
            }
            if (a instanceof EntityEgg) {
                a2.addEntityToTracker(a, 64, 10, true);
                return;
            }
            if (a instanceof EntityPotion) {
                a2.addEntityToTracker(a, 64, 10, true);
                return;
            }
            if (a instanceof EntityExpBottle) {
                a2.addEntityToTracker(a, 64, 10, true);
                return;
            }
            if (a instanceof EntityFireworkRocket) {
                a2.addEntityToTracker(a, 64, 10, true);
                return;
            }
            if (a instanceof EntityItem) {
                a2.addEntityToTracker(a, 64, 20, true);
                return;
            }
            if (a instanceof EntityMinecart) {
                a2.addEntityToTracker(a, 80, 3, true);
                return;
            }
            if (a instanceof EntityBoat) {
                a2.addEntityToTracker(a, 80, 3, true);
                return;
            }
            if (a instanceof EntitySquid) {
                a2.addEntityToTracker(a, 64, 3, true);
                return;
            }
            if (a instanceof EntityWither) {
                a2.addEntityToTracker(a, 80, 3, false);
                return;
            }
            if (a instanceof EntityBat) {
                a2.addEntityToTracker(a, 80, 3, false);
                return;
            }
            if (a instanceof EntityDragon) {
                a2.addEntityToTracker(a, 160, 3, true);
                return;
            }
            if (a instanceof Cartesian$1) {
                a2.addEntityToTracker(a, 80, 3, true);
                return;
            }
            if (a instanceof EntityTNTPrimed) {
                a2.addEntityToTracker(a, 160, 10, true);
                return;
            }
            if (a instanceof EntityFallingBlock) {
                a2.addEntityToTracker(a, 160, 20, true);
                return;
            }
            if (a instanceof EntityHanging) {
                a2.addEntityToTracker(a, 160, Integer.MAX_VALUE, false);
                return;
            }
            if (a instanceof EntityArmorStand) {
                a2.addEntityToTracker(a, 160, 3, true);
                return;
            }
            if (a instanceof EntityXPOrb) {
                a2.addEntityToTracker(a, 160, 20, true);
                return;
            }
            if (a instanceof EntityEnderCrystal) {
                a2.addEntityToTracker(a, 256, Integer.MAX_VALUE, false);
            }
        }
    }

    public void func_85172_a(EntityPlayerMP a, Chunk a2) {
        EntityTracker a3;
        for (EntityTrackerEntry a4 : a3.trackedEntities) {
            if (a4.trackedEntity == a || a4.trackedEntity.fireResistance != a2.zPosition || a4.trackedEntity.chunkCoordX != a2.queuedLightChecks) continue;
            a4.removeFromTrackedPlayers(a);
        }
    }

    public static void updateTrackedEntities() {
        logger = LogManager.getLogger();
    }

    public void sendToAllTrackingEntity(Entity a, Packet a2) {
        EntityTracker a3;
        EntityTrackerEntry a4 = (EntityTrackerEntry)a3.trackedEntityHashTable.lookup(a.getPortalCooldown());
        if (a4 != null) {
            a4.func_151261_b(a2);
        }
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

    public void untrackEntity(Entity a) {
        EntityTracker a2;
        Object a3;
        if (a instanceof EntityPlayerMP) {
            Iterator iterator;
            a3 = (EntityPlayerMP)a;
            Iterator iterator2 = iterator = a2.trackedEntities.iterator();
            while (iterator2.hasNext()) {
                ((EntityTrackerEntry)iterator.next()).updatePlayerEntity((EntityPlayerMP)a3);
                iterator2 = iterator;
            }
        }
        if ((a3 = (EntityTrackerEntry)a2.trackedEntityHashTable.removeObject(a.getPortalCooldown())) != null) {
            a2.trackedEntities.remove(a3);
            ((EntityTrackerEntry)a3).<clinit>();
        }
    }

    public void func_151248_b(Entity a, Packet a2) {
        EntityTracker a3;
        EntityTrackerEntry a4 = (EntityTrackerEntry)a3.trackedEntityHashTable.lookup(a.getPortalCooldown());
        if (a4 != null) {
            a4.sendPacketToTrackedPlayers(a2);
        }
    }

    public void func_180245_a(EntityPlayerMP a) {
        EntityTracker a2;
        Iterator iterator;
        Iterator iterator2 = iterator = a2.trackedEntities.iterator();
        while (iterator2.hasNext()) {
            ((EntityTrackerEntry)iterator.next()).removeTrackedPlayerSymmetric(a);
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityTracker(WorldServer worldServer) {
        void a;
        EntityTracker a2;
        EntityTracker entityTracker = a2;
        a2.trackedEntities = Sets.newHashSet();
        EntityTracker entityTracker2 = a2;
        entityTracker2.trackedEntityHashTable = new IntHashMap();
        entityTracker.theWorld = a;
        entityTracker.maxTrackingDistanceThreshold = worldServer.getMinecraftServer().ap().getMaxPlayers();
    }

    public void trackEntity(Entity a, int a2, int a3) {
        EntityTracker a4;
        a4.addEntityToTracker(a, a2, a3, false);
    }

    /*
     * WARNING - void declaration
     */
    public void addEntityToTracker(Entity a, int a2, int a3, boolean a4) {
        EntityTracker a5;
        if (a2 > a5.maxTrackingDistanceThreshold) {
            a2 = a5.maxTrackingDistanceThreshold;
        }
        try {
            if (a5.trackedEntityHashTable.containsItem(a.getPortalCooldown())) {
                throw new IllegalStateException("Entity is already tracked!");
            }
            EntityTrackerEntry a6 = new EntityTrackerEntry(a, a2, a3, a4);
            EntityTracker entityTracker = a5;
            EntityTrackerEntry entityTrackerEntry = a6;
            entityTracker.trackedEntities.add(entityTrackerEntry);
            a5.trackedEntityHashTable.addKey(a.getPortalCooldown(), a6);
            entityTrackerEntry.updatePlayerEntities(entityTracker.theWorld.unloadedEntityList);
            return;
        }
        catch (Throwable a7) {
            void a8;
            CrashReport a9 = CrashReport.makeCrashReport(a7, "Adding entity to track");
            CrashReportCategory crashReportCategory = a9.makeCategory("Entity To Track");
            void v2 = a8;
            v2.addCrashSection("Tracking range", a2 + " blocks");
            v2.addCrashSectionCallable("Update interval", new EntityTracker$1(a5, a3));
            a.addEntityCrashInfo((CrashReportCategory)v2);
            CrashReportCategory a10 = a9.makeCategory("Entity That Is Already Tracked");
            ((EntityTrackerEntry)a5.trackedEntityHashTable.lookup((int)a.getPortalCooldown())).trackedEntity.addEntityCrashInfo(a10);
            try {
                throw new ReportedException(a9);
            }
            catch (ReportedException a11) {
                logger.error("\"Silently\" catching entity tracking error.", (Throwable)a11);
                return;
            }
        }
    }

    public void removePlayerFromTrackers(EntityPlayerMP a) {
        EntityTracker a2;
        for (EntityTrackerEntry a3 : a2.trackedEntities) {
            if (a3.trackedEntity == a) {
                a3.updatePlayerEntities(a2.theWorld.unloadedEntityList);
                continue;
            }
            a3.removeFromTrackedPlayers(a);
        }
    }
}

