/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDragonEgg;
import net.minecraft.block.BlockOre;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;
import today.flux.utility.Wrapper;

public class BreakAura
extends Module {
    public static BooleanValue enderstone;
    public static BooleanValue chest;
    public static BooleanValue dragonegg;
    public static BooleanValue ore;
    public static BooleanValue bed;
    private BlockPos blockPos;
    public static FloatValue range;

    /*
     * WARNING - void declaration
     */
    @EventTarget(\ue680=3)
    private void onEvent2047(PreUpdateEvent a) {
        float a2;
        float a3;
        if (a.isFlag2()) {
            a5.blockPos = null;
            return;
        }
        a5.blockPos = null;
        if (KillAura.entityLivingBase != null) {
            return;
        }
        float f = a3 = (a2 = range.getFloatValue().floatValue());
        while (f >= -a2) {
            float f2 = -a2;
            while (f2 <= a2) {
                float a4;
                float f3 = -a2;
                while (f3 <= a2) {
                    BreakAura a5;
                    float a6;
                    BlockPos a7 = new BlockPos((double)(Wrapper.mc.thePlayer.statWriter - 0.5 + (double)a4), Wrapper.mc.thePlayer.renderOffsetY - 0.5 + (double)a3, Wrapper.mc.thePlayer.limbSwingAmount - 0.5 + (double)a6);
                    Block a8 = Wrapper.mc.theWorld.getBlockState(a7).getBlock();
                    if (a5.method772(a7) != null && Wrapper.mc.thePlayer.getDistance((double)(Wrapper.mc.thePlayer.statWriter + (double)a4), Wrapper.mc.thePlayer.renderOffsetY + (double)a3, Wrapper.mc.thePlayer.limbSwingAmount + (double)a6) < (double)Wrapper.mc.playerController.getBlockReachDistance() && a5.method773(a8)) {
                        void a9;
                        float[] fArray = Class1393.method861(a7.getY(), a7.getX(), a7.getZ());
                        PreUpdateEvent preUpdateEvent = a;
                        preUpdateEvent.method1852((float)a9[0]);
                        preUpdateEvent.method1850(fArray[1]);
                        a5.blockPos = a7;
                        return;
                    }
                    f3 = a6 + 1.0f;
                }
                f2 = a4 + 1.0f;
            }
            f = a3 - 1.0f;
        }
    }

    private EnumFacing method772(BlockPos a) {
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

    private boolean method773(Block a) {
        if (Block.getIdFromBlock(a) == 121 && enderstone.getValue().booleanValue()) {
            return true;
        }
        if (Block.getIdFromBlock(a) == 26 && bed.getValue().booleanValue()) {
            return true;
        }
        if (a instanceof BlockDragonEgg && dragonegg.getValue().booleanValue()) {
            return true;
        }
        if (a instanceof BlockOre && ore.getValue().booleanValue()) {
            return true;
        }
        if (a instanceof BlockChest && chest.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public BreakAura() {
        super("BreakAura", Category.category6, false, new SubModule[0]);
        BreakAura a;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        BreakAura a2;
        if (a2.blockPos != null && !(Wrapper.mc.currentScreen instanceof GuiContainer)) {
            BreakAura breakAura = a2;
            EnumFacing a3 = breakAura.method772(breakAura.blockPos);
            if (a3 != null) {
                if (a2.mc.playerController.getBlockHitDelay() > 1) {
                    a2.mc.playerController.setBlockHitDelay(1);
                }
                BreakAura breakAura2 = a2;
                breakAura2.mc.thePlayer.closeScreenAndDropStack();
                breakAura2.mc.playerController.clickBlock(a2.blockPos, a3);
            }
        }
    }

    static {
        range = new FloatValue("BreakAura", "Range", 4.0f, 1.0f, 6.0f, 1.0f);
        enderstone = new BooleanValue("BreakAura", "EnderStone", false);
        bed = new BooleanValue("BreakAura", "Bed", false);
        dragonegg = new BooleanValue("BreakAura", "DragonEgg", false);
        chest = new BooleanValue("BreakAura", "Chest", false);
        ore = new BooleanValue("BreakAura", "Ore", false);
    }
}

