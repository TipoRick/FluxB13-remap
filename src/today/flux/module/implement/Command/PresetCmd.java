/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import net.minecraft.util.EnumChatFormatting;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingValue;
import today.flux.Flux;
import today.flux.misc.Class1576;
import today.flux.module.Command;
import today.flux.utility.ChatUtils;

public class PresetCmd
extends Command {
    private void method2396() {
        StringBuilder a = new StringBuilder();
        Emitter$ExpectBlockMappingValue.method1416().forEach(arg_0 -> PresetCmd.method2397(a, arg_0));
        StringBuilder stringBuilder = a;
        stringBuilder.delete(a.length() - 4, stringBuilder.length());
        ChatUtils.method1044((Object)((Object)EnumChatFormatting.DARK_GREEN) + "Available Presets:\n" + a.toString());
    }

    /*
     * WARNING - void declaration
     */
    private static void method2397(StringBuilder stringBuilder, Class1576 class1576) {
        void a;
        StringBuilder a2;
        a2.append(a.getText() + (Object)((Object)EnumChatFormatting.RESET) + ", " + (Object)((Object)EnumChatFormatting.DARK_RED));
    }

    /*
     * Unable to fully structure code
     */
    public void method2398(String[] a) throws Error {
        block16: {
            if (a.length < 1) {
                a.method2859();
                return;
            }
            if (a[0].equalsIgnoreCase("list")) {
                a.method2396();
                return;
            }
            if (a[0].equalsIgnoreCase("load")) {
                if (a.length < 2) {
                    a.method2859();
                    return;
                }
                a = a[1];
                if (!Emitter$ExpectBlockMappingValue.method1411(a)) {
                    v0 = new StringBuilder();
                    ChatUtils.method1044(v0.append((Object)EnumChatFormatting.RED).append("That preset doesn't exist.").toString());
                    a.method2396();
                    return;
                }
                v0 = new StringBuilder();
                ChatUtils.method1044(v0.insert(0, "Loaded preset ").append((Object)EnumChatFormatting.DARK_GRAY).append(Emitter$ExpectBlockMappingValue.method1421(a).getText()).toString());
                return;
            }
            if (!a[0].equalsIgnoreCase("add")) break block16;
            if (a.length < 2) {
                a.method2859();
                return;
            }
            a = a[1];
            if (a.length <= 2) ** GOTO lbl-1000
            if (a[2].equalsIgnoreCase("true")) {
                v1 = true;
            } else lbl-1000:
            // 2 sources

            {
                v1 = false;
            }
            a = v1;
            if (a.length <= 3) ** GOTO lbl-1000
            if (a[3].equalsIgnoreCase("true")) {
                v2 = true;
            } else lbl-1000:
            // 2 sources

            {
                v2 = false;
            }
            a = v2;
            if (a.length <= 4) ** GOTO lbl-1000
            if (a[4].equalsIgnoreCase("true")) {
                v3 = true;
            } else lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
            a = v3;
            if (Emitter$ExpectBlockMappingValue.method1421(a) != null) {
                ChatUtils.method1044((Object)EnumChatFormatting.RED + "That preset already exists.");
                return;
            }
            Emitter$ExpectBlockMappingValue.method1420(a, a, a, a);
            Flux.fluxClient.getAltStorage().method2762();
            ChatUtils.method1044((Object)EnumChatFormatting.BLUE + "Created preset " + (Object)EnumChatFormatting.DARK_GRAY + a);
            return;
        }
        if (a[0].equalsIgnoreCase("delete")) {
            if (a.length < 2) {
                a.method2859();
                return;
            }
            a = a[1];
            if (Emitter$ExpectBlockMappingValue.method1419(a)) {
                ChatUtils.method1044("Deleted preset");
                return;
            }
            ChatUtils.method1044((Object)EnumChatFormatting.RED + "That preset doesn't exist.");
            a.method2396();
            return;
        }
        a.method2859();
    }

    public PresetCmd() {
        PresetCmd a;
        String[] stringArray = new String[4];
        stringArray[0] = "list";
        stringArray[1] = "load <name>";
        stringArray[2] = "add <name> [mods(true/false)] [settings(true/false)] [binds(true/false)]";
        stringArray[3] = "delete <name>";
        super("preset", "Manage presets", stringArray);
    }
}

