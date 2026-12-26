/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumChatFormatting;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.Flux;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.SubModule;
import today.flux.module.value.ModeValue;

public class Module {
    private ModeValue modeSetting;
    private Class1528 timer;
    private boolean registered;
    public Minecraft mc;
    private Category category;
    private String displayName;
    private final List modes;
    private String name;
    private int key;
    public boolean silent;
    private boolean enabled;

    public ModeValue getModeSetting() {
        Module a;
        return a.modeSetting;
    }

    public void setEnabledWithReset(boolean bl) {
        Module a;
        Module module = a;
        module.timer.method1330();
        module.setEnabled(bl);
    }

    private boolean hasMode(String a) {
        Module a2;
        Iterator iterator = a2.modes.iterator();
        while (iterator.hasNext()) {
            if (!((SubModule)iterator.next()).getName().equalsIgnoreCase(a)) continue;
            return true;
        }
        return false;
    }

    public String getName() {
        Module a;
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    public Module(String a, Category a2, boolean a3, SubModule ... a4) {
        int n;
        Module a5;
        Module module = a5;
        Module module2 = a5;
        Module module3 = a5;
        a5.mc = Minecraft.getMinecraft();
        Module module4 = a5;
        module3.timer = new Class1528();
        Module module5 = a5;
        module3.modes = new ArrayList();
        module3.name = a;
        module2.key = 0;
        module2.category = a2;
        module.name = a;
        module.displayName = a;
        a5.registered = a3;
        if (!a5.registered) {
            return;
        }
        SubModule a6 = null;
        SubModule[] subModuleArray = a4;
        int n2 = a4.length;
        int n3 = n = 0;
        while (n3 < n2) {
            SubModule a7 = subModuleArray[n];
            if (a6 == null) {
                a6 = a7;
            }
            a5.addMode(a7);
            n3 = ++n;
        }
        ArrayList<String> a8 = new ArrayList<String>();
        if (!a5.modes.isEmpty()) {
            Iterator iterator;
            Iterator iterator2 = iterator = a5.modes.iterator();
            while (iterator2.hasNext()) {
                void a9;
                SubModule subModule = (SubModule)iterator.next();
                iterator2 = iterator;
                a8.add(a9.getName());
            }
        }
        if (a6 != null) {
            Module module6 = a5;
            ArrayList<String> arrayList = a8;
            a5.modeSetting = new ModeValue(a5.name, "Mode", a6.getName(), arrayList.toArray(new String[arrayList.size()]));
        }
    }

    public static String decrypt(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 ^ 5;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 5;
        int n4 = n2;
        int n5 = 5 << 3 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public boolean isEnabled() {
        Module a;
        return a.enabled;
    }

    public void reloadDelayed(int a) {
        Module a2;
        a2.onDisable();
        new Thread(() -> a2.enableAfterDelay(a)).start();
    }

    public void enable() {
        Module a;
        a.setEnabled(true);
    }

    public void setKey(int a) {
        a.key = a;
    }

    private void enableAfterDelay(int a) {
        Module module;
        Module a2;
        try {
            Thread.sleep(a);
            module = a2;
        }
        catch (InterruptedException interruptedException) {
            module = a2;
        }
        if (module.isEnabled()) {
            a2.onEnable();
        }
    }

    public void onEnable() {
        Module a;
        Module module = a;
        SafeRepresenter$RepresentEnum.method240(module);
        if (module.registered) {
            a.updateModes(true);
        }
    }

    public void setDisplayName(String a) {
        a.displayName = a;
    }

    public boolean isRegistered() {
        Module a;
        return a.registered;
    }

    public void setName(String a) {
        a.name = a;
    }

    public void disable() {
        Module a;
        a.setEnabled(false);
    }

    private void addMode(SubModule a) {
        Module a2;
        if (!a2.hasMode(a.getName())) {
            a2.modes.add(a);
        }
    }

    public void onDisable() {
        Module a;
        Module module = a;
        SafeRepresenter$RepresentEnum.method235(module);
        if (module.registered) {
            a.updateModes(false);
        }
    }

    public String getDisplayName() {
        Module a;
        return a.displayName;
    }

    public String getFormattedName() {
        Module a;
        Module module = a;
        String a2 = module.getDisplayName();
        if (module.getDisplayName().equals(a.getName()) && a.isRegistered()) {
            a2 = new StringBuilder().insert(0, a.getName()).append(" ").append((Object)EnumChatFormatting.DARK_RED).append(a.getModeName()).toString();
        }
        return a2;
    }

    public String getModeName() {
        Module a;
        return a.modeSetting.getValue();
    }

    public void toggle() {
        Module a;
        Module module = a;
        module.setEnabled(!module.enabled);
        NotificationManager.method2308(new StringBuilder().insert(0, a.getName()).append(a.enabled ? (Object)((Object)EnumChatFormatting.BLUE) + " Enabled" : (Object)((Object)EnumChatFormatting.RED) + " Disabled").toString());
        Flux.fluxClient.getAltStorage().method2789();
    }

    public Module(String a, Category a2, ModeValue a3) {
        a4(a, a2, false, new SubModule[0]);
        Module a4;
        a4.modeSetting = a3;
    }

    public boolean setMode(String a) {
        Module a2;
        if (!a2.hasMode(a)) {
            return false;
        }
        for (SubModule a3 : a2.modes) {
            if (!a3.getName().equalsIgnoreCase(a)) continue;
            a2.modeSetting.setValue(a3.getName());
        }
        Module module = a2;
        module.updateModes(module.enabled);
        return true;
    }

    public int getKey() {
        Module a;
        return a.key;
    }

    public void setEnabled(boolean a) {
        Module a2;
        if (a) {
            Module module = a2;
            module.enabled = true;
            module.onEnable();
            if (module.mc.theWorld != null && a2.timer.method1328(100.0) && Flux.toggleSound.getValue().booleanValue() && !a2.silent) {
                Module module2 = a2;
                module2.mc.thePlayer.playSound("random.click", 0.5f, 1.0f);
                module2.timer.method1330();
                return;
            }
        } else {
            Module module = a2;
            module.enabled = false;
            module.onDisable();
            if (module.mc.theWorld != null && a2.timer.method1328(100.0) && Flux.toggleSound.getValue().booleanValue() && !a2.silent) {
                Module module3 = a2;
                module3.mc.thePlayer.playSound("random.click", 0.4f, 0.8f);
                module3.timer.method1330();
            }
        }
    }

    public void updateModes(boolean a) {
        Module a2;
        if (!a2.registered) {
            return;
        }
        for (SubModule a3 : a2.modes) {
            if (!a3.isEnabled()) continue;
            try {
                a3.setEnabled(false);
            }
            catch (Exception a4) {
                a4.printStackTrace();
            }
        }
        Module module = a2;
        if (!module.hasMode(module.modeSetting.getValue())) {
            return;
        }
        if (!a) {
            return;
        }
        for (SubModule a3 : a2.modes) {
            if (!a3.getName().equalsIgnoreCase(a2.modeSetting.getValue())) continue;
            a3.setEnabled(true);
            return;
        }
    }

    public Category getCategory() {
        Module a;
        return a.category;
    }
}

