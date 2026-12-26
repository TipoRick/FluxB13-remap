/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandManager;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerSelector;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommandHandler
implements ICommandManager {
    private final Set commandSet;
    private static final Logger logger;
    private final Map commandMap;

    public static CommandHandler() {
        logger = LogManager.getLogger();
    }

    public ICommand registerCommand(ICommand a) {
        CommandHandler a2;
        a2.commandMap.put(a.getCommandName(), a);
        a2.commandSet.add(a);
        Iterator iterator = a.getCommandAliases().iterator();
        while (iterator.hasNext()) {
            String a3 = (String)iterator.next();
            ICommand a4 = (ICommand)a2.commandMap.get(a3);
            if (a4 != null && a4.getCommandName().equals(a3)) continue;
            a2.commandMap.put(a3, a);
        }
        return a;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public int executeCommand(ICommandSender a, String a2) {
        ICommandSender iCommandSender;
        int a3;
        block3: {
            block6: {
                block4: {
                    CommandHandler a4;
                    ICommand a5;
                    String[] a6;
                    block5: {
                        int a7;
                        block2: {
                            if ((a2 = a2.trim()).startsWith("/")) {
                                a2 = a2.substring(1);
                            }
                            a6 = a2.split(" ");
                            String a8 = a6[0];
                            a6 = CommandHandler.dropFirstString(a6);
                            ICommand iCommand = a5 = (ICommand)a4.commandMap.get(a8);
                            a7 = a4.getUsernameIndex(iCommand, a6);
                            a3 = 0;
                            if (iCommand != null) break block2;
                            ChatComponentTranslation a9 = new ChatComponentTranslation("commands.generic.notFound", new Object[0]);
                            ICommandSender iCommandSender2 = a;
                            a9.getChatStyle().setColor(EnumChatFormatting.RED);
                            iCommandSender = iCommandSender2;
                            iCommandSender2.addChatMessage(a9);
                            break block3;
                        }
                        if (!a5.canCommandSenderUseCommand(a)) break block4;
                        if (a7 <= -1) break block5;
                        ICommandSender iCommandSender3 = a;
                        List a10 = PlayerSelector.matchEntities(iCommandSender3, a6[a7], Entity.class);
                        String a11 = a6[a7];
                        iCommandSender3.setCommandStat(CommandResultStats$Type.AFFECTED_BLOCKS, a10.size());
                        for (Entity entity : a10) {
                            void a12;
                            a6[a7] = a12.getUniqueID().toString();
                            if (!a4.tryExecute(a, a6, a5, a2)) continue;
                            ++a3;
                        }
                        a6[a7] = a11;
                        iCommandSender = a;
                        break block3;
                    }
                    a.setCommandStat(CommandResultStats$Type.AFFECTED_BLOCKS, 1);
                    if (!a4.tryExecute(a, a6, a5, a2)) break block6;
                    iCommandSender = a;
                    ++a3;
                    break block3;
                }
                ChatComponentTranslation a13 = new ChatComponentTranslation("commands.generic.permission", new Object[0]);
                a13.getChatStyle().setColor(EnumChatFormatting.RED);
                a.addChatMessage(a13);
            }
            iCommandSender = a;
        }
        iCommandSender.setCommandStat(CommandResultStats$Type.QUERY_RESULT, a3);
        return a3;
    }

    @Override
    public List getTabCompletionOptions(ICommandSender a, String a2, BlockPos a3) {
        ICommand a4;
        CommandHandler a5;
        String[] a6 = a2.split(" ", -1);
        String a7 = a6[0];
        if (a6.length == 1) {
            ArrayList a8 = Lists.newArrayList();
            for (Map.Entry a9 : a5.commandMap.entrySet()) {
                if (!CommandBase.doesStringStartWith(a7, (String)a9.getKey()) || !((ICommand)a9.getValue()).canCommandSenderUseCommand(a)) continue;
                a8.add(a9.getKey());
            }
            return a8;
        }
        if (a6.length > 1 && (a4 = (ICommand)a5.commandMap.get(a7)) != null && a4.canCommandSenderUseCommand(a)) {
            return a4.addTabCompletionOptions(a, CommandHandler.dropFirstString(a6), a3);
        }
        return null;
    }

    public boolean tryExecute(ICommandSender a, String[] a2, ICommand a3, String a4) {
        block4: {
            boolean bl;
            try {
                a3.processCommand(a, a2);
                bl = true;
            }
            catch (WrongUsageException a5) {
                Object[] objectArray = new Object[1];
                objectArray[0] = new ChatComponentTranslation(a5.getMessage(), a5.getErrorObjects());
                ChatComponentTranslation a6 = new ChatComponentTranslation("commands.generic.usage", objectArray);
                a6.getChatStyle().setColor(EnumChatFormatting.RED);
                a.addChatMessage(a6);
                break block4;
            }
            catch (CommandException a7) {
                ChatComponentTranslation a8 = new ChatComponentTranslation(a7.getMessage(), a7.getErrorObjects());
                a8.getChatStyle().setColor(EnumChatFormatting.RED);
                a.addChatMessage(a8);
                break block4;
            }
            catch (Throwable a9) {
                ChatComponentTranslation a10 = new ChatComponentTranslation("commands.generic.exception", new Object[0]);
                a10.getChatStyle().setColor(EnumChatFormatting.RED);
                a.addChatMessage(a10);
                logger.warn(new StringBuilder().insert(0, "Couldn't process command: '").append(a4).append("'").toString());
            }
            return bl;
        }
        return false;
    }

    @Override
    public Map getCommands() {
        CommandHandler a;
        return a.commandMap;
    }

    private static String[] dropFirstString(String[] a) {
        String[] a2 = new String[a.length - 1];
        System.arraycopy(a, 1, a2, 0, a.length - 1);
        return a2;
    }

    @Override
    public List getPossibleCommands(ICommandSender a) {
        CommandHandler a2;
        ArrayList a3 = Lists.newArrayList();
        for (ICommand a4 : a2.commandSet) {
            if (!a4.canCommandSenderUseCommand(a)) continue;
            a3.add(a4);
        }
        return a3;
    }

    private int getUsernameIndex(ICommand a, String[] a2) {
        int a3;
        if (a == null) {
            return -1;
        }
        int n = a3 = 0;
        while (n < a2.length) {
            if (a.isUsernameIndex(a2, a3) && PlayerSelector.hasArguments(a2[a3])) {
                return a3;
            }
            n = ++a3;
        }
        return -1;
    }
}

