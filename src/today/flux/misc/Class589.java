/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.LWJGLException
 *  org.lwjgl.opengl.Display
 */
package today.flux.misc;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;

public class Class589 {
    private static JFrame jFrame;

    public static void method248() {
        if (jFrame != null) {
            jFrame.setExtendedState(6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void method249(DefaultResourcePack a, Logger a2) throws LWJGLException {
        InputStream a3;
        Canvas a4;
        if (!Class589.method251()) {
            return;
        }
        jFrame = new JFrame("Minecraft 1.8");
        Canvas canvas = a4 = new Canvas();
        a4.setBackground(new Color(16, 16, 16));
        Display.setParent((Canvas)canvas);
        Minecraft minecraft = Minecraft.getMinecraft();
        a4.setSize(minecraft.leftClickCounter, minecraft.tempDisplayHeight);
        jFrame.add(a4);
        jFrame.setDefaultCloseOperation(3);
        jFrame.pack();
        jFrame.setLocationRelativeTo(null);
        InputStream a5 = null;
        Object var5_4 = null;
        try {
            DefaultResourcePack defaultResourcePack = a;
            a5 = defaultResourcePack.getInputStream(new ResourceLocation("icons/icon_16x16.png"));
            DefaultResourcePack defaultResourcePack2 = a;
            a3 = defaultResourcePack.getInputStream(new ResourceLocation("icons/icon_32x32.png"));
            ArrayList<BufferedImage> a6 = new ArrayList<BufferedImage>();
            a6.add(ImageIO.read(a5));
            a6.add(ImageIO.read(a3));
            jFrame.setIconImages(a6);
        }
        catch (Exception a7) {
            try {
                a2.error("Couldn't set icon", (Throwable)a7);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(a5);
                IOUtils.closeQuietly((InputStream)a3);
                throw throwable;
            }
            IOUtils.closeQuietly((InputStream)a5);
            IOUtils.closeQuietly((InputStream)a3);
        }
        IOUtils.closeQuietly((InputStream)a5);
        IOUtils.closeQuietly((InputStream)a3);
        jFrame.setVisible(true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void method250(File a) {
        try {
            PrintWriter a2;
            if (!a.getParentFile().exists()) {
                a.getParentFile().mkdirs();
            }
            (a2 = new PrintWriter(new FileWriter(a))).println(Boolean.toString(!Minecraft.inGameHasFocus));
            a2.close();
            return;
        }
        catch (IOException a3) {
            a3.printStackTrace();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean method251() {
        block4: {
            File a = new File(Minecraft.getMinecraft().fileResourcepacks + "/wurst/automaximize.json");
            boolean a2 = false;
            if (!a.exists()) {
                Class589.method250(a);
            }
            try {
                BufferedReader a3 = new BufferedReader(new FileReader(a));
                String a4 = a3.readLine();
                a3.close();
                Minecraft.getMinecraft();
                if (!a4.equals("true") || Minecraft.inGameHasFocus) break block4;
                return true;
            }
            catch (IOException a5) {
                a5.printStackTrace();
                return a2;
            }
        }
        return false;
    }

    public static String method252(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 4 << 4 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ (2 ^ 5);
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

    public Class589() {
        Class589 a;
    }

    public static JFrame method253() {
        return jFrame;
    }
}

