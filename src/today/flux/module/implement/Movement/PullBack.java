/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class PullBack
extends Module {
    public void method3079() {
        PullBack a;
        if (a.mc.thePlayer != null && a.mc.theWorld != null) {
            a.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)a.mc.thePlayer.statWriter, a.mc.thePlayer.renderOffsetY + 1.0, a.mc.thePlayer.limbSwingAmount, false));
        }
        a.setEnabled(false);
    }

    public PullBack() {
        super("PullBack", Category.category3, false, new SubModule[0]);
        PullBack a;
    }
}

