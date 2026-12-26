/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandBlockData;
import net.minecraft.command.CommandClearInventory;
import net.minecraft.command.CommandClone;
import net.minecraft.command.CommandCompare;
import net.minecraft.command.CommandDebug;
import net.minecraft.command.CommandDefaultGameMode;
import net.minecraft.command.CommandDifficulty;
import net.minecraft.command.CommandEffect;
import net.minecraft.command.CommandEnchant;
import net.minecraft.command.CommandEntityData;
import net.minecraft.command.CommandExecuteAt;
import net.minecraft.command.CommandFill;
import net.minecraft.command.CommandGameMode;
import net.minecraft.command.CommandGameRule;
import net.minecraft.command.CommandGive;
import net.minecraft.command.CommandHandler;
import net.minecraft.command.CommandHelp;
import net.minecraft.command.CommandKill;
import net.minecraft.command.CommandParticle;
import net.minecraft.command.CommandPlaySound;
import net.minecraft.command.CommandReplaceItem;
import net.minecraft.command.CommandServerKick;
import net.minecraft.command.CommandSetPlayerTimeout;
import net.minecraft.command.CommandSetSpawnpoint;
import net.minecraft.command.CommandShowSeed;
import net.minecraft.command.CommandSpreadPlayers;
import net.minecraft.command.CommandStats;
import net.minecraft.command.CommandTime;
import net.minecraft.command.CommandTitle;
import net.minecraft.command.CommandToggleDownfall;
import net.minecraft.command.CommandTrigger;
import net.minecraft.command.CommandWeather;
import net.minecraft.command.CommandWorldBorder;
import net.minecraft.command.CommandXP;
import net.minecraft.command.IAdminCommand;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.server.CommandAchievement;
import net.minecraft.command.server.CommandBanIp;
import net.minecraft.command.server.CommandBanPlayer;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.command.server.CommandBroadcast;
import net.minecraft.command.server.CommandDeOp;
import net.minecraft.command.server.CommandEmote;
import net.minecraft.command.server.CommandListBans;
import net.minecraft.command.server.CommandListPlayers;
import net.minecraft.command.server.CommandMessage;
import net.minecraft.command.server.CommandMessageRaw;
import net.minecraft.command.server.CommandOp;
import net.minecraft.command.server.CommandPardonIp;
import net.minecraft.command.server.CommandPardonPlayer;
import net.minecraft.command.server.CommandPublishLocalServer;
import net.minecraft.command.server.CommandSaveAll;
import net.minecraft.command.server.CommandSaveOff;
import net.minecraft.command.server.CommandSaveOn;
import net.minecraft.command.server.CommandScoreboard;
import net.minecraft.command.server.CommandSetBlock;
import net.minecraft.command.server.CommandSetDefaultSpawnpoint;
import net.minecraft.command.server.CommandStop;
import net.minecraft.command.server.CommandSummon;
import net.minecraft.command.server.CommandTeleport;
import net.minecraft.command.server.CommandTestFor;
import net.minecraft.command.server.CommandTestForBlock;
import net.minecraft.command.server.CommandWhitelist;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.rcon.RConConsoleSource;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class ServerCommandManager
extends CommandHandler
implements IAdminCommand {
    public ServerCommandManager() {
        ServerCommandManager serverCommandManager;
        CommandReplaceItem commandReplaceItem;
        ServerCommandManager a;
        a.registerCommand(new CommandTime());
        a.registerCommand(new CommandGameMode());
        a.registerCommand(new CommandDifficulty());
        a.registerCommand(new CommandDefaultGameMode());
        a.registerCommand(new CommandKill());
        a.registerCommand(new CommandToggleDownfall());
        a.registerCommand(new CommandWeather());
        a.registerCommand(new CommandXP());
        a.registerCommand(new CommandTeleport());
        a.registerCommand(new CommandGive());
        commandReplaceItem.<clinit>();
        a.registerCommand(commandReplaceItem);
        a.registerCommand(new CommandStats());
        a.registerCommand(new CommandEffect());
        a.registerCommand(new CommandEnchant());
        a.registerCommand(new CommandParticle());
        a.registerCommand(new CommandEmote());
        a.registerCommand(new CommandShowSeed());
        a.registerCommand(new CommandHelp());
        a.registerCommand(new CommandDebug());
        a.registerCommand(new CommandMessage());
        a.registerCommand(new CommandBroadcast());
        a.registerCommand(new CommandSetSpawnpoint());
        a.registerCommand(new CommandSetDefaultSpawnpoint());
        a.registerCommand(new CommandGameRule());
        a.registerCommand(new CommandClearInventory());
        a.registerCommand(new CommandTestFor());
        a.registerCommand(new CommandSpreadPlayers());
        a.registerCommand(new CommandPlaySound());
        a.registerCommand(new CommandScoreboard());
        a.registerCommand(new CommandExecuteAt());
        a.registerCommand(new CommandTrigger());
        a.registerCommand(new CommandAchievement());
        a.registerCommand(new CommandSummon());
        a.registerCommand(new CommandSetBlock());
        a.registerCommand(new CommandFill());
        a.registerCommand(new CommandClone());
        a.registerCommand(new CommandCompare());
        a.registerCommand(new CommandBlockData());
        a.registerCommand(new CommandTestForBlock());
        a.registerCommand(new CommandMessageRaw());
        a.registerCommand(new CommandWorldBorder());
        a.registerCommand(new CommandTitle());
        a.registerCommand(new CommandEntityData());
        if (MinecraftServer.N().v()) {
            ServerCommandManager serverCommandManager2 = a;
            serverCommandManager = serverCommandManager2;
            serverCommandManager2.registerCommand(new CommandOp());
            a.registerCommand(new CommandDeOp());
            a.registerCommand(new CommandStop());
            a.registerCommand(new CommandSaveAll());
            a.registerCommand(new CommandSaveOff());
            a.registerCommand(new CommandSaveOn());
            a.registerCommand(new CommandBanIp());
            a.registerCommand(new CommandPardonIp());
            a.registerCommand(new CommandBanPlayer());
            a.registerCommand(new CommandListBans());
            a.registerCommand(new CommandPardonPlayer());
            a.registerCommand(new CommandServerKick());
            a.registerCommand(new CommandListPlayers());
            a.registerCommand(new CommandWhitelist());
            a.registerCommand(new CommandSetPlayerTimeout());
        } else {
            ServerCommandManager serverCommandManager3 = a;
            serverCommandManager = serverCommandManager3;
            serverCommandManager3.registerCommand(new CommandPublishLocalServer());
        }
        CommandBase.setAdminCommander(serverCommandManager);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void notifyOperators(ICommandSender a, ICommand a2, int a3, String a4, Object ... a5) {
        void a6;
        boolean a7 = true;
        MinecraftServer a8 = MinecraftServer.N();
        if (!a.sendCommandFeedback()) {
            a7 = false;
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a.getName();
        objectArray[1] = new ChatComponentTranslation(a4, a5);
        ChatComponentTranslation chatComponentTranslation = new ChatComponentTranslation("chat.type.admin", objectArray);
        a6.getChatStyle().setColor(EnumChatFormatting.GOLD);
        a6.getChatStyle().setObfuscated(true);
        if (a7) {
            for (EntityPlayer a9 : a8.ap().getPlayerList()) {
                if (a9 == a || !a8.ap().canSendCommands(a9.getGameProfile()) || !a2.canCommandSenderUseCommand(a)) continue;
                boolean a10 = a instanceof MinecraftServer && MinecraftServer.N().ai();
                boolean a11 = a instanceof RConConsoleSource && MinecraftServer.N().o();
                if (!a10 && !a11 && (a instanceof RConConsoleSource || a instanceof MinecraftServer)) continue;
                a9.addChatMessage((IChatComponent)a6);
            }
        }
        if (a != a8) {
            if (a8.d[0].getGameRules().getBoolean("logAdminCommands")) {
                a8.a((IChatComponent)a6);
            }
        }
        boolean a12 = a8.d[0].getGameRules().getBoolean("sendCommandFeedback");
        if (a instanceof CommandBlockLogic) {
            a12 = ((CommandBlockLogic)a).sendCommandFeedback();
        }
        if ((a3 & 1) != 1 && a12 || a instanceof MinecraftServer) {
            a.addChatMessage(new ChatComponentTranslation(a4, a5));
        }
    }
}

