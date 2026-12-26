/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class CommandEmote
extends CommandBase {
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length <= 0) {
            throw new WrongUsageException("commands.me.usage", new Object[0]);
        }
        IChatComponent a3 = CommandEmote.getChatComponentFromNthArg(a, a2, 0, !(a instanceof EntityPlayer));
        Object[] objectArray = new Object[2];
        objectArray[0] = a.getDisplayName();
        objectArray[1] = a3;
        MinecraftServer.N().ap().sendChatMsg(new ChatComponentTranslation("chat.type.emote", objectArray));
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public String getCommandName() {
        return "me";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        return CommandEmote.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
    }

    public CommandEmote() {
        CommandEmote a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.me.usage";
    }
}

