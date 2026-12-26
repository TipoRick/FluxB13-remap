/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.command;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.World;

public class CommandReplaceItem
extends CommandBase {
    private static final Map SHORTCUTS;

    public static CommandReplaceItem() {
        int a;
        SHORTCUTS = Maps.newHashMap();
        int n = a = 0;
        while (true) {
            if (n >= 54) break;
            SHORTCUTS.put(new StringBuilder().insert(0, "slot.container.").append(a).toString(), a++);
            n = a;
        }
        int n2 = a = 0;
        while (true) {
            if (n2 >= 9) break;
            SHORTCUTS.put(new StringBuilder().insert(0, "slot.hotbar.").append(a).toString(), a++);
            n2 = a;
        }
        int n3 = a = 0;
        while (true) {
            if (n3 >= 27) break;
            SHORTCUTS.put(new StringBuilder().insert(0, "slot.inventory.").append(a).toString(), 9 + a++);
            n3 = a;
        }
        int n4 = a = 0;
        while (true) {
            if (n4 >= 27) break;
            SHORTCUTS.put(new StringBuilder().insert(0, "slot.enderchest.").append(a).toString(), 200 + a++);
            n4 = a;
        }
        int n5 = a = 0;
        while (true) {
            if (n5 >= 8) break;
            SHORTCUTS.put(new StringBuilder().insert(0, "slot.villager.").append(a).toString(), 300 + a++);
            n5 = a;
        }
        int n6 = a = 0;
        while (true) {
            if (n6 >= 15) break;
            SHORTCUTS.put(new StringBuilder().insert(0, "slot.horse.").append(a).toString(), 500 + a++);
            n6 = a;
        }
        SHORTCUTS.put("slot.weapon", 99);
        SHORTCUTS.put("slot.armor.head", 103);
        SHORTCUTS.put("slot.armor.chest", 102);
        SHORTCUTS.put("slot.armor.legs", 101);
        SHORTCUTS.put("slot.armor.feet", 100);
        SHORTCUTS.put("slot.horse.saddle", 400);
        SHORTCUTS.put("slot.horse.armor", 401);
        SHORTCUTS.put("slot.horse.chest", 499);
    }

    @Override
    public String getCommandName() {
        return "replaceitem";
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

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        void a3;
        ItemStack itemStack;
        Object a4;
        int n;
        int n2;
        Item a5;
        int a6;
        CommandReplaceItem commandReplaceItem;
        CommandReplaceItem a7;
        boolean bl;
        boolean a8;
        if (a2.length < 1) {
            throw new WrongUsageException("commands.replaceitem.usage", new Object[0]);
        }
        if (a2[0].equals("entity")) {
            bl = a8 = false;
        } else {
            if (!a2[0].equals("block")) {
                throw new WrongUsageException("commands.replaceitem.usage", new Object[0]);
            }
            bl = a8 = true;
        }
        if (bl) {
            if (a2.length < 6) {
                throw new WrongUsageException("commands.replaceitem.block.usage", new Object[0]);
            }
            int n3 = 4;
            commandReplaceItem = a7;
        } else {
            if (a2.length < 4) {
                throw new WrongUsageException("commands.replaceitem.entity.usage", new Object[0]);
            }
            a6 = 2;
            commandReplaceItem = a7;
        }
        int n4 = commandReplaceItem.getSlotForShortcut(a2[a6]);
        ++a6;
        try {
            a5 = CommandReplaceItem.getItemByText(a, a2[a6]);
        }
        catch (NumberInvalidException a9) {
            if (Block.getBlockFromName(a2[a6]) != Blocks.obsidian) {
                throw a9;
            }
            a5 = null;
        }
        if (a2.length > ++a6) {
            String string = a2[a6];
            ++a6;
            n2 = CommandReplaceItem.parseInt(string, 1, 64);
        } else {
            n2 = 1;
        }
        int a10 = n2;
        if (a2.length > a6) {
            n = CommandReplaceItem.parseInt(a2[a6]);
            ++a6;
        } else {
            n = 0;
        }
        int a11 = n;
        ItemStack a12 = new ItemStack(a5, a10, a11);
        if (a2.length > a6) {
            a4 = CommandReplaceItem.getChatComponentFromNthArg(a, a2, a6).getFormattedText();
            try {
                a12.readFromNBT(JsonToNBT.getTagFromJson((String)a4));
                itemStack = a12;
            }
            catch (MinecraftException a13) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a13.getMessage();
                throw new CommandException("commands.replaceitem.tagError", objectArray);
            }
        } else {
            itemStack = a12;
        }
        if (itemStack.getItem() == null) {
            a12 = null;
        }
        if (a8) {
            ICommandSender iCommandSender = a;
            iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, 0);
            a4 = CommandReplaceItem.parseBlockPos(iCommandSender, a2, 1, false);
            World a14 = iCommandSender.getEntityWorld();
            TileEntity a15 = a14.getTileEntity((BlockPos)a4);
            if (a15 == null || !(a15 instanceof IInventory)) {
                Object[] objectArray = new Object[3];
                objectArray[0] = ((Vec3i)a4).getY();
                objectArray[1] = ((Vec3i)a4).getX();
                objectArray[2] = ((Vec3i)a4).getZ();
                throw new CommandException("commands.replaceitem.noContainer", objectArray);
            }
            IInventory a16 = (IInventory)((Object)a15);
            if (a3 >= 0 && a3 < a16.getInventoryStackLimit()) {
                a16.setInventorySlotContents((int)a3, a12);
            }
        } else {
            ICommandSender iCommandSender = a;
            a4 = CommandReplaceItem.func_175768_b(iCommandSender, a2[1]);
            iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, 0);
            if (a4 instanceof EntityPlayer) {
                ((EntityPlayer)a4).openContainer.resetDrag();
            }
            if (!((Entity)a4).replaceItemInInventory((int)a3, a12)) {
                Object[] objectArray = new Object[3];
                objectArray[0] = (int)a3;
                objectArray[1] = a10;
                objectArray[2] = a12 == null ? "Air" : a12.getChatComponent();
                throw new CommandException("commands.replaceitem.failed", objectArray);
            }
            if (a4 instanceof EntityPlayer) {
                ((EntityPlayer)a4).openContainer.resetDrag();
            }
        }
        a.setCommandStat(CommandResultStats$Type.AFFECTED_ITEMS, a10);
        Object[] objectArray = new Object[3];
        objectArray[0] = (int)a3;
        objectArray[1] = a10;
        objectArray[2] = a12 == null ? "Air" : a12.getChatComponent();
        CommandReplaceItem.notifyOperators(a, (ICommand)a7, "commands.replaceitem.success", objectArray);
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.replaceitem.usage";
    }

    private int getSlotForShortcut(String a) throws CommandException {
        if (!SHORTCUTS.containsKey(a)) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            throw new CommandException("commands.generic.parameter.invalid", objectArray);
        }
        return (Integer)SHORTCUTS.get(a);
    }

    public String[] getUsernames() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a.length > 0) {
            if (a[0].equals("entity")) {
                if (a2 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        block10: {
            block13: {
                block14: {
                    block12: {
                        block11: {
                            block9: {
                                if (a2.length == 1) {
                                    String[] stringArray = new String[2];
                                    stringArray[0] = "entity";
                                    stringArray[1] = "block";
                                    return CommandReplaceItem.getListOfStringsMatchingLastWord(a2, stringArray);
                                }
                                if (a2.length == 2) {
                                    if (a2[0].equals("entity")) {
                                        CommandReplaceItem a4;
                                        return CommandReplaceItem.getListOfStringsMatchingLastWord(a2, a4.getUsernames());
                                    }
                                }
                                if (a2.length >= 2) {
                                    if (a2.length <= 4) {
                                        if (a2[0].equals("block")) {
                                            return CommandReplaceItem.func_181043_b(a2, 1, a3);
                                        }
                                    }
                                }
                                if (a2.length != 3) break block9;
                                if (a2[0].equals("entity")) break block10;
                            }
                            if (a2.length != 5) break block11;
                            if (a2[0].equals("block")) break block10;
                        }
                        if (a2.length != 4) break block12;
                        if (a2[0].equals("entity")) break block13;
                    }
                    if (a2.length != 6) break block14;
                    if (a2[0].equals("block")) break block13;
                }
                return null;
            }
            return CommandReplaceItem.getListOfStringsMatchingLastWord(a2, Item.itemRegistry.getKeys());
        }
        return CommandReplaceItem.getListOfStringsMatchingLastWord(a2, SHORTCUTS.keySet());
    }
}

