/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import today.flux.event.Event365;
import today.flux.event.RespawnEvent;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1452;
import today.flux.misc.Class1454;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.killaura.AAC;
import today.flux.module.implement.Combat.killaura.Single;
import today.flux.module.implement.Combat.killaura.Switch;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;
import today.flux.utility.Wrapper;

public class KillAura
extends Module {
    public static EntityLivingBase entityLivingBase;
    public static FloatValue switchDelay;
    public static boolean flag;
    public static BooleanValue team;
    public static BooleanValue autoDisable;
    public static BooleanValue mob;
    public static boolean flag2;
    public static FloatValue range;
    public static FloatValue fov;
    public static BooleanValue player;
    public static FloatValue aps;
    public static BooleanValue autoblock;
    public static BooleanValue invisible;

    @EventTarget
    public void onEvent365(Event365 event365) {
        KillAura a;
        KillAura killAura = this;
        KillAura killAura2 = a;
        killAura2.setDisplayName(this.getName() + " \u00a7f" + killAura2.getModeSetting().getValue());
    }

    public static void method917() {
        if (flag2) {
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK, BlockPos.ORIGIN, EnumFacing.SOUTH));
            flag2 = false;
        }
    }

    static {
        autoblock = new BooleanValue("KillAura", "Autoblock", false);
        range = new FloatValue("KillAura", "Range", 4.2f, 1.0f, 8.0f, 0.1f);
        aps = new FloatValue("KillAura", "APS", 10.0f, 1.0f, 20.0f, 1.0f);
        switchDelay = new FloatValue("KillAura", "Switch Delay", 1000.0f, 1.0f, 2000.0f, 100.0f);
        fov = new FloatValue("KillAura", "FoV", 360.0f, 10.0f, 360.0f, 10.0f, "\u00b0");
        mob = new BooleanValue("KillAura", "Mob", false);
        player = new BooleanValue("KillAura", "Player", true);
        invisible = new BooleanValue("KillAura", "Invisible", true);
        team = new BooleanValue("KillAura", "Team", false);
        autoDisable = new BooleanValue("KillAura", "Auto Disable", true);
    }

    public static boolean method918() {
        return flag;
    }

    public KillAura() {
        KillAura a;
        SubModule[] subModuleArray = new SubModule[3];
        subModuleArray[0] = new Switch();
        subModuleArray[1] = new Single();
        subModuleArray[2] = new AAC();
        super("KillAura", Category.category4, true, subModuleArray);
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        if (autoDisable.getValue().booleanValue()) {
            KillAura a2;
            a2.setEnabled(false);
            NotificationManager.method2308(new StringBuilder().insert(0, a2.getName()).append((Object)EnumChatFormatting.RED).append(" Disabled ").append((Object)EnumChatFormatting.BOLD).append(" (Auto)").toString());
        }
    }

    public static boolean method920(EntityLivingBase a) {
        if (a.prevMovedDistance != false || a.getSoundPitch() <= 0.0f || a == Wrapper.mc.thePlayer) {
            return false;
        }
        if (a instanceof EntityArmorStand) {
            return false;
        }
        if (a.isInvisible() && !invisible.getValue().booleanValue()) {
            return false;
        }
        if (a instanceof EntityPlayer && !player.getValue().booleanValue()) {
            return false;
        }
        if (a instanceof EntityCreature && !mob.getValue().booleanValue()) {
            return false;
        }
        if (a.getDistanceToEntity(Wrapper.mc.thePlayer) > range.getFloatValue().floatValue()) {
            return false;
        }
        if (!Class1454.method1096(a, fov.getFloatValue().floatValue())) {
            return false;
        }
        if (a instanceof EntityPlayer && Class1452.method1086((EntityPlayer)a) && team.getValue().booleanValue()) {
            return false;
        }
        if (Class2798.antiBots.isEnabled() && Class2798.antiBots.method7(a)) {
            return false;
        }
        return true;
    }

    public static void method921(EntityLivingBase a, boolean a2) {
        if (a == null) {
            return;
        }
        Wrapper.mc.thePlayer.closeScreenAndDropStack();
        Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity((Entity)a, C02PacketUseEntity$Action.INTERACT));
        if (EnchantmentHelper.func_152377_a(Wrapper.mc.thePlayer.inventory.getItemStack(), a.getCreatureAttribute()) > 0.0f) {
            Wrapper.mc.thePlayer.mountEntity(a);
        }
        if (a2) {
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity((Entity)a, new Vec3(0.5, 1.0, 0.5)));
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity((Entity)a, C02PacketUseEntity$Action.ATTACK));
        }
    }
}

