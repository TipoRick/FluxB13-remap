/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldSettings$GameType;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class1419;
import today.flux.misc.Class1528;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.ModeValue;
import today.flux.utility.Wrapper;

public class NoFall
extends Module {
    private boolean flag;
    private Class1528 class1528;
    public static ModeValue mode;
    public static BooleanValue mlgwaterbucket;
    private Class1528 class15282;

    @EventTarget
    public void onEvent137(MoveEvent a) {
        block2: {
            block4: {
                NoFall a2;
                block3: {
                    if (!mlgwaterbucket.getValue().booleanValue()) break block2;
                    if (!(a2.mc.thePlayer.experienceLevel > 4.0f) || !(Class1393.method863() < 10.0)) break block3;
                    if (a2.method2935() != -1 && a2.method2933()) break block4;
                }
                if (!a2.flag) break block2;
            }
            a.setDoubleValue(0.0);
            a.setDoubleValue2(0.0);
        }
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        block9: {
            block11: {
                NoFall a2;
                block10: {
                    if (mode.getValue().equals("Normal")) {
                        if (a2.mc.thePlayer.experienceLevel > 2.0f || Class1419.method934() > 2.0) {
                            a.flag = true;
                        }
                    } else if (mode.getValue().equals("Setback") && a2.mc.thePlayer.experienceLevel > 5.0f) {
                        a.doubleValue3 += 0.2;
                    }
                    if (!mlgwaterbucket.getValue().booleanValue()) break block9;
                    if (!(a2.mc.thePlayer.experienceLevel > 4.0f) || !(Class1393.method863() < 10.0)) break block10;
                    if (a2.method2935() != -1 && a2.method2933()) break block11;
                }
                if (!a2.flag) break block9;
            }
            if (!a.isFlag2()) {
                a.method1850(90.0f);
            }
        }
    }

    private void method2931(int a) {
        NoFall a2;
        a2.mc.thePlayer.inventory.currentItem = a;
        a2.mc.thePlayer.sendQueue.getNetworkManager().sendPacket(new C09PacketHeldItemChange(a));
    }

    public NoFall() {
        super("NoFall", Category.category3, mode);
        NoFall a;
        NoFall noFall = a;
        this.class1528 = new Class1528();
        NoFall noFall2 = a;
        noFall.class15282 = new Class1528();
    }

    private void method2932(BlockPos a, EnumFacing a2) {
        NoFall a3;
        NoFall noFall = a3;
        ItemStack a4 = noFall.mc.thePlayer.inventory.getItemStack();
        noFall.mc.playerController.onPlayerRightClick(a3.mc.thePlayer, a3.mc.theWorld, a3.mc.thePlayer.inventory.getItemStack(), a, a2, new Vec3((double)a.getY() + 0.5, (double)a.getX() + 1.0, (double)a.getZ() + 0.5));
        if (a4 != null) {
            a3.mc.playerController.sendUseItem(a3.mc.thePlayer, a3.mc.theWorld, a4);
            a3.mc.entityRenderer.itemRenderer.<clinit>();
        }
    }

    static {
        String[] stringArray = new String[1];
        stringArray[0] = "Setback";
        mode = new ModeValue("NoFall", "Mode", "Normal", stringArray);
        mlgwaterbucket = new BooleanValue("NoFall", "MLGWaterBucket", false);
    }

    private boolean method2933() {
        double a;
        NoFall a2;
        if (a2.mc.playerController.getCurrentGameType() == WorldSettings$GameType.SURVIVAL || a2.mc.playerController.getCurrentGameType() == WorldSettings$GameType.SPECTATOR || a2.mc.thePlayer.prevRenderArmPitch.disableDamage || a2.mc.thePlayer.prevRenderArmPitch.isFlying) {
            return false;
        }
        if (Class2798.fly.isEnabled()) {
            return false;
        }
        double d = a = Wrapper.mc.thePlayer.renderOffsetY;
        while (d > 0.0) {
            Block a3 = Class1393.method867(new BlockPos((double)Wrapper.mc.thePlayer.statWriter, a, Wrapper.mc.thePlayer.limbSwingAmount));
            if (a3.getMaterial() == Material.coral) {
                return false;
            }
            if (a3.getMaterial() != Material.clay) {
                return true;
            }
            if (a < 0.0) break;
            d = a - 1.0;
        }
        return true;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        block3: {
            NoFall noFall;
            BlockPos a2;
            NoFall a3;
            block6: {
                block5: {
                    block4: {
                        if (!mlgwaterbucket.getValue().booleanValue()) break block3;
                        if (!Class1393.method869() || a3.mc.thePlayer.inventory.getItemStack() == null || !(a3.mc.thePlayer.inventory.getItemStack().getItem() instanceof ItemBucket) || a3.class1528.method1328(1000.0) || !a3.flag) break block4;
                        if (((ItemBucket)a3.mc.thePlayer.inventory.getItemStack().getItem()).getIsFull().getMaterial() != Material.clay) break block5;
                        a2 = new BlockPos((double)a3.mc.thePlayer.statWriter, a3.mc.thePlayer.renderOffsetY - 1.0, a3.mc.thePlayer.limbSwingAmount);
                        NoFall noFall2 = a3;
                        noFall = noFall2;
                        noFall2.method2932(a2, EnumFacing.DOWN);
                        noFall2.flag = false;
                        break block6;
                    }
                    if (a3.class15282.method1328(1500.0) && a3.flag) {
                        a3.flag = false;
                    }
                }
                noFall = a3;
            }
            if (noFall.mc.thePlayer.experienceLevel > 4.0f && Class1393.method863() < 10.0) {
                if (a3.method2935() != -1 && a3.method2933() && Class1393.method863() < 3.0 && a3.class1528.method1328(500.0)) {
                    NoFall noFall3 = a3;
                    noFall3.class1528.method1330();
                    noFall3.method2931(noFall3.method2935());
                    a2 = new BlockPos((double)a3.mc.thePlayer.statWriter, a3.mc.thePlayer.renderOffsetY - Class1393.method863() - 1.0, a3.mc.thePlayer.limbSwingAmount);
                    noFall3.method2932(a2, EnumFacing.DOWN);
                    noFall3.flag = true;
                    noFall3.class15282.method1330();
                }
            }
        }
    }

    private int method2935() {
        int a;
        int n = a = 0;
        while (true) {
            NoFall a2;
            if (n >= 8) break;
            if (a2.mc.thePlayer.inventory.mainInventory[a] != null && a2.mc.thePlayer.inventory.mainInventory[a].getItem().getUnlocalizedName().contains("bucketWater")) {
                return a;
            }
            n = ++a;
        }
        return -1;
    }
}

