/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityNote;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class BlockNote
extends BlockContainer {
    private static final List INSTRUMENTS;

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean onBlockEventReceived(World a, BlockPos a2, IBlockState a3, int a4, int a5) {
        void a6;
        BlockNote a7;
        float f = (float)Math.pow(2.0, (double)(a5 - 12) / 12.0);
        World world = a;
        world.playSoundEffect((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, new StringBuilder().insert(0, "note.").append(a7.getInstrument(a4)).toString(), 3.0f, (float)a6);
        world.spawnParticle(EnumParticleTypes.SNOWBALL, (double)a2.getY() + 0.5, (double)a2.getX() + 1.2, (double)a2.getZ() + 0.5, (double)a5 / 24.0, 0.0, 0.0, new int[0]);
        return true;
    }

    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        return new TileEntityNote();
    }

    public static BlockNote() {
        Object[] objectArray = new String[5];
        objectArray[0] = "harp";
        objectArray[1] = "bd";
        objectArray[2] = "snare";
        objectArray[3] = "hat";
        objectArray[4] = "bassattack";
        INSTRUMENTS = Lists.newArrayList((Object[])objectArray);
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

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        if (a.scheduledUpdatesAreImmediate) {
            return true;
        }
        TileEntity a9 = a.getTileEntity(a2);
        if (a9 instanceof TileEntityNote) {
            void a10;
            TileEntityNote tileEntityNote = (TileEntityNote)a9;
            void v0 = a10;
            v0.changePitch();
            v0.triggerNote(a, a2);
            a4.triggerAchievement(StatList.field_181730_N);
        }
        return true;
    }

    @Override
    public void onBlockClicked(World a, BlockPos a2, EntityPlayer a3) {
        TileEntity a4;
        if (!a.scheduledUpdatesAreImmediate && (a4 = a.getTileEntity(a2)) instanceof TileEntityNote) {
            ((TileEntityNote)a4).triggerNote(a, a2);
            a3.triggerAchievement(StatList.timeSinceDeathStat);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onNeighborBlockChange(World world, BlockPos blockPos, IBlockState iBlockState, Block block) {
        void a;
        void a2;
        void v0 = a2;
        boolean a3 = v0.checkLight((BlockPos)a);
        TileEntity a4 = v0.getTileEntity(blockPos);
        if (a4 instanceof TileEntityNote) {
            TileEntityNote a5 = (TileEntityNote)a4;
            if (a5.previousRedstoneState != a3) {
                if (a3) {
                    a5.triggerNote((World)a2, (BlockPos)a);
                }
                a5.previousRedstoneState = a3;
            }
        }
    }

    private String getInstrument(int a) {
        if (a < 0 || a >= INSTRUMENTS.size()) {
            a = 0;
        }
        return (String)INSTRUMENTS.get(a);
    }

    @Override
    public int getRenderType() {
        return 3;
    }
}

