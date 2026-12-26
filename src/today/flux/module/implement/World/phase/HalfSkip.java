/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.phase;

import com.darkmagician6.eventapi.EventTarget;
import org.yaml.snakeyaml.nodes.AnchorNode;
import today.flux.event.PreUpdateEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class1528;
import today.flux.module.SubModule;

public class HalfSkip
extends SubModule {
    private Class1528 class1528;

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        HalfSkip a2;
        if (Class1393.method865() && a2.mc.thePlayer.isUser() && a2.class1528.method1328(200.0)) {
            HalfSkip halfSkip = a2;
            String a3 = halfSkip.mc.thePlayer.clientBrand;
            float a4 = 0.7f;
            halfSkip.mc.thePlayer.getEntityBoundingBox().method1912((double)0.7f * Math.cos(Math.toRadians((double)(a3 + 90.0f))), 0.0, (double)0.7f * Math.sin(Math.toRadians((double)(a3 + 90.0f))));
            halfSkip.class1528.method1330();
        }
    }

    @EventTarget
    public void method808(AnchorNode a) {
        HalfSkip a2;
        if (a.getAxisAlignedBB() != null && a.getAxisAlignedBB().minY > a2.mc.thePlayer.getEntityBoundingBox().minZ && a2.mc.thePlayer.isUser()) {
            a.setAxisAlignedBB(null);
        }
    }

    public HalfSkip() {
        super("HalfSkip", "Phase");
        HalfSkip a;
        HalfSkip halfSkip = a;
        halfSkip.class1528 = new Class1528();
    }
}

