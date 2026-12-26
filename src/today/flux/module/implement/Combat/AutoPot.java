/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import today.flux.event.Event365;
import today.flux.event.MoveEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1339;
import today.flux.misc.Class1393;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;

public class AutoPot
extends Module {
    private Class1528 class1528;
    private boolean flag;
    private Class1528 class15282;
    private int intValue;
    public static FloatValue delay;
    public static BooleanValue regenpot;
    public static FloatValue health;
    public static BooleanValue speedpot;
    private boolean flag2;
    public static BooleanValue jump;

    @EventTarget
    public void onEvent365(Event365 a) {
        AutoPot a2;
        if (a2.intValue.currentScreen != null) {
            return;
        }
        int a3 = a2.method359();
        if (a3 != -1) {
            if (a3 > 8) {
                if (a2.intValue.thePlayer.prevRenderArmPitch % 4 == false) {
                    AutoPot autoPot = a2;
                    autoPot.method358(a3, Class1339.method789(autoPot.intValue));
                }
            }
        }
    }

    @EventTarget
    private void onEvent1669(UpdateEvent a) {
        AutoPot a2;
        if (!a2.flag) {
            return;
        }
        a2.flag = false;
        int a3 = a2.method359();
        if (a3 != -1 && a2.class15282.method1328(delay.getFloatValue().floatValue()) && a2.intValue.thePlayer.sprintingTicksLeft != 0) {
            int a4 = a2.intValue.thePlayer.inventory.currentItem;
            if (a3 < 9) {
                AutoPot autoPot = a2;
                autoPot.intValue.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(a3));
                autoPot.intValue.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(a2.intValue.thePlayer.inventory.getItemStack()));
                autoPot.intValue.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(a4));
                a2.intValue.thePlayer.inventory.currentItem = a4;
                a2.class15282.method1330();
                a2.intValue = a3;
            }
        }
    }

    @EventTarget
    private void onEvent137(MoveEvent a) {
        AutoPot a2;
        if (a2.flag2) {
            MoveEvent moveEvent = a;
            a2.intValue.thePlayer.flyToggleTimer = 0.0;
            a2.intValue.thePlayer.prevPosX = 0.0;
            moveEvent.doubleValue = 0.0;
            moveEvent.doubleValue2 = 0.0;
            if (a2.class1528.method1328(100.0) && a2.intValue.thePlayer.xpCooldown) {
                a2.flag2 = false;
            }
        }
    }

    private boolean method356(int a) {
        AutoPot a2;
        Iterator iterator = a2.intValue.thePlayer.getActivePotionEffects().iterator();
        while (iterator.hasNext()) {
            if (((PotionEffect)iterator.next()).getDuration() != a) continue;
            return true;
        }
        return false;
    }

    public AutoPot() {
        super("AutoPot", Category.category4, false, new SubModule[0]);
        AutoPot a;
        AutoPot autoPot = a;
        autoPot.class15282 = new Class1528();
        AutoPot autoPot2 = a;
        autoPot.class1528 = new Class1528();
    }

    @EventTarget(\ue680=1)
    private void onEvent2047(PreUpdateEvent a) {
        block1: {
            block4: {
                AutoPot autoPot;
                AutoPot a2;
                block3: {
                    block2: {
                        if (a.isFlag2()) {
                            a2.flag = false;
                            return;
                        }
                        if (a2.method359() == -1 || !a2.class15282.method1328(delay.getFloatValue().floatValue())) break block1;
                        if (!jump.getValue().booleanValue() || Class1393.method869()) break block2;
                        a.method1850(-89.5f);
                        a2.flag2 = true;
                        if (!a2.intValue.thePlayer.xpCooldown) break block3;
                        AutoPot autoPot2 = a2;
                        autoPot = autoPot2;
                        autoPot2.intValue.thePlayer.preparePlayerToSpawn();
                        autoPot2.class1528.method1330();
                        break block4;
                    }
                    a.method1850(89.5f);
                }
                autoPot = a2;
            }
            autoPot.flag = true;
        }
    }

    static {
        health = new FloatValue("AutoPot", "Health", 13.0f, 1.0f, 20.0f, 1.0f, "hp");
        delay = new FloatValue("AutoPot", "Delay", 500.0f, 100.0f, 1500.0f, 50.0f, "ms");
        jump = new BooleanValue("AutoPot", "Jump", false);
        regenpot = new BooleanValue("AutoPot", "RegenPot", true);
        speedpot = new BooleanValue("AutoPot", "SpeedPot", false);
    }

    private void method358(int a, int a2) {
        AutoPot a3;
        a3.intValue.playerController.windowClick(a3.intValue.thePlayer.openContainer.dragMode, a, a2, 2, a3.intValue.thePlayer);
    }

    private int method359() {
        List a;
        ItemStack a2;
        Item a3;
        AutoPot a4;
        int a5;
        int n = a5 = 0;
        while (true) {
            if (n >= 36) break;
            if (a4.intValue.thePlayer.inventory.mainInventory[a5] != null && (a3 = (a2 = a4.intValue.thePlayer.inventory.mainInventory[a5]).getItem()) instanceof ItemPotion) {
                a = ((ItemPotion)a3).getEffects(a2);
                for (PotionEffect a6 : a) {
                    if (!(a4.intValue.thePlayer.getSoundPitch() < health.getFloatValue().floatValue()) || a6.getDuration() != Potion.field_180143_D.id && (!regenpot.getValue().booleanValue() || a6.getDuration() != Potion.regeneration.id || a4.method356(Potion.regeneration.id))) continue;
                    return a5;
                }
            }
            n = ++a5;
        }
        int n2 = a5 = 0;
        while (true) {
            if (n2 >= 36) break;
            if (a4.intValue.thePlayer.inventory.mainInventory[a5] != null && (a3 = (a2 = a4.intValue.thePlayer.inventory.mainInventory[a5]).getItem()) instanceof ItemPotion) {
                a = ((ItemPotion)a3).getEffects(a2);
                for (PotionEffect a6 : a) {
                    if (a6.getDuration() != Potion.harm.id || !speedpot.getValue().booleanValue() || a4.method356(Potion.harm.id)) continue;
                    return a5;
                }
            }
            n2 = ++a5;
        }
        return -1;
    }
}

