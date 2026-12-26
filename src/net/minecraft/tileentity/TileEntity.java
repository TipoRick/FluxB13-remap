/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.tileentity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockJukebox$TileEntityJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.tileentity.TileEntity$1;
import net.minecraft.tileentity.TileEntity$2;
import net.minecraft.tileentity.TileEntity$3;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntityComparator;
import net.minecraft.tileentity.TileEntityDaylightDetector;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntityNote;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class2620;

public abstract class TileEntity {
    private static final Logger logger;
    public Block blockType;
    public boolean tileEntityInvalid;
    private static Map nameToClassMap;
    public BlockPos pos;
    private int blockMetadata;
    private static Map classToNameMap;
    public World worldObj;

    public TileEntity() {
        TileEntity a;
        TileEntity tileEntity = a;
        tileEntity.blockType = null;
        tileEntity.blockMetadata = -1;
    }

    public double getDistanceSq(double a, double a2, double a3) {
        TileEntity a4;
        TileEntity tileEntity = a4;
        double a5 = (double)tileEntity.pos.getY() + 0.5 - a;
        double a6 = (double)tileEntity.pos.getX() + 0.5 - a2;
        double a7 = (double)tileEntity.pos.getZ() + 0.5 - a3;
        double d = a5;
        double d2 = a6;
        double d3 = a7;
        return d * d + d2 * d2 + d3 * d3;
    }

    public boolean receiveClientEvent(int a, int a2) {
        return false;
    }

    public boolean hasWorldObj() {
        return false;
    }

    public void readFromNBT(NBTTagCompound a) {
        TileEntity a2;
        String a3 = (String)nameToClassMap.get(a2.getClass());
        if (a3 == null) {
            throw new RuntimeException(a2.getClass() + " is missing a mapping! This is a bug!");
        }
        NBTTagCompound nBTTagCompound = a;
        a.setString("id", a3);
        nBTTagCompound.setInteger("x", a2.pos.getY());
        nBTTagCompound.setInteger("y", a2.pos.getX());
        a.setInteger("z", a2.pos.getZ());
    }

    public Block getBlockType() {
        TileEntity a;
        if (a.blockType == null) {
            a.blockType = a.worldObj.getBlockState(a.pos).getBlock();
        }
        return a.blockType;
    }

    public static void markDirty() {
        logger = LogManager.getLogger();
        classToNameMap = Maps.newHashMap();
        nameToClassMap = Maps.newHashMap();
        TileEntity.addMapping(TileEntityFurnace.class, "Furnace");
        TileEntity.addMapping(TileEntityChest.class, "Chest");
        TileEntity.addMapping(TileEntityEnderChest.class, "EnderChest");
        TileEntity.addMapping(BlockJukebox.TileEntityJukebox.class, "RecordPlayer");
        TileEntity.addMapping(TileEntityDispenser.class, "Trap");
        TileEntity.addMapping(TileEntityDropper.class, "Dropper");
        TileEntity.addMapping(TileEntitySign.class, "Sign");
        TileEntity.addMapping(TileEntityMobSpawner.class, "MobSpawner");
        TileEntity.addMapping(TileEntityNote.class, "Music");
        TileEntity.addMapping(TileEntityPiston.class, "Piston");
        TileEntity.addMapping(TileEntityBrewingStand.class, "Cauldron");
        TileEntity.addMapping(TileEntityEnchantmentTable.class, "EnchantTable");
        TileEntity.addMapping(Class2620.class, "Airportal");
        TileEntity.addMapping(TileEntityCommandBlock.class, "Control");
        TileEntity.addMapping(TileEntityBeacon.class, "Beacon");
        TileEntity.addMapping(TileEntitySkull.class, "Skull");
        TileEntity.addMapping(TileEntityDaylightDetector.class, "DLDetector");
        TileEntity.addMapping(TileEntityHopper.class, "Hopper");
        TileEntity.addMapping(TileEntityComparator.class, "Comparator");
        TileEntity.addMapping(TileEntityFlowerPot.class, "FlowerPot");
        TileEntity.addMapping(TileEntityBanner.class, "Banner");
    }

    public double getMaxRenderDistanceSquared() {
        return 4096.0;
    }

    public World getWorld() {
        TileEntity a;
        return a.worldObj;
    }

    public static Map access$000() {
        return nameToClassMap;
    }

    public void setWorldObj(World a) {
        a.worldObj = a;
    }

    public void invalidate() {
        a.tileEntityInvalid = true;
    }

    public Packet getDescriptionPacket() {
        return null;
    }

    public void validate() {
        TileEntity a;
        ((Object)a)();
        a.pos = BlockPos.ORIGIN;
        a.blockMetadata = -1;
    }

    public boolean isInvalid() {
        TileEntity a;
        if (a.worldObj != null) {
            return true;
        }
        return false;
    }

    public BlockPos getPos() {
        TileEntity a;
        return a.pos;
    }

    private static void addMapping(Class a, String a2) {
        if (classToNameMap.containsKey(a2)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Duplicate id: ").append(a2).toString());
        }
        classToNameMap.put(a2, a);
        nameToClassMap.put(a, a2);
    }

    public void setPos(BlockPos a) {
        a.pos = a;
    }

    /*
     * WARNING - void declaration
     */
    public void addInfoToCrashReport(CrashReportCategory crashReportCategory) {
        TileEntity a;
        void a2;
        a2.addCrashSectionCallable("Name", new TileEntity$1(a));
        if (this.worldObj != null) {
            void v0 = a2;
            CrashReportCategory.addBlockInfo((CrashReportCategory)a2, a.pos, a.getBlockType(), a.getBlockMetadata());
            v0.addCrashSectionCallable("Actual block type", new TileEntity$2(a));
            v0.addCrashSectionCallable("Actual block data value", new TileEntity$3(a));
        }
    }

    public int getBlockMetadata() {
        TileEntity a;
        if (a.blockMetadata == -1) {
            IBlockState a2 = a.worldObj.getBlockState(a.pos);
            a.blockMetadata = a2.getBlock().getStateId(a2);
        }
        return a.blockMetadata;
    }

    public boolean func_183000_F() {
        TileEntity a;
        return a.tileEntityInvalid;
    }

    public static TileEntity createAndLoadEntity(NBTTagCompound a) {
        TileEntity a2 = null;
        try {
            Class a3 = (Class)classToNameMap.get(a.getString("id"));
            if (a3 != null) {
                a2 = (TileEntity)a3.newInstance();
            }
        }
        catch (Exception a4) {
            a4.printStackTrace();
        }
        if (a2 != null) {
            TileEntity tileEntity = a2;
            tileEntity.writeToNBT(a);
            return tileEntity;
        }
        logger.warn(new StringBuilder().insert(0, "Skipping BlockEntity with id ").append(a.getString("id")).toString());
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        TileEntity a2;
        TileEntity tileEntity = a2;
        tileEntity.pos = new BlockPos(a.getInteger("x"), a.getInteger("y"), a.getInteger("z"));
    }

    public void updateContainingBlockInfo() {
        TileEntity a;
        if (a.worldObj != null) {
            TileEntity tileEntity = a;
            TileEntity tileEntity2 = a;
            IBlockState a2 = tileEntity.worldObj.getBlockState(tileEntity2.pos);
            tileEntity.blockMetadata = a2.getBlock().getStateId(a2);
            tileEntity2.worldObj.setTileEntity(a.pos, a);
            if (tileEntity.getBlockType() != Blocks.obsidian) {
                TileEntity tileEntity3 = a;
                tileEntity3.worldObj.notifyNeighborsOfStateChange(tileEntity3.pos, a.getBlockType());
            }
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
}

