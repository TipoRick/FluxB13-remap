/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.scaffold;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import today.flux.event.Event365;
import today.flux.event.LoopEvent;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1185;
import today.flux.misc.Class1339;
import today.flux.misc.Class1454;
import today.flux.misc.Class1528;
import today.flux.module.SubModule;
import today.flux.module.implement.World.Scaffold;

public class Normal
extends SubModule {
    private Class1528 class1528;
    private boolean flag;
    private Class1528 class15282;
    private Class1185 class1185 = null;

    private int method891() {
        int a;
        int a2 = 0;
        int a3 = -1;
        int n = a = 9;
        while (true) {
            Normal a4;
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

    private boolean method892() {
        Normal a;
        Normal normal = a;
        int a2 = normal.method901(9, 36);
        int a3 = normal.method901(36, 45);
        if (a2 == -1) {
            if (a3 == -1) {
                return false;
            }
        }
        return true;
    }

    private void method893(BlockPos a, EnumFacing a2) {
        Normal a3;
        ItemStack a4 = ((Minecraft)((Object)a3.class15282)).thePlayer.inventory.getItemStack();
        if (a4 == null) {
            return;
        }
        Normal normal = a3;
        --((Minecraft)((Object)normal.class15282)).thePlayer.inventory.mainInventory[((Minecraft)((Object)a3.class15282)).thePlayer.inventory.currentItem].itemDamage;
        ((Minecraft)((Object)normal.class15282)).playerController.onPlayerRightClick(((Minecraft)((Object)a3.class15282)).thePlayer, ((Minecraft)((Object)a3.class15282)).theWorld, a4, a, a2, new Vec3(a.getY(), a.getX(), a.getZ()));
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget(\ue680=0)
    private void onEvent2047(PreUpdateEvent a) {
        Normal a2;
        if (a.isFlag2()) {
            a2.flag = false;
            return;
        }
        a2.class1185 = null;
        if (!((Minecraft)((Object)a2.class15282)).thePlayer.isUser() && a2.method892()) {
            BlockPos a3;
            Normal normal;
            if (((Minecraft)((Object)a2.class15282)).thePlayer.xpCooldown) {
                Normal normal2 = a2;
                normal = normal2;
                double a4 = Math.cos(Math.toRadians((double)(((Minecraft)((Object)normal2.class15282)).thePlayer.clientBrand + 90.0f)));
                double a5 = Math.sin(Math.toRadians((double)(((Minecraft)((Object)normal2.class15282)).thePlayer.clientBrand + 90.0f)));
                double a6 = (double)((Minecraft)((Object)normal2.class15282)).thePlayer.movementInput.moveStrafe * 0.4 * a4;
                double a7 = a6 + (double)((Minecraft)((Object)a2.class15282)).thePlayer.movementInput.moveForward * 0.4 * a5;
                a6 = (double)((Minecraft)((Object)normal2.class15282)).thePlayer.movementInput.moveStrafe * 0.4 * a5;
                double a8 = a6 - (double)((Minecraft)((Object)a2.class15282)).thePlayer.movementInput.moveForward * 0.4 * a4;
                reference var13_8 = ((Minecraft)((Object)normal2.class15282)).thePlayer.statWriter + a7;
                double a10 = ((Minecraft)((Object)normal2.class15282)).thePlayer.renderOffsetY - 1.0;
                double a11 = ((Minecraft)((Object)normal2.class15282)).thePlayer.limbSwingAmount + a8;
                BlockPos a9 = new BlockPos((double)var13_8, a10, a11);
            } else {
                a3 = new BlockPos(((Minecraft)((Object)a2.class15282)).getRenderViewEntity().lastTickPosX, ((Minecraft)((Object)a2.class15282)).getRenderViewEntity().getEntityBoundingBox().minZ - 1.0, ((Minecraft)((Object)a2.class15282)).getRenderViewEntity().posZ);
                normal = a2;
            }
            if (((Minecraft)((Object)normal.class15282)).theWorld.getBlockState(a3).getBlock() == Blocks.obsidian) {
                void a10;
                Normal normal3 = a2;
                normal3.class1185 = normal3.method896(a3);
                float[] a4 = Class1454.method1092(normal3.class1185.blockPos, a2.class1185.enumFacing);
                PreUpdateEvent preUpdateEvent = a;
                preUpdateEvent.method1852((float)a10[0]);
                preUpdateEvent.method1850(a4[1]);
                normal3.flag = 1;
            }
        }
    }

    @EventTarget
    private void onEvent365(Event365 a) {
        Normal a2;
        if (a2.method891() == -1) {
            return;
        }
        if (a2.method897() < 2) {
            if (a2.method891() != -1 && a2.class15282.method1328(200.0)) {
                Normal normal = a2;
                normal.method899(normal.method891(), Class1339.method798());
                normal.class15282.method1330();
            }
        }
    }

    private Class1185 method896(BlockPos a) {
        Normal a2;
        BlockPos a3 = a;
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, -1, 0)).getBlock())) {
            return new Class1185(a2, a3.add(0, -1, 0), EnumFacing.DOWN, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(-1, 0, 0);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(1, 0, 0);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(0, 0, -1);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(0, 0, 1);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1185(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1185(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        return null;
    }

    private int method897() {
        return Class1339.method795().stream().filter(Scaffold::method699).mapToInt(Normal::getItemDamage).sum();
    }

    @EventTarget
    private void onEvent787(LoopEvent a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            Normal a3;
            if (n >= 8) break;
            if (((Minecraft)((Object)a3.class15282)).thePlayer.inventory.mainInventory[a2] != null && ((Minecraft)((Object)a3.class15282)).thePlayer.inventory.mainInventory[a2].itemDamage <= 0) {
                ((Minecraft)((Object)a3.class15282)).thePlayer.inventory.mainInventory[a2] = null;
            }
            n = ++a2;
        }
    }

    public Normal() {
        super("Normal", "Scaffold");
        Normal a;
        Normal normal = a;
        this.class1528 = new Class1528();
        Normal normal2 = a;
        normal.class15282 = new Class1528();
    }

    private void method899(int a, int a2) {
        Normal a3;
        ((Minecraft)((Object)a3.class15282)).playerController.windowClick(((Minecraft)((Object)a3.class15282)).thePlayer.openContainer.dragMode, a, a2, 2, ((Minecraft)((Object)a3.class15282)).thePlayer);
    }

    private static int getItemDamage(ItemStack a) {
        return a.itemDamage;
    }

    private int method901(int a, int a2) {
        int a3;
        int n = a3 = a;
        while (n < a2) {
            Normal a4;
            ItemStack a5 = ((Minecraft)((Object)a4.class15282)).thePlayer.openContainer.getSlot(a3).getStack();
            if (a5 != null && a5.getItem() instanceof ItemBlock && ((ItemBlock)a5.getItem()).getBlock().canProvidePower()) {
                return a3;
            }
            n = ++a3;
        }
        return -1;
    }

    @EventTarget(\ue680=3)
    private void onEvent1669(UpdateEvent a) {
        Normal a2;
        if (!a2.flag) {
            return;
        }
        a2.flag = false;
        int a3 = a2.method906();
        if (a3 == -1) {
            return;
        }
        Normal normal = a2;
        int a4 = ((Minecraft)((Object)normal.class15282)).thePlayer.inventory.currentItem;
        ((Minecraft)((Object)normal.class15282)).thePlayer.inventory.currentItem = a3;
        if (normal.class1185 != null && ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.getItemStack().getItem() instanceof ItemBlock && ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.getItemStack().itemDamage > 0 && a2.class1528.method1328(90.0)) {
            Normal normal2 = a2;
            normal2.class1528.method1330();
            ((Minecraft)((Object)normal2.class15282)).thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
            normal2.method893(normal2.class1185.blockPos, a2.class1185.enumFacing);
            if (Scaffold.tower.getValue().booleanValue()) {
                if (((Minecraft)((Object)a2.class15282)).thePlayer.renderOffsetY != (double)(a2.class1185.blockPos.getX() + 1) && ((Minecraft)((Object)a2.class15282)).thePlayer.movementInput.jump) {
                    Normal normal3 = a2;
                    ((Minecraft)((Object)normal3.class15282)).thePlayer.setPosition((double)((Minecraft)((Object)a2.class15282)).thePlayer.statWriter, a2.class1185.blockPos.getX() + 2, ((Minecraft)((Object)a2.class15282)).thePlayer.limbSwingAmount);
                    ((Minecraft)((Object)normal3.class15282)).thePlayer.mc = (Minecraft)0.0;
                    ((Minecraft)((Object)a2.class15282)).thePlayer.flyToggleTimer = 0.0;
                    ((Minecraft)((Object)normal3.class15282)).thePlayer.prevPosX = 0.0;
                    ((Minecraft)((Object)normal3.class15282)).thePlayer.preparePlayerToSpawn();
                }
            }
        }
        ((Minecraft)((Object)a2.class15282)).thePlayer.inventory.currentItem = a4;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Normal a2;
        if (!Scaffold.safewalk.getValue().booleanValue()) {
            return;
        }
        a.setFlag(true);
        if (!((Minecraft)((Object)a2.class15282)).thePlayer.xpCooldown || ((Minecraft)((Object)a2.class15282)).thePlayer.sprintingTicksLeft == 0 || ((Minecraft)((Object)a2.class15282)).thePlayer.movementInput.jump) {
            a.doubleValue = 0.0;
            a.doubleValue2 = 0.0;
        }
    }

    public void method904() {
        Normal a;
        Normal normal = a;
        super.unregister();
        if (((Minecraft)((Object)normal.class15282)).theWorld == null) {
            return;
        }
        ((Minecraft)((Object)a.class15282)).thePlayer.xpCooldown = true;
    }

    public void method905() {
        Normal a;
        Normal normal = a;
        super.register();
        normal.class1528.method1330();
    }

    private int method906() {
        int a;
        int a2 = 0;
        int a3 = -1;
        int n = a = 0;
        while (true) {
            Normal a4;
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
}

