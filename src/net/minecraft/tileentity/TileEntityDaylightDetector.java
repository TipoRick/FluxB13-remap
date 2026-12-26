/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.block.BlockDaylightDetector;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileEntityDaylightDetector
extends TileEntity
implements ITickable {
    public TileEntityDaylightDetector() {
        TileEntityDaylightDetector a;
    }

    public void update() {
        TileEntityDaylightDetector a;
        if (a.worldObj != null && !a.worldObj.scheduledUpdatesAreImmediate && a.worldObj.getTotalWorldTime() % 20L == 0L) {
            TileEntityDaylightDetector tileEntityDaylightDetector = a;
            tileEntityDaylightDetector.blockType = tileEntityDaylightDetector.getBlockType();
            if (tileEntityDaylightDetector.blockType instanceof BlockDaylightDetector) {
                TileEntityDaylightDetector tileEntityDaylightDetector2 = a;
                ((BlockDaylightDetector)a.blockType).updatePower(tileEntityDaylightDetector2.worldObj, tileEntityDaylightDetector2.pos);
            }
        }
    }
}

