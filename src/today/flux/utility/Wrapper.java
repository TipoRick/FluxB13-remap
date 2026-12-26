/*
 * Decompiled with CFR 0.152.
 */
package today.flux.utility;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.Timer;

public class Wrapper {
    public static Timer timer;
    public static Minecraft mc;

    public static WorldClient method2414() {
        return Wrapper.mc.theWorld;
    }

    public Wrapper() {
        Wrapper a;
    }

    static {
        mc = Minecraft.getMinecraft();
        timer = Minecraft.getMinecraft().getTimer();
    }

    public static EntityPlayerSP method2415() {
        return Wrapper.mc.thePlayer;
    }
}

