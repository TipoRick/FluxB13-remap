/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;

public class CommandTrigger
extends CommandBase {
    @Override
    public String getCommandUsage(ICommandSender a) {
        return MovementInput.method163("\u0002i\fk\u0000h\u0005uOr\u0013o\u0006a\u0004tOs\u0012g\u0006c");
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        Object a3;
        EntityPlayerMP a4;
        if (a2.length < 3) {
            throw new WrongUsageException("commands.trigger.usage", new Object[0]);
        }
        if (a instanceof EntityPlayerMP) {
            a4 = (EntityPlayerMP)a;
        } else {
            a3 = a.getCommandSenderEntity();
            if (!(a3 instanceof EntityPlayerMP)) {
                throw new CommandException(MovementInput.method163("\u0002i\fk\u0000h\u0005uOr\u0013o\u0006a\u0004tOo\u000fp\u0000j\bb1j\u0000\u007f\u0004t"), new Object[0]);
            }
            a4 = (EntityPlayerMP)a3;
        }
        a3 = MinecraftServer.N().a(0).getScoreboard();
        ScoreObjective a5 = ((Scoreboard)a3).getObjective(a2[0]);
        if (a5 != null && a5.getCriteria() == IScoreObjectiveCriteria.health) {
            Score score;
            int a6 = CommandTrigger.parseInt(a2[2]);
            if (!((Scoreboard)a3).entityHasObjective(a4.getName(), a5)) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[0];
                throw new CommandException("commands.trigger.invalidObjective", objectArray);
            }
            Score a7 = ((Scoreboard)a3).getValueFromObjective(a4.getName(), a5);
            if (a7.isLocked()) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[0];
                throw new CommandException(MovementInput.method163("e\u000ek\fg\u000fb\u0012(\u0015t\ba\u0006c\u0013(\u0005o\u0012g\u0003j\u0004b"), objectArray);
            }
            if ("set".equals(a2[1])) {
                Score score2 = a7;
                score = score2;
                score2.setScorePoints(a6);
            } else {
                if (!MovementInput.method163("g\u0005b").equals(a2[1])) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a2[1];
                    throw new CommandException("commands.trigger.invalidMode", objectArray);
                }
                Score score3 = a7;
                score = score3;
                score3.decreaseScore(a6);
            }
            score.setLocked(true);
            if (a4.theItemInWorldManager.survivalOrAdventure()) {
                CommandTrigger a8;
                Object[] objectArray = new Object[3];
                objectArray[0] = a2[0];
                objectArray[1] = a2[1];
                objectArray[2] = a2[2];
                CommandTrigger.notifyOperators(a, (ICommand)a8, MovementInput.method163("\u0002i\fk\u0000h\u0005uOr\u0013o\u0006a\u0004tOu\u0014e\u0002c\u0012u"), objectArray);
                return;
            }
        } else {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2[0];
            throw new CommandException("commands.trigger.invalidObjective", objectArray);
        }
    }

    @Override
    public String getCommandName() {
        return MovementInput.method163("r\u0013o\u0006a\u0004t");
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            Scoreboard a4 = MinecraftServer.N().a(0).getScoreboard();
            ArrayList a5 = Lists.newArrayList();
            for (ScoreObjective a6 : a4.getScores()) {
                if (a6.getCriteria() != IScoreObjectiveCriteria.health) continue;
                a5.add(a6.getDisplayName());
            }
            ArrayList arrayList = a5;
            return CommandTrigger.getListOfStringsMatchingLastWord(a2, arrayList.toArray(new String[arrayList.size()]));
        }
        if (a2.length == 2) {
            String[] stringArray = new String[2];
            stringArray[0] = "add";
            stringArray[1] = MovementInput.method163("u\u0004r");
            return CommandTrigger.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    public CommandTrigger() {
        CommandTrigger a;
    }
}

