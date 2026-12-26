/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.scaffold;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import today.flux.event.LoopEvent;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1454;
import today.flux.misc.Class1528;
import today.flux.misc.Class1571;
import today.flux.module.SubModule;
import today.flux.module.implement.World.Scaffold;

public class Legit
extends SubModule {
    private boolean flag;
    private Class1528 class1528;
    private Class1571 class1571 = null;

    @EventTarget(\ue680=3)
    public void onEvent1669(UpdateEvent a) {
        Legit a2;
        if (!a2.flag) {
            return;
        }
        a2.flag = false;
        if (a2.class1571 != null && ((Minecraft)((Object)a2.class1528)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a2.class1528)).thePlayer.inventory.getItemStack().getItem() instanceof ItemBlock && ((Minecraft)((Object)a2.class1528)).thePlayer.inventory.getItemStack().itemDamage > 0 && a2.class1528.method1328(300.0)) {
            Legit legit = a2;
            legit.class1528.method1330();
            ((Minecraft)((Object)legit.class1528)).thePlayer.closeScreenAndDropStack();
            legit.method1063(legit.class1571.blockPos, a2.class1571.enumFacing);
        }
    }

    public void method1061() {
        Legit a;
        Legit legit = a;
        super.register();
        legit.class1528.method1330();
    }

    @EventTarget
    public void onEvent787(LoopEvent a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            Legit a3;
            if (n >= 8) break;
            if (((Minecraft)((Object)a3.class1528)).thePlayer.inventory.mainInventory[a2] != null && ((Minecraft)((Object)a3.class1528)).thePlayer.inventory.mainInventory[a2].itemDamage <= 0) {
                ((Minecraft)((Object)a3.class1528)).thePlayer.inventory.mainInventory[a2] = null;
            }
            n = ++a2;
        }
    }

    private void method1063(BlockPos a, EnumFacing a2) {
        Legit a3;
        ItemStack a4 = ((Minecraft)((Object)a3.class1528)).thePlayer.inventory.getItemStack();
        if (a4 == null) {
            return;
        }
        Legit legit = a3;
        --((Minecraft)((Object)legit.class1528)).thePlayer.inventory.mainInventory[((Minecraft)((Object)a3.class1528)).thePlayer.inventory.currentItem].itemDamage;
        ((Minecraft)((Object)legit.class1528)).playerController.onPlayerRightClick(((Minecraft)((Object)a3.class1528)).thePlayer, ((Minecraft)((Object)a3.class1528)).theWorld, a4, a, a2, new Vec3(a.getY(), a.getX(), a.getZ()));
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        Legit a2;
        if (!Scaffold.safewalk.getValue().booleanValue()) {
            return;
        }
        a.setFlag(true);
        if (!((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown || ((Minecraft)((Object)a2.class1528)).thePlayer.sprintingTicksLeft == 0 || ((Minecraft)((Object)a2.class1528)).thePlayer.movementInput.jump) {
            a.doubleValue = 0.0;
            a.doubleValue2 = 0.0;
        }
    }

    public Legit() {
        super("Legit", "Scaffold");
        Legit a;
        Legit legit = a;
        a.class1528 = new Class1528();
    }

    private Class1571 method1065(BlockPos a) {
        Legit a2;
        BlockPos a3 = a;
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, -1, 0)).getBlock())) {
            return new Class1571(a2, a3.add(0, -1, 0), EnumFacing.DOWN, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(-1, 0, 0);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(1, 0, 0);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(0, 0, -1);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(0, 0, 1);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1571(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1571(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        return null;
    }

    public void method1066() {
        Legit a;
        Legit legit = a;
        super.unregister();
        if (((Minecraft)((Object)legit.class1528)).theWorld == null) {
            return;
        }
        ((Minecraft)((Object)a.class1528)).thePlayer.xpCooldown = true;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget(\ue680=0)
    public void onEvent2047(PreUpdateEvent a) {
        Legit a2;
        if (a.isFlag2()) {
            a2.flag = false;
            return;
        }
        a.method1850(90.0f);
        a2.class1571 = null;
        if (!((Minecraft)((Object)a2.class1528)).thePlayer.isUser()) {
            BlockPos a3;
            Legit legit;
            if (((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown) {
                Legit legit2 = a2;
                legit = legit2;
                double a4 = Math.cos(Math.toRadians((double)(((Minecraft)((Object)legit2.class1528)).thePlayer.clientBrand + 90.0f)));
                double a5 = Math.sin(Math.toRadians((double)(((Minecraft)((Object)legit2.class1528)).thePlayer.clientBrand + 90.0f)));
                double a6 = (double)((Minecraft)((Object)legit2.class1528)).thePlayer.movementInput.moveStrafe * 0.4 * a4;
                double a7 = a6 + (double)((Minecraft)((Object)a2.class1528)).thePlayer.movementInput.moveForward * 0.4 * a5;
                a6 = (double)((Minecraft)((Object)legit2.class1528)).thePlayer.movementInput.moveStrafe * 0.4 * a5;
                double a8 = a6 - (double)((Minecraft)((Object)a2.class1528)).thePlayer.movementInput.moveForward * 0.4 * a4;
                reference var13_8 = ((Minecraft)((Object)legit2.class1528)).thePlayer.statWriter + a7;
                double a10 = ((Minecraft)((Object)legit2.class1528)).thePlayer.renderOffsetY - 1.0;
                double a11 = ((Minecraft)((Object)legit2.class1528)).thePlayer.limbSwingAmount + a8;
                BlockPos a9 = new BlockPos((double)var13_8, a10, a11);
            } else {
                a3 = new BlockPos(((Minecraft)((Object)a2.class1528)).getRenderViewEntity().lastTickPosX, ((Minecraft)((Object)a2.class1528)).getRenderViewEntity().getEntityBoundingBox().minZ - 1.0, ((Minecraft)((Object)a2.class1528)).getRenderViewEntity().posZ);
                legit = a2;
            }
            if (((Minecraft)((Object)legit.class1528)).theWorld.getBlockState(a3).getBlock() == Blocks.obsidian) {
                void a10;
                Legit legit3 = a2;
                legit3.class1571 = legit3.method1065(a3);
                float[] a4 = Class1454.method1092(legit3.class1571.blockPos, a2.class1571.enumFacing);
                PreUpdateEvent preUpdateEvent = a;
                preUpdateEvent.method1852((float)a10[0]);
                preUpdateEvent.method1850(a4[1]);
                legit3.flag = 1;
            }
        }
    }
}

