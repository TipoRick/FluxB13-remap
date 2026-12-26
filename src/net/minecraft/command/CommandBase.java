/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Functions
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.primitives.Doubles
 */
package net.minecraft.command;

import com.google.common.base.Function;
import com.google.common.base.Functions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.command.CommandBase$CoordinateArg;
import net.minecraft.command.CommandException;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.IAdminCommand;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.PlayerSelector;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;

public abstract class CommandBase
implements ICommand {
    private static IAdminCommand theAdmin;

    public static CommandBase$CoordinateArg parseCoordinate(double a, String a2, boolean a3) throws NumberInvalidException {
        return CommandBase.parseCoordinate(a, a2, -30000000, 30000000, a3);
    }

    public static int parseInt(String a, int a2, int a3) throws NumberInvalidException {
        int a4 = CommandBase.parseInt(a);
        if (a4 < a2) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a4;
            objectArray[1] = a2;
            throw new NumberInvalidException("commands.generic.num.tooSmall", objectArray);
        }
        if (a4 > a3) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a4;
            objectArray[1] = a3;
            throw new NumberInvalidException("commands.generic.num.tooBig", objectArray);
        }
        return a4;
    }

    public static String getPlayerName(ICommandSender a, String a2) throws EntityNotFoundException {
        try {
            return CommandBase.getPlayer(a, a2).getName();
        }
        catch (PlayerNotFoundException a3) {
            try {
                return CommandBase.func_175768_b(a, a2).getUniqueID().toString();
            }
            catch (EntityNotFoundException a4) {
                if (PlayerSelector.matchesMultiplePlayers(a2)) {
                    throw a4;
                }
                return a2;
            }
        }
    }

    public static IChatComponent getChatComponentFromNthArg(ICommandSender a, String[] a2, int a3, boolean a4) throws PlayerNotFoundException {
        int a5;
        ChatComponentText a6 = new ChatComponentText("");
        int n = a5 = a3;
        while (n < a2.length) {
            if (a5 > a3) {
                a6.appendText(" ");
            }
            IChatComponent a7 = new ChatComponentText(a2[a5]);
            if (a4) {
                IChatComponent a8 = PlayerSelector.matchEntitiesToChatComponent(a, a2[a5]);
                if (a8 == null) {
                    if (PlayerSelector.matchesMultiplePlayers(a2[a5])) {
                        throw new PlayerNotFoundException();
                    }
                } else {
                    a7 = a8;
                }
            }
            a6.appendSibling(a7);
            n = ++a5;
        }
        return a6;
    }

    public static EntityPlayerMP getCommandSenderAsPlayer(ICommandSender a) throws PlayerNotFoundException {
        if (a instanceof EntityPlayerMP) {
            return (EntityPlayerMP)a;
        }
        throw new PlayerNotFoundException("You must specify which player you wish to perform this action on.", new Object[0]);
    }

    public static BlockPos parseBlockPos(ICommandSender a, String[] a2, int a3, boolean a4) throws NumberInvalidException {
        BlockPos a5 = a.getPosition();
        return new BlockPos(CommandBase.parseDouble(a5.getY(), a2[a3], -30000000, 30000000, a4), CommandBase.parseDouble(a5.getX(), a2[a3 + 1], 0, 256, false), CommandBase.parseDouble(a5.getZ(), a2[a3 + 2], -30000000, 30000000, a4));
    }

    public static Block getBlockByText(ICommandSender a, String a2) throws NumberInvalidException {
        ResourceLocation a3 = new ResourceLocation(a2);
        if (!Block.blockRegistry.containsKey(a3)) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            throw new NumberInvalidException("commands.give.block.notFound", objectArray);
        }
        Block a4 = (Block)Block.blockRegistry.getObject(a3);
        if (a4 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            throw new NumberInvalidException("commands.give.block.notFound", objectArray);
        }
        return a4;
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender a) {
        CommandBase a2;
        return a.canCommandSenderUseCommand(a2.getRequiredPermissionLevel(), a2.getCommandName());
    }

    public static double parseDouble(String a, double a2) throws NumberInvalidException {
        return CommandBase.parseDouble(a, a2, Double.MAX_VALUE);
    }

    public static String getEntityName(ICommandSender a, String a2) throws PlayerNotFoundException {
        try {
            return CommandBase.getPlayer(a, a2).getName();
        }
        catch (PlayerNotFoundException a3) {
            if (PlayerSelector.matchesMultiplePlayers(a2)) {
                throw a3;
            }
            return a2;
        }
    }

    /*
     * Unable to fully structure code
     */
    public static String joinNiceString(Object[] a) {
        a = new StringBuilder();
        v0 = a = 0;
        while (v0 < a.length) {
            a = a[a].toString();
            if (a <= 0) ** GOTO lbl18
            if (a == a.length - 1) {
                v1 = a;
                v2 = v1;
                v1.append(" and ");
            } else {
                a.append(", ");
lbl18:
                // 2 sources

                v2 = a;
            }
            v2.append(a);
            v0 = ++a;
        }
        return a.toString();
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        return null;
    }

    public static boolean parseBoolean(String a) throws CommandException {
        if (!a.equals("true") && !a.equals("1")) {
            if (!a.equals("false") && !a.equals("0")) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a;
                throw new CommandException("commands.generic.boolean.invalid", objectArray);
            }
            return false;
        }
        return true;
    }

    public CommandBase() {
        CommandBase a;
    }

    public int compareTo(ICommand a) {
        CommandBase a2;
        return a2.getCommandName().compareTo(a.getCommandName());
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        return false;
    }

    public static double parseDouble(String a, double a2, double a3) throws NumberInvalidException {
        double d;
        double a4 = CommandBase.parseDouble(a);
        if (d < a2) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a4;
            objectArray[1] = a2;
            throw new NumberInvalidException("commands.generic.double.tooSmall", objectArray);
        }
        if (a4 > a3) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a4;
            objectArray[1] = a3;
            throw new NumberInvalidException("commands.generic.double.tooBig", objectArray);
        }
        return a4;
    }

    public static Entity getEntity(ICommandSender a, String a2, Class a3) throws EntityNotFoundException {
        Entity a4 = PlayerSelector.matchOneEntity(a, a2, a3);
        MinecraftServer a5 = MinecraftServer.N();
        if (a4 == null) {
            a4 = a5.ap().getPlayerByUsername(a2);
        }
        if (a4 == null) {
            try {
                UUID a6 = UUID.fromString(a2);
                a4 = a5.a(a6);
                if (a4 == null) {
                    a4 = a5.ap().getPlayerByUUID(a6);
                }
            }
            catch (IllegalArgumentException a7) {
                throw new EntityNotFoundException("commands.generic.entity.invalidUuid", new Object[0]);
            }
        }
        if (a4 != null && a3.isAssignableFrom(a4.getClass())) {
            return a4;
        }
        throw new EntityNotFoundException();
    }

    /*
     * Unable to fully structure code
     */
    public static IChatComponent join(List a) {
        a = new ChatComponentText("");
        v0 = a = 0;
        while (v0 < a.size()) {
            if (a <= 0) ** GOTO lbl18
            if (a == a.size() - 1) {
                v1 = a;
                v2 = v1;
                v1.appendText(" and ");
            } else {
                if (a > 0) {
                    a.appendText(", ");
                }
lbl18:
                // 4 sources

                v2 = a;
            }
            v2.appendSibling((IChatComponent)a.get(a++));
            v0 = a;
        }
        return a;
    }

    public static Item getItemByText(ICommandSender a, String a2) throws NumberInvalidException {
        ResourceLocation a3 = new ResourceLocation(a2);
        Item a4 = (Item)Item.itemRegistry.getObject(a3);
        if (a4 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            throw new NumberInvalidException("commands.give.item.notFound", objectArray);
        }
        return a4;
    }

    public static long parseLong(String a) throws NumberInvalidException {
        try {
            return Long.parseLong(a);
        }
        catch (NumberFormatException a2) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            throw new NumberInvalidException("commands.generic.num.invalid", objectArray);
        }
    }

    public static int parseInt(String a) throws NumberInvalidException {
        try {
            return Integer.parseInt(a);
        }
        catch (NumberFormatException a2) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            throw new NumberInvalidException("commands.generic.num.invalid", objectArray);
        }
    }

    public static boolean doesStringStartWith(String a, String a2) {
        String string = a;
        return a2.regionMatches(true, 0, string, 0, string.length());
    }

    public static String joinNiceStringFromCollection(Collection a) {
        Collection collection = a;
        return CommandBase.joinNiceString(collection.toArray(new String[collection.size()]));
    }

    public static Entity func_175768_b(ICommandSender a, String a2) throws EntityNotFoundException {
        return CommandBase.getEntity(a, a2, Entity.class);
    }

    public static int parseInt(String a, int a2) throws NumberInvalidException {
        return CommandBase.parseInt(a, a2, Integer.MAX_VALUE);
    }

    /*
     * WARNING - void declaration
     */
    public static String buildString(String[] a, int a2) {
        int a3;
        StringBuilder a4 = new StringBuilder();
        int n = a3 = a2;
        while (n < a.length) {
            void a5;
            if (a3 > a2) {
                a4.append(" ");
            }
            String string = a[a3];
            a4.append((String)a5);
            n = ++a3;
        }
        return a4.toString();
    }

    public static EntityPlayerMP getPlayer(ICommandSender a, String a2) throws PlayerNotFoundException {
        EntityPlayerMP entityPlayerMP;
        EntityPlayerMP a3;
        block5: {
            a3 = PlayerSelector.matchOnePlayer(a, a2);
            if (a3 == null) {
                try {
                    entityPlayerMP = a3 = MinecraftServer.N().ap().getPlayerByUUID(UUID.fromString(a2));
                    break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
            }
            entityPlayerMP = a3;
        }
        if (entityPlayerMP == null) {
            a3 = MinecraftServer.N().ap().getPlayerByUsername(a2);
        }
        if (a3 == null) {
            throw new PlayerNotFoundException();
        }
        return a3;
    }

    public static List func_175771_a(String[] a, int a2, BlockPos a3) {
        String a4;
        if (a3 == null) {
            return null;
        }
        int a5 = a.length - 1;
        if (a5 == a2) {
            a4 = Integer.toString(a3.getY());
        } else {
            if (a5 != a2 + 1) {
                return null;
            }
            a4 = Integer.toString(a3.getZ());
        }
        Object[] objectArray = new String[1];
        objectArray[0] = a4;
        return Lists.newArrayList((Object[])objectArray);
    }

    public static CommandBase$CoordinateArg parseCoordinate(double a, String a2, int a3, int a4, boolean a5) throws NumberInvalidException {
        double a6;
        boolean a7;
        block10: {
            block9: {
                a7 = a2.startsWith("~");
                if (a7 && Double.isNaN(a)) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a;
                    throw new NumberInvalidException("commands.generic.num.invalid", objectArray);
                }
                a6 = 0.0;
                if (!a7) break block9;
                if (a2.length() <= 1) break block10;
            }
            boolean a8 = a2.contains(".");
            if (a7) {
                a2 = a2.substring(1);
            }
            a6 += CommandBase.parseDouble(a2);
            if (!a8 && !a7 && a5) {
                a6 += 0.5;
            }
        }
        if (a3 != 0 || a4 != 0) {
            if (a6 < (double)a3) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a6;
                objectArray[1] = a3;
                throw new NumberInvalidException("commands.generic.double.tooSmall", objectArray);
            }
            if (a6 > (double)a4) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a6;
                objectArray[1] = a4;
                throw new NumberInvalidException("commands.generic.double.tooBig", objectArray);
            }
        }
        return new CommandBase$CoordinateArg(a6 + (a7 ? a : 0.0), a6, a7);
    }

    public static void setAdminCommander(IAdminCommand a) {
        theAdmin = a;
    }

    public static List func_181043_b(String[] a, int a2, BlockPos a3) {
        String a4;
        if (a3 == null) {
            return null;
        }
        int a5 = a.length - 1;
        if (a5 == a2) {
            a4 = Integer.toString(a3.getY());
        } else if (a5 == a2 + 1) {
            a4 = Integer.toString(a3.getX());
        } else {
            if (a5 != a2 + 2) {
                return null;
            }
            a4 = Integer.toString(a3.getZ());
        }
        Object[] objectArray = new String[1];
        objectArray[0] = a4;
        return Lists.newArrayList((Object[])objectArray);
    }

    public int getRequiredPermissionLevel() {
        return 4;
    }

    public static long parseLong(String a, long a2, long a3) throws NumberInvalidException {
        long a4 = CommandBase.parseLong(a);
        if (a4 < a2) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a4;
            objectArray[1] = a2;
            throw new NumberInvalidException("commands.generic.num.tooSmall", objectArray);
        }
        if (a4 > a3) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a4;
            objectArray[1] = a3;
            throw new NumberInvalidException("commands.generic.num.tooBig", objectArray);
        }
        return a4;
    }

    public static void notifyOperators(ICommandSender a, ICommand a2, String a3, Object ... a4) {
        CommandBase.notifyOperators(a, a2, 0, a3, a4);
    }

    public static List getListOfStringsMatchingLastWord(String[] a, String ... a2) {
        return CommandBase.getListOfStringsMatchingLastWord(a, Arrays.asList(a2));
    }

    public static double parseDouble(String a) throws NumberInvalidException {
        try {
            double a2 = Double.parseDouble(a);
            if (!Doubles.isFinite((double)a2)) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a;
                throw new NumberInvalidException("commands.generic.num.invalid", objectArray);
            }
            return a2;
        }
        catch (NumberFormatException a3) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            throw new NumberInvalidException("commands.generic.num.invalid", objectArray);
        }
    }

    public static double parseDouble(double a, String a2, int a3, int a4, boolean a5) throws NumberInvalidException {
        double a6;
        block10: {
            boolean a7;
            block9: {
                a7 = a2.startsWith("~");
                if (a7 && Double.isNaN(a)) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a;
                    throw new NumberInvalidException("commands.generic.num.invalid", objectArray);
                }
                double d = a6 = a7 ? a : 0.0;
                if (!a7) break block9;
                if (a2.length() <= 1) break block10;
            }
            boolean a8 = a2.contains(".");
            if (a7) {
                a2 = a2.substring(1);
            }
            a6 += CommandBase.parseDouble(a2);
            if (!a8 && !a7 && a5) {
                a6 += 0.5;
            }
        }
        if (a3 != 0 || a4 != 0) {
            if (a6 < (double)a3) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a6;
                objectArray[1] = a3;
                throw new NumberInvalidException("commands.generic.double.tooSmall", objectArray);
            }
            if (a6 > (double)a4) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a6;
                objectArray[1] = a4;
                throw new NumberInvalidException("commands.generic.double.tooBig", objectArray);
            }
        }
        return a6;
    }

    public static void notifyOperators(ICommandSender a, ICommand a2, int a3, String a4, Object ... a5) {
        if (theAdmin != null) {
            theAdmin.notifyOperators(a, a2, a3, a4, a5);
        }
    }

    @Override
    public List getCommandAliases() {
        return Collections.emptyList();
    }

    public static IChatComponent getChatComponentFromNthArg(ICommandSender a, String[] a2, int a3) throws CommandException, PlayerNotFoundException {
        return CommandBase.getChatComponentFromNthArg(a, a2, a3, false);
    }

    public static List func_175763_c(ICommandSender a, String a2) throws EntityNotFoundException {
        if (PlayerSelector.matchesMultiplePlayers(a2)) {
            return PlayerSelector.matchEntities(a, a2, Entity.class);
        }
        Object[] objectArray = new Entity[1];
        objectArray[0] = CommandBase.func_175768_b(a, a2);
        return Lists.newArrayList((Object[])objectArray);
    }

    public static double parseDouble(double a, String a2, boolean a3) throws NumberInvalidException {
        return CommandBase.parseDouble(a, a2, -30000000, 30000000, a3);
    }

    public static List getListOfStringsMatchingLastWord(String[] a, Collection a2) {
        String a3 = a[a.length - 1];
        ArrayList a4 = Lists.newArrayList();
        if (!a2.isEmpty()) {
            for (Object a5 : Iterables.transform((Iterable)a2, (Function)Functions.toStringFunction())) {
                if (!CommandBase.doesStringStartWith(a3, (String)a5)) continue;
                a4.add(a5);
            }
            if (a4.isEmpty()) {
                for (Object a5 : a2) {
                    if (!(a5 instanceof ResourceLocation) || !CommandBase.doesStringStartWith(a3, ((ResourceLocation)a5).getResourceDomain())) continue;
                    a4.add(String.valueOf(a5));
                }
            }
        }
        return a4;
    }
}

