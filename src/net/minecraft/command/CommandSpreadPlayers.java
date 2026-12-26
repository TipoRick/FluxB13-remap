/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.command;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.CommandSpreadPlayers$Position;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.PlayerSelector;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class CommandSpreadPlayers
extends CommandBase {
    public CommandSpreadPlayers() {
        CommandSpreadPlayers a;
    }

    /*
     * WARNING - void declaration
     */
    private void func_110669_a(ICommandSender a, List a2, CommandSpreadPlayers$Position a3, double a4, double a5, World a6, boolean a7) throws CommandException {
        void a8;
        void a9;
        double d;
        int n;
        CommandSpreadPlayers a10;
        Random random = new Random();
        CommandSpreadPlayers$Position commandSpreadPlayers$Position = a3;
        double a11 = commandSpreadPlayers$Position.field_111100_b - a5;
        double a12 = commandSpreadPlayers$Position.field_111101_a - a5;
        double a13 = commandSpreadPlayers$Position.field_111100_b + a5;
        double a14 = commandSpreadPlayers$Position.field_111101_a + a5;
        if (a7) {
            n = a10.func_110667_a(a2);
            d = a11;
        } else {
            n = a2.size();
            d = a11;
        }
        CommandSpreadPlayers$Position[] commandSpreadPlayers$PositionArray = a10.func_110670_a((Random)a9, n, d, a12, a13, a14);
        CommandSpreadPlayers commandSpreadPlayers = a10;
        int a15 = commandSpreadPlayers.func_110668_a(a3, a4, a6, (Random)a9, a11, a12, a13, a14, (CommandSpreadPlayers$Position[])a8, a7);
        double a16 = commandSpreadPlayers.func_110671_a(a2, a6, (CommandSpreadPlayers$Position[])a8, a7);
        Object[] objectArray = new Object[3];
        objectArray[0] = ((void)a8).length;
        objectArray[1] = a3.field_111100_b;
        objectArray[2] = a3.field_111101_a;
        CommandSpreadPlayers.notifyOperators(a, (ICommand)a10, "commands.spreadplayers.success." + (a7 ? "teams" : "players"), objectArray);
        if (((void)a8).length > 1) {
            Object[] objectArray2 = new Object[2];
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = a16;
            objectArray2[0] = String.format("%.2f", objectArray3);
            objectArray2[1] = a15;
            a.addChatMessage(new ChatComponentTranslation(new StringBuilder().insert(0, "commands.spreadplayers.info.").append(a7 ? "teams" : "players").toString(), objectArray2));
        }
    }

    @Override
    public String getCommandName() {
        return "spreadplayers";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandSpreadPlayers a3;
        void a4;
        if (a2.length < 6) {
            throw new WrongUsageException("commands.spreadplayers.usage", new Object[0]);
        }
        int a5 = 0;
        BlockPos blockPos = a.getPosition();
        String string = a2[a5];
        double a6 = CommandSpreadPlayers.parseDouble(blockPos.getY(), string, true);
        String string2 = a2[++a5];
        double a7 = CommandSpreadPlayers.parseDouble(blockPos.getZ(), string2, true);
        double d = CommandSpreadPlayers.parseDouble(a2[++a5], 0.0);
        double a8 = d;
        String string3 = a2[++a5];
        double a9 = CommandSpreadPlayers.parseDouble(string3, a8 + 1.0);
        boolean bl = CommandSpreadPlayers.parseBoolean(a2[++a5]);
        ++a5;
        ArrayList a10 = Lists.newArrayList();
        while (a5 < a2.length) {
            Object a11;
            String a12 = a2[a5];
            ++a5;
            if (PlayerSelector.matchesMultiplePlayers(a12)) {
                a11 = PlayerSelector.matchEntities(a, a12, Entity.class);
                if (a11.size() == 0) {
                    throw new EntityNotFoundException();
                }
                a10.addAll(a11);
                continue;
            }
            a11 = MinecraftServer.N().ap().getPlayerByUsername(a12);
            if (a11 == null) {
                throw new PlayerNotFoundException();
            }
            a10.add(a11);
        }
        a.setCommandStat(CommandResultStats$Type.AFFECTED_BLOCKS, a10.size());
        if (a10.isEmpty()) {
            throw new EntityNotFoundException();
        }
        Object[] objectArray = new Object[5];
        objectArray[0] = a10.size();
        objectArray[1] = a9;
        objectArray[2] = a6;
        objectArray[3] = a7;
        objectArray[4] = a8;
        a.addChatMessage(new ChatComponentTranslation(new StringBuilder().insert(0, "commands.spreadplayers.spreading.").append(a4 != false ? "teams" : "players").toString(), objectArray));
        a3.func_110669_a(a, a10, new CommandSpreadPlayers$Position(a6, a7), a8, a9, ((Entity)a10.get((int)0)).worldObj, (boolean)a4);
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length >= 1) {
            if (a2.length <= 2) {
                return CommandSpreadPlayers.func_175771_a(a2, 0, a3);
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private int func_110668_a(CommandSpreadPlayers$Position a, double a2, World a3, Random a4, double a5, double a6, double a7, double a8, CommandSpreadPlayers$Position[] a9, boolean a10) throws CommandException {
        int a11;
        boolean a12 = true;
        double a13 = 3.4028234663852886E38;
        int n = a11 = 0;
        while (true) {
            CommandSpreadPlayers$Position a14;
            int a152;
            if (n >= 10000 || !a12) break;
            a12 = false;
            a13 = 3.4028234663852886E38;
            int n2 = a152 = 0;
            while (n2 < a9.length) {
                int a16;
                CommandSpreadPlayers$Position commandSpreadPlayers$Position;
                CommandSpreadPlayers$Position a17 = a9[a152];
                int a18 = 0;
                commandSpreadPlayers$Position.func_111095_a();
                a14 = commandSpreadPlayers$Position;
                int n3 = a16 = 0;
                while (n3 < a9.length) {
                    if (a152 != a16) {
                        CommandSpreadPlayers$Position a19 = a9[a16];
                        double a20 = a17.func_111099_a(a19);
                        a13 = Math.min(a20, a13);
                        if (a20 < a2) {
                            CommandSpreadPlayers$Position commandSpreadPlayers$Position2 = a14;
                            ++a18;
                            commandSpreadPlayers$Position2.field_111100_b += a19.field_111100_b - a17.field_111100_b;
                            commandSpreadPlayers$Position2.field_111101_a += a19.field_111101_a - a17.field_111101_a;
                        }
                    }
                    n3 = ++a16;
                }
                if (a18 > 0) {
                    double d;
                    CommandSpreadPlayers$Position commandSpreadPlayers$Position3 = a14;
                    commandSpreadPlayers$Position3.field_111100_b /= (double)a18;
                    commandSpreadPlayers$Position3.field_111101_a /= (double)a18;
                    double a21 = commandSpreadPlayers$Position3.func_111096_b();
                    if (d > 0.0) {
                        CommandSpreadPlayers$Position commandSpreadPlayers$Position4 = a14;
                        commandSpreadPlayers$Position4();
                        a17.func_111094_b(commandSpreadPlayers$Position4);
                    } else {
                        a17.func_111097_a(a4, a5, a6, a7, a8);
                    }
                    a12 = true;
                }
                if (a17.func_111093_a(a5, a6, a7, a8)) {
                    a12 = true;
                }
                n2 = ++a152;
            }
            if (!a12) {
                int n4;
                CommandSpreadPlayers$Position[] a152 = a9;
                int n5 = a9.length;
                int n6 = n4 = 0;
                while (n6 < n5) {
                    void var20_15;
                    a14 = var20_15[n4];
                    if (!a14.func_111098_b(a3)) {
                        a14.func_111097_a(a4, a5, a6, a7, a8);
                        a12 = true;
                    }
                    n6 = ++n4;
                }
            }
            n = ++a11;
        }
        if (a11 >= 10000) {
            Object[] objectArray = new Object[4];
            objectArray[0] = a9.length;
            objectArray[1] = a.field_111100_b;
            objectArray[2] = a.field_111101_a;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = a13;
            objectArray[3] = String.format("%.2f", objectArray2);
            throw new CommandException(new StringBuilder().insert(0, "commands.spreadplayers.failure.").append(a10 ? "teams" : "players").toString(), objectArray);
        }
        return a11;
    }

    private double func_110671_a(List a, World a2, CommandSpreadPlayers$Position[] a3, boolean a4) {
        int a5;
        double a6 = 0.0;
        int a7 = 0;
        HashMap a8 = Maps.newHashMap();
        int n = a5 = 0;
        while (n < a.size()) {
            int a9;
            CommandSpreadPlayers$Position a10;
            Entity entity;
            Entity a11 = (Entity)a.get(a5);
            if (a4) {
                Team a12;
                Team team = a12 = a11 instanceof EntityPlayer ? ((EntityPlayer)a11).getTeam() : null;
                if (!a8.containsKey(a12)) {
                    a8.put(a12, a3[a7]);
                    ++a7;
                }
                CommandSpreadPlayers$Position commandSpreadPlayers$Position = (CommandSpreadPlayers$Position)a8.get(a12);
                entity = a11;
            } else {
                a10 = a3[a7];
                entity = a11;
                ++a7;
            }
            entity.setVelocity((float)MathHelper.floor_double(a10.field_111100_b) + 0.5f, a10.func_111092_a(a2), (double)MathHelper.floor_double(a10.field_111101_a) + 0.5);
            double a13 = Double.MAX_VALUE;
            int n2 = a9 = 0;
            while (n2 < a3.length) {
                if (a10 != a3[a9]) {
                    a13 = Math.min(a10.func_111099_a(a3[a9]), a13);
                }
                n2 = ++a9;
            }
            a6 += a13;
            n = ++a5;
        }
        return a6 /= (double)a.size();
    }

    /*
     * WARNING - void declaration
     */
    private CommandSpreadPlayers$Position[] func_110670_a(Random a, int a2, double a3, double a4, double a5, double a6) {
        int a7;
        CommandSpreadPlayers$Position[] a8 = new CommandSpreadPlayers$Position[a2];
        int n = a7 = 0;
        while (n < a8.length) {
            void a9;
            CommandSpreadPlayers$Position commandSpreadPlayers$Position;
            commandSpreadPlayers$Position.func_111095_a();
            CommandSpreadPlayers$Position commandSpreadPlayers$Position2 = commandSpreadPlayers$Position;
            a9.func_111097_a(a, a3, a4, a5, a6);
            a8[a7++] = a9;
            n = a7;
        }
        return a8;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    private int func_110667_a(List a) {
        HashSet a2 = Sets.newHashSet();
        for (Entity a3 : a) {
            if (a3 instanceof EntityPlayer) {
                a2.add(((EntityPlayer)a3).getTeam());
                continue;
            }
            a2.add(null);
        }
        return a2.size();
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.spreadplayers.usage";
    }
}

