/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package today.flux.module.implement.Command;

import java.util.Iterator;
import net.minecraft.util.EnumChatFormatting;
import org.lwjgl.input.Keyboard;
import today.flux.Flux;
import today.flux.module.Command;
import today.flux.module.Module;
import today.flux.utility.ChatUtils;

public class BindCmd
extends Command {
    public void method247(String[] a) throws Error {
        BindCmd a2;
        if (a.length < 1) {
            a2.method2859();
            return;
        }
        if (a[0].equalsIgnoreCase("clear")) {
            Iterator iterator;
            Iterator iterator2 = iterator = Flux.fluxClient.getClass2798().getList().iterator();
            while (iterator2.hasNext()) {
                Module a3 = (Module)iterator.next();
                iterator2 = iterator;
                a3.setKey(0);
            }
            Flux.fluxClient.getAltStorage().method2763();
            ChatUtils.method1044("Cleared all binds.");
            return;
        }
        if (a.length < 2) {
            a2.method2859();
            return;
        }
        Module a4 = Flux.fluxClient.getClass2798().method3176(a[0]);
        if (a4 != null) {
            int a5 = Keyboard.getKeyIndex((String)a[1].toUpperCase());
            if (a5 != -1) {
                a4.setKey(a5);
                Flux.fluxClient.getAltStorage().method2763();
                ChatUtils.method1044((Object)((Object)EnumChatFormatting.DARK_GREEN) + a4.getName() + (Object)((Object)EnumChatFormatting.BOLD) + " was bound to " + (Object)((Object)EnumChatFormatting.DARK_GREEN) + Keyboard.getKeyName((int)a4.getKey()) + (Object)((Object)EnumChatFormatting.BOLD) + " Key.");
                return;
            }
            ChatUtils.method1044(new StringBuilder().insert(0, "Invalid key code (").append(a[1]).append(")").toString());
            return;
        }
        ChatUtils.method1044(new StringBuilder().insert(0, "Invalid module name (").append(a[0]).append(")").toString());
    }

    public BindCmd() {
        super("bind", "Bind a module to a key", "<module> <key> | clear");
        BindCmd a;
    }
}

