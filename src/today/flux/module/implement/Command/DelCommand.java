/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import java.util.Iterator;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MovementInput;
import today.flux.Flux;
import today.flux.module.Command;
import today.flux.utility.ChatUtils;

public class DelCommand
extends Command {
    /*
     * Enabled aggressive block sorting
     */
    public void method2902(String[] a) throws Error {
        DelCommand a2;
        if (a.length > 2) {
            a2.method2859();
            return;
        }
        if (a.length == 2) {
            if (a[0].equalsIgnoreCase(MovementInput.method163("g\u0005b"))) {
                Flux.fluxClient.getClass1452().method1090(a[1]);
                ChatUtils.method1044(new StringBuilder().insert(0, "Added ").append((Object)EnumChatFormatting.DARK_GREEN).append(a[1]).append((Object)EnumChatFormatting.BOLD).append(MovementInput.method163("&\u0015iA`\u0013o\u0004h\u0005u")).toString());
                return;
            }
            if (a[0].equalsIgnoreCase("del")) {
                Flux.fluxClient.getClass1452().method1088(a[1]);
                ChatUtils.method1044(new StringBuilder().insert(0, MovementInput.method163("3c\fi\u0017c\u0005&")).append((Object)EnumChatFormatting.DARK_GREEN).append(a[1]).append((Object)EnumChatFormatting.BOLD).append(" from friends").toString());
                return;
            }
            a2.method2859();
            return;
        }
        if (a.length == 1) {
            if (a[0].equalsIgnoreCase(MovementInput.method163("\ro\u0012r"))) {
                Iterator iterator;
                ChatUtils.method1044("Current friends:");
                Iterator iterator2 = iterator = Flux.fluxClient.getClass1452().getList().iterator();
                while (iterator2.hasNext()) {
                    String a3 = (String)iterator.next();
                    iterator2 = iterator;
                    ChatUtils.method1044(a3);
                }
                return;
            } else {
                Iterator iterator;
                if (!a[0].equalsIgnoreCase(MovementInput.method163("e\rc\u0000t"))) {
                    a2.method2859();
                    return;
                }
                Iterator iterator3 = iterator = Flux.fluxClient.getClass1452().getList().iterator();
                while (true) {
                    if (!iterator3.hasNext()) {
                        ChatUtils.method1044("Cleared friends");
                        return;
                    }
                    String a4 = (String)iterator.next();
                    Flux.fluxClient.getClass1452().method1088(a4);
                    iterator3 = iterator;
                }
            }
        }
        a2.method2859();
    }

    public DelCommand() {
        super(MovementInput.method163("\u0007t\bc\u000fb"), "Edit friend list", MovementInput.method163("\u0000b\u0005&]h\u0000k\u00048AzAb\u0004jA:\u000fg\fc_&\u001d&\u0002j\u0004g\u0013&\u001d&\ro\u0012r"));
        DelCommand a;
    }
}

