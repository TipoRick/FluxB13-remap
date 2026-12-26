/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Player;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Items;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import today.flux.event.PreUpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;

public class AutoEat
extends Module {
    public static BooleanValue eatrottenflesh;
    private int intValue;
    public static FloatValue foodLevel;
    private int intValue2;
    public static BooleanValue eatGapple;

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        AutoEat a2;
        block14: {
            block13: {
                if (a.isFlag2()) {
                    if (a2.intValue2 == -1) {
                        return;
                    }
                }
                if (a2.intValue2 == -1) {
                    int a3;
                    if (Minecraft.getMinecraft().thePlayer.prevRenderArmPitch.isCreativeMode || (float)Minecraft.getMinecraft().thePlayer.getFoodStats().getPrevFoodLevel() >= foodLevel.getFloatValue().floatValue()) {
                        return;
                    }
                    float a4 = 0.0f;
                    a2.intValue = -1;
                    int n = a3 = 0;
                    while (true) {
                        if (n >= 9) break;
                        ItemStack a5 = Minecraft.getMinecraft().thePlayer.inventory.removeStackFromSlot(a3);
                        if (a5 != null) {
                            float a6 = 0.0f;
                            if (a5.getItem() instanceof ItemFood && (eatGapple.getValue().booleanValue() || a5.getItem() != Items.rabbit) && (eatrottenflesh.getValue().booleanValue() || a5.getItem() != Items.chicken)) {
                                a6 = ((ItemFood)a5.getItem()).getSaturationModifier(a5);
                            }
                            if (a6 > a4) {
                                a4 = a6;
                                a2.intValue = a3;
                            }
                        }
                        n = ++a3;
                    }
                    if (a2.intValue == -1) {
                        return;
                    }
                    a2.intValue2 = Minecraft.getMinecraft().thePlayer.inventory.currentItem;
                    return;
                }
                if (Minecraft.getMinecraft().thePlayer.prevRenderArmPitch.isCreativeMode) break block13;
                if (Minecraft.getMinecraft().thePlayer.getFoodStats().getPrevFoodLevel() < 20) break block14;
            }
            a2.method2990();
            return;
        }
        ItemStack a7 = Minecraft.getMinecraft().thePlayer.inventory.removeStackFromSlot(a2.intValue);
        if (a7 == null || !(a7.getItem() instanceof ItemFood)) {
            a2.method2990();
            return;
        }
        Minecraft.getMinecraft().thePlayer.inventory.currentItem = a2.intValue;
        Minecraft.getMinecraft().gameSettings.keyBindTogglePerspective.setPressed(true);
    }

    public AutoEat() {
        super("AutoEat", Category.category7, false, new SubModule[0]);
        AutoEat a;
    }

    static {
        foodLevel = new FloatValue("AutoEat", "Food Level", 10.0f, 1.0f, 20.0f, 1.0f);
        eatGapple = new BooleanValue("AutoEat", "Eat Gapple", false);
        eatrottenflesh = new BooleanValue("AutoEat", "Eat RottenFlesh", false);
    }

    private void method2990() {
        AutoEat a;
        Minecraft.getMinecraft().gameSettings.keyBindTogglePerspective.setPressed(false);
        Minecraft.getMinecraft().thePlayer.inventory.currentItem = a.intValue2;
        a.intValue2 = -1;
    }
}

