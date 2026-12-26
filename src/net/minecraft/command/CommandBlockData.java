/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.World;

public class CommandBlockData
extends CommandBase {
    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandBlockData a3;
        void a4;
        NBTTagCompound a5;
        if (a2.length < 4) {
            throw new WrongUsageException("commands.blockdata.usage", new Object[0]);
        }
        ICommandSender iCommandSender = a;
        iCommandSender.setCommandStat(CommandResultStats$Type.SUCCESS_COUNT, 0);
        BlockPos a6 = CommandBlockData.parseBlockPos(iCommandSender, a2, 0, false);
        World a7 = a.getEntityWorld();
        if (!a7.isWater(a6)) {
            throw new CommandException(MovementInput.method163("e\u000ek\fg\u000fb\u0012(\u0003j\u000ee\nb\u0000r\u0000(\u000es\u0015I\u0007Q\u000et\rb"), new Object[0]);
        }
        TileEntity a8 = a7.getTileEntity(a6);
        if (a8 == null) {
            throw new CommandException("commands.blockdata.notValid", new Object[0]);
        }
        NBTTagCompound nBTTagCompound = a5 = new NBTTagCompound();
        a8.readFromNBT(nBTTagCompound);
        NBTTagCompound a9 = (NBTTagCompound)nBTTagCompound.copy();
        try {
            NBTTagCompound nBTTagCompound2 = JsonToNBT.getTagFromJson(CommandBlockData.getChatComponentFromNthArg(a, a2, 3).getFormattedText());
        }
        catch (MinecraftException a10) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a10.getMessage();
            throw new CommandException(MovementInput.method163("e\u000ek\fg\u000fb\u0012(\u0003j\u000ee\nb\u0000r\u0000(\u0015g\u0006C\u0013t\u000et"), objectArray);
        }
        a5.merge((NBTTagCompound)a4);
        NBTTagCompound nBTTagCompound3 = a5;
        NBTTagCompound nBTTagCompound4 = a5;
        nBTTagCompound4.setInteger("x", a6.getY());
        nBTTagCompound4.setInteger(MovementInput.method163("\u007f"), a6.getX());
        nBTTagCompound3.setInteger("z", a6.getZ());
        if (nBTTagCompound3.equals(a9)) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a5.toString();
            throw new CommandException(MovementInput.method163("e\u000ek\fg\u000fb\u0012(\u0003j\u000ee\nb\u0000r\u0000(\u0007g\bj\u0004b"), objectArray);
        }
        TileEntity tileEntity = a8;
        tileEntity.writeToNBT(a5);
        tileEntity.updateContainingBlockInfo();
        a7.notifyLightSet(a6);
        ICommandSender iCommandSender2 = a;
        iCommandSender2.setCommandStat(CommandResultStats$Type.SUCCESS_COUNT, 1);
        Object[] objectArray = new Object[1];
        objectArray[0] = a5.toString();
        CommandBlockData.notifyOperators(iCommandSender2, (ICommand)a3, "commands.blockdata.success", objectArray);
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return MovementInput.method163("\u0002i\fk\u0000h\u0005uOd\ri\u0002m\u0005g\u0015gOs\u0012g\u0006c");
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length > 0) {
            if (a2.length <= 3) {
                return CommandBlockData.func_181043_b(a2, 0, a3);
            }
        }
        return null;
    }

    public CommandBlockData() {
        CommandBlockData a;
    }

    @Override
    public String getCommandName() {
        return "blockdata";
    }
}

