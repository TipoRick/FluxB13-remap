/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.potion.Potion;
import today.flux.event.MoveEvent;
import today.flux.event.PacketReceiveEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.speed.AACSlowHop;
import today.flux.module.implement.Movement.speed.AACYPort;
import today.flux.module.implement.Movement.speed.Frames;
import today.flux.module.implement.Movement.speed.Hypixel;
import today.flux.module.implement.Movement.speed.HypixelHop2;
import today.flux.module.implement.Movement.speed.HypixelYPort;
import today.flux.module.implement.Movement.speed.Janitor;
import today.flux.module.implement.Movement.speed.Latest;
import today.flux.module.implement.Movement.speed.Mineplex;
import today.flux.module.implement.Movement.speed.NCPHop;
import today.flux.module.implement.Movement.speed.SlowHop;
import today.flux.module.implement.Movement.speed.SlowHop2;
import today.flux.module.implement.Movement.speed.Swift;
import today.flux.module.implement.World.Timer;
import today.flux.module.value.FloatValue;
import today.flux.utility.Wrapper;

public class Speed
extends Module {
    public static FloatValue speedTimer = new FloatValue("Speed", "Speed (Timer)", 1.5f, 0.1f, 5.0f, 0.1f);

    public Speed() {
        Speed a;
        SubModule[] subModuleArray = new SubModule[15];
        subModuleArray[0] = new NCPHop();
        subModuleArray[1] = new SlowHop();
        subModuleArray[2] = new SlowHop2();
        subModuleArray[3] = new Latest();
        subModuleArray[4] = new Frames();
        subModuleArray[5] = new Swift();
        subModuleArray[6] = new Latest();
        subModuleArray[7] = new Hypixel();
        subModuleArray[8] = new HypixelYPort();
        subModuleArray[9] = new HypixelHop2();
        subModuleArray[10] = new Janitor();
        subModuleArray[11] = new Mineplex();
        subModuleArray[12] = new Timer();
        subModuleArray[13] = new AACSlowHop();
        subModuleArray[14] = new AACYPort();
        super("Speed", Category.category3, true, subModuleArray);
    }

    /*
     * WARNING - void declaration
     */
    public static void method1009(MoveEvent a, double a2) {
        void a3;
        double a4 = 1.0;
        double a5 = 0.0;
        String string = Wrapper.mc.thePlayer.clientBrand;
        MoveEvent moveEvent = a;
        moveEvent.setDoubleValue(a4 * a2 * Math.cos(Math.toRadians((double)(a3 + 90.0f))) + a5 * a2 * Math.sin(Math.toRadians((double)(a3 + 90.0f))));
        moveEvent.setDoubleValue2(a4 * a2 * Math.sin(Math.toRadians((double)(a3 + 90.0f))) - a5 * a2 * Math.cos(Math.toRadians((double)(a3 + 90.0f))));
    }

    public static double method1010() {
        double a = 0.2872;
        if (Wrapper.mc.thePlayer != null && Wrapper.mc.thePlayer.isPotionActive(Potion.harm)) {
            int a2 = Wrapper.mc.thePlayer.getActivePotionEffect(Potion.harm).getAmplifier();
            a *= 1.0 + 0.2 * (double)(a2 + 1);
        }
        return a;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void method1011(MoveEvent a, double a) {
        a = Wrapper.mc.thePlayer.landMovementFactor;
        a = Wrapper.mc.thePlayer.chasingPosX;
        a = Wrapper.mc.thePlayer.clientBrand;
        if (a == 0.0 && a == 0.0) {
            v0 = a;
            v0.setDoubleValue(0.0);
            v0.setDoubleValue2(0.0);
            return;
        }
        if (a == 0.0) ** GOTO lbl22
        if (a > 0.0) {
            a += (float)(a > 0.0 ? -45 : 45);
        } else if (a < 0.0) {
            a += (float)(a > 0.0 ? 45 : -45);
        }
        a = 0.0;
        if (a > 0.0) {
            a = 1.0;
            v1 = a;
        } else {
            if (a < 0.0) {
                a = -1.0;
            }
lbl22:
            // 4 sources

            v1 = a;
        }
        v1.setDoubleValue(a * a * Math.cos(Math.toRadians((double)(a + 90.0f))) + a * a * Math.sin(Math.toRadians((double)(a + 90.0f))));
        a.setDoubleValue2(a * a * Math.sin(Math.toRadians((double)(a + 90.0f))) - a * a * Math.cos(Math.toRadians((double)(a + 90.0f))));
    }

    @EventTarget
    public void onEvent2634(PacketReceiveEvent a) {
        if (a.packet instanceof S08PacketPlayerPosLook) {
            Speed a2;
            a2.reloadDelayed(500);
        }
    }
}

