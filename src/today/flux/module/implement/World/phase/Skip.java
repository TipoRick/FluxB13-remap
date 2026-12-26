/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.phase;

import com.darkmagician6.eventapi.EventTarget;
import org.yaml.snakeyaml.nodes.AnchorNode;
import today.flux.event.PreUpdateEvent;
import today.flux.misc.Class1393;
import today.flux.module.SubModule;

public class Skip
extends SubModule {
    @EventTarget
    public void method449(AnchorNode a) {
        Skip a2;
        if (a.getAxisAlignedBB() != null && a.getAxisAlignedBB().minY > a2.mc.thePlayer.getEntityBoundingBox().minZ && a2.mc.thePlayer.isUser()) {
            a.setAxisAlignedBB(null);
        }
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        Skip a2;
        if (Class1393.method865() && a2.mc.thePlayer.isUser()) {
            Skip skip = a2;
            String a3 = skip.mc.thePlayer.clientBrand;
            float a4 = 1.0f;
            skip.mc.thePlayer.getEntityBoundingBox().method1912(1.0 * Math.cos(Math.toRadians((double)(a3 + 90.0f))), 0.0, 1.0 * Math.sin(Math.toRadians((double)(a3 + 90.0f))));
        }
    }

    public Skip() {
        super("Skip", "Phase");
        Skip a;
    }
}

