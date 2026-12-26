/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  org.apache.commons.lang3.exception.ExceptionUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.command;

import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.SyntaxErrorException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S45PacketTitle$Type;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentProcessor;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommandTitle
extends CommandBase {
    private static final Logger LOGGER = LogManager.getLogger();

    @Override
    public String getCommandName() {
        return "title";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.title.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    public CommandTitle() {
        CommandTitle a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandTitle a3;
        block13: {
            block15: {
                block14: {
                    if (a2.length < 2) {
                        throw new WrongUsageException("commands.title.usage", new Object[0]);
                    }
                    if (a2.length >= 3) break block13;
                    if ("title".equals(a2[1])) break block14;
                    if (!"subtitle".equals(a2[1])) break block15;
                }
                throw new WrongUsageException("commands.title.usage.title", new Object[0]);
            }
            if ("times".equals(a2[1])) {
                throw new WrongUsageException("commands.title.usage.times", new Object[0]);
            }
        }
        EntityPlayerMP a4 = CommandTitle.getPlayer(a, a2[0]);
        S45PacketTitle$Type a5 = S45PacketTitle$Type.byName(a2[1]);
        if (a5 != S45PacketTitle$Type.TIMES && a5 != S45PacketTitle$Type.CLEAR) {
            IChatComponent a6;
            if (a5 == S45PacketTitle$Type.SUBTITLE) {
                void a7;
                if (a2.length != 5) {
                    throw new WrongUsageException("commands.title.usage", new Object[0]);
                }
                int a8 = CommandTitle.parseInt(a2[2]);
                int a9 = CommandTitle.parseInt(a2[3]);
                int a10 = CommandTitle.parseInt(a2[4]);
                S45PacketTitle s45PacketTitle = new S45PacketTitle(a8, a9, a10);
                a4.playerNetServerHandler.sendPacket((Packet)a7);
                CommandTitle.notifyOperators(a, (ICommand)a3, "commands.title.success", new Object[0]);
                return;
            }
            if (a2.length < 3) {
                throw new WrongUsageException("commands.title.usage", new Object[0]);
            }
            String a11 = CommandTitle.buildString(a2, 2);
            try {
                a6 = IChatComponent$Serializer.jsonToComponent(a11);
            }
            catch (JsonParseException a12) {
                Throwable a13 = ExceptionUtils.getRootCause((Throwable)a12);
                Object[] objectArray = new Object[1];
                objectArray[0] = a13 == null ? "" : a13.getMessage();
                throw new SyntaxErrorException("commands.tellraw.jsonException", objectArray);
            }
            S45PacketTitle a12 = new S45PacketTitle(a5, ChatComponentProcessor.processComponent(a, a6, a4));
            a4.playerNetServerHandler.sendPacket(a12);
            CommandTitle.notifyOperators(a, (ICommand)a3, "commands.title.success", new Object[0]);
            return;
        }
        if (a2.length != 2) {
            throw new WrongUsageException("commands.title.usage", new Object[0]);
        }
        S45PacketTitle a11 = new S45PacketTitle(a5, null);
        a4.playerNetServerHandler.sendPacket(a11);
        CommandTitle.notifyOperators(a, (ICommand)a3, "commands.title.success", new Object[0]);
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
            return CommandTitle.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        if (a2.length == 2) {
            return CommandTitle.getListOfStringsMatchingLastWord(a2, S45PacketTitle$Type.getNames());
        }
        return null;
    }
}

