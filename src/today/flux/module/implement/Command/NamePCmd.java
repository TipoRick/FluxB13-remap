/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import net.minecraft.util.EnumChatFormatting;
import today.flux.misc.Class2798;
import today.flux.module.Command;
import today.flux.module.implement.Render.NameProtect;
import today.flux.utility.ChatUtils;

public class NamePCmd
extends Command {
    public NamePCmd() {
        super("rename", "Set the display name used by NameProtect", "<name> | <player> <name>");
        NamePCmd a;
    }

    public void method134(String[] a) throws Error {
        NamePCmd a2;
        if (a.length == 1) {
            NameProtect.text = a[0].replace("&", "\u00a7").replace("_", " ");
            if (Class2798.nameProtect.isEnabled()) {
                ChatUtils.method1044(new StringBuilder().insert(0, "Display name changed to ").append((Object)EnumChatFormatting.DARK_GREEN).append(NameProtect.text).toString());
                return;
            }
            ChatUtils.method1044((Object)((Object)EnumChatFormatting.RED) + "You need to enable NameProtect to use the command");
            return;
        }
        if (a.length == 2) {
            if (Class2798.nameProtect.isEnabled()) {
                if (!NameProtect.map.containsKey(a[0])) {
                    NameProtect.map.put(a[0], a[1]);
                }
                ChatUtils.method1044(new StringBuilder().insert(0, "Display name changed to ").append((Object)EnumChatFormatting.DARK_GREEN).append(a[1]).toString());
                return;
            }
            ChatUtils.method1044((Object)((Object)EnumChatFormatting.RED) + "You need to enable NameProtect to use the command");
            return;
        }
        a2.method2859();
    }
}

