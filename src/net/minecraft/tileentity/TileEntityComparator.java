/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class TileEntityComparator
extends TileEntity {
    private int outputSignal;

    public TileEntityComparator() {
        TileEntityComparator a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        TileEntityComparator a2;
        super.writeToNBT((NBTTagCompound)a);
        a2.outputSignal = nBTTagCompound.getInteger("OutputSignal");
    }

    public int getOutputSignal() {
        TileEntityComparator a;
        return a.outputSignal;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        TileEntityComparator a;
        void a2;
        void v0 = a2;
        super.readFromNBT((NBTTagCompound)v0);
        v0.setInteger("OutputSignal", a.outputSignal);
    }

    public void setOutputSignal(int a) {
        a.outputSignal = a;
    }
}

