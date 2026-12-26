/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  org.apache.commons.lang3.exception.ExceptionUtils
 */
package net.minecraft.command.server;

import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.SyntaxErrorException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentProcessor;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class CommandMessageRaw
extends CommandBase {
    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.tellraw.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandName() {
        return "tellraw";
    }

    public CommandMessageRaw() {
        CommandMessageRaw a;
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandMessageRaw.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length < 2) {
            throw new WrongUsageException("commands.tellraw.usage", new Object[0]);
        }
        EntityPlayerMP a3 = CommandMessageRaw.getPlayer(a, a2[0]);
        String a4 = CommandMessageRaw.buildString(a2, 1);
        try {
            void a5;
            IChatComponent iChatComponent = IChatComponent$Serializer.jsonToComponent(a4);
            EntityPlayerMP entityPlayerMP = a3;
            ((Entity)entityPlayerMP).addChatMessage(ChatComponentProcessor.processComponent(a, (IChatComponent)a5, entityPlayerMP));
            return;
        }
        catch (JsonParseException a6) {
            Throwable a7 = ExceptionUtils.getRootCause((Throwable)a6);
            Object[] objectArray = new Object[1];
            objectArray[0] = a7 == null ? "" : a7.getMessage();
            throw new SyntaxErrorException("commands.tellraw.jsonException", objectArray);
        }
    }
}

