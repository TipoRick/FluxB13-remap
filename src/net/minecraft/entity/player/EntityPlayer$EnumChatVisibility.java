/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.player;

public final class EntityPlayer$EnumChatVisibility
extends Enum {
    public static final /* enum */ EntityPlayer$EnumChatVisibility FULL;
    private static final EntityPlayer$EnumChatVisibility[] ID_LOOKUP;
    public static final /* enum */ EntityPlayer$EnumChatVisibility SYSTEM;
    private final String resourceKey;
    private static final EntityPlayer$EnumChatVisibility[] $VALUES;
    private final int chatVisibility;
    public static final /* enum */ EntityPlayer$EnumChatVisibility HIDDEN;

    static {
        int n;
        SYSTEM = new EntityPlayer$EnumChatVisibility("FULL", 0, 0, "options.chat.visibility.full");
        FULL = new EntityPlayer$EnumChatVisibility("SYSTEM", 1, 1, "options.chat.visibility.system");
        HIDDEN = new EntityPlayer$EnumChatVisibility("HIDDEN", 2, 2, "options.chat.visibility.hidden");
        EntityPlayer$EnumChatVisibility[] entityPlayer$EnumChatVisibilityArray = new EntityPlayer$EnumChatVisibility[3];
        entityPlayer$EnumChatVisibilityArray[0] = SYSTEM;
        entityPlayer$EnumChatVisibilityArray[1] = FULL;
        entityPlayer$EnumChatVisibilityArray[2] = HIDDEN;
        ID_LOOKUP = entityPlayer$EnumChatVisibilityArray;
        $VALUES = new EntityPlayer$EnumChatVisibility[EntityPlayer$EnumChatVisibility.values().length];
        EntityPlayer$EnumChatVisibility[] entityPlayer$EnumChatVisibilityArray2 = EntityPlayer$EnumChatVisibility.values();
        int n2 = entityPlayer$EnumChatVisibilityArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EntityPlayer$EnumChatVisibility a;
            EntityPlayer$EnumChatVisibility.$VALUES[a.chatVisibility] = a = entityPlayer$EnumChatVisibilityArray2[n];
            n3 = ++n;
        }
    }

    public String getResourceKey() {
        EntityPlayer$EnumChatVisibility a;
        return a.resourceKey;
    }

    public static EntityPlayer$EnumChatVisibility getEnumChatVisibility(int a) {
        return $VALUES[a % $VALUES.length];
    }

    /*
     * WARNING - void declaration
     */
    private EntityPlayer$EnumChatVisibility() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        EntityPlayer$EnumChatVisibility a2;
        EntityPlayer$EnumChatVisibility entityPlayer$EnumChatVisibility = a2;
        entityPlayer$EnumChatVisibility.chatVisibility = a;
        entityPlayer$EnumChatVisibility.resourceKey = var4_1;
    }

    public int getChatVisibility() {
        EntityPlayer$EnumChatVisibility a;
        return a.chatVisibility;
    }

    public static EntityPlayer$EnumChatVisibility valueOf(String a) {
        return Enum.valueOf(EntityPlayer$EnumChatVisibility.class, a);
    }

    public static EntityPlayer$EnumChatVisibility[] values() {
        return (EntityPlayer$EnumChatVisibility[])ID_LOOKUP.clone();
    }
}

