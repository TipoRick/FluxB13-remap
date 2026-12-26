/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import java.util.Map;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;

public interface ICommandManager {
    public int executeCommand(ICommandSender var1, String var2);

    public List getPossibleCommands(ICommandSender var1);

    public Map getCommands();

    public List getTabCompletionOptions(ICommandSender var1, String var2, BlockPos var3);
}

