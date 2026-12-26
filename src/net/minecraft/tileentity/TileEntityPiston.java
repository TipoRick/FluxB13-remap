/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class TileEntityPiston
extends TileEntity
implements ITickable {
    private boolean extending;
    private float progress;
    private float lastProgress;
    private boolean shouldHeadBeRendered;
    private List field_174933_k;
    private IBlockState pistonState;
    private EnumFacing pistonFacing;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        TileEntityPiston a2;
        TileEntityPiston tileEntityPiston = a2;
        void v1 = a;
        super.writeToNBT((NBTTagCompound)a);
        a2.pistonState = Block.getBlockById(v1.getInteger("blockId")).getStateById(a.getInteger("blockData"));
        tileEntityPiston.pistonFacing = EnumFacing.getHorizontal(v1.getInteger("facing"));
        tileEntityPiston.progress = tileEntityPiston.lastProgress = nBTTagCompound.getFloat("progress");
        a2.shouldHeadBeRendered = a.getBoolean("extending");
    }

    /*
     * Enabled aggressive block sorting
     */
    private void launchWithSlimeBlock(float a, float a2) {
        List a3;
        TileEntityPiston a4;
        a = a4.shouldHeadBeRendered ? 1.0f - a : (a -= 1.0f);
        TileEntityPiston tileEntityPiston = a4;
        AxisAlignedBB a5 = Blocks.piston_extension.getBoundingBox((World)((Object)tileEntityPiston.pistonFacing), (BlockPos)tileEntityPiston.shouldHeadBeRendered, a4.pistonState, a, a4.pistonFacing);
        if (a5 != null && !(a3 = ((World)((Object)a4.pistonFacing)).getCollidingBoundingBoxes(null, a5)).isEmpty()) {
            a4.field_174933_k.addAll(a3);
            Iterator iterator = a4.field_174933_k.iterator();
            while (iterator.hasNext()) {
                Entity a6 = (Entity)iterator.next();
                if (a4.pistonState.getBlock() == Blocks.lit_redstone_ore && a4.shouldHeadBeRendered) {
                    switch (a4.pistonFacing.getAxis()) {
                        case Y: {
                            a6.posY = a4.pistonFacing.getHorizontalIndex();
                            break;
                        }
                        case Z: {
                            a6.motionZ = a4.pistonFacing.getFrontOffsetX();
                            break;
                        }
                        case X: {
                            a6.prevPosX = a4.pistonFacing.getFrontOffsetZ();
                            break;
                        }
                    }
                    continue;
                }
                a6.setPositionAndUpdate(a2 * (float)a4.pistonFacing.getHorizontalIndex(), a2 * (float)a4.pistonFacing.getFrontOffsetX(), a2 * (float)a4.pistonFacing.getFrontOffsetZ());
            }
            a4.field_174933_k.clear();
        }
    }

    public float getProgress(float a) {
        TileEntityPiston a2;
        if (a2.shouldHeadBeRendered) {
            return (a2.getOffsetY(a) - 1.0f) * (float)a2.pistonFacing.getFrontOffsetZ();
        }
        return (1.0f - a2.getOffsetY(a)) * (float)a2.pistonFacing.getFrontOffsetZ();
    }

    public float getOffsetX(float a) {
        TileEntityPiston a2;
        if (a2.shouldHeadBeRendered) {
            return (a2.getOffsetY(a) - 1.0f) * (float)a2.pistonFacing.getFrontOffsetX();
        }
        return (1.0f - a2.getOffsetY(a)) * (float)a2.pistonFacing.getFrontOffsetX();
    }

    public float getOffsetY(float a) {
        TileEntityPiston a2;
        if (a > 1.0f) {
            a = 1.0f;
        }
        TileEntityPiston tileEntityPiston = a2;
        return tileEntityPiston.progress + (tileEntityPiston.lastProgress - a2.progress) * a;
    }

    public EnumFacing getFacing() {
        TileEntityPiston a;
        return a.pistonFacing;
    }

    public IBlockState getPistonState() {
        TileEntityPiston a;
        return a.pistonState;
    }

    @Override
    public void writeToNBT(NBTTagCompound a) {
        TileEntityPiston a2;
        NBTTagCompound nBTTagCompound = a;
        super.readFromNBT(nBTTagCompound);
        NBTTagCompound nBTTagCompound2 = a;
        a.setInteger("blockId", Block.getIdFromBlock(a2.pistonState.getBlock()));
        nBTTagCompound2.setInteger("blockData", a2.pistonState.getBlock().getStateId(a2.pistonState));
        nBTTagCompound2.setInteger("facing", a2.pistonFacing.getFrontOffsetY());
        nBTTagCompound.setFloat("progress", a2.progress);
        nBTTagCompound.setBoolean("extending", a2.shouldHeadBeRendered);
    }

    public boolean isExtending() {
        TileEntityPiston a;
        return a.extending;
    }

    public boolean shouldPistonHeadBeRendered() {
        TileEntityPiston a;
        return a.shouldHeadBeRendered;
    }

    public TileEntityPiston() {
        TileEntityPiston a;
        if (a.progress < 1.0f && a.pistonFacing != null) {
            TileEntityPiston tileEntityPiston = a;
            tileEntityPiston.lastProgress = 1.0f;
            tileEntityPiston.progress = 1.0f;
            TileEntityPiston tileEntityPiston2 = a;
            TileEntityPiston tileEntityPiston3 = a;
            ((World)((Object)tileEntityPiston2.pistonFacing)).removeTileEntity((BlockPos)tileEntityPiston3.shouldHeadBeRendered);
            tileEntityPiston2.invalidate();
            if (((World)((Object)tileEntityPiston3.pistonFacing)).getBlockState((BlockPos)a.shouldHeadBeRendered).getBlock() == Blocks.piston_extension) {
                TileEntityPiston tileEntityPiston4 = a;
                ((World)((Object)tileEntityPiston4.pistonFacing)).setBlockState((BlockPos)tileEntityPiston4.shouldHeadBeRendered, a.pistonState, 3);
                TileEntityPiston tileEntityPiston5 = a;
                ((World)((Object)tileEntityPiston5.pistonFacing)).notifyBlockOfStateChange((BlockPos)tileEntityPiston5.shouldHeadBeRendered, a.pistonState.getBlock());
            }
        }
    }

    public float getOffsetZ(float a) {
        TileEntityPiston a2;
        if (a2.shouldHeadBeRendered) {
            return (a2.getOffsetY(a) - 1.0f) * (float)a2.pistonFacing.getHorizontalIndex();
        }
        return (1.0f - a2.getOffsetY(a)) * (float)a2.pistonFacing.getHorizontalIndex();
    }

    public void clearPistonTileEntity() {
        TileEntityPiston a;
        TileEntityPiston tileEntityPiston = a;
        tileEntityPiston.progress = tileEntityPiston.lastProgress;
        if (tileEntityPiston.progress >= 1.0f) {
            TileEntityPiston tileEntityPiston2 = a;
            tileEntityPiston2.launchWithSlimeBlock(1.0f, 0.25f);
            TileEntityPiston tileEntityPiston3 = a;
            ((World)((Object)tileEntityPiston2.pistonFacing)).removeTileEntity((BlockPos)tileEntityPiston3.shouldHeadBeRendered);
            tileEntityPiston3.invalidate();
            if (((World)((Object)tileEntityPiston2.pistonFacing)).getBlockState((BlockPos)a.shouldHeadBeRendered).getBlock() == Blocks.piston_extension) {
                TileEntityPiston tileEntityPiston4 = a;
                ((World)((Object)tileEntityPiston4.pistonFacing)).setBlockState((BlockPos)tileEntityPiston4.shouldHeadBeRendered, a.pistonState, 3);
                TileEntityPiston tileEntityPiston5 = a;
                ((World)((Object)tileEntityPiston5.pistonFacing)).notifyBlockOfStateChange((BlockPos)tileEntityPiston5.shouldHeadBeRendered, a.pistonState.getBlock());
                return;
            }
        } else {
            TileEntityPiston tileEntityPiston6 = a;
            tileEntityPiston6.lastProgress += 0.5f;
            if (tileEntityPiston6.lastProgress >= 1.0f) {
                a.lastProgress = 1.0f;
            }
            if (a.shouldHeadBeRendered) {
                TileEntityPiston tileEntityPiston7 = a;
                TileEntityPiston tileEntityPiston8 = a;
                tileEntityPiston8.launchWithSlimeBlock(tileEntityPiston7.lastProgress, tileEntityPiston7.lastProgress - tileEntityPiston8.progress + 0.0625f);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public TileEntityPiston(IBlockState iBlockState, EnumFacing enumFacing, boolean bl, boolean bl2) {
        void a;
        void a2;
        void a3;
        TileEntityPiston a4;
        TileEntityPiston tileEntityPiston = a4;
        TileEntityPiston tileEntityPiston2 = a4;
        a4.field_174933_k = Lists.newArrayList();
        tileEntityPiston2.pistonState = a3;
        tileEntityPiston2.pistonFacing = a2;
        tileEntityPiston.shouldHeadBeRendered = a;
        tileEntityPiston.extending = bl2;
    }

    @Override
    public int getBlockMetadata() {
        return 0;
    }

    public void update() {
        TileEntityPiston a;
        super.validate();
        a.field_174933_k = Lists.newArrayList();
    }
}

