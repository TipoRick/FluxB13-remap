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

public class CommandPardonPlayer
extends CommandBase {
    public CommandPardonPlayer() {
        CommandPardonPlayer a;
    }

    @Override
    public String getCommandName() {
        return "pardon";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.unban.usage";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length == 1) {
            if (a2[0].length() > 0) {
                CommandPardonPlayer a3;
                MinecraftServer a4 = MinecraftServer.N();
                GameProfile a5 = a4.ap().getBannedPlayers().isUsernameBanned(a2[0]);
                if (a5 == null) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a2[0];
                    throw new CommandException("commands.unban.failed", objectArray);
                }
                a4.ap().getBannedPlayers().removeEntry(a5);
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[0];
                CommandPardonPlayer.notifyOperators(a, (ICommand)a3, "commands.unban.success", objectArray);
                return;
            }
        }
        throw new WrongUsageException("commands.unban.usage", new Object[0]);
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender a) {
        CommandPardonPlayer a2;
        if (MinecraftServer.N().ap().getBannedPlayers().isLanServer() && super.canCommandSenderUseCommand(a)) {
            return true;
        }
        return false;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandPardonPlayer.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().ap().getBannedPlayers().getKeys());
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }
}

