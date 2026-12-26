/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat.killaura;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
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
import today.flux.misc.Class1393;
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

public class Switch
extends SubModule {
    private Class1528 class1528;
    private int intValue;
    private int intValue2;
    private List list;
    private PreUpdateEvent event2047;
    private boolean flag;
    private Class1528 class15282;

    private static Float method2419(EntityLivingBase a) {
        return Float.valueOf(Class1454.method1106(a)[0]);
    }

    private static boolean method2420(EntityLivingBase a) {
        if (!KillAura.method920(a)) {
            return true;
        }
        return false;
    }

    public Switch() {
        super("Switch", "KillAura");
        Switch a;
        Switch switch_ = a;
        a.class1528 = new Class1528();
        Switch switch_2 = a;
        switch_.class15282 = new Class1528();
        Switch switch_3 = a;
        a.list = new ArrayList();
    }

    @EventTarget
    public void onEvent444(StepEvent a) {
        a.flag = false;
    }

    public void method2422() {
        Switch a;
        super.unregister();
        KillAura.method917();
        KillAura.flag = false;
    }

    @EventTarget
    public void onEvent1669(UpdateEvent a) {
        block10: {
            Switch a2;
            block11: {
                block9: {
                    if (a2.event2047 == null || Criticals.method2254()) {
                        return;
                    }
                    Switch switch_ = a2;
                    if (switch_.class15282.method1328(switch_.intValue2)) break block9;
                    if (KillAura.aps.getFloatValue().floatValue() != 15.0f) break block10;
                    if (a2.flag.thePlayer.prevRenderArmPitch % 3 != false) break block10;
                }
                Switch switch_ = a2;
                switch_.intValue2 = (int)(1000.0f / KillAura.aps.getFloatValue().floatValue());
                switch_.class15282.method1330();
                EntityLivingBase a3 = Class1652.method1577(switch_.event2047.getFloatValue(), a2.event2047.getFloatValue2(), KillAura.range.getFloatValue().floatValue());
                if (a3 == null) {
                    ChatUtils.method1048("Raycast failed!");
                    return;
                }
                if (a2.flag && Class2798.step.isEnabled() && Class2798.step.flag) {
                    a2.flag = false;
                }
                if (a2.flag) {
                    a2.flag = false;
                    a2.flag.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)a2.flag.thePlayer.statWriter, a2.flag.thePlayer.renderOffsetY + 0.001, a2.flag.thePlayer.limbSwingAmount, false));
                    ChatUtils.method1048("HypixelCritical!");
                }
                if (KillAura.flag2) {
                    KillAura.flag2 = false;
                    a2.flag.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK, BlockPos.ORIGIN, EnumFacing.SOUTH));
                    KillAura.method921(a3, true);
                } else {
                    KillAura.method921(a3, false);
                }
                if (!KillAura.autoblock.getValue().booleanValue() || !Class1339.method790()) break block10;
                if (!Class2798.noSlow.isEnabled() || !NoSlow.mode.getValue().equals("Hypixel")) break block11;
                if (a2.flag.thePlayer.prevRenderArmPitch % 5 != false && !Class1419.method932() && a2.flag.thePlayer.xpCooldown) break block10;
            }
            a2.flag.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(a2.flag.thePlayer.inventory.getItemStack()));
            KillAura.flag2 = true;
        }
    }

    private List method2424() {
        Switch a;
        return a.flag.theWorld.playerEntities.stream().filter(Switch::method2426).map(Switch::method2429).filter(KillAura::method920).sorted(Comparator.comparing(Switch::method2419)).collect(Collectors.toList());
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent2047(PreUpdateEvent preUpdateEvent) {
        void a;
        Switch a2;
        Switch switch_ = a2;
        switch_.event2047 = null;
        switch_.flag = false;
        KillAura.flag = false;
        if (preUpdateEvent.isFlag2() || a.isCancelled()) {
            KillAura.method917();
            return;
        }
        if (a2.list.isEmpty() || a2.list.stream().anyMatch(Switch::method2420) || a2.list.size() != a2.method2424().size()) {
            a2.list = a2.method2424();
        }
        if (a2.list.isEmpty()) {
            KillAura.method917();
            return;
        }
        if (a2.list.size() > 1 && a2.class1528.method1328(KillAura.switchDelay.getFloatValue().floatValue())) {
            Switch switch_2 = a2;
            switch_2.class1528.method1330();
            ++switch_2.intValue;
        }
        Switch switch_3 = a2;
        if (switch_3.intValue > switch_3.list.size() - 1) {
            a2.intValue = 0;
        }
        Switch switch_4 = a2;
        a.method1854(Class1454.method1106((EntityLivingBase)switch_4.list.get(switch_4.intValue)));
        if (!a2.flag) {
            Switch switch_5 = a2;
            if (((EntityLivingBase)switch_5.list.get((int)switch_5.intValue)).field_70770_ap <= 15 && Class2798.criticals.isEnabled() && Criticals.mode.getValue().equals("Hypixel") && Class1393.method877()) {
                Switch switch_6 = a2;
                if (switch_6.class15282.method1328(switch_6.intValue2) && !Class2798.speed.isEnabled()) {
                    a.doubleValue3 += 0.08;
                    a.flag = false;
                    a2.flag = true;
                }
            }
        }
        a2.event2047 = a;
        KillAura.flag = KillAura.autoblock.getValue();
    }

    private static boolean method2426(Entity a) {
        return a instanceof EntityLivingBase;
    }

    public void method2427() {
        Switch a;
        super.register();
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        if (KillAura.autoDisable.getValue().booleanValue()) {
            Switch a2;
            a2.setEnabled(false);
            NotificationManager.method2308(new StringBuilder().insert(0, a2.getName()).append((Object)EnumChatFormatting.RED).append(" Disabled ").append((Object)EnumChatFormatting.BOLD).append(" (Auto)").toString());
        }
    }

    private static EntityLivingBase method2429(Entity a) {
        return (EntityLivingBase)a;
    }
}

