/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.MinecraftException;

public class CommandEntityData
extends CommandBase {
    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandEntityData a3;
        void a4;
        NBTTagCompound a5;
        if (a2.length < 2) {
            throw new WrongUsageException("commands.entitydata.usage", new Object[0]);
        }
        Entity a6 = CommandEntityData.func_175768_b(a, a2[0]);
        if (a6 instanceof EntityPlayer) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a6.getDisplayName();
            throw new CommandException("commands.entitydata.noPlayers", objectArray);
        }
        NBTTagCompound nBTTagCompound = a5 = new NBTTagCompound();
        a6.writeToNBT(nBTTagCompound);
        NBTTagCompound a7 = (NBTTagCompound)nBTTagCompound.copy();
        try {
            NBTTagCompound nBTTagCompound2 = JsonToNBT.getTagFromJson(CommandEntityData.getChatComponentFromNthArg(a, a2, 1).getFormattedText());
        }
        catch (MinecraftException a8) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a8.getMessage();
            throw new CommandException("commands.entitydata.tagError", objectArray);
        }
        a4.removeTag("UUIDMost");
        a4.removeTag("UUIDLeast");
        NBTTagCompound nBTTagCompound3 = a5;
        nBTTagCompound3.merge((NBTTagCompound)a4);
        if (nBTTagCompound3.equals(a7)) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a5.toString();
            throw new CommandException("commands.entitydata.failed", objectArray);
        }
        a6.writeEntityToNBT(a5);
        Object[] objectArray = new Object[1];
        objectArray[0] = a5.toString();
        CommandEntityData.notifyOperators(a, (ICommand)a3, "commands.entitydata.success", objectArray);
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public String getCommandName() {
        return "entitydata";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    public CommandEntityData() {
        CommandEntityData a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.entitydata.usage";
    }
}

