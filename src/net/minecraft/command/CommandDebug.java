/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.command;

import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.profiler.Profiler$Result;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.yaml.snakeyaml.events.ImplicitTuple;

public class CommandDebug
extends CommandBase {
    private static final Logger logger = LogManager.getLogger();
    private int profileStartTick;
    private long profileStartTime;

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        void a3;
        CommandDebug a4;
        if (a2.length < 1) {
            throw new WrongUsageException("commands.debug.usage", new Object[0]);
        }
        if (a2[0].equals(ImplicitTuple.method711("VrDtQ"))) {
            if (a2.length != 1) {
                throw new WrongUsageException("commands.debug.usage", new Object[0]);
            }
            CommandDebug.notifyOperators(a, (ICommand)a4, ImplicitTuple.method711("eJkHgKbV(AcGsB(VrDtQ"), new Object[0]);
            MinecraftServer.N().s();
            CommandDebug commandDebug = a4;
            commandDebug.profileStartTime = MinecraftServer.az();
            commandDebug.profileStartTick = MinecraftServer.N().aA();
            return;
        }
        if (!a2[0].equals("stop")) {
            throw new WrongUsageException(ImplicitTuple.method711("eJkHgKbV(AcGsB(PuDa@"), new Object[0]);
        }
        if (a2.length != 1) {
            throw new WrongUsageException("commands.debug.usage", new Object[0]);
        }
        if (!MinecraftServer.N().c.profilingEnabled) {
            throw new CommandException(ImplicitTuple.method711("FiHkDhAu\u000bb@dPa\u000bhJrvrDtQcA"), new Object[0]);
        }
        long a5 = MinecraftServer.az();
        int a6 = MinecraftServer.N().aA();
        long a7 = a5 - a4.profileStartTime;
        int n = a6 - a4.profileStartTick;
        CommandDebug commandDebug = a4;
        commandDebug.saveProfileResults(a7, (int)a3);
        MinecraftServer.N().c.profilingEnabled = false;
        Object[] objectArray = new Object[2];
        objectArray[0] = Float.valueOf((float)a7 / 1000.0f);
        objectArray[1] = (int)a3;
        CommandDebug.notifyOperators(a, (ICommand)commandDebug, "commands.debug.stop", objectArray);
    }

    private static String getCommandName() {
        String[] stringArray = new String[14];
        stringArray[0] = ImplicitTuple.method711("UMoK\u007f\u0005hPkGcWu\u0004");
        stringArray[1] = "Am I not running fast enough? :(";
        stringArray[2] = ImplicitTuple.method711("l!H&RiWmLhB&Du\u0005nDtA&Du\u0005O\u0005eDh\u0004");
        stringArray[3] = "Will I ever be good enough for you? :(";
        stringArray[4] = ImplicitTuple.method711("vv@cA\u007f\u000b&\u007fiJiJiJk\u0004");
        stringArray[5] = "Hello world";
        stringArray[6] = ImplicitTuple.method711("\u00116\u0000&GcQr@t\u0005rMgK&D&FtDuM&WcUiWr\u000b");
        stringArray[7] = "Now with extra numbers";
        stringArray[8] = ImplicitTuple.method711("kiR&RoQn\u0005j@uV&KsHd@tV");
        stringArray[9] = "Now with the same numbers";
        stringArray[10] = ImplicitTuple.method711("|iP&VnJsIb\u0005gAb\u0005`IgHcV&Qi\u0005rMoKaV*\u0005oQ&HgNcV&Qn@k\u0005aJ&CgVr@t\u0004");
        stringArray[11] = "Do you feel the need for... optimization?";
        stringArray[12] = ImplicitTuple.method711(",FtDeNu\u0005t@bVrJh@&RnLv\u000f");
        stringArray[13] = "Maybe if you treated it better then it'll have more motivation to work faster! Poor server.";
        String[] a = stringArray;
        try {
            return a[(int)(System.nanoTime() % (long)a.length)];
        }
        catch (Throwable a2) {
            return ImplicitTuple.method711("QLrQ\u007f\u0005eJkHcKr\u0005sKgSgLjDdIc\u0005<\r");
        }
    }

    /*
     * WARNING - void declaration
     */
    private String getProfileResults(long a, int a2) {
        CommandDebug a3;
        void a4;
        StringBuilder stringBuilder = new StringBuilder();
        void v0 = a4;
        stringBuilder.append("---- Minecraft Profiler Results ----\n");
        v0.append(ImplicitTuple.method711("\n)\u0005"));
        a4.append(CommandDebug.getCommandName());
        a4.append("\n\n");
        a4.append(ImplicitTuple.method711("qoHc\u0005uUgK<\u0005")).append(a).append(" ms\n");
        a4.append(ImplicitTuple.method711("qoFm\u0005uUgK<\u0005")).append(a2).append(" ticks\n");
        Object[] objectArray = new Object[1];
        objectArray[0] = Float.valueOf((float)a2 / ((float)a / 1000.0f));
        v0.append(ImplicitTuple.method711("\n)\u0005RMoV&Lu\u0005gUvWi]oHgQcI\u007f\u0005")).append(String.format("%.2f", objectArray)).append(ImplicitTuple.method711("&QoFmV&UcW&VcFiKb\u000b&lr\u0005uMiPjA&Gc\u0005")).append(20).append(" ticks per second\n\n");
        a4.append(ImplicitTuple.method711("+\b+\u0005D`AlH\u0005VwIcOiC\u0005BpKu&\b+\b\f/"));
        a3.func_147202_a(0, "root", (StringBuilder)a4);
        a4.append(ImplicitTuple.method711("+\b+\u0005CkB\u0005VwIcOiC\u0005BpKu&\b+\b\f/"));
        return a4.toString();
    }

    private void saveProfileResults(long a, int a2) {
        File a3 = new File(MinecraftServer.N().d("debug"), new StringBuilder().insert(0, ImplicitTuple.method711("vWiCoIc\bt@uPjQu\b")).append(new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date())).append(ImplicitTuple.method711("(Q~Q")).toString());
        a3.getParentFile().mkdirs();
        try {
            CommandDebug a4;
            FileWriter a5 = new FileWriter(a3);
            a5.write(a4.getProfileResults(a, a2));
            a5.close();
            return;
        }
        catch (Throwable a6) {
            logger.error(new StringBuilder().insert(0, "Could not save profiler results to ").append(a3).toString(), a6);
            return;
        }
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            String[] stringArray = new String[2];
            stringArray[0] = ImplicitTuple.method711("VrDtQ");
            stringArray[1] = "stop";
            return CommandDebug.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    public CommandDebug() {
        CommandDebug a;
    }

    public String getWittyComment() {
        return ImplicitTuple.method711("AcGsB");
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    /*
     * WARNING - void declaration
     */
    private void func_147202_a(int a, String a2, StringBuilder a3) {
        List a4 = MinecraftServer.N().c.getProfilingData(a2);
        if (a4 != null) {
            if (a4.size() >= 3) {
                int a5;
                int n = a5 = 1;
                while (n < a4.size()) {
                    void a6;
                    Profiler$Result a7 = (Profiler$Result)a4.get(a5);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a;
                    a3.append(String.format("[%02d] ", objectArray));
                    boolean bl = false;
                    void v2 = a6;
                    while (v2 < a) {
                        a3.append(ImplicitTuple.method711("\u0005"));
                        v2 = ++a6;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = a7.field_76330_b;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = a7.field_76332_a;
                    a3.append(a7.field_76331_c).append(" - ").append(String.format(ImplicitTuple.method711("#\u000b4C"), objectArray2)).append("%/").append(String.format(ImplicitTuple.method711("#\u000b4C"), objectArray3)).append("%\n");
                    if (!a7.field_76331_c.equals(ImplicitTuple.method711("PhVv@eL`LcA"))) {
                        try {
                            CommandDebug a8;
                            a8.func_147202_a(a + 1, new StringBuilder().insert(0, a2).append(".").append(a7.field_76331_c).toString(), a3);
                        }
                        catch (Exception a9) {
                            a3.append(ImplicitTuple.method711("~]\u0005C}E`VqOjH\u0005")).append(a9).append(" ]]");
                        }
                    }
                    n = ++a5;
                }
            }
        }
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return ImplicitTuple.method711("eJkHgKbV(AcGsB(PuDa@");
    }
}

