/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.server.S3APacketTabComplete;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.PacketReceiveEvent;
import today.flux.misc.Class1528;
import today.flux.module.Command;
import today.flux.utility.ChatUtils;
import today.flux.utility.Wrapper;

public class PDCmd
extends Command {
    public Class1528 class1528;

    public void method3072(String[] stringArray) throws Error {
        PDCmd a;
        PDCmd pDCmd = a;
        pDCmd.class1528.method1330();
        SafeRepresenter$RepresentEnum.method240(pDCmd);
        Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete("/"));
        ChatUtils.method1044("Finding...");
    }

    public PDCmd() {
        super("plugins", "Show installed plugins of the server", "");
        PDCmd a;
        PDCmd pDCmd = a;
        pDCmd.class1528 = new Class1528();
    }

    @EventTarget
    public void onEvent2634(PacketReceiveEvent a) {
        PDCmd a2;
        if (a.packet instanceof S3APacketTabComplete) {
            PacketReceiveEvent packetReceiveEvent;
            int a3;
            String[] a4 = ((S3APacketTabComplete)a.packet).func_149630_c();
            String a5 = "";
            int a6 = 0;
            String[] a7 = a4;
            int a8 = a4.length;
            int n = a3 = 0;
            while (n < a8) {
                String a9 = a7[a3];
                String a10 = a9.split(":")[0].substring(1);
                if (!a5.contains(a10) && a9.contains(":") && !a10.equalsIgnoreCase("minecraft") && !a10.equalsIgnoreCase("bukkit")) {
                    ++a6;
                    a5 = a5.isEmpty() ? new StringBuilder().insert(0, a5).append(a10).toString() : new StringBuilder().insert(0, a5).append("\u00a78, \u00a7f").append(a10).toString();
                }
                n = ++a3;
            }
            if (!a5.isEmpty()) {
                ChatUtils.method1044(new StringBuilder().insert(0, "Plugins (").append(a6).append("): \u00a7f").append(a5).append("\u00a78.").toString());
                packetReceiveEvent = a;
            } else {
                ChatUtils.method1044("Plugins: None Found!");
                packetReceiveEvent = a;
            }
            packetReceiveEvent.setCancelled(true);
            SafeRepresenter$RepresentEnum.method235(a2);
        }
        if (a2.class1528.method1328(20000.0)) {
            SafeRepresenter$RepresentEnum.method235(a2);
            ChatUtils.method1044("Failed to find plugins. the server may not allow tab completion?");
        }
    }
}

