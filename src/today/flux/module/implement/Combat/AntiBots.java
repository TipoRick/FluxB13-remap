/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;
import today.flux.event.Event365;
import today.flux.event.RespawnEvent;
import today.flux.misc.Class1317;
import today.flux.misc.Class1475;
import today.flux.misc.Class1671;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.ModeValue;
import today.flux.utility.ChatUtils;
import today.flux.utility.Wrapper;

public class AntiBots
extends Module {
    public static ModeValue mode;
    private List list;
    private List list2;
    private HashMap map;
    private HashMap map2;

    public AntiBots() {
        super("AntiBots", Category.category4, mode);
        AntiBots a;
        AntiBots antiBots = a;
        a.map = new HashMap();
        AntiBots antiBots2 = a;
        antiBots.map2 = new HashMap();
        AntiBots antiBots3 = a;
        a.list = new ArrayList();
        AntiBots antiBots4 = a;
        a.list2 = new ArrayList();
        a.setEnabled(true);
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        AntiBots a2;
        AntiBots antiBots = a2;
        antiBots.map.clear();
        antiBots.list.clear();
        antiBots.map2.clear();
        antiBots.list2.clear();
    }

    private boolean method6(EntityPlayer a) {
        if (a.isInvisible()) {
            return false;
        }
        for (EntityPlayer a2 : Class1671.method1628()) {
            if (a2 == a || !a2.isInvisible() || !((double)a.getDistanceToEntity(a2) < 3.0)) continue;
            return true;
        }
        return false;
    }

    public boolean method7(EntityLivingBase a) {
        block19: {
            block20: {
                AntiBots a2;
                if (a == null) {
                    return true;
                }
                if (a == Wrapper.mc.thePlayer) {
                    return true;
                }
                if (!(a instanceof EntityPlayer)) {
                    return false;
                }
                if (a.maxHurtTime > 0) {
                    return true;
                }
                if (!a.isPlayerSleeping()) {
                    return true;
                }
                if (a.getSoundPitch() < 0.0f) {
                    return true;
                }
                if (a.prevMovedDistance != false) {
                    return true;
                }
                if (a.canBeCollidedWith()) {
                    return true;
                }
                if (mode.getValue().equals("BrokenID") && a.getPortalCooldown() > 1000000) {
                    return true;
                }
                if ((mode.getValue().equals("Invisible") || mode.getValue().equals("Basic") || mode.getValue().equals("Hypixel")) && !AntiBots.method11(a)) {
                    return true;
                }
                if (mode.getValue().equals("Basic") || mode.getValue().equals("Advanced")) {
                    if (((EntityPlayer)a).capabilities <= 80) {
                        return true;
                    }
                }
                if (mode.getValue().equals("Advanced") && !a2.list.contains(a.getPortalCooldown())) {
                    return true;
                }
                if (mode.getValue().equals("Enclose") && a2.method6((EntityPlayer)a)) {
                    return true;
                }
                if (mode.getValue().equals("Hypixel") && a.isInvisible() && Class1317.method767(a)) {
                    return true;
                }
                if ((mode.getValue().equals("Hypixel") || mode.getValue().equals("Invisible")) && a2.list2.contains(a.getPortalCooldown())) {
                    return true;
                }
                if (!mode.getValue().equals("Hypixel2")) break block19;
                if (!a2.map.containsKey(EnumChatFormatting.getTextWithoutFormattingCodes(a.getSplashSound()))) break block20;
                if ((Integer)a2.map.get(EnumChatFormatting.getTextWithoutFormattingCodes(a.getSplashSound())) >= 180) break block19;
            }
            return true;
        }
        return false;
    }

    public void method8() {
    }

    private boolean method9(EntityPlayer a) {
        AntiBots a2;
        Class1475 a3 = new Class1475((double)a2.mc.thePlayer.statWriter, a2.mc.thePlayer.renderOffsetY, a2.mc.thePlayer.limbSwingAmount);
        Class1475 a4 = new Class1475(a.movedDistance, a.renderOffsetY, a.limbSwingAmount);
        if (a.capabilities <= 20 && a.renderOffsetY - a2.mc.thePlayer.renderOffsetY > 8.0 && a3.method1178(a4) < 3.5) {
            return true;
        }
        return false;
    }

    static {
        String[] stringArray = new String[7];
        stringArray[0] = "Basic";
        stringArray[1] = "Advanced";
        stringArray[2] = "Hypixel";
        stringArray[3] = "Hypixel2";
        stringArray[4] = "BrokenID";
        stringArray[5] = "Invisible";
        stringArray[6] = "Enclose";
        mode = new ModeValue("AntiBots", "Mode", "Basic", stringArray);
    }

    public void method10() {
    }

    public static boolean method11(EntityLivingBase a) {
        for (NetworkPlayerInfo a2 : Wrapper.mc.getNetHandler().getPlayerInfoMap()) {
            if (a2 == null || a2.getGameProfile() == null || !a2.getGameProfile().getName().contains(a.getSplashSound())) continue;
            return true;
        }
        return false;
    }

    private boolean method12(EntityPlayer a) {
        AntiBots a2;
        if (a.xpCooldown != 0 && !a2.list.contains(a.getPortalCooldown())) {
            return true;
        }
        return false;
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        Iterator iterator;
        AntiBots a2;
        EntityPlayer a32;
        if (mode.getValue().equals("Invisible")) {
            for (EntityPlayer a32 : Class1671.method1628()) {
                if (!a2.map2.containsKey(a32.getPortalCooldown())) continue;
                if ((Integer)a2.map2.get(a32.getPortalCooldown()) <= 40 || !Class1317.method767(a32)) continue;
                a2.list2.add(a32.getPortalCooldown());
                ChatUtils.method1048(new StringBuilder().insert(0, "removed Invisible bot (name:").append(a32.getDisplayName().getUnformattedTextForChat()).append(")").toString());
            }
        }
        if (mode.getValue().equals("Hypixel")) {
            iterator = Class1671.method1628().iterator();
            block1: while (true) {
                Iterator iterator2 = iterator;
                while (iterator2.hasNext()) {
                    a32 = (EntityPlayer)iterator.next();
                    if (!a2.method9(a32)) continue block1;
                    if (a2.list2.contains(a32.getPortalCooldown())) {
                        iterator2 = iterator;
                        continue;
                    }
                    a2.list2.add(a32.getPortalCooldown());
                    ChatUtils.method1048(new StringBuilder().insert(0, "detected watchdog bot (name:").append(a32.getDisplayName().getUnformattedTextForChat()).append(")").toString());
                    iterator2 = iterator;
                }
                break;
            }
        }
        a2.list.addAll(Class1671.method1628().stream().filter(a2::method12).map(Entity::getPortalCooldown).collect(Collectors.toList()));
        iterator = Class1671.method1628().iterator();
        while (iterator.hasNext()) {
            a32 = (EntityPlayer)iterator.next();
            if (!a2.map2.containsKey(a32.getPortalCooldown())) {
                a2.map2.put(a32.getPortalCooldown(), 0);
            }
            if (a32.isInvisible() && Class1317.method767(a32)) {
                a2.map2.put(a32.getPortalCooldown(), (Integer)a2.map2.get(a32.getPortalCooldown()) + 1);
                continue;
            }
            a2.map2.put(a32.getPortalCooldown(), 0);
        }
    }

    @EventTarget
    public void onEvent3652(Event365 event365) {
        AntiBots a;
        AntiBots antiBots = this;
        AntiBots antiBots2 = a;
        antiBots2.setDisplayName(antiBots2.getName() + " \u00a7f" + mode.getValue());
        for (EntityPlayer a2 : Class1671.method1628()) {
            String a3 = EnumChatFormatting.getTextWithoutFormattingCodes(a2.getName());
            if (!a.map.containsKey(a3)) {
                a.map.put(a3, 0);
            }
            if (!AntiBots.method11(a2)) continue;
            int a4 = (Integer)a.map.get(a3);
            a.map.remove(a3);
            a.map.put(a3, a4 + 1);
        }
    }
}

