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
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandEnchant
extends CommandBase {
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandEnchant a3;
        NBTTagList a4;
        Object a5;
        int a6;
        if (a2.length < 2) {
            throw new WrongUsageException("commands.enchant.usage", new Object[0]);
        }
        ICommandSender iCommandSender = a;
        EntityPlayerMP a7 = CommandEnchant.getPlayer(iCommandSender, a2[0]);
        iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, 0);
        try {
            a6 = CommandEnchant.parseInt(a2[1], 0);
        }
        catch (NumberInvalidException a8) {
            a5 = Enchantment.getEnchantmentByLocation(a2[1]);
            if (a5 == null) {
                throw a8;
            }
            a6 = ((Enchantment)a5).effectId;
        }
        int a9 = 1;
        a5 = a7.getItemInUse();
        if (a5 == null) {
            throw new CommandException("commands.enchant.noItem", new Object[0]);
        }
        Enchantment a10 = Enchantment.getEnchantmentById(a6);
        if (a10 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a6;
            throw new NumberInvalidException("commands.enchant.notFound", objectArray);
        }
        if (!a10.canApply((ItemStack)a5)) {
            throw new CommandException("commands.enchant.cantEnchant", new Object[0]);
        }
        if (a2.length >= 3) {
            a9 = CommandEnchant.parseInt(a2[2], a10.getMaxLevel(), a10.getWeight());
        }
        if (((ItemStack)a5).isItemEnchantable() && (a4 = ((ItemStack)a5).getEnchantmentTagList()) != null) {
            int a11;
            int n = a11 = 0;
            while (n < a4.getTagType()) {
                Enchantment a12;
                short a13 = a4.getCompoundTagAt(a11).getShort("id");
                if (Enchantment.getEnchantmentById(a13) != null && !(a12 = Enchantment.getEnchantmentById(a13)).canApplyTogether(a10)) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a10.getTranslatedName(a9);
                    objectArray[1] = a12.getTranslatedName(a4.getCompoundTagAt(a11).getShort("lvl"));
                    throw new CommandException("commands.enchant.cantCombine", objectArray);
                }
                n = ++a11;
            }
        }
        ((ItemStack)a5).addEnchantment(a10, a9);
        CommandEnchant.notifyOperators(a, (ICommand)a3, "commands.enchant.success", new Object[0]);
        a.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, 1);
    }

    @Override
    public String getCommandName() {
        return "enchant";
    }

    public String[] getListOfPlayers() {
        return MinecraftServer.N().K();
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.enchant.usage";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            CommandEnchant a4;
            return CommandEnchant.getListOfStringsMatchingLastWord(a2, a4.getListOfPlayers());
        }
        if (a2.length == 2) {
            return CommandEnchant.getListOfStringsMatchingLastWord(a2, Enchantment.func_181077_c());
        }
        return null;
    }

    public CommandEnchant() {
        CommandEnchant a;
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
}

