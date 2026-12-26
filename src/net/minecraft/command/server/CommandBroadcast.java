/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class CommandBroadcast
extends CommandBase {
    public CommandBroadcast() {
        CommandBroadcast a;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 1;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length > 0) {
            if (a2[0].length() > 0) {
                IChatComponent a3 = CommandBroadcast.getChatComponentFromNthArg(a, a2, 0, true);
                Object[] objectArray = new Object[2];
                objectArray[0] = a.getDisplayName();
                objectArray[1] = a3;
                MinecraftServer.N().ap().sendChatMsg(new ChatComponentTranslation("chat.type.announcement", objectArray));
                return;
            }
        }
        throw new WrongUsageException("commands.say.usage", new Object[0]);
    }

    @Override
    public String getCommandName() {
        return "say";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length >= 1) {
            return CommandBroadcast.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        return null;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.say.usage";
    }
}

