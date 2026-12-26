/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World.scaffold;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import today.flux.event.Event365;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1393;
import today.flux.misc.Class1528;
import today.flux.module.SubModule;

public class AAC
extends SubModule {
    private BlockPos blockPos;
    private EnumFacing enumFacing;
    private Class1528 class1528;
    private BlockPos blockPos2;

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent137(MoveEvent moveEvent) {
        AAC a;
        void a2;
        a2.setFlag(true);
        if (!((Minecraft)((Object)this.class1528)).thePlayer.xpCooldown || ((Minecraft)((Object)a.class1528)).thePlayer.sprintingTicksLeft == 0 || ((Minecraft)((Object)a.class1528)).thePlayer.movementInput.jump) {
            a2.doubleValue = 0.0;
            a2.doubleValue2 = 0.0;
        }
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent2047(PreUpdateEvent preUpdateEvent) {
        void v1;
        void a;
        AAC a2;
        block4: {
            a2.blockPos = null;
            a2.blockPos2 = null;
            if (((Minecraft)((Object)a2.class1528)).thePlayer.getItemInUse() == null || ((Minecraft)((Object)a2.class1528)).thePlayer.getItemInUse().getItem() == null || !(((Minecraft)((Object)a2.class1528)).thePlayer.getItemInUse().getItem() instanceof ItemBlock)) {
                return;
            }
            ((Minecraft)((Object)a2.class1528)).thePlayer.setSprinting(false);
            BlockPos a3 = new BlockPos((double)((Minecraft)((Object)a2.class1528)).thePlayer.statWriter, ((Minecraft)((Object)a2.class1528)).thePlayer.renderOffsetY - 0.01, ((Minecraft)((Object)a2.class1528)).thePlayer.limbSwingAmount);
            if (Class1393.method867(a3).getMaterial() == Material.clay) {
                int n;
                a2.blockPos = a3;
                EnumFacing[] enumFacingArray = EnumFacing.values();
                int n2 = enumFacingArray.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    EnumFacing a4 = enumFacingArray[n];
                    BlockPos a5 = a2.blockPos.offset(a4);
                    if (Class1393.method867(a5).getMaterial() != Material.clay) {
                        v1 = a;
                        AAC aAC = a2;
                        aAC.enumFacing = a4;
                        aAC.blockPos2 = a5;
                        break block4;
                    }
                    n3 = ++n;
                }
            }
            v1 = a;
        }
        AAC aAC = a2;
        v1.method1852((float)(((Minecraft)((Object)a2.class1528)).thePlayer.clientBrand > 0.0f ? ((Minecraft)((Object)aAC.class1528)).thePlayer.clientBrand - 180.0f : ((Minecraft)((Object)aAC.class1528)).thePlayer.clientBrand + 180.0f));
        a.method1850(82.0f);
    }

    public AAC() {
        AAC a;
        AAC aAC = a;
        super("AAC", "Scaffold");
        a.blockPos = null;
        aAC.blockPos2 = null;
        aAC.enumFacing = null;
        AAC aAC2 = a;
        aAC.class1528 = new Class1528();
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        AAC a2;
        BlockPos a3 = new BlockPos((double)(((Minecraft)((Object)a2.class1528)).thePlayer.statWriter + ((Minecraft)((Object)a2.class1528)).thePlayer.flyToggleTimer * 2.0), ((Minecraft)((Object)a2.class1528)).thePlayer.renderOffsetY - 0.01, ((Minecraft)((Object)a2.class1528)).thePlayer.limbSwingAmount + ((Minecraft)((Object)a2.class1528)).thePlayer.prevPosX * 2.0);
        BlockPos a4 = new BlockPos((double)((Minecraft)((Object)a2.class1528)).thePlayer.statWriter, ((Minecraft)((Object)a2.class1528)).thePlayer.renderOffsetY - 0.01, ((Minecraft)((Object)a2.class1528)).thePlayer.limbSwingAmount);
        if (Class1393.method867(a3).getMaterial() != Material.clay) {
            if (Class1393.method867(a4).getMaterial() == Material.clay) {
                return;
            }
            ((Minecraft)((Object)a2.class1528)).gameSettings.keyBindChat.pressed = false;
        }
    }

    public void method1270() {
        AAC a;
        super.register();
    }

    private Vec3 method1271(BlockPos a) {
        return new Vec3(a.getY(), a.getX(), a.getZ());
    }

    public void method1272() {
        AAC a;
        ((Minecraft)((Object)a.class1528)).gameSettings.keyBindChat.pressed = false;
        super.unregister();
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        AAC a2;
        if (a2.blockPos == null || a2.blockPos2 == null || !a2.class1528.method1328(300.0)) {
            return;
        }
        AAC aAC = a2;
        AAC aAC2 = a2;
        MovingObjectPosition a3 = ((Minecraft)((Object)a2.class1528)).theWorld.rayTraceBlocks(aAC.method1271(aAC.blockPos).subtract(0.5, 0.5, 0.5), aAC2.method1271(aAC2.blockPos2).subtract(0.5, 0.5, 0.5));
        if (a3 == null) {
            return;
        }
        Vec3 a4 = a3.hitVec;
        AAC aAC3 = a2;
        ((Minecraft)((Object)aAC3.class1528)).thePlayer.closeScreenAndDropStack();
        ((Minecraft)((Object)aAC3.class1528)).playerController.onPlayerRightClick(((Minecraft)((Object)a2.class1528)).thePlayer, ((Minecraft)((Object)a2.class1528)).theWorld, ((Minecraft)((Object)a2.class1528)).thePlayer.getItemInUse(), a2.blockPos2, a3.sideHit, a4);
        a2.class1528.method1330();
    }
}

