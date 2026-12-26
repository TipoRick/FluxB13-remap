/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.World;

public class CommandSummon
extends CommandBase {
    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandSummon.getListOfStringsMatchingLastWord(a2, EntityList.getEntityNameList());
        }
        if (a2.length > 1) {
            if (a2.length <= 4) {
                return CommandSummon.func_181043_b(a2, 1, a3);
            }
        }
        return null;
    }

    public CommandSummon() {
        CommandSummon a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.summon.usage";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        NBTTagCompound nBTTagCompound;
        Object a3;
        CommandSummon a4;
        World a5;
        if (a2.length < 1) {
            throw new WrongUsageException("commands.summon.usage", new Object[0]);
        }
        String a6 = a2[0];
        ICommandSender iCommandSender = a;
        BlockPos a7 = iCommandSender.getPosition();
        Vec3 vec3 = iCommandSender.getPositionVector();
        double a8 = vec3.zCoord;
        double a9 = vec3.yCoord;
        double a10 = vec3.xCoord;
        if (a2.length >= 4) {
            a8 = CommandSummon.parseDouble(a8, a2[1], true);
            a9 = CommandSummon.parseDouble(a9, a2[2], false);
            a10 = CommandSummon.parseDouble(a10, a2[3], true);
            a7 = new BlockPos(a8, a9, a10);
        }
        if (!(a5 = a.getEntityWorld()).isWater(a7)) {
            throw new CommandException("commands.summon.outOfWorld", new Object[0]);
        }
        if ("LightningBolt".equals(a6)) {
            World world = a5;
            World world2 = a5;
            world2.addWeatherEffect(new EntityLightningBolt(world2, a8, a9, a10));
            CommandSummon.notifyOperators(a, (ICommand)a4, "commands.summon.success", new Object[0]);
            return;
        }
        NBTTagCompound a11 = new NBTTagCompound();
        boolean a12 = false;
        if (a2.length >= 5) {
            a3 = CommandSummon.getChatComponentFromNthArg(a, a2, 4);
            try {
                a11 = JsonToNBT.getTagFromJson(a3.getFormattedText());
                a12 = true;
                nBTTagCompound = a11;
            }
            catch (MinecraftException a13) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a13.getMessage();
                throw new CommandException("commands.summon.tagError", objectArray);
            }
        } else {
            nBTTagCompound = a11;
        }
        nBTTagCompound.setString("id", a6);
        try {
            a3 = EntityList.createEntityFromNBT(a11, a5);
        }
        catch (RuntimeException a14) {
            throw new CommandException("commands.summon.failed", new Object[0]);
        }
        if (a3 == null) {
            throw new CommandException("commands.summon.failed", new Object[0]);
        }
        Object object = a3;
        ((Entity)a3).setLocationAndAngles(a8, a9, a10, ((Entity)object).prevDistanceWalkedModified, ((Entity)object).stepHeight);
        if (!a12 && a3 instanceof EntityLiving) {
            ((EntityLiving)a3).method2868(a5.getDifficultyForLocation(new BlockPos((Entity)a3)), null);
        }
        a5.spawnEntityInWorld((Entity)a3);
        Object a15 = a3;
        NBTTagCompound nBTTagCompound2 = a11;
        Object object2 = a15;
        while (object2 != null) {
            NBTTagCompound a16;
            if (!a16.hasKey("Riding", 10)) break;
            Entity a17 = EntityList.createEntityFromNBT(a16.getCompoundTag("Riding"), a5);
            if (a17 != null) {
                Entity entity = a17;
                Entity entity2 = a17;
                entity.setLocationAndAngles(a8, a9, a10, entity2.prevDistanceWalkedModified, entity2.stepHeight);
                a5.spawnEntityInWorld(entity);
                ((Entity)a15).copyLocationAndAnglesFrom(a17);
            }
            a15 = a17;
            a16 = a16.getCompoundTag("Riding");
            object2 = a15;
        }
        CommandSummon.notifyOperators(a, (ICommand)a4, "commands.summon.success", new Object[0]);
    }

    @Override
    public String getCommandName() {
        return "summon";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }
}

