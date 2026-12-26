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
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class CommandParticle
extends CommandBase {
    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandParticle.getListOfStringsMatchingLastWord(a2, EnumParticleTypes.getParticleNames());
        }
        if (a2.length > 1) {
            if (a2.length <= 4) {
                return CommandParticle.func_181043_b(a2, 1, a3);
            }
        }
        if (a2.length == 10) {
            String[] stringArray = new String[2];
            stringArray[0] = "normal";
            stringArray[1] = "force";
            return CommandParticle.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    @Override
    public String getCommandName() {
        return "particle";
    }

    public CommandParticle() {
        CommandParticle a;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        World a3;
        boolean bl;
        EnumParticleTypes a4;
        block15: {
            int n;
            if (a2.length < 8) {
                throw new WrongUsageException("commands.particle.usage", new Object[0]);
            }
            boolean a5 = false;
            a4 = null;
            EnumParticleTypes[] enumParticleTypesArray = EnumParticleTypes.values();
            int n2 = enumParticleTypesArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                EnumParticleTypes a6 = enumParticleTypesArray[n];
                if (a6.getShouldIgnoreRange()) {
                    if (a2[0].startsWith(a6.getParticleName())) {
                        a5 = true;
                        a4 = a6;
                        bl = a5;
                        break block15;
                    }
                } else if (a2[0].equals(a6.getParticleName())) {
                    a5 = true;
                    a4 = a6;
                    bl = a5;
                    break block15;
                }
                n3 = ++n;
            }
            bl = a5;
        }
        if (!bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2[0];
            throw new CommandException("commands.particle.notFound", objectArray);
        }
        String a7 = a2[0];
        Vec3 a8 = a.getPositionVector();
        double a9 = (float)CommandParticle.parseDouble(a8.zCoord, a2[1], true);
        double a10 = (float)CommandParticle.parseDouble(a8.yCoord, a2[2], true);
        double a11 = (float)CommandParticle.parseDouble(a8.xCoord, a2[3], true);
        double a12 = (float)CommandParticle.parseDouble(a2[4]);
        double a13 = (float)CommandParticle.parseDouble(a2[5]);
        double a14 = (float)CommandParticle.parseDouble(a2[6]);
        double a15 = (float)CommandParticle.parseDouble(a2[7]);
        int a16 = 0;
        if (a2.length > 8) {
            a16 = CommandParticle.parseInt(a2[8], 0);
        }
        boolean a17 = false;
        if (a2.length > 9) {
            if ("force".equals(a2[9])) {
                a17 = true;
            }
        }
        if ((a3 = a.getEntityWorld()) instanceof WorldServer) {
            CommandParticle a18;
            WorldServer a19 = (WorldServer)a3;
            EnumParticleTypes enumParticleTypes = a4;
            int[] a20 = new int[enumParticleTypes.getParticleID()];
            if (enumParticleTypes.getShouldIgnoreRange()) {
                int a21;
                String[] a22 = a2[0].split("_", 3);
                int n = a21 = 1;
                while (n < a22.length) {
                    try {
                        a20[a21 - 1] = Integer.parseInt(a22[a21]);
                    }
                    catch (NumberFormatException a23) {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = a2[0];
                        throw new CommandException("commands.particle.notFound", objectArray);
                    }
                    n = ++a21;
                }
            }
            a19.spawnParticle(a4, a17, a9, a10, a11, a16, a12, a13, a14, a15, a20);
            Object[] objectArray = new Object[2];
            objectArray[0] = a7;
            objectArray[1] = Math.max(a16, 1);
            CommandParticle.notifyOperators(a, (ICommand)a18, "commands.particle.success", objectArray);
        }
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.particle.usage";
    }
}

