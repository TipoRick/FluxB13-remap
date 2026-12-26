/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandExecuteAt$1;
import net.minecraft.command.ICommandManager;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandExecuteAt
extends CommandBase {
    public CommandExecuteAt() {
        CommandExecuteAt a;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.execute.usage";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandExecuteAt.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        if (a2.length > 1) {
            if (a2.length <= 4) {
                return CommandExecuteAt.func_181043_b(a2, 1, a3);
            }
        }
        if (a2.length > 5) {
            if (a2.length <= 8) {
                if ("detect".equals(a2[4])) {
                    return CommandExecuteAt.func_181043_b(a2, 5, a3);
                }
            }
        }
        if (a2.length == 9) {
            if ("detect".equals(a2[4])) {
                return CommandExecuteAt.getListOfStringsMatchingLastWord(a2, Block.blockRegistry.getKeys());
            }
        }
        return null;
    }

    @Override
    public String getCommandName() {
        return "execute";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandExecuteAt a3;
        Object a4;
        if (a2.length < 5) {
            throw new WrongUsageException("commands.execute.usage", new Object[0]);
        }
        Entity a5 = CommandExecuteAt.getEntity(a, a2[0], Entity.class);
        double a6 = CommandExecuteAt.parseDouble(a5.lastTickPosX, a2[1], false);
        double a7 = CommandExecuteAt.parseDouble(a5.motionY, a2[2], false);
        double a8 = CommandExecuteAt.parseDouble(a5.posZ, a2[3], false);
        BlockPos a9 = new BlockPos(a6, a7, a8);
        int a10 = 4;
        if ("detect".equals(a2[4])) {
            if (a2.length > 10) {
                a4 = a5.getEntityWorld();
                double a11 = CommandExecuteAt.parseDouble(a6, a2[5], false);
                double a12 = CommandExecuteAt.parseDouble(a7, a2[6], false);
                double a13 = CommandExecuteAt.parseDouble(a8, a2[7], false);
                Block a14 = CommandExecuteAt.getBlockByText(a, a2[8]);
                int a15 = CommandExecuteAt.parseInt(a2[9], -1, 15);
                BlockPos a16 = new BlockPos(a11, a12, a13);
                IBlockState a17 = ((World)a4).getBlockState(a16);
                if (a17.getBlock() != a14 || a15 >= 0 && a17.getBlock().getStateId(a17) != a15) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = "detect";
                    objectArray[1] = a5.getSplashSound();
                    throw new CommandException("commands.execute.failed", objectArray);
                }
                a10 = 10;
            }
        }
        a4 = CommandExecuteAt.buildString(a2, a10);
        CommandExecuteAt$1 a18 = new CommandExecuteAt$1(a3, a5, a, a9, a6, a7, a8);
        ICommandManager a19 = MinecraftServer.N().P();
        try {
            int a20 = a19.executeCommand(a18, (String)a4);
            if (a20 < 1) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a4;
                throw new CommandException("commands.execute.allInvocationsFailed", objectArray);
            }
        }
        catch (Throwable a21) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a4;
            objectArray[1] = a5.getSplashSound();
            throw new CommandException("commands.execute.failed", objectArray);
        }
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }
}

