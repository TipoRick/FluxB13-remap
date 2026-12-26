/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;

public class CommandEffect
extends CommandBase {
    @Override
    public String getCommandName() {
        return "effect";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            CommandEffect a4;
            return CommandEffect.getListOfStringsMatchingLastWord(a2, a4.getAllUsernames());
        }
        if (a2.length == 2) {
            return CommandEffect.getListOfStringsMatchingLastWord(a2, Potion.getPotionLocations());
        }
        if (a2.length == 5) {
            String[] stringArray = new String[2];
            stringArray[0] = "true";
            stringArray[1] = "false";
            return CommandEffect.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        int a3;
        CommandEffect a4;
        if (a2.length < 2) {
            throw new WrongUsageException("commands.effect.usage", new Object[0]);
        }
        EntityLivingBase a5 = (EntityLivingBase)CommandEffect.getEntity(a, a2[0], EntityLivingBase.class);
        if (a2[1].equals("clear")) {
            if (a5.getActivePotionEffects().isEmpty()) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a5.getSplashSound();
                throw new CommandException("commands.effect.failure.notActive.all", objectArray);
            }
            a5.updateAITick();
            Object[] objectArray = new Object[1];
            objectArray[0] = a5.getSplashSound();
            CommandEffect.notifyOperators(a, (ICommand)a4, "commands.effect.success.removed.all", objectArray);
            return;
        }
        try {
            a3 = CommandEffect.parseInt(a2[1], 1);
        }
        catch (NumberInvalidException a6) {
            Potion a7 = Potion.setPotionName(a2[1]);
            if (a7 == null) {
                throw a6;
            }
            a3 = a7.id;
        }
        int a8 = 600;
        int a9 = 30;
        int a10 = 0;
        if (a3 >= 0 && a3 < Potion.potionTypes.length && Potion.potionTypes[a3] != null) {
            String[] stringArray;
            Potion a11 = Potion.potionTypes[a3];
            if (a2.length >= 3) {
                int n = a9 = CommandEffect.parseInt(a2[2], 0, 1000000);
                if (a11.isInstant()) {
                    a8 = n;
                    stringArray = a2;
                } else {
                    a8 = n * 20;
                    stringArray = a2;
                }
            } else {
                if (a11.isInstant()) {
                    a8 = 1;
                }
                stringArray = a2;
            }
            if (stringArray.length >= 4) {
                a10 = CommandEffect.parseInt(a2[3], 0, 255);
            }
            boolean a12 = true;
            if (a2.length >= 5) {
                if ("true".equalsIgnoreCase(a2[4])) {
                    a12 = false;
                }
            }
            if (a9 > 0) {
                void a13;
                PotionEffect potionEffect = new PotionEffect(a3, a8, a10, false, a12);
                a5.onFinishedPotionEffect((PotionEffect)a13);
                Object[] objectArray = new Object[5];
                objectArray[0] = new ChatComponentTranslation(a13.toString(), new Object[0]);
                objectArray[1] = a3;
                objectArray[2] = a10;
                objectArray[3] = a5.getSplashSound();
                objectArray[4] = a9;
                CommandEffect.notifyOperators(a, (ICommand)a4, "commands.effect.success", objectArray);
                return;
            }
            if (a5.isPotionActive(a3)) {
                a5.method1995(a3);
                Object[] objectArray = new Object[2];
                objectArray[0] = new ChatComponentTranslation(a11.getName(), new Object[0]);
                objectArray[1] = a5.getSplashSound();
                CommandEffect.notifyOperators(a, (ICommand)a4, "commands.effect.success.removed", objectArray);
                return;
            }
            Object[] objectArray = new Object[2];
            objectArray[0] = new ChatComponentTranslation(a11.getName(), new Object[0]);
            objectArray[1] = a5.getSplashSound();
            throw new CommandException("commands.effect.failure.notActive", objectArray);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a3;
        throw new NumberInvalidException("commands.effect.notFound", objectArray);
    }

    public String[] getAllUsernames() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    public CommandEffect() {
        CommandEffect a;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.effect.usage";
    }
}

