/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

public final class CommandResultStats$Type
extends Enum {
    private static final CommandResultStats$Type[] $VALUES;
    public static final /* enum */ CommandResultStats$Type SUCCESS_COUNT;
    public static final /* enum */ CommandResultStats$Type AFFECTED_BLOCKS;
    public static final /* enum */ CommandResultStats$Type AFFECTED_ENTITIES;
    public final int typeID;
    public static final /* enum */ CommandResultStats$Type AFFECTED_ITEMS;
    public static final /* enum */ CommandResultStats$Type QUERY_RESULT;
    public final String typeName;

    public int getTypeID() {
        CommandResultStats$Type a;
        return a.typeID;
    }

    public static String[] getTypeNames() {
        int n;
        String[] a = new String[CommandResultStats$Type.values().length];
        int a2 = 0;
        CommandResultStats$Type[] commandResultStats$TypeArray = CommandResultStats$Type.values();
        int n2 = commandResultStats$TypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            CommandResultStats$Type a3 = commandResultStats$TypeArray[n];
            a[a2++] = a3.getTypeName();
            n3 = ++n;
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    private CommandResultStats$Type() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        CommandResultStats$Type a2;
        CommandResultStats$Type commandResultStats$Type = a2;
        commandResultStats$Type.typeID = a;
        commandResultStats$Type.typeName = var4_1;
    }

    public static CommandResultStats$Type getTypeByName(String a) {
        int n;
        CommandResultStats$Type[] commandResultStats$TypeArray = CommandResultStats$Type.values();
        int n2 = commandResultStats$TypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            CommandResultStats$Type a2 = commandResultStats$TypeArray[n];
            if (a2.getTypeName().equals(a)) {
                return a2;
            }
            n3 = ++n;
        }
        return null;
    }

    static {
        QUERY_RESULT = new CommandResultStats$Type("SUCCESS_COUNT", 0, 0, "SuccessCount");
        SUCCESS_COUNT = new CommandResultStats$Type("AFFECTED_BLOCKS", 1, 1, "AffectedBlocks");
        AFFECTED_BLOCKS = new CommandResultStats$Type("AFFECTED_ENTITIES", 2, 2, "AffectedEntities");
        AFFECTED_ITEMS = new CommandResultStats$Type("AFFECTED_ITEMS", 3, 3, "AffectedItems");
        AFFECTED_ENTITIES = new CommandResultStats$Type("QUERY_RESULT", 4, 4, "QueryResult");
        CommandResultStats$Type[] commandResultStats$TypeArray = new CommandResultStats$Type[5];
        commandResultStats$TypeArray[0] = QUERY_RESULT;
        commandResultStats$TypeArray[1] = SUCCESS_COUNT;
        commandResultStats$TypeArray[2] = AFFECTED_BLOCKS;
        commandResultStats$TypeArray[3] = AFFECTED_ITEMS;
        commandResultStats$TypeArray[4] = AFFECTED_ENTITIES;
        $VALUES = commandResultStats$TypeArray;
    }

    public String getTypeName() {
        CommandResultStats$Type a;
        return a.typeName;
    }

    public static CommandResultStats$Type valueOf(String a) {
        return Enum.valueOf(CommandResultStats$Type.class, a);
    }

    public static CommandResultStats$Type[] values() {
        return (CommandResultStats$Type[])$VALUES.clone();
    }
}

