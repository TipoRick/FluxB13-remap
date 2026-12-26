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
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.MinecraftException;

public class CommandGive
extends CommandBase {
    public CommandGive() {
        CommandGive a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.give.usage";
    }

    public String[] getPlayers() {
        return MinecraftServer.N().K();
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandName() {
        return "give";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandGive a3;
        EntityPlayerMP entityPlayerMP;
        if (a2.length < 2) {
            throw new WrongUsageException("commands.give.usage", new Object[0]);
        }
        ICommandSender iCommandSender = a;
        EntityPlayerMP a4 = CommandGive.getPlayer(iCommandSender, a2[0]);
        Item a5 = CommandGive.getItemByText(iCommandSender, a2[1]);
        int a6 = a2.length >= 3 ? CommandGive.parseInt(a2[2], 1, 64) : 1;
        int a7 = a2.length >= 4 ? CommandGive.parseInt(a2[3]) : 0;
        ItemStack a8 = new ItemStack(a5, a6, a7);
        if (a2.length >= 5) {
            String a9 = CommandGive.getChatComponentFromNthArg(a, a2, 4).getFormattedText();
            try {
                a8.readFromNBT(JsonToNBT.getTagFromJson(a9));
                entityPlayerMP = a4;
            }
            catch (MinecraftException a10) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a10.getMessage();
                throw new CommandException("commands.give.tagError", objectArray);
            }
        } else {
            entityPlayerMP = a4;
        }
        boolean a11 = entityPlayerMP.inventory.addItemStackToInventory(a8);
        if (a11) {
            EntityPlayerMP entityPlayerMP2 = a4;
            a4.worldObj.playSoundAtEntity(entityPlayerMP2, "random.pop", 0.2f, ((a4.getRNG().nextFloat() - a4.getRNG().nextFloat()) * 0.7f + 1.0f) * 2.0f);
            entityPlayerMP2.openContainer.resetDrag();
        }
        if (a11 && a8.itemDamage <= 0) {
            a8.itemDamage = 1;
            a.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, a6);
            EntityItem a12 = a4.dropPlayerItemWithRandomChoice(a8, false);
            if (a12 != null) {
                a12.func_174870_v();
            }
        } else {
            a.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, a6 - a8.itemDamage);
            EntityItem a13 = a4.dropPlayerItemWithRandomChoice(a8, false);
            if (a13 != null) {
                EntityItem entityItem = a13;
                entityItem.setNoDespawn();
                entityItem.setOwner(a4.getName());
            }
        }
        Object[] objectArray = new Object[3];
        objectArray[0] = a8.getChatComponent();
        objectArray[1] = a6;
        objectArray[2] = a4.getName();
        CommandGive.notifyOperators(a, (ICommand)a3, "commands.give.success", objectArray);
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            CommandGive a4;
            return CommandGive.getListOfStringsMatchingLastWord(a2, a4.getPlayers());
        }
        if (a2.length == 2) {
            return CommandGive.getListOfStringsMatchingLastWord(a2, Item.itemRegistry.getKeys());
        }
        return null;
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }
}

