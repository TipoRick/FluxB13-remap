/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Misc;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import today.flux.event.PreUpdateEvent;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class1452;
import today.flux.misc.Class1454;
import today.flux.misc.Class1671;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;

public class Aimbot
extends Module {
    public static BooleanValue headshot;
    private Vec3 vec3;
    public static FloatValue range;
    public static FloatValue deviation;
    public static BooleanValue team;

    private boolean method145(EntityPlayer a) {
        Aimbot a2;
        if (a.startMinecartRidingCoordinate != false || a.getSoundPitch() <= 0.0f) {
            return false;
        }
        if (a2.mc.thePlayer.getDistanceToEntity(a) > range.getFloatValue().floatValue()) {
            return false;
        }
        if (!a2.mc.thePlayer.canEntityBeSeen(a)) {
            return false;
        }
        if (Class1452.method1086(a) && team.getValue().booleanValue()) {
            return false;
        }
        if (Class2798.antiBots.isEnabled() && Class2798.antiBots.method7(a)) {
            return false;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private Vec3 method146(EntityLivingBase entityLivingBase, float f, boolean bl) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        float a4 = entityLivingBase.movedDistance + (v0.movedDistance - a3.prevCameraPitch) * (double)a2;
        reference var6_5 = v0.entityLivingToAttack + (a3.entityLivingToAttack - a3.attributeMap) * ((double)a2 * 0.3) + (a != false ? (double)a3.getEyeHeight() : 1.0);
        float a6 = a3.limbSwingAmount + (a3.limbSwingAmount - a3.prevPosZ) * (double)a2;
        return new Vec3(a4, (double)var6_5, a6);
    }

    @EventTarget
    private void onEvent2897(WorldRenderEvent a) {
        Aimbot a2;
        if (a2.vec3 == null) {
            return;
        }
        Aimbot aimbot = a2;
        Aimbot aimbot2 = a2;
        double a3 = aimbot.vec3.zCoord - aimbot2.mc.getRenderManager().getRenderPosY();
        double a4 = aimbot2.vec3.yCoord - a2.mc.getRenderManager().getRenderPosX();
        double a5 = aimbot.vec3.xCoord - a2.mc.getRenderManager().getViewerPosX();
        RenderUtil.method662(a3 - 0.5, a4 - 0.5, a5 - 0.5, new Color(255, 0, 0, 100).getRGB(), new Color(16771328).getRGB(), 1.0f);
    }

    public Aimbot() {
        super("Aimbot", Category.category2, false, new SubModule[0]);
        Aimbot a;
    }

    private Float method148(EntityPlayer a) {
        Aimbot a2;
        return Float.valueOf(a2.mc.thePlayer.getDistanceToEntity(a));
    }

    static {
        team = new BooleanValue("Aimbot", "Team", false);
        headshot = new BooleanValue("Aimbot", "Headshot", false);
        range = new FloatValue("Aimbot", "Range", 100.0f, 1.0f, 500.0f, 5.0f);
        deviation = new FloatValue("Aimbot", "Deviation", 1.5f, 0.0f, 10.0f, 0.1f);
    }

    @EventTarget(\ue680=3)
    private void onEvent2047(PreUpdateEvent a) {
        Aimbot a2;
        if (a.isFlag2() || a.isCancelled() || !a2.mc.gameSettings.keyBindTogglePerspective.pressed) {
            a2.vec3 = null;
            return;
        }
        List a3 = Class1671.method1628().stream().filter(a2::method145).sorted(Comparator.comparing(a2::method148)).collect(Collectors.toList());
        if (a3.size() <= 0) {
            return;
        }
        a2.vec3 = a2.method146((EntityLivingBase)a3.get(0), deviation.getFloatValue().floatValue(), headshot.getValue());
        float[] a4 = Class1454.method1110(a2.vec3);
        PreUpdateEvent preUpdateEvent = a;
        preUpdateEvent.method1852(a4[0]);
        preUpdateEvent.method1850(a4[1]);
    }
}

