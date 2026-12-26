/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MovementInput;

public class CommandListBans
extends CommandBase {
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length >= 1) {
            if (a2[0].equalsIgnoreCase(MovementInput.method163("o\u0011u"))) {
                Object[] objectArray = new Object[1];
                objectArray[0] = MinecraftServer.N().ap().getBannedIPs().getKeys().length;
                a.addChatMessage(new ChatComponentTranslation("commands.banlist.ips", objectArray));
                a.addChatMessage(new ChatComponentText(CommandListBans.joinNiceString(MinecraftServer.N().ap().getBannedIPs().getKeys())));
                return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = MinecraftServer.N().ap().getBannedPlayers().getKeys().length;
        a.addChatMessage(new ChatComponentTranslation(MovementInput.method163("\u0002i\fk\u0000h\u0005uOd\u0000h\ro\u0012rOv\rg\u0018c\u0013u"), objectArray));
        a.addChatMessage(new ChatComponentText(CommandListBans.joinNiceString(MinecraftServer.N().ap().getBannedPlayers().getKeys())));
    }

    public CommandListBans() {
        CommandListBans a;
    }

    @Override
    public String getCommandName() {
        return "banlist";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return MovementInput.method163("\u0002i\fk\u0000h\u0005uOd\u0000h\ro\u0012rOs\u0012g\u0006c");
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender a) {
        CommandListBans a2;
        if ((MinecraftServer.N().ap().getBannedIPs().isLanServer() || MinecraftServer.N().ap().getBannedPlayers().isLanServer()) && super.canCommandSenderUseCommand(a)) {
            return true;
        }
        return false;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            String[] stringArray = new String[2];
            stringArray[0] = "players";
            stringArray[1] = MovementInput.method163("o\u0011u");
            return CommandListBans.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }
}

