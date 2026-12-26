/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.IPBanEntry;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;

public class CommandBanIp
extends CommandBase {
    public static final Pattern field_147211_a = Pattern.compile("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$");

    public CommandBanIp() {
        CommandBanIp a;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandBanIp.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        return null;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.banip.usage";
    }

    /*
     * WARNING - void declaration
     */
    public void func_147210_a(ICommandSender a, String a2, String a3) {
        CommandBanIp a4;
        Iterator iterator;
        IPBanEntry a5 = new IPBanEntry(a2, (Date)null, a.getName(), (Date)null, a3);
        MinecraftServer.N().ap().getBannedIPs().addEntry(a5);
        List a6 = MinecraftServer.N().ap().getPlayersMatchingAddress(a2);
        Object[] a7 = new String[a6.size()];
        int a8 = 0;
        Iterator iterator2 = iterator = a6.iterator();
        while (iterator2.hasNext()) {
            void a9;
            EntityPlayerMP entityPlayerMP = (EntityPlayerMP)iterator.next();
            iterator2 = iterator;
            int n = a8++;
            a9.playerNetServerHandler.handleSlashCommand("You have been IP banned.");
            a7[n] = a9.getName();
        }
        if (a6.isEmpty()) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            CommandBanIp.notifyOperators(a, (ICommand)a4, "commands.banip.success", objectArray);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a2;
        objectArray[1] = CommandBanIp.joinNiceString(a7);
        CommandBanIp.notifyOperators(a, (ICommand)a4, "commands.banip.success.players", objectArray);
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length >= 1) {
            if (a2[0].length() > 1) {
                CommandBanIp a3;
                IChatComponent a4 = a2.length >= 2 ? CommandBanIp.getChatComponentFromNthArg(a, a2, 1) : null;
                if (field_147211_a.matcher(a2[0]).matches()) {
                    a3.func_147210_a(a, a2[0], a4 == null ? null : a4.getFormattedText());
                    return;
                }
                EntityPlayerMP a5 = MinecraftServer.N().ap().getPlayerByUsername(a2[0]);
                if (a5 == null) {
                    throw new PlayerNotFoundException("commands.banip.invalid", new Object[0]);
                }
                a3.func_147210_a(a, a5.getPlayerIP(), a4 == null ? null : a4.getFormattedText());
                return;
            }
        }
        throw new WrongUsageException("commands.banip.usage", new Object[0]);
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender a) {
        CommandBanIp a2;
        if (MinecraftServer.N().ap().getBannedIPs().isLanServer() && super.canCommandSenderUseCommand(a)) {
            return true;
        }
        return false;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandName() {
        return "ban-ip";
    }
}

