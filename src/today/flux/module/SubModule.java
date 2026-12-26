/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module;

import net.minecraft.client.Minecraft;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.utility.Wrapper;

public class SubModule {
    private boolean enabled;
    private String name;
    public Minecraft mc;
    private String moduleName;

    public void register() {
        SubModule a;
        SafeRepresenter$RepresentEnum.method240(a);
    }

    /*
     * WARNING - void declaration
     */
    public SubModule(String string, String string2) {
        void a;
        void a2;
        SubModule a3;
        SubModule subModule = a3;
        a3.mc = Wrapper.mc;
        a3.name = a2;
        subModule.moduleName = a;
        subModule.name = string;
    }

    public String getModuleName() {
        SubModule a;
        return a.moduleName;
    }

    public void setModuleName(String a) {
        a.moduleName = a;
    }

    public void setEnabled(boolean a) {
        SubModule a2;
        if (a) {
            a2.enabled = true;
            a2.register();
            return;
        }
        a2.enabled = false;
        a2.unregister();
    }

    public void unregister() {
        SubModule a;
        SafeRepresenter$RepresentEnum.method235(a);
    }

    public String getName() {
        SubModule a;
        return a.name;
    }

    public static String decrypt(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 4;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ 5;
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

    public void setName(String a) {
        a.name = a;
    }

    public boolean isEnabled() {
        SubModule a;
        return a.enabled;
    }
}

