/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.scaffold;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import today.flux.event.LoopEvent;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1454;
import today.flux.misc.Class1501;
import today.flux.misc.Class1528;
import today.flux.module.SubModule;
import today.flux.module.implement.World.Scaffold;

public class New
extends SubModule {
    private int intValue;
    private Class1528 class1528;
    private boolean flag;
    private boolean flag2;
    private Class1528 class15282;
    private Class1501 class1501;
    private Class1528 class15283;
    private final long longValue = 300L;

    private boolean method1336() {
        New a;
        New new_ = a;
        int a2 = new_.method1346(9, 36);
        int a3 = new_.method1346(36, 45);
        if (a2 == -1) {
            if (a3 == -1) {
                return false;
            }
        }
        return true;
    }

    public void method1337() {
        New a;
        New new_ = a;
        New new_2 = a;
        super.register();
        new_2.intValue = ((Minecraft)((Object)new_2.class15283)).thePlayer.inventory.currentItem;
        new_.class15282.method1330();
        new_.class1528.method1330();
        new_.flag2 = true;
    }

    @EventTarget(\ue680=3)
    public void onEvent1669(UpdateEvent a) {
        New a2;
        if (!a2.flag) {
            return;
        }
        a2.flag = false;
        if (a2.class1501 != null && ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack().getItem() instanceof ItemBlock && ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack().itemDamage > 0 && a2.class15282.method1328(70.0) && a2.class15283.method1328(300.0)) {
            New new_ = a2;
            new_.class15282.method1330();
            ((Minecraft)((Object)new_.class15283)).thePlayer.closeScreenAndDropStack();
            new_.method1341(new_.class1501.blockPos, a2.class1501.enumFacing);
            if (Scaffold.tower.getValue().booleanValue()) {
                if (((Minecraft)((Object)a2.class15283)).thePlayer.renderOffsetY != (double)(a2.class1501.blockPos.getX() + 1) && ((Minecraft)((Object)a2.class15283)).thePlayer.movementInput.jump && a2.class15283.method1328(300.0) && ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack().getItem() instanceof ItemBlock && ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack().itemDamage > 0) {
                    New new_2 = a2;
                    ((Minecraft)((Object)new_2.class15283)).thePlayer.setPosition((double)((Minecraft)((Object)a2.class15283)).thePlayer.statWriter, a2.class1501.blockPos.getX() + 2, ((Minecraft)((Object)a2.class15283)).thePlayer.limbSwingAmount);
                    ((Minecraft)((Object)new_2.class15283)).thePlayer.mc = (Minecraft)0.0;
                    ((Minecraft)((Object)a2.class15283)).thePlayer.flyToggleTimer = 0.0;
                    ((Minecraft)((Object)new_2.class15283)).thePlayer.prevPosX = 0.0;
                    ((Minecraft)((Object)new_2.class15283)).thePlayer.preparePlayerToSpawn();
                }
            }
        }
    }

    public New() {
        New a;
        New new_ = a;
        New new_2 = a;
        super("New", "Scaffold");
        new_2.longValue = 300L;
        new_2.class1501 = null;
        New new_3 = a;
        new_.class15282 = new Class1528();
        New new_4 = a;
        new_3.class1528 = new Class1528();
        New new_5 = a;
        new_.class15283 = new Class1528(300L);
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget(\ue680=0)
    public void onEvent2047(PreUpdateEvent a) {
        New a2;
        if (a.isFlag2()) {
            a2.flag = false;
            return;
        }
        a2.class1501 = null;
        if (!((Minecraft)((Object)a2.class15283)).thePlayer.isUser() && a2.method1336()) {
            BlockPos a3;
            New new_;
            if (((Minecraft)((Object)a2.class15283)).thePlayer.xpCooldown) {
                New new_2 = a2;
                new_ = new_2;
                double a4 = Math.cos(Math.toRadians((double)(((Minecraft)((Object)new_2.class15283)).thePlayer.clientBrand + 90.0f)));
                double a5 = Math.sin(Math.toRadians((double)(((Minecraft)((Object)new_2.class15283)).thePlayer.clientBrand + 90.0f)));
                double a6 = (double)((Minecraft)((Object)new_2.class15283)).thePlayer.movementInput.moveStrafe * 0.4 * a4;
                double a7 = a6 + (double)((Minecraft)((Object)a2.class15283)).thePlayer.movementInput.moveForward * 0.4 * a5;
                a6 = (double)((Minecraft)((Object)new_2.class15283)).thePlayer.movementInput.moveStrafe * 0.4 * a5;
                double a8 = a6 - (double)((Minecraft)((Object)a2.class15283)).thePlayer.movementInput.moveForward * 0.4 * a4;
                reference var13_8 = ((Minecraft)((Object)new_2.class15283)).thePlayer.statWriter + a7;
                double a10 = ((Minecraft)((Object)new_2.class15283)).thePlayer.renderOffsetY - 1.0;
                double a11 = ((Minecraft)((Object)new_2.class15283)).thePlayer.limbSwingAmount + a8;
                BlockPos a9 = new BlockPos((double)var13_8, a10, a11);
            } else {
                a3 = new BlockPos(((Minecraft)((Object)a2.class15283)).getRenderViewEntity().lastTickPosX, ((Minecraft)((Object)a2.class15283)).getRenderViewEntity().getEntityBoundingBox().minZ - 1.0, ((Minecraft)((Object)a2.class15283)).getRenderViewEntity().posZ);
                new_ = a2;
            }
            if (((Minecraft)((Object)new_.class15283)).theWorld.getBlockState(a3).getBlock() == Blocks.obsidian) {
                void a10;
                New new_3 = a2;
                new_3.class1501 = new_3.method1349(a3);
                float[] a4 = Class1454.method1092(new_3.class1501.blockPos, a2.class1501.enumFacing);
                PreUpdateEvent preUpdateEvent = a;
                preUpdateEvent.method1852((float)a10[0]);
                preUpdateEvent.method1850(a4[1]);
                new_3.flag = 1;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public void onEvent787(LoopEvent a) {
        int a2;
        New a3;
        block7: {
            block6: {
                a2 = a3.method1342(false);
                if (a2 == -1) {
                    return;
                }
                int a4 = ((Minecraft)((Object)a3.class15283)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a3.class15283)).thePlayer.inventory.getItemStack().getItem() instanceof ItemBlock ? ((Minecraft)((Object)a3.class15283)).thePlayer.inventory.getItemStack().itemDamage : 9999999;
                int a5 = 2;
                if (((Minecraft)((Object)a3.class15283)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a3.class15283)).thePlayer.inventory.getItemStack().getItem() instanceof ItemBlock) {
                    if (a4 > 2) return;
                }
                if (a2 > 8) break block6;
                if (a4 > 2) break block7;
            }
            if (!a3.class1528.method1328(350.0)) return;
            New new_ = a3;
            New new_2 = a3;
            new_.method1348(new_.method1342(true), new_2.method1344());
            new_2.class1528.method1330();
            return;
        }
        if (a2 >= 9) return;
        New new_ = a3;
        ((Minecraft)((Object)new_.class15283)).thePlayer.inventory.currentItem = a2;
        ((Minecraft)((Object)new_.class15283)).thePlayer.sendQueue.getNetworkManager().sendPacket(new C09PacketHeldItemChange(a2));
        if (new_.flag2) {
            a3.flag2 = false;
            return;
        }
        a3.class15283.method1330();
    }

    private void method1341(BlockPos a, EnumFacing a2) {
        New a3;
        ItemStack a4 = ((Minecraft)((Object)a3.class15283)).thePlayer.inventory.getItemStack();
        if (a4 == null) {
            return;
        }
        New new_ = a3;
        --((Minecraft)((Object)new_.class15283)).thePlayer.inventory.mainInventory[((Minecraft)((Object)a3.class15283)).thePlayer.inventory.currentItem].itemDamage;
        ((Minecraft)((Object)new_.class15283)).playerController.onPlayerRightClick(((Minecraft)((Object)a3.class15283)).thePlayer, ((Minecraft)((Object)a3.class15283)).theWorld, a4, a, a2, new Vec3(a.getY(), a.getX(), a.getZ()));
    }

    private int method1342(boolean a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            New a3;
            if (n >= 36) break;
            if (((Minecraft)((Object)a3.class15283)).thePlayer.inventory.mainInventory[a2] != null) {
                ItemStack a4 = ((Minecraft)((Object)a3.class15283)).thePlayer.inventory.mainInventory[a2];
                if ((!a || a2 != ((Minecraft)((Object)a3.class15283)).thePlayer.inventory.currentItem) && Scaffold.method699(a4)) {
                    return a2;
                }
            }
            n = ++a2;
        }
        return -1;
    }

    public void method1343() {
        New a;
        super.unregister();
        ((Minecraft)((Object)a.class15283)).thePlayer.xpCooldown = true;
        ((Minecraft)((Object)a.class15283)).thePlayer.inventory.currentItem = a.intValue;
    }

    private int method1344() {
        New a;
        int a2;
        int n = a2 = 0;
        while (true) {
            if (n >= 8) break;
            if (((Minecraft)((Object)a.class15283)).thePlayer.inventory.mainInventory[a2] == null) {
                return a2;
            }
            n = ++a2;
        }
        return ((Minecraft)((Object)a.class15283)).thePlayer.inventory.currentItem + (((Minecraft)((Object)a.class15283)).thePlayer.inventory.getItemStack() == null ? 0 : (((Minecraft)((Object)a.class15283)).thePlayer.inventory.currentItem < 8 ? 1 : -1));
    }

    @EventTarget
    public void onEvent7872(LoopEvent a) {
        New a2;
        if (((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack() != null && ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.getItemStack().itemDamage <= 0) {
            ((Minecraft)((Object)a2.class15283)).thePlayer.inventory.mainInventory[((Minecraft)((Object)a2.class15283)).thePlayer.inventory.currentItem] = null;
        }
    }

    private int method1346(int a, int a2) {
        int a3;
        int n = a3 = a;
        while (n < a2) {
            New a4;
            ItemStack a5 = ((Minecraft)((Object)a4.class15283)).thePlayer.openContainer.getSlot(a3).getStack();
            if (a5 != null && a5.getItem() instanceof ItemBlock && ((ItemBlock)a5.getItem()).getBlock().canProvidePower()) {
                return a3;
            }
            n = ++a3;
        }
        return -1;
    }

    @EventTarget
    public void onEvent137(MoveEvent a) {
        New a2;
        if (!Scaffold.safewalk.getValue().booleanValue()) {
            return;
        }
        a.setFlag(true);
        if (!((Minecraft)((Object)a2.class15283)).thePlayer.xpCooldown || ((Minecraft)((Object)a2.class15283)).thePlayer.sprintingTicksLeft == 0 || ((Minecraft)((Object)a2.class15283)).thePlayer.movementInput.jump || !a2.class15283.method1328(300.0)) {
            a.doubleValue = 0.0;
            a.doubleValue2 = 0.0;
        }
    }

    public void method1348(int a, int a2) {
        New a3;
        ((Minecraft)((Object)a3.class15283)).playerController.windowClick(((Minecraft)((Object)a3.class15283)).thePlayer.openContainer.dragMode, a, a2, 2, ((Minecraft)((Object)a3.class15283)).thePlayer);
    }

    private Class1501 method1349(BlockPos a) {
        New a2;
        BlockPos a3 = a;
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, -1, 0)).getBlock())) {
            return new Class1501(a2, a3.add(0, -1, 0), EnumFacing.DOWN, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(-1, 0, 0);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(1, 0, 0);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(0, 0, -1);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        a3 = a.add(0, 0, 1);
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(-1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(-1, 0, 0), EnumFacing.EAST, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(1, 0, 0)).getBlock())) {
            return new Class1501(a2, a3.add(1, 0, 0), EnumFacing.UP, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, -1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, -1), EnumFacing.NORTH, null);
        }
        if (!Scaffold.list.contains(Minecraft.getMinecraft().theWorld.getBlockState(a3.add(0, 0, 1)).getBlock())) {
            return new Class1501(a2, a3.add(0, 0, 1), EnumFacing.WEST, null);
        }
        return null;
    }
}

