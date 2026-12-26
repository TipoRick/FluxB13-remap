/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;

public class TileEntityEnderChest
extends TileEntity
implements ITickable {
    public int numPlayersUsing;
    public float lidAngle;
    public float prevLidAngle;
    private int ticksSinceSync;

    public TileEntityEnderChest() {
        double a;
        TileEntityEnderChest a2;
        if (++a2.ticksSinceSync % 20 * 4 == 0) {
            TileEntityEnderChest tileEntityEnderChest = a2;
            tileEntityEnderChest.ticksSinceSync.addBlockEvent((BlockPos)tileEntityEnderChest.numPlayersUsing, Blocks.wooden_pressure_plate, 1, a2.numPlayersUsing);
        }
        TileEntityEnderChest tileEntityEnderChest = a2;
        tileEntityEnderChest.lidAngle = tileEntityEnderChest.prevLidAngle;
        int a3 = tileEntityEnderChest.numPlayersUsing.getY();
        int a4 = tileEntityEnderChest.numPlayersUsing.getX();
        int a5 = tileEntityEnderChest.numPlayersUsing.getZ();
        float a6 = 0.1f;
        if (tileEntityEnderChest.numPlayersUsing > 0 && a2.prevLidAngle == 0.0f) {
            double a7 = (double)a3 + 0.5;
            a = (double)a5 + 0.5;
            a2.ticksSinceSync.playSoundEffect(a7, (double)a4 + 0.5, a, "random.chestopen", 0.5f, a2.ticksSinceSync.rand.nextFloat() * 0.1f + 0.9f);
        }
        if (a2.numPlayersUsing == 0 && a2.prevLidAngle > 0.0f || a2.numPlayersUsing > 0 && a2.prevLidAngle < 1.0f) {
            float a8;
            TileEntityEnderChest tileEntityEnderChest2;
            TileEntityEnderChest tileEntityEnderChest3 = a2;
            float a9 = tileEntityEnderChest3.prevLidAngle;
            if (tileEntityEnderChest3.numPlayersUsing > 0) {
                TileEntityEnderChest tileEntityEnderChest4 = a2;
                tileEntityEnderChest2 = tileEntityEnderChest4;
                tileEntityEnderChest4.prevLidAngle += a6;
            } else {
                TileEntityEnderChest tileEntityEnderChest5 = a2;
                tileEntityEnderChest2 = tileEntityEnderChest5;
                tileEntityEnderChest5.prevLidAngle -= a6;
            }
            if (tileEntityEnderChest2.prevLidAngle > 1.0f) {
                a2.prevLidAngle = 1.0f;
            }
            if (a2.prevLidAngle < (a8 = 0.5f) && a9 >= a8) {
                a = (double)a3 + 0.5;
                double a10 = (double)a5 + 0.5;
                a2.ticksSinceSync.playSoundEffect(a, (double)a4 + 0.5, a10, "random.chestclosed", 0.5f, a2.ticksSinceSync.rand.nextFloat() * 0.1f + 0.9f);
            }
            if (a2.prevLidAngle < 0.0f) {
                a2.prevLidAngle = 0.0f;
            }
        }
    }

    public void update() {
        TileEntityEnderChest a;
        TileEntityEnderChest tileEntityEnderChest = a;
        ++tileEntityEnderChest.numPlayersUsing;
        tileEntityEnderChest.ticksSinceSync.addBlockEvent((BlockPos)a.numPlayersUsing, Blocks.wooden_pressure_plate, 1, a.numPlayersUsing);
    }

    public boolean canBeUsed(EntityPlayer a) {
        TileEntityEnderChest a2;
        TileEntityEnderChest tileEntityEnderChest = a2;
        if (tileEntityEnderChest.ticksSinceSync.getTileEntity((BlockPos)tileEntityEnderChest.numPlayersUsing) != a2) {
            return false;
        }
        if (a.getDistanceSq((double)a2.numPlayersUsing.getY() + 0.5, (double)a2.numPlayersUsing.getX() + 0.5, (double)a2.numPlayersUsing.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    @Override
    public void invalidate() {
        TileEntityEnderChest a;
        super.validate();
    }

    public void openChest() {
        TileEntityEnderChest a;
        TileEntityEnderChest tileEntityEnderChest = a;
        --tileEntityEnderChest.numPlayersUsing;
        tileEntityEnderChest.ticksSinceSync.addBlockEvent((BlockPos)a.numPlayersUsing, Blocks.wooden_pressure_plate, 1, a.numPlayersUsing);
    }

    @Override
    public boolean receiveClientEvent(int a, int a2) {
        TileEntityEnderChest a3;
        if (a == 1) {
            a3.numPlayersUsing = a2;
            return true;
        }
        return super.receiveClientEvent(a, a2);
    }

    public void closeChest() {
        TileEntityEnderChest a;
        TileEntityEnderChest tileEntityEnderChest = a;
        tileEntityEnderChest();
        super.invalidate();
    }
}

