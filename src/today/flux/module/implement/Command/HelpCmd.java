/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import net.minecraft.util.EnumChatFormatting;
import today.flux.Flux;
import today.flux.module.Command;
import today.flux.utility.ChatUtils;

public class HelpCmd
extends Command {
    public HelpCmd() {
        super("help", "Show a list of commands", "");
        HelpCmd a;
    }

    public void method396(String[] a) throws Error {
        for (Command a2 : Flux.fluxClient.getClass882().getList()) {
            int a3;
            String[] a4 = new StringBuilder().insert(0, ".").append(a2.getText()).append("").toString().split("\n");
            int a5 = a4.length;
            int n = a3 = 0;
            while (n < a5) {
                String a6 = a4[a3];
                ChatUtils.method1044(new StringBuilder().insert(0, a6).append((Object)EnumChatFormatting.DARK_GREEN).append(" ").append(a2.getText2()).toString());
                n = ++a3;
            }
        }
        ChatUtils.method1044(new StringBuilder().insert(0, ".<module> <setting> <value>").append((Object)EnumChatFormatting.DARK_GREEN).append(" Edit setting of specified  ").append((Object)EnumChatFormatting.DARK_GREEN).append("module").toString());
    }
}

