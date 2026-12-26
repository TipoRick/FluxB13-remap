/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.Iterator;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.GameRules;
import net.minecraft.world.GameRules$ValueType;

public class CommandGameRule
extends CommandBase {
    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        CommandGameRule a4;
        if (a2.length == 1) {
            return CommandGameRule.getListOfStringsMatchingLastWord(a2, a4.getGameRules().getRules());
        }
        if (a2.length == 2) {
            if (a4.getGameRules().areSameType(a2[0], GameRules$ValueType.NUMERICAL_VALUE)) {
                String[] stringArray = new String[2];
                stringArray[0] = "true";
                stringArray[1] = "false";
                return CommandGameRule.getListOfStringsMatchingLastWord(a2, stringArray);
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandGameRule a3;
        GameRules a4 = a3.getGameRules();
        String a5 = a2.length > 0 ? a2[0] : "";
        String a6 = a2.length > 1 ? CommandGameRule.buildString(a2, 1) : "";
        switch (a2.length) {
            case 0: {
                while (false) {
                }
                a.addChatMessage(new ChatComponentText(CommandGameRule.joinNiceString(a4.getRules())));
                return;
            }
            case 1: {
                void a7;
                if (!a4.hasRule(a5)) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a5;
                    throw new CommandException("commands.gamerule.norule", objectArray);
                }
                String string = a4.method3221(a5);
                ICommandSender iCommandSender = a;
                iCommandSender.addChatMessage(new ChatComponentText(a5).appendText(" = ").appendText((String)a7));
                iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, a4.getInt(a5));
                return;
            }
        }
        if (a4.areSameType(a5, GameRules$ValueType.NUMERICAL_VALUE) && !"true".equals(a6) && !"false".equals(a6)) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a6;
            throw new CommandException("commands.generic.boolean.invalid", objectArray);
        }
        GameRules gameRules = a4;
        String string = a5;
        gameRules.setOrCreateGameRule(string, a6);
        CommandGameRule.func_175773_a(gameRules, string);
        CommandGameRule.notifyOperators(a, (ICommand)a3, "commands.gamerule.success", new Object[0]);
    }

    /*
     * WARNING - void declaration
     */
    public static void func_175773_a(GameRules a, String a2) {
        if ("reducedDebugInfo".equals(a2)) {
            Iterator iterator;
            byte a3 = (byte)(a.getBoolean(a2) ? 22 : 23);
            Iterator iterator2 = iterator = MinecraftServer.N().ap().getPlayerList().iterator();
            while (iterator2.hasNext()) {
                void a4;
                EntityPlayerMP entityPlayerMP = (EntityPlayerMP)iterator.next();
                iterator2 = iterator;
                a4.playerNetServerHandler.sendPacket(new S19PacketEntityStatus((Entity)a4, a3));
            }
        }
    }

    public CommandGameRule() {
        CommandGameRule a;
    }

    private GameRules getGameRules() {
        return MinecraftServer.N().a(0).getGameRules();
    }

    @Override
    public String getCommandName() {
        return "gamerule";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.gamerule.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }
}

