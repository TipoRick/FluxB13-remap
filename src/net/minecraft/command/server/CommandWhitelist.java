/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;

public class CommandWhitelist
extends CommandBase {
    public CommandWhitelist() {
        CommandWhitelist a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.whitelist.usage";
    }

    @Override
    public String getCommandName() {
        return "whitelist";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            String[] stringArray = new String[6];
            stringArray[0] = "on";
            stringArray[1] = "off";
            stringArray[2] = "list";
            stringArray[3] = "add";
            stringArray[4] = "remove";
            stringArray[5] = "reload";
            return CommandWhitelist.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        if (a2.length == 2) {
            if (a2[0].equals("remove")) {
                return CommandWhitelist.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().ap().getWhitelistedPlayerNames());
            }
            if (a2[0].equals("add")) {
                return CommandWhitelist.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().aF().getUsernames());
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandWhitelist a3;
        if (a2.length < 1) {
            throw new WrongUsageException("commands.whitelist.usage", new Object[0]);
        }
        MinecraftServer a4 = MinecraftServer.N();
        if (a2[0].equals("on")) {
            a4.ap().setCommandsAllowedForAll(true);
            CommandWhitelist.notifyOperators(a, (ICommand)a3, "commands.whitelist.enabled", new Object[0]);
            return;
        }
        if (a2[0].equals("off")) {
            a4.ap().setCommandsAllowedForAll(false);
            CommandWhitelist.notifyOperators(a, (ICommand)a3, "commands.whitelist.disabled", new Object[0]);
            return;
        }
        if (a2[0].equals("list")) {
            void a5;
            Object[] objectArray = new Object[2];
            objectArray[0] = a4.ap().getWhitelistedPlayerNames().length;
            objectArray[1] = a4.ap().getOppedPlayerNames().length;
            a.addChatMessage(new ChatComponentTranslation("commands.whitelist.list", objectArray));
            String[] stringArray = a4.ap().getWhitelistedPlayerNames();
            a.addChatMessage(new ChatComponentText(CommandWhitelist.joinNiceString((Object[])a5)));
            return;
        }
        if (a2[0].equals("add")) {
            if (a2.length < 2) {
                throw new WrongUsageException("commands.whitelist.add.usage", new Object[0]);
            }
            GameProfile a6 = a4.aF().getGameProfileForUsername(a2[1]);
            if (a6 == null) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[1];
                throw new CommandException("commands.whitelist.add.failed", objectArray);
            }
            a4.ap().removeOp(a6);
            Object[] objectArray = new Object[1];
            objectArray[0] = a2[1];
            CommandWhitelist.notifyOperators(a, (ICommand)a3, "commands.whitelist.add.success", objectArray);
            return;
        }
        if (a2[0].equals("remove")) {
            if (a2.length < 2) {
                throw new WrongUsageException("commands.whitelist.remove.usage", new Object[0]);
            }
            GameProfile a7 = a4.ap().getWhitelistedPlayers().getBannedProfile(a2[1]);
            if (a7 == null) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[1];
                throw new CommandException("commands.whitelist.remove.failed", objectArray);
            }
            a4.ap().addWhitelistedPlayer(a7);
            Object[] objectArray = new Object[1];
            objectArray[0] = a2[1];
            CommandWhitelist.notifyOperators(a, (ICommand)a3, "commands.whitelist.remove.success", objectArray);
            return;
        }
        if (a2[0].equals("reload")) {
            a4.ap().saveAllPlayerData();
            CommandWhitelist.notifyOperators(a, (ICommand)a3, "commands.whitelist.reloaded", new Object[0]);
        }
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }
}

