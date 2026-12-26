/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandResultStats$1;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.ICommandSender;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;

public class CommandResultStats {
    private static final String[] STRING_RESULT_TYPES;
    private String[] field_179675_c;
    private static final int NUM_RESULT_TYPES;
    private String[] field_179673_d = STRING_RESULT_TYPES;

    public CommandResultStats() {
        CommandResultStats a;
        a.field_179675_c = STRING_RESULT_TYPES;
    }

    public void func_179671_a(CommandResultStats a) {
        int n;
        CommandResultStats$Type[] commandResultStats$TypeArray = CommandResultStats$Type.values();
        int n2 = commandResultStats$TypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            CommandResultStats a2;
            CommandResultStats$Type a3;
            CommandResultStats$Type commandResultStats$Type = a3 = commandResultStats$TypeArray[n];
            CommandResultStats.func_179667_a(a2, commandResultStats$Type, a.field_179673_d[a3.getTypeID()], a.field_179675_c[commandResultStats$Type.getTypeID()]);
            n3 = ++n;
        }
    }

    public static void func_179667_a(CommandResultStats a, CommandResultStats$Type a2, String a3, String a4) {
        if (a3 != null && a3.length() != 0 && a4 != null && a4.length() != 0) {
            if (a.field_179673_d == STRING_RESULT_TYPES || a.field_179675_c == STRING_RESULT_TYPES) {
                a.field_179673_d = new String[NUM_RESULT_TYPES];
                a.field_179675_c = new String[NUM_RESULT_TYPES];
            }
            CommandResultStats commandResultStats = a;
            commandResultStats.field_179673_d[a2.getTypeID()] = a3;
            commandResultStats.field_179675_c[a2.getTypeID()] = a4;
            return;
        }
        CommandResultStats.func_179669_a(a, a2);
    }

    public void readStatsFromNBT(NBTTagCompound a) {
        int n;
        NBTTagCompound a2 = new NBTTagCompound();
        CommandResultStats$Type[] commandResultStats$TypeArray = CommandResultStats$Type.values();
        int n2 = commandResultStats$TypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            CommandResultStats a3;
            CommandResultStats$Type a4 = commandResultStats$TypeArray[n];
            CommandResultStats commandResultStats = a3;
            String a5 = commandResultStats.field_179673_d[a4.getTypeID()];
            String a6 = commandResultStats.field_179675_c[a4.getTypeID()];
            if (a5 != null && a6 != null) {
                NBTTagCompound nBTTagCompound = a2;
                nBTTagCompound.setString(a4.getTypeName() + "Name", a5);
                NBTTagCompound nBTTagCompound2 = a2;
                nBTTagCompound.setString(a4.getTypeName() + "Objective", a6);
            }
            n3 = ++n;
        }
        if (!a2.hasNoTags()) {
            a.setTag("CommandStats", a2);
        }
    }

    private static void func_179669_a(CommandResultStats a, CommandResultStats$Type a2) {
        if (a.field_179673_d != STRING_RESULT_TYPES && a.field_179675_c != STRING_RESULT_TYPES) {
            boolean bl;
            block4: {
                int n;
                CommandResultStats commandResultStats = a;
                commandResultStats.field_179673_d[a2.getTypeID()] = null;
                commandResultStats.field_179675_c[a2.getTypeID()] = null;
                boolean a3 = true;
                CommandResultStats$Type[] commandResultStats$TypeArray = CommandResultStats$Type.values();
                int n2 = commandResultStats$TypeArray.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    CommandResultStats$Type a4 = commandResultStats$TypeArray[n];
                    if (a.field_179673_d[a4.getTypeID()] != null && a.field_179675_c[a4.getTypeID()] != null) {
                        bl = a3 = false;
                        break block4;
                    }
                    n3 = ++n;
                }
                bl = a3;
            }
            if (bl) {
                CommandResultStats commandResultStats = a;
                commandResultStats.field_179673_d = STRING_RESULT_TYPES;
                commandResultStats.field_179675_c = STRING_RESULT_TYPES;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void func_179672_a(ICommandSender a, CommandResultStats$Type a2, int a3) {
        CommandResultStats a4;
        String a5 = a4.field_179673_d[a2.getTypeID()];
        if (a5 != null) {
            void a6;
            Scoreboard a7;
            ScoreObjective a8;
            CommandResultStats$1 a9 = new CommandResultStats$1(a4, a);
            try {
                String string = CommandBase.getPlayerName(a9, a5);
            }
            catch (EntityNotFoundException a10) {
                return;
            }
            String a11 = a4.field_179675_c[a2.getTypeID()];
            if (a11 != null && (a8 = (a7 = a.getEntityWorld().getScoreboard()).getObjective(a11)) != null && a7.entityHasObjective((String)a6, a8)) {
                a7.getValueFromObjective((String)a6, a8).setScorePoints(a3);
            }
        }
    }

    static {
        NUM_RESULT_TYPES = CommandResultStats$Type.values().length;
        STRING_RESULT_TYPES = new String[NUM_RESULT_TYPES];
    }

    public void writeStatsToNBT(NBTTagCompound a) {
        if (a.hasKey("CommandStats", 10)) {
            int n;
            NBTTagCompound a2 = a.getCompoundTag("CommandStats");
            CommandResultStats$Type[] commandResultStats$TypeArray = CommandResultStats$Type.values();
            int n2 = commandResultStats$TypeArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                CommandResultStats$Type a3 = commandResultStats$TypeArray[n];
                String a4 = new StringBuilder().insert(0, a3.getTypeName()).append("Name").toString();
                String a5 = new StringBuilder().insert(0, a3.getTypeName()).append("Objective").toString();
                if (a2.hasKey(a4, 8)) {
                    if (a2.hasKey(a5, 8)) {
                        CommandResultStats a6;
                        NBTTagCompound nBTTagCompound = a2;
                        String a7 = nBTTagCompound.getString(a4);
                        String a8 = nBTTagCompound.getString(a5);
                        CommandResultStats.func_179667_a(a6, a3, a7, a8);
                    }
                }
                n3 = ++n;
            }
        }
    }
}

