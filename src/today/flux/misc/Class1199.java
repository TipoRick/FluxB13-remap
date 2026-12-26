/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import today.flux.misc.Class202;

public class Class1199 {
    private ModelRenderer modelRenderer;
    private float floatValue;
    private int intValue;

    public void method2346(ModelBiped a, float a2) {
        Class1199 a3;
        ModelRenderer a4 = Class202.method2108(a, a3.intValue);
        if (a4 != null) {
            a4.compileDisplayList(a2);
        }
        a3.modelRenderer.render(a2 * a3.floatValue);
    }

    public ModelRenderer getModelRenderer() {
        Class1199 a;
        return a.modelRenderer;
    }

    /*
     * WARNING - void declaration
     */
    public Class1199(int n, float f, ModelRenderer modelRenderer) {
        void a;
        void a2;
        Class1199 a3;
        Class1199 class1199 = a3;
        Class1199 class11992 = a3;
        Class1199 class11993 = a3;
        class11993.intValue = 0;
        class11993.floatValue = 0.0f;
        class11992.modelRenderer = null;
        class11992.intValue = a2;
        class1199.floatValue = a;
        class1199.modelRenderer = modelRenderer;
    }

    public static String method2348(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 5 << 1;
        int n5 = 5 << 4 ^ 5;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}

