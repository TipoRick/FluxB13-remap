/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Ghost;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import today.flux.Flux;
import today.flux.event.RespawnEvent;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1339;
import today.flux.misc.Class1452;
import today.flux.misc.Class1454;
import today.flux.misc.Class1528;
import today.flux.misc.Class1671;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;
import today.flux.utility.Wrapper;

public class AimAssist
extends Module {
    public static BooleanValue invisible;
    private EntityLivingBase entityLivingBase;
    public static FloatValue speedh;
    public static BooleanValue team;
    public static BooleanValue autoDisable;
    public static FloatValue speedv;
    private Class1528 class1528;
    public static FloatValue fov;
    public static FloatValue range;
    public static BooleanValue checkWeapon;

    private boolean method1880(EntityPlayer a) {
        AimAssist a2;
        float a3;
        if (a == null || a.startMinecartRidingCoordinate != false || a.getSoundPitch() <= 0.0f) {
            return false;
        }
        float f = a3 = ((Minecraft)((Object)a2.speedh)).thePlayer.canEntityBeSeen(a) ? KillAura.range.getFloatValue().floatValue() : 3.2f;
        if (!Class1454.method1094(a, a3)) {
            return false;
        }
        if (a.isInvisible() && !invisible.getValue().booleanValue()) {
            return false;
        }
        if (Flux.fluxClient.getClass1452().method1087(a.getName())) {
            return false;
        }
        if (team.getValue().booleanValue() && Class1452.method1086(a)) {
            return false;
        }
        if (fov.getFloatValue().floatValue() != 360.0f && !Class1454.method1096(a, fov.getFloatValue().floatValue())) {
            return false;
        }
        if (Class2798.antiBots.isEnabled() && Class2798.antiBots.method7(a)) {
            return false;
        }
        return true;
    }

    private float method1881(float a, float a2, float a3) {
        float f;
        float a4 = MathHelper.sin(a2 - a);
        if (f > a3) {
            a4 = a3;
        }
        if (a4 < -a3) {
            a4 = -a3;
        }
        return a + a4;
    }

    private EntityPlayer method1882() {
        AimAssist a;
        List a2 = Class1671.method1628().stream().filter(a::method1880).sorted(Comparator.comparing(AimAssist::method1886)).collect(Collectors.toList());
        if (a2.size() <= 0) {
            return null;
        }
        return (EntityPlayer)a2.get(0);
    }

    @EventTarget
    public void onEvent2897(WorldRenderEvent a) {
        AimAssist a2;
        block6: {
            block5: {
                if (checkWeapon.getValue().booleanValue() && !Class1339.method800()) {
                    return;
                }
                AimAssist aimAssist = a2;
                aimAssist.entityLivingBase = aimAssist.method1882();
                if (aimAssist.entityLivingBase == null || !a2.class1528.method1328(1.0)) break block5;
                AimAssist aimAssist2 = a2;
                if (!((double)aimAssist2.entityLivingBase.getDistanceToEntity(((Minecraft)((Object)aimAssist2.speedh)).thePlayer) > 5.0)) break block6;
            }
            return;
        }
        if (((Minecraft)((Object)a2.speedh)).objectMouseOver.entityHit != null) {
            return;
        }
        AimAssist aimAssist = a2;
        ((Minecraft)((Object)a2.speedh)).thePlayer.clientBrand = (String)aimAssist.method1885(aimAssist.entityLivingBase, speedh.getFloatValue().floatValue(), speedv.getFloatValue().floatValue(), false)[0];
        a2.class1528.method1330();
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        if (autoDisable.getValue().booleanValue()) {
            AimAssist a2;
            a2.setEnabled(false);
            NotificationManager.method2308(new StringBuilder().insert(0, a2.getName()).append((Object)EnumChatFormatting.RED).append(" Disabled ").append((Object)EnumChatFormatting.BOLD).append(" (Auto)").toString());
        }
    }

    private float[] method1885(Entity a, float a2, float a3, boolean a4) {
        Object a5;
        Object a6;
        AimAssist a7;
        Entity entity = a;
        double a8 = entity.lastTickPosX - ((Minecraft)((Object)a7.speedh)).thePlayer.statWriter;
        double a9 = entity.posZ - ((Minecraft)((Object)a7.speedh)).thePlayer.limbSwingAmount;
        if (entity instanceof EntityLivingBase) {
            a6 = (EntityLivingBase)a;
            a5 = ((EntityLivingBase)a6).entityLivingToAttack + (double)((Entity)a6).getEyeHeight() - (((Minecraft)((Object)a7.speedh)).thePlayer.renderOffsetY + (double)((Minecraft)((Object)a7.speedh)).thePlayer.getAbsorptionAmount());
        } else {
            a5 = (a.getEntityBoundingBox().minZ + a.getEntityBoundingBox().minY) / 2.0 - (((Minecraft)((Object)a7.speedh)).thePlayer.renderOffsetY + (double)((Minecraft)((Object)a7.speedh)).thePlayer.getAbsorptionAmount());
        }
        a6 = new Random();
        float a10 = a4 ? (float)((Random)a6).nextInt(15) * 0.25f + 5.0f : 0.0f;
        double d = a8;
        double d2 = a9;
        double a11 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a12 = (float)(Math.atan2(a9 + (double)a10, a8) * 180.0 / Math.PI) - 90.0f;
        float a13 = (float)(-(Math.atan2((double)(a5 - (double)(a instanceof EntityPlayer ? 0.5f : 0.0f) + (double)a10), a11) * 180.0 / Math.PI));
        AimAssist aimAssist = a7;
        float a14 = aimAssist.method1881(((Minecraft)((Object)aimAssist.speedh)).thePlayer.isJumping, a13, a3);
        float a15 = aimAssist.method1881((float)((Minecraft)((Object)aimAssist.speedh)).thePlayer.clientBrand, a12, a2);
        float[] fArray = new float[2];
        fArray[0] = a15;
        fArray[1] = a14;
        return fArray;
    }

    static {
        speedh = new FloatValue("AimAssist", "Speed (H)", 0.4f, 0.1f, 3.0f, 0.1f);
        speedv = new FloatValue("AimAssist", "Speed (V)", 0.4f, 0.1f, 3.0f, 0.1f);
        range = new FloatValue("AimAssist", "Range", 4.2f, 1.0f, 6.0f, 0.1f);
        fov = new FloatValue("AimAssist", "FoV", 60.0f, 1.0f, 360.0f, 10.0f);
        invisible = new BooleanValue("AimAssist", "Invisible", true);
        team = new BooleanValue("AimAssist", "Team", false);
        autoDisable = new BooleanValue("AimAssist", "Auto Disable", true);
        checkWeapon = new BooleanValue("AimAssist", "Check Weapon", true);
    }

    public AimAssist() {
        super("AimAssist", Category.category, false, new SubModule[0]);
        AimAssist a;
        AimAssist aimAssist = a;
        aimAssist.class1528 = new Class1528();
    }

    private static Float method1886(EntityPlayer a) {
        return Float.valueOf(a.getDistanceToEntity(Wrapper.mc.thePlayer));
    }
}

