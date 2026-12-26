/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
package net.minecraft.command.server;

import io.netty.buffer.ByteBuf;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandManager;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.server.CommandBlockLogic$1;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity$2;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.util.ReportedException;
import net.minecraft.world.World;

/*
 * Exception performing whole class analysis.
 * Exception performing whole class analysis ignored.
 */
public abstract class CommandBlockLogic
implements ICommandSender {
    private IChatComponent lastOutput;
    private final CommandResultStats resultStats;
    private int successCount;
    private String commandStored;
    private String customName;
    private boolean trackOutput;
    private static final SimpleDateFormat timestampFormat;

    @Override
    public boolean sendCommandFeedback() {
        CommandBlockLogic a;
        return a.trackOutput;
    }

    public abstract int getSuccessCount();

    public static CommandBlockLogic() {
        timestampFormat = new SimpleDateFormat("HH:mm:ss");
    }

    @Override
    public void addChatMessage(IChatComponent a) {
        CommandBlockLogic a2;
        if (a2.trackOutput && a2.getEntityWorld() != null && !a2.getEntityWorld().scheduledUpdatesAreImmediate) {
            a2.lastOutput = new ChatComponentText(new StringBuilder().insert(0, "[").append(timestampFormat.format(new Date())).append("] ").toString()).appendSibling(a);
            a2.<clinit>();
        }
    }

    /*
     * WARNING - void declaration
     */
    public void trigger(World a) {
        MinecraftServer a2;
        if (a.scheduledUpdatesAreImmediate) {
            a3.successCount = 0;
        }
        if ((a2 = MinecraftServer.N()) != null && a2.as() && a2.ao()) {
            CommandBlockLogic a3;
            ICommandManager a4 = a2.P();
            try {
                a3.lastOutput = null;
                a3.successCount = a4.executeCommand(a3, a3.customName);
                return;
            }
            catch (Throwable a5) {
                void a6;
                CrashReport a7 = CrashReport.makeCrashReport(a5, "Executing command block");
                CrashReportCategory crashReportCategory = a7.makeCategory("Command to be executed");
                void v0 = a6;
                v0.addCrashSectionCallable("Command", new Entity$2(a3));
                v0.addCrashSectionCallable("Name", new CommandBlockLogic$1(a3));
                throw new ReportedException(a7);
            }
        }
        a3.successCount = 0;
    }

    public void updateCommand() {
        CommandBlockLogic a;
        CommandBlockLogic commandBlockLogic = a;
        CommandBlockLogic commandBlockLogic2 = a;
        ((Object)a)();
        commandBlockLogic2.trackOutput = true;
        commandBlockLogic2.lastOutput = null;
        commandBlockLogic.customName = "";
        commandBlockLogic.commandStored = "@";
        CommandBlockLogic commandBlockLogic3 = a;
        commandBlockLogic.resultStats = new CommandResultStats();
    }

    public void setTrackOutput(boolean a) {
        a.trackOutput = a;
    }

    public IChatComponent getLastOutput() {
        CommandBlockLogic a;
        return new ChatComponentText(a.getName());
    }

    public int func_145751_f() {
        CommandBlockLogic a;
        return a.successCount;
    }

    static;

    public void setLastOutput(IChatComponent a) {
        a.lastOutput = a;
    }

    public boolean shouldTrackOutput() {
        block3: {
            block2: {
                MinecraftServer a = MinecraftServer.N();
                if (a == null || !a.as()) break block2;
                if (!a.d[0].getGameRules().getBoolean("commandBlockOutput")) break block3;
            }
            return true;
        }
        return false;
    }

    @Override
    public void setCommandStat(CommandResultStats$Type a, int a2) {
        CommandBlockLogic a3;
        a3.resultStats.func_179672_a(a3, a, a2);
    }

    public void setCommand(String a) {
        a.commandStored = a;
    }

    /*
     * WARNING - void declaration
     */
    public void setName(String string) {
        void a;
        CommandBlockLogic a2;
        CommandBlockLogic commandBlockLogic = a2;
        commandBlockLogic.customName = a;
        commandBlockLogic.successCount = 0;
    }

    public abstract void func_145757_a(ByteBuf var1);

    /*
     * WARNING - void declaration
     */
    public void writeDataToNBT(NBTTagCompound nBTTagCompound) {
        CommandBlockLogic a;
        void a2;
        void v0 = a2;
        a.customName = a2.getString("Command");
        a.successCount = v0.getInteger("SuccessCount");
        if (v0.hasKey("CustomName", 8)) {
            a.commandStored = a2.getString("CustomName");
        }
        if (a2.hasKey("TrackOutput", 1)) {
            a.trackOutput = a2.getBoolean("TrackOutput");
        }
        if (a2.hasKey("LastOutput", 8) && a.trackOutput) {
            a.lastOutput = IChatComponent$Serializer.jsonToComponent(a2.getString("LastOutput"));
        }
        a.resultStats.writeStatsToNBT((NBTTagCompound)a2);
    }

    /*
     * WARNING - void declaration
     */
    public void readDataFromNBT(NBTTagCompound nBTTagCompound) {
        CommandBlockLogic a;
        void a2;
        void v0 = a2;
        a2.setString("Command", a.customName);
        v0.setInteger("SuccessCount", a.successCount);
        v0.setString("CustomName", a.commandStored);
        CommandBlockLogic commandBlockLogic = a;
        v0.setBoolean("TrackOutput", commandBlockLogic.trackOutput);
        if (commandBlockLogic.lastOutput != null && a.trackOutput) {
            a2.setString("LastOutput", IChatComponent$Serializer.componentToJson(a.lastOutput));
        }
        a.resultStats.readStatsFromNBT((NBTTagCompound)a2);
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        if (a <= 2) {
            return true;
        }
        return false;
    }

    public String getCommand() {
        CommandBlockLogic a;
        return a.customName;
    }

    public CommandResultStats getCommandResultStats() {
        CommandBlockLogic a;
        return a.resultStats;
    }

    public boolean tryOpenEditCommandBlock(EntityPlayer a) {
        if (!a.capabilities.isCreativeMode) {
            return false;
        }
        if (a.getEntityWorld().scheduledUpdatesAreImmediate) {
            CommandBlockLogic a2;
            a.openEditCommandBlock(a2);
        }
        return true;
    }

    @Override
    public String getName() {
        CommandBlockLogic a;
        return a.commandStored;
    }

    @Override
    public IChatComponent getDisplayName() {
        CommandBlockLogic a;
        return a.lastOutput;
    }
}

