/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.event;

import com.google.common.collect.Maps;
import java.util.Map;

public final class ClickEvent$Action
extends Enum {
    private final boolean allowedInChat;
    public static final /* enum */ ClickEvent$Action OPEN_URL;
    public static final /* enum */ ClickEvent$Action OPEN_FILE;
    public static final /* enum */ ClickEvent$Action RUN_COMMAND;
    private static final Map nameMapping;
    private final String canonicalName;
    public static final /* enum */ ClickEvent$Action TWITCH_USER_INFO;
    private static final ClickEvent$Action[] $VALUES;
    public static final /* enum */ ClickEvent$Action SUGGEST_COMMAND;
    public static final /* enum */ ClickEvent$Action CHANGE_PAGE;

    public static ClickEvent$Action valueOf(String a) {
        return Enum.valueOf(ClickEvent$Action.class, a);
    }

    static {
        int n;
        OPEN_URL = new ClickEvent$Action("OPEN_URL", 0, "open_url", true);
        CHANGE_PAGE = new ClickEvent$Action("OPEN_FILE", 1, "open_file", false);
        OPEN_FILE = new ClickEvent$Action("RUN_COMMAND", 2, "run_command", true);
        SUGGEST_COMMAND = new ClickEvent$Action("TWITCH_USER_INFO", 3, "twitch_user_info", false);
        RUN_COMMAND = new ClickEvent$Action("SUGGEST_COMMAND", 4, "suggest_command", true);
        TWITCH_USER_INFO = new ClickEvent$Action("CHANGE_PAGE", 5, "change_page", true);
        ClickEvent$Action[] clickEvent$ActionArray = new ClickEvent$Action[6];
        clickEvent$ActionArray[0] = OPEN_URL;
        clickEvent$ActionArray[1] = CHANGE_PAGE;
        clickEvent$ActionArray[2] = OPEN_FILE;
        clickEvent$ActionArray[3] = SUGGEST_COMMAND;
        clickEvent$ActionArray[4] = RUN_COMMAND;
        clickEvent$ActionArray[5] = TWITCH_USER_INFO;
        $VALUES = clickEvent$ActionArray;
        nameMapping = Maps.newHashMap();
        ClickEvent$Action[] clickEvent$ActionArray2 = ClickEvent$Action.values();
        int n2 = clickEvent$ActionArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ClickEvent$Action a = clickEvent$ActionArray2[n];
            nameMapping.put(a.getCanonicalName(), a);
            n3 = ++n;
        }
    }

    /*
     * WARNING - void declaration
     */
    private ClickEvent$Action() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        ClickEvent$Action a2;
        ClickEvent$Action clickEvent$Action = a2;
        clickEvent$Action.canonicalName = a;
        clickEvent$Action.allowedInChat = var4_1;
    }

    public static ClickEvent$Action getValueByCanonicalName(String a) {
        return (ClickEvent$Action)((Object)nameMapping.get(a));
    }

    public static ClickEvent$Action[] values() {
        return (ClickEvent$Action[])$VALUES.clone();
    }

    public boolean shouldAllowInChat() {
        ClickEvent$Action a;
        return a.allowedInChat;
    }

    public String getCanonicalName() {
        ClickEvent$Action a;
        return a.canonicalName;
    }
}

