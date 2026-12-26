/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.Date;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.util.BlockPos;

public class CommandBanPlayer
extends CommandBase {
    public CommandBanPlayer() {
        CommandBanPlayer a;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length >= 1) {
            return CommandBanPlayer.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        return null;
    }

    @Override
    public String getCommandName() {
        return "ban";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length >= 1) {
            if (a2[0].length() > 0) {
                CommandBanPlayer a3;
                MinecraftServer a4 = MinecraftServer.N();
                GameProfile a5 = a4.aF().getGameProfileForUsername(a2[0]);
                if (a5 == null) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a2[0];
                    throw new CommandException("commands.ban.failed", objectArray);
                }
                String a6 = null;
                if (a2.length >= 2) {
                    a6 = CommandBanPlayer.getChatComponentFromNthArg(a, a2, 1).getFormattedText();
                }
                UserListBansEntry a7 = new UserListBansEntry(a5, (Date)null, a.getName(), (Date)null, a6);
                MinecraftServer minecraftServer = a4;
                minecraftServer.ap().getBannedPlayers().addEntry(a7);
                EntityPlayerMP a8 = minecraftServer.ap().getPlayerByUsername(a2[0]);
                if (a8 != null) {
                    a8.playerNetServerHandler.handleSlashCommand("You are banned from this server.");
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[0];
                CommandBanPlayer.notifyOperators(a, (ICommand)a3, "commands.ban.success", objectArray);
                return;
            }
        }
        throw new WrongUsageException("commands.ban.usage", new Object[0]);
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender a) {
        CommandBanPlayer a2;
        if (MinecraftServer.N().ap().getBannedPlayers().isLanServer() && super.canCommandSenderUseCommand(a)) {
            return true;
        }
        return false;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.ban.usage";
    }
}

