/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class CommandPlaySound
extends CommandBase {
    public CommandPlaySound() {
        CommandPlaySound a;
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 1) {
            return true;
        }
        return false;
    }

    @Override
    public String getCommandName() {
        return "playsound";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 2) {
            return CommandPlaySound.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        if (a2.length > 2) {
            if (a2.length <= 5) {
                return CommandPlaySound.func_181043_b(a2, 2, a3);
            }
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        double a3;
        void a4;
        CommandPlaySound a5;
        if (a2.length < 2) {
            throw new WrongUsageException(a5.getCommandUsage(a), new Object[0]);
        }
        int n = 0;
        String a6 = a2[n];
        ICommandSender iCommandSender = a;
        ++n;
        EntityPlayerMP a7 = CommandPlaySound.getPlayer(iCommandSender, a2[a4]);
        Vec3 a8 = iCommandSender.getPositionVector();
        Object a9 = a8.zCoord;
        if (a2.length > ++a4) {
            String string = a2[a4];
            ++a4;
            a9 = CommandPlaySound.parseDouble(a9, string, true);
        }
        Object a10 = a8.yCoord;
        if (a2.length > a4) {
            String string = a2[a4];
            ++a4;
            a10 = CommandPlaySound.parseDouble(a10, string, 0, 0, false);
        }
        Object a11 = a8.xCoord;
        if (a2.length > a4) {
            String string = a2[a4];
            ++a4;
            a11 = CommandPlaySound.parseDouble(a11, string, true);
        }
        double a12 = 1.0;
        if (a2.length > a4) {
            String string = a2[a4];
            ++a4;
            a12 = CommandPlaySound.parseDouble(string, 0.0, 3.4028234663852886E38);
        }
        double a13 = 1.0;
        if (a2.length > a4) {
            String string = a2[a4];
            ++a4;
            a13 = CommandPlaySound.parseDouble(string, 0.0, 2.0);
        }
        double a14 = 0.0;
        if (a2.length > a4) {
            a14 = CommandPlaySound.parseDouble(a2[a4], 0.0, 1.0);
        }
        double d = a3 = a12 > 1.0 ? a12 * 16.0 : 16.0;
        if (a7.getDistance((double)a9, (double)a10, (double)a11) > a3) {
            double d2;
            if (a14 <= 0.0) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a7.getName();
                throw new CommandException("commands.playsound.playerTooFar", objectArray);
            }
            double a15 = a9 - a7.mcServer;
            double a16 = a10 - a7.chatVisibility;
            double a17 = a11 - a7.loadedChunks;
            double d3 = a15;
            double d4 = a16;
            double d5 = a17;
            double a18 = Math.sqrt(d3 * d3 + d4 * d4 + d5 * d5);
            if (d2 > 0.0) {
                EntityPlayerMP entityPlayerMP = a7;
                a9 = entityPlayerMP.mcServer + a15 / a18 * 2.0;
                a10 = entityPlayerMP.chatVisibility + a16 / a18 * 2.0;
                a11 = entityPlayerMP.loadedChunks + a17 / a18 * 2.0;
            }
            a12 = a14;
        }
        a7.playerNetServerHandler.sendPacket(new S29PacketSoundEffect(a6, (double)a9, (double)a10, (double)a11, (float)a12, (float)a13));
        Object[] objectArray = new Object[2];
        objectArray[0] = a6;
        objectArray[1] = a7.getName();
        CommandPlaySound.notifyOperators(a, (ICommand)a5, "commands.playsound.success", objectArray);
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.playsound.usage";
    }
}

