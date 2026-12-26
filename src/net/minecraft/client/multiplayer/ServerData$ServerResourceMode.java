/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public final class ServerData$ServerResourceMode
extends Enum {
    public static final /* enum */ ServerData$ServerResourceMode ENABLED;
    private static final ServerData$ServerResourceMode[] $VALUES;
    public static final /* enum */ ServerData$ServerResourceMode DISABLED;
    public static final /* enum */ ServerData$ServerResourceMode PROMPT;
    private final IChatComponent motd;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ServerData$ServerResourceMode() {
        void a;
        ServerData$ServerResourceMode a2;
        void var2_-1;
        void var1_-1;
        ServerData$ServerResourceMode serverData$ServerResourceMode = a2;
        serverData$ServerResourceMode.motd = new ChatComponentTranslation(new StringBuilder().insert(0, "addServer.resourcePack.").append((String)a).toString(), new Object[0]);
    }

    public IChatComponent getMotd() {
        ServerData$ServerResourceMode a;
        return a.motd;
    }

    static {
        DISABLED = new ServerData$ServerResourceMode("ENABLED", 0, "enabled");
        PROMPT = new ServerData$ServerResourceMode("DISABLED", 1, "disabled");
        ENABLED = new ServerData$ServerResourceMode("PROMPT", 2, "prompt");
        ServerData$ServerResourceMode[] serverData$ServerResourceModeArray = new ServerData$ServerResourceMode[3];
        serverData$ServerResourceModeArray[0] = DISABLED;
        serverData$ServerResourceModeArray[1] = PROMPT;
        serverData$ServerResourceModeArray[2] = ENABLED;
        $VALUES = serverData$ServerResourceModeArray;
    }

    public static ServerData$ServerResourceMode valueOf(String a) {
        return Enum.valueOf(ServerData$ServerResourceMode.class, a);
    }

    public static ServerData$ServerResourceMode[] values() {
        return (ServerData$ServerResourceMode[])$VALUES.clone();
    }
}

