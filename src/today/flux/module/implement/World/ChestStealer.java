/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import today.flux.event.Event365;
import today.flux.event.PreUpdateEvent;
import today.flux.event.RespawnEvent;
import today.flux.event.UpdateEvent;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1339;
import today.flux.misc.Class1393;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.utility.Wrapper;

public class ChestStealer
extends Module {
    private boolean flag;
    private boolean flag2;
    private Class1528 class1528;
    public static BooleanValue autoDisable;
    private boolean flag3;
    private int intValue;
    public final List list;
    public static BooleanValue fastPick;
    public static BooleanValue autoOpen;
    private boolean flag4;
    private final Class1528 class15282;
    private BlockPos blockPos;
    private boolean flag5;

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        if (a.isFlag2()) {
            a3.blockPos = null;
            return;
        }
        if (autoOpen.getValue().booleanValue()) {
            int a2;
            ChestStealer a3;
            if ((Wrapper.mc.currentScreen instanceof GuiContainer || a3.flag4) && a3.blockPos != null) {
                ChestStealer chestStealer = a3;
                chestStealer.flag4 = false;
                ChestStealer chestStealer2 = a3;
                chestStealer.list.add(chestStealer2.blockPos);
                if (chestStealer.method498(chestStealer2.blockPos) != null) {
                    ChestStealer chestStealer3 = a3;
                    a3.list.add(chestStealer3.method498(chestStealer3.blockPos));
                }
            }
            if (Wrapper.mc.currentScreen instanceof GuiContainer || a3.flag2 || !a3.class15282.method1328(500.0) || Class1339.method796()) {
                return;
            }
            a3.class15282.method1330();
            int a4 = 5;
            int n = a2 = 5;
            while (n >= -a4) {
                int n2 = -a4;
                while (n2 <= a4) {
                    int a5;
                    int n3 = -a4;
                    while (n3 <= a4) {
                        int a6;
                        BlockPos a7 = new BlockPos((double)(Wrapper.mc.thePlayer.statWriter - 0.5 + (double)a5), Wrapper.mc.thePlayer.renderOffsetY - 0.5 + (double)a2, Wrapper.mc.thePlayer.limbSwingAmount - 0.5 + (double)a6);
                        Block a8 = Wrapper.mc.theWorld.getBlockState(a7).getBlock();
                        if (!a3.list.contains(a7) && a3.method500(a7) != null && Wrapper.mc.thePlayer.getDistance((double)(Wrapper.mc.thePlayer.statWriter + (double)a5), Wrapper.mc.thePlayer.renderOffsetY + (double)a2, Wrapper.mc.thePlayer.limbSwingAmount + (double)a6) < (double)Wrapper.mc.playerController.getBlockReachDistance() && a8 instanceof BlockChest) {
                            void a9;
                            BlockPos blockPos = a7;
                            ChestStealer chestStealer = a3;
                            chestStealer.flag2 = true;
                            float[] fArray = Class1393.method861(blockPos.getY(), a7.getX(), a7.getZ());
                            PreUpdateEvent preUpdateEvent = a;
                            preUpdateEvent.method1852((float)a9[0]);
                            preUpdateEvent.method1850(fArray[1]);
                            chestStealer.blockPos = blockPos;
                            return;
                        }
                        n3 = ++a6;
                    }
                    n2 = ++a5;
                }
                n = --a2;
            }
        }
    }

    private BlockPos method498(BlockPos a) {
        ChestStealer a2;
        if (a2.intValue.theWorld.getBlockState(a.add(0, 0, 1)).getBlock().getMaterial() == a2.intValue.theWorld.getBlockState(a).getBlock().getMaterial()) {
            return a.add(0, 0, 1);
        }
        if (a2.intValue.theWorld.getBlockState(a.add(1, 0, 0)).getBlock().getMaterial() == a2.intValue.theWorld.getBlockState(a).getBlock().getMaterial()) {
            return a.add(1, 0, 0);
        }
        if (a2.intValue.theWorld.getBlockState(a.add(-1, 0, 0)).getBlock().getMaterial() == a2.intValue.theWorld.getBlockState(a).getBlock().getMaterial()) {
            return a.add(-1, 0, 0);
        }
        if (a2.intValue.theWorld.getBlockState(a.add(0, 0, -1)).getBlock().getMaterial() == a2.intValue.theWorld.getBlockState(a).getBlock().getMaterial()) {
            return a.add(0, 0, -1);
        }
        return null;
    }

    public ChestStealer() {
        super("ChestStealer", Category.category6, false, new SubModule[0]);
        ChestStealer a;
        ChestStealer chestStealer = a;
        ChestStealer chestStealer2 = a;
        chestStealer2.class1528 = new Class1528();
        ChestStealer chestStealer3 = a;
        chestStealer2.list = new CopyOnWriteArrayList();
        ChestStealer chestStealer4 = a;
        chestStealer3.class15282 = new Class1528();
        chestStealer.flag2 = false;
        chestStealer.flag5 = true;
    }

    static {
        fastPick = new BooleanValue("ChestStealer", "Fast Pick", true);
        autoOpen = new BooleanValue("ChestStealer", "Auto Open", false);
        autoDisable = new BooleanValue("ChestStealer", "Auto Disable", false);
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        ChestStealer a2;
        if (autoOpen.getValue().booleanValue() && a2.blockPos != null && !(Wrapper.mc.currentScreen instanceof GuiContainer) && !a2.flag && a2.flag2) {
            ChestStealer chestStealer = a2;
            EnumFacing a3 = chestStealer.method500(chestStealer.blockPos);
            if (a3 != null) {
                Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
                Wrapper.mc.playerController.onPlayerRightClick(Wrapper.mc.thePlayer, Wrapper.mc.theWorld, Wrapper.mc.thePlayer.getItemInUse(), a2.blockPos, a3, new Vec3(a2.blockPos.getY(), a2.blockPos.getX(), a2.blockPos.getZ()));
                a2.flag2 = false;
            }
        }
    }

    private EnumFacing method500(BlockPos a) {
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

    public void method501() {
        ChestStealer a;
        super.onEnable();
        a.flag = false;
        a.flag5 = true;
        a.class15282.method1330();
    }

    private int method502() {
        int a;
        GuiChest a2 = (GuiChest)Wrapper.mc.currentScreen;
        int n = a = 0;
        while (n < a2.getLowerChestInventory().getInventoryStackLimit()) {
            if (a2.getLowerChestInventory().getStackInSlot(a) != null) {
                return a;
            }
            n = ++a;
        }
        return -1;
    }

    public void method503() {
        ChestStealer a;
        if (a.flag) {
            a.intValue.thePlayer.closeScreen();
            a.flag = false;
        }
        if (Wrapper.mc.theWorld != null) {
            a.list.clear();
        }
        super.onDisable();
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        if (autoDisable.getValue().booleanValue()) {
            ChestStealer a2;
            a2.setEnabled(false);
            NotificationManager.method2308(new StringBuilder().insert(0, a2.getName()).append((Object)EnumChatFormatting.RED).append(" Disabled ").append((Object)EnumChatFormatting.BOLD).append(" (Auto)").toString());
        }
    }

    @EventTarget
    private void onEvent365(Event365 a) {
        ChestStealer a2;
        a2.flag = a2.intValue.currentScreen instanceof GuiChest;
        if (Wrapper.mc.theWorld == null || !a2.flag) {
            ChestStealer chestStealer = a2;
            chestStealer.flag3 = true;
            chestStealer.intValue = 0;
            a2.flag5 = true;
            return;
        }
        if (Class1339.method796()) {
            ChestStealer chestStealer = a2;
            ChestStealer chestStealer2 = a2;
            a2.intValue.thePlayer.closeScreen();
            chestStealer2.flag = false;
            chestStealer2.flag4 = true;
            chestStealer.flag5 = true;
            chestStealer.intValue = 0;
            return;
        }
        if (a2.intValue > 6) {
            a2.intValue = 0;
            a2.flag5 = !a2.flag5;
        }
        int a3 = a2.flag3 ? 100 : (a2.flag5 ? 30 : 80);
        if (!fastPick.getValue().booleanValue()) {
            a3 += 50;
        }
        if (a2.class1528.method1328(a3)) {
            ChestStealer chestStealer;
            a2.flag3 = false;
            int a4 = a2.method502();
            if (a4 != -1) {
                ChestStealer chestStealer3 = a2;
                a2.intValue.playerController.windowClick(a2.intValue.thePlayer.inventoryContainer.dragMode, a4, 0, 1, a2.intValue.thePlayer);
                chestStealer = chestStealer3;
                ++chestStealer3.intValue;
            } else {
                chestStealer = a2;
                ChestStealer chestStealer4 = a2;
                ChestStealer chestStealer5 = a2;
                a2.intValue.thePlayer.closeScreen();
                chestStealer5.flag = false;
                chestStealer5.flag4 = true;
                chestStealer4.flag5 = true;
                chestStealer4.intValue = 0;
            }
            chestStealer.class1528.method1330();
        }
    }
}

