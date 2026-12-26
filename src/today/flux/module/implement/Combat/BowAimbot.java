/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBow;
import org.yaml.snakeyaml.events.ImplicitTuple;
import today.flux.event.PreUpdateEvent;
import today.flux.misc.Class1452;
import today.flux.misc.Class1454;
import today.flux.misc.Class1671;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;

public class BowAimbot
extends Module {
    public static FloatValue numberSetting = new FloatValue(ImplicitTuple.method711("giRGLkGiQ"), "FoV", 180.0f, 10.0f, 360.0f, 10.0f, ImplicitTuple.method711("\u0095"));
    public static FloatValue numberSetting2 = new FloatValue("BowAimbot", ImplicitTuple.method711("wgKa@"), 100.0f, 1.0f, 200.0f, 10.0f);
    public static BooleanValue booleanSetting = new BooleanValue("BowAimbot", ImplicitTuple.method711("R@gH"), false);

    public BowAimbot() {
        super("BowAimbot", Category.category4, false, new SubModule[0]);
        BowAimbot a;
    }

    private static boolean method2339(EntityPlayer a) {
        return Class1454.method1096(a, numberSetting.getFloatValue().floatValue());
    }

    private float method2340(Entity a) {
        BowAimbot a2;
        return Math.abs((float)(a2.mc.thePlayer.clientBrand - Class1454.method1102(a)[0]));
    }

    private static boolean method2341(EntityPlayer a) {
        if (!booleanSetting.getValue().booleanValue() || !Class1452.method1086(a)) {
            return true;
        }
        return false;
    }

    private static boolean method2342(EntityPlayer a) {
        if (!Class2798.antiBots.isEnabled() || !Class2798.antiBots.method7(a)) {
            return true;
        }
        return false;
    }

    private EntityLivingBase method2343() {
        BowAimbot a;
        List a2 = Class1671.method1628().stream().filter(BowAimbot::method2341).filter(BowAimbot::method2342).filter(a.mc.thePlayer::method1993).filter(BowAimbot::method2339).sorted(Comparator.comparingDouble(a::method2340)).collect(Collectors.toList());
        if (a2.size() <= 0) {
            return null;
        }
        return (EntityLivingBase)a2.get(0);
    }

    /*
     * WARNING - void declaration
     */
    private float[] method2344(Entity a) {
        void a2;
        BowAimbot a3;
        double d = a3.mc.thePlayer.getDistanceToEntity(a);
        Entity entity = a;
        double a4 = a.lastTickPosX + (entity.lastTickPosX - a.motionX) * (d * 0.8);
        Entity entity2 = a;
        double a5 = entity.posZ + (entity2.posZ - a.prevPosZ) * (a2 * 0.8);
        double a6 = a4 - a3.mc.thePlayer.statWriter;
        double a7 = a5 - a3.mc.thePlayer.limbSwingAmount;
        double a8 = entity2.motionY + 1.0 - (a3.mc.thePlayer.renderOffsetY + (double)a3.mc.thePlayer.getAbsorptionAmount());
        double d2 = a6;
        double d3 = a7;
        double a9 = Math.sqrt(d2 * d2 + d3 * d3);
        float a10 = (float)(Math.atan2(a7, a6) * 180.0 / Math.PI) - 90.0f;
        float a11 = -Class1454.method1105((float)a9, (float)a8, 1.0f);
        float[] fArray = new float[2];
        fArray[0] = a10;
        fArray[1] = a11;
        return fArray;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        BowAimbot a2;
        if (a.isFlag2()) {
            return;
        }
        EntityLivingBase a3 = a2.method2343();
        if (a3 == null) {
            return;
        }
        if (a2.mc.thePlayer.inventory.getItemStack() != null && a2.mc.thePlayer.inventory.getItemStack().getItem() instanceof ItemBow) {
            float[] a4 = a2.method2344(a3);
            PreUpdateEvent preUpdateEvent = a;
            preUpdateEvent.method1852(a4[0]);
            preUpdateEvent.method1850(a4[1]);
        }
    }
}

