/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.Block;
import today.flux.misc.Class3104;
import today.flux.misc.Class708;
import today.flux.utility.ReflectionUtil;

public class Class6 {
    private static Map map;
    private static Class708 class708;
    private static boolean flag;
    private static Class3104 class3104;

    public static void method1(Block a) {
        if (map.containsKey(a)) {
            int a2 = (Integer)map.get(a);
            Class6.method2(a, a2);
        }
    }

    static {
        class3104 = new Class3104(Block.class);
        class708 = new Class708(class3104, "setLightOpacity");
        flag = true;
        map = new IdentityHashMap();
    }

    public static void method2(Block a, int a2) {
        block4: {
            if (!map.containsKey(a)) {
                Block block = a;
                map.put(block, block.getLightOpacity());
            }
            if (flag) {
                try {
                    a.setLightOpacity(a2);
                    return;
                }
                catch (IllegalAccessError a3) {
                    flag = false;
                    if (class708.method311()) break block4;
                    throw a3;
                }
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a2;
        ReflectionUtil.method2665(a, class708, objectArray);
    }

    public Class6() {
        Class6 a;
    }
}

