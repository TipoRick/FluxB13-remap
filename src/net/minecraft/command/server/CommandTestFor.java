/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.MinecraftException;

public class CommandTestFor
extends CommandBase {
    public CommandTestFor() {
        CommandTestFor a;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandTestFor a3;
        NBTTagCompound nBTTagCompound;
        if (a2.length < 1) {
            throw new WrongUsageException("commands.testfor.usage", new Object[0]);
        }
        Entity a4 = CommandTestFor.func_175768_b(a, a2[0]);
        NBTTagCompound a5 = null;
        if (a2.length >= 2) {
            try {
                nBTTagCompound = a5 = JsonToNBT.getTagFromJson(CommandTestFor.buildString(a2, 1));
            }
            catch (MinecraftException a6) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a6.getMessage();
                throw new CommandException("commands.testfor.tagError", objectArray);
            }
        } else {
            nBTTagCompound = a5;
        }
        if (nBTTagCompound != null) {
            NBTTagCompound a6;
            NBTTagCompound nBTTagCompound2 = a6 = new NBTTagCompound();
            a4.writeToNBT(nBTTagCompound2);
            if (!NBTUtil.func_181123_a(a5, nBTTagCompound2, true)) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a4.getSplashSound();
                throw new CommandException("commands.testfor.failure", objectArray);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a4.getSplashSound();
        CommandTestFor.notifyOperators(a, (ICommand)a3, "commands.testfor.success", objectArray);
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandTestFor.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        return null;
    }

    @Override
    public String getCommandName() {
        return "testfor";
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.testfor.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }
}

