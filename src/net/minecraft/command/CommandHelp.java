/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandNotFoundException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;

public class CommandHelp
extends CommandBase {
    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            CommandHelp a4;
            Set a5;
            Set set = a5 = a4.getCommands().keySet();
            return CommandHelp.getListOfStringsMatchingLastWord(a2, set.toArray(new String[set.size()]));
        }
        return null;
    }

    public Map getCommands() {
        return MinecraftServer.N().P().getCommands();
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.help.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandHelp a3;
        List a4 = a3.getSortedPossibleCommands(a);
        int a5 = 7;
        int a6 = (a4.size() - 1) / 7;
        int a7 = 0;
        try {
            a7 = a2.length == 0 ? 0 : CommandHelp.parseInt(a2[0], 1, a6 + 1) - 1;
        }
        catch (NumberInvalidException a8) {
            Map a9 = a3.getCommands();
            ICommand a10 = (ICommand)a9.get(a2[0]);
            if (a10 != null) {
                throw new WrongUsageException(a10.getCommandUsage(a), new Object[0]);
            }
            if (MathHelper.parseIntWithDefault(a2[0], -1) != -1) {
                throw a8;
            }
            throw new CommandNotFoundException();
        }
        int a11 = Math.min((a7 + 1) * 7, a4.size());
        Object[] objectArray = new Object[2];
        objectArray[0] = a7 + 1;
        objectArray[1] = a6 + 1;
        ChatComponentTranslation a12 = new ChatComponentTranslation("commands.help.header", objectArray);
        a12.getChatStyle().setColor(EnumChatFormatting.ITALIC);
        a.addChatMessage(a12);
        int a10 = a7 * 7;
        int n = a10;
        while (n < a11) {
            ICommand a13 = (ICommand)a4.get(a10);
            ChatComponentTranslation a14 = new ChatComponentTranslation(a13.getCommandUsage(a), new Object[0]);
            a14.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent$Action.RUN_COMMAND, new StringBuilder().insert(0, "/").append(a13.getCommandName()).append(" ").toString()));
            a.addChatMessage(a14);
            n = ++a10;
        }
        if (a7 == 0 && a instanceof EntityPlayer) {
            ChatComponentTranslation a15 = new ChatComponentTranslation("commands.help.footer", new Object[0]);
            a15.getChatStyle().setColor(EnumChatFormatting.BLUE);
            a.addChatMessage(a15);
        }
    }

    public CommandHelp() {
        CommandHelp a;
    }

    @Override
    public List getCommandAliases() {
        String[] stringArray = new String[1];
        stringArray[0] = "?";
        return Arrays.asList(stringArray);
    }

    @Override
    public String getCommandName() {
        return "help";
    }

    public List getSortedPossibleCommands(ICommandSender a) {
        List list = MinecraftServer.N().P().getPossibleCommands(a);
        Collections.sort(list);
        return list;
    }
}

