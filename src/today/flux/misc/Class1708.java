/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public class Class1708 {
    private boolean flag;
    private double doubleValue;
    private Minecraft mc;
    private boolean flag2;
    private double doubleValue2;
    public float floatValue;
    public int intValue;
    private double doubleValue3;
    private int intValue2;
    private int intValue3;

    public void method1749(boolean a, int a2, float a3) {
        Class1708 a4;
        if (a4.flag != a) {
            a4.flag2 = false;
        }
        Class1708 class1708 = a4;
        class1708.flag = a;
        class1708.intValue = a2;
        a4.floatValue = a3;
    }

    public void method1750() {
        Class1708 a;
        GL11.glNewList((int)a.intValue3, (int)4864);
    }

    /*
     * WARNING - void declaration
     */
    public void method1751() {
        Class1708 class1708;
        Class1708 a;
        void a2;
        Class1708 class17082 = this;
        Entity entity = class17082.mc.getRenderViewEntity();
        double a3 = entity.posX + (entity.lastTickPosX - entity.posX) * (double)this.floatValue;
        void v1 = a2;
        double a4 = entity.entityRiderPitchDelta + (v1.motionY - a2.entityRiderPitchDelta) * (double)this.floatValue;
        double a5 = v1.entityRiderYawDelta + (a2.posZ - a2.entityRiderYawDelta) * (double)this.floatValue;
        double a6 = (float)(class17082.intValue - this.intValue2) + this.floatValue;
        Class1708 class17083 = a;
        float a7 = (float)(a3 - class17083.doubleValue2 + a6 * 0.03);
        float a8 = (float)(a4 - a.doubleValue3);
        float a9 = (float)(a5 - a.doubleValue);
        GlStateManager.disableRescaleNormal();
        if (class17083.flag) {
            GlStateManager.translate(-a7 / 12.0f, -a8, -a9 / 12.0f);
            class1708 = a;
        } else {
            GlStateManager.translate(-a7, -a8, -a9);
            class1708 = a;
        }
        GlStateManager.setFog(class1708.intValue3);
        GlStateManager.pushMatrix();
        GlStateManager.disableBlend();
    }

    public static String method1752(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 5;
        int cfr_ignored_0 = 4 << 3 ^ (2 ^ 5);
        int n5 = 4 << 3;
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

    public void method1753() {
        Class1708 a;
        GL11.glEndList();
        Class1708 class1708 = a;
        class1708.intValue2 = class1708.intValue;
        class1708.doubleValue2 = class1708.mc.getRenderViewEntity().posX;
        class1708.doubleValue3 = class1708.mc.getRenderViewEntity().entityRiderPitchDelta;
        a.doubleValue = a.mc.getRenderViewEntity().entityRiderYawDelta;
        a.flag2 = true;
        GlStateManager.disableBlend();
    }

    /*
     * WARNING - void declaration
     */
    public Class1708(Minecraft minecraft) {
        void a;
        Class1708 a2;
        Class1708 class1708 = a2;
        Class1708 class17082 = a2;
        Class1708 class17083 = a2;
        Class1708 class17084 = a2;
        a2.flag2 = false;
        class17084.flag = false;
        class17084.intValue3 = -1;
        class17083.intValue2 = 0;
        class17083.doubleValue2 = 0.0;
        class17082.doubleValue3 = 0.0;
        class17082.doubleValue = 0.0;
        class1708.mc = a;
        class1708.intValue3 = GLAllocation.generateDisplayLists(1);
    }

    public boolean method1754() {
        Class1708 a;
        if (!a.flag2) {
            return true;
        }
        Class1708 class1708 = a;
        if (class1708.intValue >= class1708.intValue2 + 20) {
            return true;
        }
        Class1708 class17082 = a;
        Entity a2 = class17082.mc.getRenderViewEntity();
        boolean a3 = class17082.doubleValue3 + (double)a2.getEyeHeight() < 128.0 + (double)(a.mc.gameSettings.streamMicVolume * 128.0f);
        boolean a4 = a2.entityRiderPitchDelta + (double)a2.getEyeHeight() < 128.0 + (double)(a.mc.gameSettings.streamMicVolume * 128.0f);
        if (a4 != a3) {
            return true;
        }
        return false;
    }

    public void method1755() {
        a.flag2 = false;
    }
}

