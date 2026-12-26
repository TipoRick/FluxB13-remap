/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.scaffold;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import today.flux.event.Event365;
import today.flux.event.LoopEvent;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1339;
import today.flux.misc.Class1454;
import today.flux.misc.Class1528;
import today.flux.misc.Class1569;
import today.flux.module.SubModule;
import today.flux.module.implement.World.Scaffold;

public class Hypixel
extends SubModule {
    private Class1528 class1528;
    private boolean flag;
    private Class1528 class15282;
    private Class1569 class1569;

    private int method479() {
        int a;
        int a2 = 0;
        int a3 = -1;
        int n = a = 9;
        while (true) {
            Hypixel a4;
            if (n >= 36) break;
            ItemStack a5 = ((Minecraft)((Object)a4.class15282)).thePlayer.inventory.mainInventory[a];
            if (Scaffold.method699(a5) && a2 < a5.itemDamage) {
                a2 = a5.itemDamage;
                a3 = a;
            }
            n = ++a;
        }
        return a3;
    }

    private void method480(BlockPos a, EnumFacing a2, Vec3 a3) {
        Hypixel a4;
        ItemStack a5 = ((Minecraft)((Object)a4.class15282)).thePlayer.inventory.getItemStack();
        if (a5 == null) {
            return;
        }
        Hypixel hypixel = a4;
        --((Minecraft)((Object)hypixel.class15282)).thePlayer.inventory.mainInventory[((Minecraft)((Object)a4.class15282)).thePlayer.inventory.currentItem].itemDamage;
        ((Minecraft)((Object)hypixel.class15282)).playerController.onPlayerRightClick(((Minecraft)((Object)a4.class15282)).thePlayer, ((Minecraft)((Object)a4.class15282)).theWorld, a5, a, a2, a3);
    }

    public void method481() {
        Hypixel a;
        Hypixel hypixel = a;
        super.register();
        hypixel.class1528.method1330();
    }

    private int method482() {
        return Class1339.method795().stream().filter(Scaffold::method699).mapToInt(Hypixel::getItemDamage).sum();
    }

    @EventTarget
    private void onEvent787(LoopEvent a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            Hypixel a3;
            if (n >= 8) break;
            if (((Minecraft)((Object)a3.class15282)).thePlayer.inventory.mainInventory[a2] != null && ((Minecraft)((Object)a3.class15282)).thePlayer.inventory.mainInventory[a2].itemDamage <= 0) {
                ((Minecraft)((Object)a3.class15282)).thePlayer.inventory.mainInventory[a2] = null;
            }
            n = ++a2;
        }
    }

    @EventTarget(\ue680=3)
    private void onEvent1669(UpdateEvent a) {
        Hypixel a2;
        if (!a2.flag) {
            return;
        }
        a2.flag = false;
        int a3 = a2.method489();
        if (a3 == -1) {
            return;
        }
        Hypixel hypixel = a2;
        int a4 = ((Minecraft)((Object)hypixel.class15282)).thePlayer.inventory.currentItem;
        ((Minecraft)((Object)hypixel.class15282)).thePlayer.inventory.currentItem = a3;
        if (hypixel.class1569 != null && ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.getItemStack().getItem() instanceof ItemBlock && ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.getItemStack().itemDamage > 0 && a2.class1528.method1328(0.0)) {
            Hypixel hypixel2 = a2;
            hypixel2.class1528.method1330();
            Hypixel hypixel3 = a2;
            hypixel3.method480(hypixel2.class1569.blockPos, a2.class1569.enumFacing, hypixel3.class1569.vec3);
            ((Minecraft)((Object)hypixel2.class15282)).thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
            if (Scaffold.tower.getValue().booleanValue()) {
                if (((Minecraft)((Object)a2.class15282)).thePlayer.renderOffsetY != (double)(a2.class1569.blockPos.getX() + 1) && ((Minecraft)((Object)a2.class15282)).thePlayer.movementInput.jump) {
                    Hypixel hypixel4 = a2;
                    ((Minecraft)((Object)hypixel4.class15282)).thePlayer.setPosition((double)((Minecraft)((Object)a2.class15282)).thePlayer.statWriter, a2.class1569.blockPos.getX() + 2, ((Minecraft)((Object)a2.class15282)).thePlayer.limbSwingAmount);
                    ((Minecraft)((Object)hypixel4.class15282)).thePlayer.mc = (Minecraft)0.0;
                    ((Minecraft)((Object)a2.class15282)).thePlayer.flyToggleTimer = 0.0;
                    ((Minecraft)((Object)hypixel4.class15282)).thePlayer.prevPosX = 0.0;
                    ((Minecraft)((Object)hypixel4.class15282)).thePlayer.preparePlayerToSpawn();
                }
            }
        }
        ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.currentItem = a4;
    }

    private boolean method485(Block a) {
        if (a == Blocks.obsidian) {
            return true;
        }
        if (a == Blocks.tallgrass) {
            return true;
        }
        return false;
    }

    private Class1569 method486(BlockPos a) {
        int a2;
        BlockPos a3 = a;
        int n = a2 = 2;
        while (true) {
            int a4;
            if (n >= 7) break;
            int n2 = a4 = a2 == 2 ? 0 : 2;
            while (true) {
                Hypixel a5;
                MovingObjectPosition a6;
                if (n2 >= 6) break;
                BlockPos a7 = a3.offset(EnumFacing.values()[a4]);
                if (!Scaffold.list.contains(a7) && (a6 = ((Minecraft)((Object)a5.class15282)).theWorld.rayTraceBlocks(new Vec3(a3.getY(), a3.getX(), a3.getZ()).subtract(0.5, 0.5, 0.5), new Vec3(a7.getY(), a7.getX(), a7.getZ()).subtract(0.5, 0.5, 0.5))) != null) {
                    MovingObjectPosition movingObjectPosition = a6;
                    return new Class1569(a5, a7, movingObjectPosition.sideHit, movingObjectPosition.hitVec, null);
                }
                n2 = ++a4;
            }
            if (EnumFacing.values().length - 1 < a2) break;
            a3 = a.offset(EnumFacing.values()[a2++]);
            n = a2;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget(\ue680=0)
    private void onEvent2047(PreUpdateEvent a) {
        Hypixel a2;
        if (a.isFlag2()) {
            a2.flag = false;
            return;
        }
        a.method1850(89.0f);
        a2.class1569 = null;
        if (!((Minecraft)((Object)a2.class15282)).thePlayer.isUser() && a2.method492()) {
            double a3 = 0.0;
            double a4 = 0.0;
            BlockPos a5 = new BlockPos((double)(((Minecraft)((Object)a2.class15282)).thePlayer.statWriter + a3), ((Minecraft)((Object)a2.class15282)).thePlayer.renderOffsetY - 0.8, ((Minecraft)((Object)a2.class15282)).thePlayer.limbSwingAmount + a4);
            Hypixel hypixel = a2;
            if (hypixel.method485(((Minecraft)((Object)hypixel.class15282)).theWorld.getBlockState(a5).getBlock())) {
                Hypixel hypixel2 = a2;
                hypixel2.class1569 = hypixel2.method486(a5);
                if (hypixel2.class1569 != null) {
                    void a6;
                    float[] fArray = Class1454.method1092(a2.class1569.blockPos, a2.class1569.enumFacing);
                    PreUpdateEvent preUpdateEvent = a;
                    preUpdateEvent.method1852((float)a6[0]);
                    preUpdateEvent.method1850(Math.min(88.0f, (float)a6[1]));
                    a2.flag = true;
                }
            }
        }
    }

    private int method488(int a, int a2) {
        int a3;
        int n = a3 = a;
        while (n < a2) {
            Hypixel a4;
            ItemStack a5 = ((Minecraft)((Object)a4.class15282)).thePlayer.openContainer.getSlot(a3).getStack();
            if (a5 != null && a5.getItem() instanceof ItemBlock && ((ItemBlock)a5.getItem()).getBlock().canProvidePower()) {
                return a3;
            }
            n = ++a3;
        }
        return -1;
    }

    private int method489() {
        int a;
        int a2 = 0;
        int a3 = -1;
        int n = a = 0;
        while (true) {
            Hypixel a4;
            if (n >= 9) break;
            ItemStack a5 = ((Minecraft)((Object)a4.class15282)).thePlayer.inventory.mainInventory[a];
            if (Scaffold.method699(a5) && a2 < a5.itemDamage) {
                a2 = a5.itemDamage;
                a3 = a;
            }
            n = ++a;
        }
        return a3;
    }

    private void method490(int a, int a2) {
        Hypixel a3;
        ((Minecraft)((Object)a3.class15282)).playerController.windowClick(((Minecraft)((Object)a3.class15282)).thePlayer.openContainer.dragMode, a, a2, 2, ((Minecraft)((Object)a3.class15282)).thePlayer);
    }

    public Hypixel() {
        super("Hypixel", "Scaffold");
        Hypixel a;
        Hypixel hypixel = a;
        this.class1528 = new Class1528();
        Hypixel hypixel2 = a;
        hypixel.class15282 = new Class1528();
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Hypixel a2;
        if (!Scaffold.safewalk.getValue().booleanValue()) {
            return;
        }
        a.setFlag(true);
        if (!((Minecraft)((Object)a2.class15282)).thePlayer.xpCooldown || ((Minecraft)((Object)a2.class15282)).thePlayer.sprintingTicksLeft == 0 || ((Minecraft)((Object)a2.class15282)).thePlayer.movementInput.jump) {
            a.doubleValue = 0.0;
            a.doubleValue2 = 0.0;
        }
    }

    private boolean method492() {
        Hypixel a;
        Hypixel hypixel = a;
        int a2 = hypixel.method488(9, 36);
        int a3 = hypixel.method488(36, 45);
        if (a2 == -1) {
            if (a3 == -1) {
                return false;
            }
        }
        return true;
    }

    public void method493() {
        Hypixel a;
        Hypixel hypixel = a;
        super.unregister();
        if (((Minecraft)((Object)hypixel.class15282)).theWorld == null) {
            return;
        }
        ((Minecraft)((Object)a.class15282)).thePlayer.xpCooldown = true;
    }

    private static int getItemDamage(ItemStack a) {
        return a.itemDamage;
    }

    @EventTarget
    private void onEvent365(Event365 a) {
        Hypixel a2;
        if (a2.method479() == -1) {
            return;
        }
        if (a2.method482() < 2) {
            if (a2.method479() != -1 && a2.class15282.method1328(200.0)) {
                Hypixel hypixel = a2;
                hypixel.method490(hypixel.method479(), Class1339.method798());
                hypixel.class15282.method1330();
            }
        }
    }
}

