/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.Arrays;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandMessage
extends CommandBase {
    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.message.usage";
    }

    @Override
    public String getCommandName() {
        return "tell";
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length < 2) {
            throw new WrongUsageException("commands.message.usage", new Object[0]);
        }
        EntityPlayerMP a3 = CommandMessage.getPlayer(a, a2[0]);
        if (a3 == a) {
            throw new PlayerNotFoundException("commands.message.sameTarget", new Object[0]);
        }
        IChatComponent a4 = CommandMessage.getChatComponentFromNthArg(a, a2, 1, !(a instanceof EntityPlayer));
        Object[] objectArray = new Object[2];
        objectArray[0] = a.getDisplayName();
        objectArray[1] = a4.createCopy();
        ChatComponentTranslation a5 = new ChatComponentTranslation("commands.message.display.incoming", objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[0] = a3.getDisplayName();
        objectArray2[1] = a4.createCopy();
        ChatComponentTranslation a6 = new ChatComponentTranslation("commands.message.display.outgoing", objectArray2);
        a5.getChatStyle().setColor(EnumChatFormatting.GOLD).setObfuscated(true);
        a6.getChatStyle().setColor(EnumChatFormatting.GOLD).setObfuscated(true);
        ((Entity)a3).addChatMessage(a5);
        a.addChatMessage(a6);
    }

    public CommandMessage() {
        CommandMessage a;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        return CommandMessage.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
    }

    @Override
    public List getCommandAliases() {
        String[] stringArray = new String[2];
        stringArray[0] = "w";
        stringArray[1] = "msg";
        return Arrays.asList(stringArray);
    }
}

