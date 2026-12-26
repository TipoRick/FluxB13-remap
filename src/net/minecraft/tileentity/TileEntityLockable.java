/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.LockCode;

public abstract class TileEntityLockable
extends TileEntity
implements IInteractionObject,
ILockableContainer {
    private LockCode code = LockCode.EMPTY_CODE;

    public TileEntityLockable() {
        TileEntityLockable a;
    }

    @Override
    public LockCode getLockCode() {
        TileEntityLockable a;
        return a.code;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        TileEntityLockable a2;
        super.writeToNBT((NBTTagCompound)a);
        a2.code = LockCode.fromNBT(nBTTagCompound);
    }

    @Override
    public void setLockCode(LockCode a) {
        a.code = a;
    }

    @Override
    public IChatComponent getDisplayName() {
        TileEntityLockable a;
        if (a.hasCustomName()) {
            return new ChatComponentText(a.getName());
        }
        return new ChatComponentTranslation(a.getName(), new Object[0]);
    }

    @Override
    public boolean isLocked() {
        TileEntityLockable a;
        if (a.code != null && !a.code.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public void writeToNBT(NBTTagCompound a) {
        TileEntityLockable a2;
        TileEntityLockable tileEntityLockable = a2;
        super.readFromNBT(a);
        if (tileEntityLockable.code != null) {
            a2.code.toNBT(a);
        }
    }
}

