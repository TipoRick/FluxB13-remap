/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.File;
import net.minecraft.client.resources.AbstractResourcePack;
import today.flux.misc.Class3104;
import today.flux.misc.Class491;
import today.flux.utility.ReflectionUtil;

public class Class834 {
    private static Class3104 class3104 = new Class3104(AbstractResourcePack.class);
    private static boolean flag;
    private static Class491 class491;

    public static File method2261(AbstractResourcePack a) {
        block3: {
            if (flag) {
                try {
                    return a.resourcePackFile;
                }
                catch (IllegalAccessError a2) {
                    flag = false;
                    if (class491.method2144()) break block3;
                    throw a2;
                }
            }
        }
        return (File)ReflectionUtil.method2652(a, class491);
    }

    static {
        class491 = new Class491(class3104, "resourcePackFile");
        flag = true;
    }

    public Class834() {
        Class834 a;
    }
}

