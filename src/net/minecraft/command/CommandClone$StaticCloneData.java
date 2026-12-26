/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;

public class CommandClone$StaticCloneData {
    public final NBTTagCompound field_179536_c;
    public final BlockPos field_179537_a;
    public final IBlockState blockState;

    /*
     * WARNING - void declaration
     */
    public CommandClone$StaticCloneData(BlockPos blockPos, IBlockState iBlockState, NBTTagCompound nBTTagCompound) {
        void a;
        void a2;
        CommandClone$StaticCloneData a3;
        CommandClone$StaticCloneData commandClone$StaticCloneData = a3;
        a3.field_179537_a = a2;
        commandClone$StaticCloneData.blockState = a;
        commandClone$StaticCloneData.field_179536_c = nBTTagCompound;
    }
}

