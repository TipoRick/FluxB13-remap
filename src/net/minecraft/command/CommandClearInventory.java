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
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.MinecraftException;

public class CommandClearInventory
extends CommandBase {
    public String[] func_147209_d() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.clear.usage";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandClearInventory a3;
        String[] stringArray;
        EntityPlayerMP a4 = a2.length == 0 ? CommandClearInventory.getCommandSenderAsPlayer(a) : CommandClearInventory.getPlayer(a, a2[0]);
        Item a5 = a2.length >= 2 ? CommandClearInventory.getItemByText(a, a2[1]) : null;
        int a6 = a2.length >= 3 ? CommandClearInventory.parseInt(a2[2], -1) : -1;
        int a7 = a2.length >= 4 ? CommandClearInventory.parseInt(a2[3], -1) : -1;
        NBTTagCompound a8 = null;
        if (a2.length >= 5) {
            try {
                a8 = JsonToNBT.getTagFromJson(CommandClearInventory.buildString(a2, 4));
                stringArray = a2;
            }
            catch (MinecraftException a9) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a9.getMessage();
                throw new CommandException("commands.clear.tagError", objectArray);
            }
        } else {
            stringArray = a2;
        }
        if (stringArray.length >= 2 && a5 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a4.getName();
            throw new CommandException("commands.clear.failure", objectArray);
        }
        EntityPlayerMP entityPlayerMP = a4;
        int a10 = entityPlayerMP.inventory.clearMatchingItems(a5, a6, a7, a8);
        entityPlayerMP.openContainer.resetDrag();
        if (!entityPlayerMP.managedPosX.isCreativeMode) {
            a4.<clinit>();
        }
        a.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, a10);
        if (a10 == 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a4.getName();
            throw new CommandException("commands.clear.failure", objectArray);
        }
        ICommandSender iCommandSender = a;
        if (a7 == 0) {
            ICommandSender iCommandSender2 = a;
            Object[] objectArray = new Object[2];
            objectArray[0] = a4.getName();
            objectArray[1] = a10;
            iCommandSender.addChatMessage(new ChatComponentTranslation("commands.clear.testing", objectArray));
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a4.getName();
        objectArray[1] = a10;
        CommandClearInventory.notifyOperators(iCommandSender, (ICommand)a3, "commands.clear.success", objectArray);
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            CommandClearInventory a4;
            return CommandClearInventory.getListOfStringsMatchingLastWord(a2, a4.func_147209_d());
        }
        if (a2.length == 2) {
            return CommandClearInventory.getListOfStringsMatchingLastWord(a2, Item.itemRegistry.getKeys());
        }
        return null;
    }

    @Override
    public String getCommandName() {
        return "clear";
    }

    public CommandClearInventory() {
        CommandClearInventory a;
    }
}

