/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import net.minecraft.network.play.client.C01PacketChatMessage;
import today.flux.module.Command;

public class Say
extends Command {
    public void method321(String[] a) throws Error {
        Say a2;
        if (a.length >= 1) {
            int n;
            String a3 = "";
            String[] stringArray = a;
            int n2 = a.length;
            int n3 = n = 0;
            while (n3 < n2) {
                String a4 = stringArray[n];
                a3 = new StringBuilder().insert(0, a3).append(a4).append(" ").toString();
                n3 = ++n;
            }
            a2.mc.thePlayer.sendQueue.addToSendQueue(new C01PacketChatMessage(a3));
            return;
        }
        a2.method2859();
    }

    public Say() {
        super("say", "Say a message", "<message>");
        Say a;
    }
}

