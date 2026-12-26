/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.event;

import com.google.common.collect.Maps;
import java.util.Map;

public final class HoverEvent$Action
extends Enum {
    public static final /* enum */ HoverEvent$Action SHOW_TEXT;
    private static final HoverEvent$Action[] $VALUES;
    private final String canonicalName;
    public static final /* enum */ HoverEvent$Action SHOW_ACHIEVEMENT;
    private static final Map nameMapping;
    public static final /* enum */ HoverEvent$Action SHOW_ITEM;
    private final boolean allowedInChat;
    public static final /* enum */ HoverEvent$Action SHOW_ENTITY;

    public static HoverEvent$Action[] values() {
        return (HoverEvent$Action[])$VALUES.clone();
    }

    public static HoverEvent$Action valueOf(String a) {
        return Enum.valueOf(HoverEvent$Action.class, a);
    }

    public String getCanonicalName() {
        HoverEvent$Action a;
        return a.canonicalName;
    }

    public boolean shouldAllowInChat() {
        HoverEvent$Action a;
        return a.allowedInChat;
    }

    static {
        int n;
        SHOW_ENTITY = new HoverEvent$Action("SHOW_TEXT", 0, "show_text", true);
        SHOW_ACHIEVEMENT = new HoverEvent$Action("SHOW_ACHIEVEMENT", 1, "show_achievement", true);
        SHOW_ITEM = new HoverEvent$Action("SHOW_ITEM", 2, "show_item", true);
        SHOW_TEXT = new HoverEvent$Action("SHOW_ENTITY", 3, "show_entity", true);
        HoverEvent$Action[] hoverEvent$ActionArray = new HoverEvent$Action[4];
        hoverEvent$ActionArray[0] = SHOW_ENTITY;
        hoverEvent$ActionArray[1] = SHOW_ACHIEVEMENT;
        hoverEvent$ActionArray[2] = SHOW_ITEM;
        hoverEvent$ActionArray[3] = SHOW_TEXT;
        $VALUES = hoverEvent$ActionArray;
        nameMapping = Maps.newHashMap();
        HoverEvent$Action[] hoverEvent$ActionArray2 = HoverEvent$Action.values();
        int n2 = hoverEvent$ActionArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            HoverEvent$Action a = hoverEvent$ActionArray2[n];
            nameMapping.put(a.getCanonicalName(), a);
            n3 = ++n;
        }
    }

    public static HoverEvent$Action getValueByCanonicalName(String a) {
        return (HoverEvent$Action)((Object)nameMapping.get(a));
    }

    /*
     * WARNING - void declaration
     */
    private HoverEvent$Action() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        HoverEvent$Action a2;
        HoverEvent$Action hoverEvent$Action = a2;
        hoverEvent$Action.canonicalName = a;
        hoverEvent$Action.allowedInChat = var4_1;
    }
}

