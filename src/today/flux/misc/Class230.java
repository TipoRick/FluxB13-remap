/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class996;

public class Class230 {
    private final Class996[] array;
    private int intValue;
    private int intValue2;
    public int intValue3;
    private boolean flag;
    private int intValue4;
    public int intValue5;
    private final Font font;

    public static String method106(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 1;
        int n4 = n2;
        int n5 = 2 << 3 ^ 4;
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

    public int method107(String a) {
        Class230 a2;
        int n;
        int a3 = 1;
        char[] cArray = a.toCharArray();
        int n2 = cArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            if (cArray[n] == '\n') {
                ++a3;
            }
            n3 = ++n;
        }
        return a2.intValue2 * a3;
    }

    public void method108(String a, double a2, double a3, Color a4, boolean a5) {
        int a6;
        Class230 a7;
        a2 -= 3.0;
        a3 -= 1.0;
        GL11.glPushMatrix();
        Class230 class230 = a7;
        GlStateManager.disableLight(class230.intValue4);
        class230.method109(a5 ? new Color(0.05f, 0.05f, 0.05f, (float)a4.getAlpha() / 255.0f) : a4);
        int a8 = a.length();
        int n = a6 = 0;
        while (n < a8) {
            char a9 = a.charAt(a6);
            if (a9 < a7.array.length && a9 >= '\u0000') {
                double d = a2;
                a7.method111(a9, (float)d, (float)a3);
                a2 = d + (double)(a7.array[a9].intValue3 - a7.intValue);
            }
            n = ++a6;
        }
        GL11.glPopMatrix();
    }

    public void method109(Color a) {
        Color color = a;
        float a2 = (float)color.getRed() / 255.0f;
        float a3 = (float)color.getGreen() / 255.0f;
        float a4 = (float)color.getBlue() / 255.0f;
        float a5 = (float)color.getAlpha() / 255.0f;
        GL11.glColor4f((float)a2, (float)a3, (float)a4, (float)a5);
    }

    public int method110(String a) {
        int n;
        int a2 = 0;
        char[] cArray = a.toCharArray();
        int n2 = cArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Class230 a3;
            char a4 = cArray[n];
            if (a4 < a3.array.length && a4 >= '\u0000') {
                a2 += a3.array[a4].intValue3 - a3.intValue;
            }
            n3 = ++n;
        }
        return a2;
    }

    public void method111(char a, float a2, float a3) throws ArrayIndexOutOfBoundsException {
        try {
            Class230 a4;
            a4.method116(a2, a3, a4.array[a].intValue3, a4.array[a].intValue4, a4.array[a].intValue2, a4.array[a].intValue, a4.array[a].intValue3, a4.array[a].intValue4);
            return;
        }
        catch (Exception a5) {
            a5.printStackTrace();
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void method112(boolean a) {
        int a2;
        void a3;
        Class230 a4;
        if (a4.font.getSize() <= 15) {
            Class230 class230 = a4;
            class230.intValue5 = 256;
            class230.intValue3 = 256;
        }
        if (a4.font.getSize() <= 43) {
            Class230 class230 = a4;
            class230.intValue5 = 512;
            class230.intValue3 = 512;
        } else if (a4.font.getSize() <= 91) {
            Class230 class230 = a4;
            class230.intValue5 = 1024;
            class230.intValue3 = 1024;
        } else {
            a4.intValue5 = 2048;
            a4.intValue3 = 2048;
        }
        Class230 class230 = a4;
        BufferedImage a5 = new BufferedImage(class230.intValue5, class230.intValue3, 2);
        Graphics2D graphics2D = (Graphics2D)a5.getGraphics();
        void v4 = a3;
        a3.setFont(a4.font);
        void v5 = a3;
        v4.setColor(new Color(255, 255, 255, 0));
        Class230 class2302 = a4;
        v4.fillRect(0, 0, class2302.intValue5, class2302.intValue3);
        v4.setColor(Color.white);
        int a6 = 0;
        int a7 = 0;
        int a8 = 0;
        int n = a2 = 0;
        while (true) {
            void a9;
            if (n >= 2048) break;
            char a10 = (char)a2;
            BufferedImage a11 = a4.method113(a10, a);
            Class996 class996 = new Class996(a4, null);
            void v8 = a9;
            v8.intValue3 = a11.getWidth();
            v8.intValue4 = a11.getHeight();
            if (a7 + a9.intValue3 >= a4.intValue5) {
                a7 = 0;
                a8 += a6;
                a6 = 0;
            }
            void v9 = a9;
            v9.intValue2 = a7;
            v9.intValue = a8;
            if (a9.intValue4 > a4.intValue2) {
                a4.intValue2 = a9.intValue4;
            }
            if (a9.intValue4 > a6) {
                a6 = a9.intValue4;
            }
            a4.array[a2] = a9;
            a3.drawImage(a11, a7, a8, null);
            a7 += a9.intValue3;
            n = ++a2;
        }
        try {
            a4.intValue4 = TextureUtil.uploadTextureImageAllocate(TextureUtil.glGenTextures(), a5, true, true);
            return;
        }
        catch (NullPointerException a22) {
            a22.printStackTrace();
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public Class230(Font font, boolean bl) {
        void a;
        void a2;
        Class230 a3;
        Class230 class230 = a3;
        a3.intValue5 = 1024;
        class230.intValue3 = 1024;
        class230.array = new Class996[2048];
        Class230 class2302 = a3;
        Class230 class2303 = a3;
        class2303.intValue2 = -1;
        class2303.intValue = 8;
        class2302.font = a2;
        class2302.flag = a;
        a3.intValue = 6;
        a3.method112((boolean)a);
    }

    private BufferedImage method113(char a, boolean a2) {
        Graphics2D graphics2D;
        int a3;
        Class230 a4;
        Graphics2D graphics2D2;
        Graphics2D a5 = (Graphics2D)new BufferedImage(1, 1, 2).getGraphics();
        if (a2) {
            Graphics2D graphics2D3 = a5;
            graphics2D2 = graphics2D3;
            graphics2D3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        } else {
            Graphics2D graphics2D4 = a5;
            graphics2D2 = graphics2D4;
            graphics2D4.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        }
        graphics2D2.setFont(a4.font);
        FontMetrics a6 = a5.getFontMetrics();
        int a7 = a6.charWidth(a) + 7;
        if (a7 <= 0) {
            a7 = 7;
        }
        if ((a3 = a6.getHeight() + 1) <= 0) {
            a3 = a4.font.getSize();
        }
        BufferedImage a8 = new BufferedImage(a7, a3, 2);
        Graphics2D a9 = (Graphics2D)a8.getGraphics();
        if (a2) {
            Graphics2D graphics2D5 = a9;
            graphics2D = graphics2D5;
            graphics2D5.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        } else {
            Graphics2D graphics2D6 = a9;
            graphics2D = graphics2D6;
            graphics2D6.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        }
        graphics2D.setFont(a4.font);
        Graphics2D graphics2D7 = a9;
        graphics2D7.setColor(Color.WHITE);
        int a10 = 3;
        boolean a11 = true;
        graphics2D7.drawString(String.valueOf(a), 3, 1 + a6.getAscent());
        return a8;
    }

    public boolean isFlag() {
        Class230 a;
        return a.flag;
    }

    public void method115(boolean a) {
        Class230 a2;
        if (a2.flag != a) {
            a2.flag = a;
            a2.method112(a);
        }
    }

    private void method116(float a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        Class230 a9;
        float a10 = a5 / (float)a9.intValue5;
        float a11 = a6 / (float)a9.intValue3;
        float a12 = a7 / (float)a9.intValue5;
        float a13 = a8 / (float)a9.intValue3;
        GL11.glBegin((int)4);
        GL11.glTexCoord2f((float)(a10 + a12), (float)a11);
        GL11.glVertex2d((double)(a + a3), (double)a2);
        GL11.glTexCoord2f((float)a10, (float)a11);
        GL11.glVertex2d((double)a, (double)a2);
        GL11.glTexCoord2f((float)a10, (float)(a11 + a13));
        GL11.glVertex2d((double)a, (double)(a2 + a4));
        GL11.glTexCoord2f((float)a10, (float)(a11 + a13));
        GL11.glVertex2d((double)a, (double)(a2 + a4));
        GL11.glTexCoord2f((float)(a10 + a12), (float)(a11 + a13));
        GL11.glVertex2d((double)(a + a3), (double)(a2 + a4));
        GL11.glTexCoord2f((float)(a10 + a12), (float)a11);
        GL11.glVertex2d((double)(a + a3), (double)a2);
        GL11.glEnd();
    }

    public Font getFont() {
        Class230 a;
        return a.font;
    }

    /*
     * WARNING - void declaration
     */
    public Class230(Font font, boolean bl, int n) {
        void a;
        void a2;
        void a3;
        Class230 a4;
        Class230 class230 = a4;
        a4.intValue5 = 1024;
        class230.intValue3 = 1024;
        class230.array = new Class996[2048];
        Class230 class2302 = a4;
        Class230 class2303 = a4;
        class2303.intValue2 = -1;
        class2303.intValue = 8;
        class2302.font = a3;
        class2302.flag = a2;
        a4.intValue = a;
        if (a4.intValue == 0) {
            a4.intValue = 8;
        }
        a4.method112((boolean)a2);
    }

    public int getIntValue2() {
        Class230 a;
        return a.intValue2;
    }
}

