/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.yaml.snakeyaml.events.ImplicitTuple;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.utility.Wrapper;

public class Class1314
extends Module {
    public Class1528 class1528;

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        int a2;
        Class1314 a3;
        if (a3.mc.theWorld == null) {
            return;
        }
        int a4 = 6;
        int n = a2 = 6;
        while (n >= -a4) {
            int n2 = -a4;
            while (n2 <= a4) {
                int a5;
                int n3 = -a4;
                while (n3 <= a4) {
                    int a6;
                    BlockPos a7 = new BlockPos((double)(Wrapper.mc.thePlayer.statWriter - 0.5 + (double)a5), Wrapper.mc.thePlayer.renderOffsetY - 0.5 + (double)a2, Wrapper.mc.thePlayer.limbSwingAmount - 0.5 + (double)a6);
                    Block a8 = Wrapper.mc.theWorld.getBlockState(a7).getBlock();
                    if (a3.method759(a7) != null && !(a8 instanceof BlockAir)) {
                        Class1314 class1314 = a3;
                        class1314.method758(a7, class1314.method759(a7));
                    }
                    n3 = ++a6;
                }
                n2 = ++a5;
            }
            n = --a2;
        }
    }

    private void method758(BlockPos a, EnumFacing a2) {
        Class1314 a3;
        Class1314 class1314 = a3;
        class1314.mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.DROP_ALL_ITEMS, a, a2));
        class1314.mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.START_DESTROY_BLOCK, a, a2));
    }

    private EnumFacing method759(BlockPos a) {
        EnumFacing a2 = null;
        if (!Wrapper.mc.theWorld.getBlockState(a.add(0, 1, 0)).getBlock().getEnableStats()) {
            a2 = EnumFacing.DOWN;
            return a2;
        }
        if (!Wrapper.mc.theWorld.getBlockState(a.add(0, -1, 0)).getBlock().getEnableStats()) {
            a2 = EnumFacing.SOUTH;
            return a2;
        }
        if (!Wrapper.mc.theWorld.getBlockState(a.add(1, 0, 0)).getBlock().getEnableStats()) {
            a2 = EnumFacing.EAST;
            return a2;
        }
        if (!Wrapper.mc.theWorld.getBlockState(a.add(-1, 0, 0)).getBlock().getEnableStats()) {
            a2 = EnumFacing.UP;
            return a2;
        }
        if (!Wrapper.mc.theWorld.getBlockState(a.add(0, 0, 1)).getBlock().getEnableStats()) {
            a2 = EnumFacing.NORTH;
            return a2;
        }
        if (!Wrapper.mc.theWorld.getBlockState(a.add(0, 0, 1)).getBlock().getEnableStats()) {
            a2 = EnumFacing.WEST;
        }
        return a2;
    }

    public Class1314() {
        super(ImplicitTuple.method711("ksNcW"), Category.category6, false, new SubModule[0]);
        Class1314 a;
        Class1314 class1314 = a;
        class1314.class1528 = new Class1528();
    }
}

