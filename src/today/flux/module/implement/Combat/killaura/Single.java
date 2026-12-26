/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat.killaura;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import today.flux.event.PreUpdateEvent;
import today.flux.event.RespawnEvent;
import today.flux.event.StepEvent;
import today.flux.event.UpdateEvent;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1339;
import today.flux.misc.Class1419;
import today.flux.misc.Class1454;
import today.flux.misc.Class1528;
import today.flux.misc.Class1652;
import today.flux.misc.Class2798;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.Criticals;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.implement.Movement.NoSlow;
import today.flux.utility.ChatUtils;

public class Single
extends SubModule {
    private PreUpdateEvent event2047;
    private List list;
    private boolean flag;
    private Class1528 class1528;
    private int intValue;

    private List method2357() {
        Single a;
        return ((Minecraft)((Object)a.class1528)).theWorld.playerEntities.stream().filter(Single::method2361).map(Single::method2367).filter(KillAura::method920).sorted(Comparator.comparing(Single::method2360)).collect(Collectors.toList());
    }

    public Single() {
        super("Single", "KillAura");
        Single a;
        Single single = a;
        this.class1528 = new Class1528();
        Single single2 = a;
        single.list = new ArrayList();
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        if (KillAura.autoDisable.getValue().booleanValue()) {
            Single a2;
            a2.setEnabled(false);
            NotificationManager.method2308(new StringBuilder().insert(0, a2.getName()).append((Object)EnumChatFormatting.RED).append(" Disabled ").append((Object)EnumChatFormatting.BOLD).append(" (Auto)").toString());
        }
    }

    private static boolean method2359(EntityLivingBase a) {
        if (!KillAura.method920(a)) {
            return true;
        }
        return false;
    }

    private static Float method2360(EntityLivingBase a) {
        return Float.valueOf(Class1454.method1106(a)[0]);
    }

    private static boolean method2361(Entity a) {
        return a instanceof EntityLivingBase;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent2047(PreUpdateEvent preUpdateEvent) {
        void a;
        Single a2;
        Single single = a2;
        single.event2047 = null;
        single.flag = false;
        KillAura.flag = false;
        if (preUpdateEvent.isFlag2() || a.isCancelled()) {
            KillAura.method917();
            return;
        }
        if (a2.list.isEmpty() || a2.list.stream().anyMatch(Single::method2359) || a2.list.size() != a2.method2357().size()) {
            a2.list = a2.method2357();
        }
        if (a2.list.isEmpty()) {
            KillAura.method917();
            return;
        }
        a.method1854(Class1454.method1106((EntityLivingBase)a2.list.get(0)));
        if (!a2.flag) {
            if (((EntityLivingBase)a2.list.get((int)0)).field_70770_ap <= 15 && Class2798.criticals.isEnabled() && Criticals.mode.getValue().equals("Hypixel") && ((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown) {
                Single single2 = a2;
                if (single2.class1528.method1328(single2.intValue)) {
                    a.doubleValue3 += 0.08;
                    a.flag = false;
                    a2.flag = true;
                }
            }
        }
        a2.event2047 = a;
        KillAura.flag = KillAura.autoblock.getValue();
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        block10: {
            Single a2;
            block11: {
                block9: {
                    if (a2.event2047 == null || Criticals.method2254()) {
                        return;
                    }
                    Single single = a2;
                    if (single.class1528.method1328(single.intValue)) break block9;
                    if (KillAura.aps.getFloatValue().floatValue() != 15.0f) break block10;
                    if (((Minecraft)((Object)a2.class1528)).thePlayer.prevRenderArmPitch % 3 != false) break block10;
                }
                Single single = a2;
                single.intValue = (int)(1000.0f / KillAura.aps.getFloatValue().floatValue());
                ChatUtils.method1045(single.intValue);
                single.class1528.method1330();
                EntityLivingBase a3 = Class1652.method1577(single.event2047.getFloatValue(), a2.event2047.getFloatValue2(), KillAura.range.getFloatValue().floatValue());
                if (a3 == null) {
                    ChatUtils.method1048("Raycast failed!");
                    return;
                }
                if (a2.flag && Class2798.step.isEnabled() && Class2798.step.flag) {
                    a2.flag = false;
                }
                if (a2.flag) {
                    a2.flag = false;
                    ((Minecraft)((Object)a2.class1528)).thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)((Minecraft)((Object)a2.class1528)).thePlayer.statWriter, ((Minecraft)((Object)a2.class1528)).thePlayer.renderOffsetY + 0.001, ((Minecraft)((Object)a2.class1528)).thePlayer.limbSwingAmount, false));
                    ChatUtils.method1048("HypixelCritical!");
                }
                if (KillAura.flag2) {
                    KillAura.flag2 = false;
                    ((Minecraft)((Object)a2.class1528)).thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK, BlockPos.ORIGIN, EnumFacing.SOUTH));
                    KillAura.method921(a3, true);
                } else {
                    KillAura.method921(a3, false);
                }
                if (!KillAura.autoblock.getValue().booleanValue() || !Class1339.method790()) break block10;
                if (!Class2798.noSlow.isEnabled() || !NoSlow.mode.getValue().equals("Hypixel")) break block11;
                if (((Minecraft)((Object)a2.class1528)).thePlayer.prevRenderArmPitch % 5 != false && !Class1419.method932() && ((Minecraft)((Object)a2.class1528)).thePlayer.xpCooldown) break block10;
            }
            ((Minecraft)((Object)a2.class1528)).thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(((Minecraft)((Object)a2.class1528)).thePlayer.inventory.getItemStack()));
            KillAura.flag2 = true;
        }
    }

    @EventTarget
    public void onEvent444(StepEvent a) {
        a.flag = false;
    }

    public void method2365() {
        Single a;
        super.unregister();
        KillAura.method917();
        KillAura.flag = false;
    }

    public void method2366() {
        Single a;
        super.register();
    }

    private static EntityLivingBase method2367(Entity a) {
        return (EntityLivingBase)a;
    }
}

