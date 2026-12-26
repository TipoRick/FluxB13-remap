/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.BlockCactus;
import net.minecraft.util.AxisAlignedBB;
import org.yaml.snakeyaml.nodes.AnchorNode;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class AntiPrick
extends Module {
    public void method1387() {
        AntiPrick a;
        super.onEnable();
    }

    public void method1388() {
        AntiPrick a;
        super.onDisable();
    }

    public AntiPrick() {
        super("AntiPrick", Category.category6, false, new SubModule[0]);
        AntiPrick a;
    }

    @EventTarget
    private void method1389(AnchorNode a) {
        if (a.block instanceof BlockCactus) {
            AnchorNode anchorNode = a;
            a.axisAlignedBB = new AxisAlignedBB(a.blockPos.getY(), a.blockPos.getX(), a.blockPos.getZ(), a.blockPos.getY() + 1, a.blockPos.getX() + 1, a.blockPos.getZ() + 1);
        }
    }
}

