/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.util.EnumChatFormatting;
import today.flux.Flux;
import today.flux.gui.Class1235;
import today.flux.gui.Class379;
import today.flux.gui.altMgr.AddAltScreen;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.gui.altMgr.DirectLoginScreen;
import today.flux.gui.altMgr.EditAltScreen;
import today.flux.misc.Class1001;
import today.flux.misc.Class1156;
import today.flux.misc.Class1926;
import today.flux.misc.Class483;

public class Class1783
extends GuiScreen {
    private GuiScreen guiScreen;
    public static AltManagerScreen altManagerScreen;

    /*
     * Unable to fully structure code
     */
    public void method2404() {
        v0 = (GuiButton)a.buttonList.get(0);
        if (AltManagerScreen.list.isEmpty()) ** GOTO lbl-1000
        if (Class1783.altManagerScreen.method279() != -1) {
            v1 = true;
        } else lbl-1000:
        // 2 sources

        {
            v1 = false;
        }
        v0.enabled = v1;
        v2 = (GuiButton)a.buttonList.get(3);
        if (AltManagerScreen.list.isEmpty()) ** GOTO lbl-1000
        if (Class1783.altManagerScreen.method279() != -1) {
            v3 = true;
        } else lbl-1000:
        // 2 sources

        {
            v3 = false;
        }
        v2.enabled = v3;
        v4 = (GuiButton)a.buttonList.get(5);
        if (AltManagerScreen.list.isEmpty()) ** GOTO lbl-1000
        if (Class1783.altManagerScreen.method279() != -1) {
            v5 = true;
        } else lbl-1000:
        // 2 sources

        {
            v5 = false;
        }
        v4.enabled = v5;
        v6 = (GuiButton)a.buttonList.get(6);
        if (AltManagerScreen.list.isEmpty()) ** GOTO lbl-1000
        if (Class1783.altManagerScreen.method279() != -1) {
            v7 = true;
        } else lbl-1000:
        // 2 sources

        {
            v7 = false;
        }
        v6.enabled = v7;
    }

    public void method2405(boolean a, int a2) {
        Class1783 a3;
        if (a2 == 1) {
            if (a) {
                AltManagerScreen.list.remove(altManagerScreen.method279());
                AltManagerScreen.method278();
                Flux.fluxClient.getAltStorage().method2759();
            }
            a3.mc.displayGuiScreen(a3);
        }
        if (a2 == 2) {
            if (a) {
                AltManagerScreen.list.clear();
                AltManagerScreen.method278();
                Flux.fluxClient.getAltStorage().method2759();
            }
            a3.mc.displayGuiScreen(a3);
        }
    }

    public void method2406(int a, int a2, int a3) throws IOException {
        Class1783 a4;
        block2: {
            block3: {
                if (a2 < 36) break block2;
                if (a2 > a4.width - 57) break block2;
                if (a >= a4.eventButton / 2 + 140) break block3;
                if (a > a4.eventButton / 2 - 126) break block2;
            }
            altManagerScreen.method282(-1, '\u0000' != '\u0000', 0, '\u0000');
        }
        super.mouseClicked(a, a2, a3);
    }

    public static Minecraft method2407(Class1783 a) {
        return a.mc;
    }

    public static List method2408(Class1783 a) {
        return a.buttonList;
    }

    public void method2409() {
        Class1783 a;
        altManagerScreen = new AltManagerScreen(a.mc, a);
        altManagerScreen.method2717(7, 8);
        altManagerScreen.method282('\u0000', '\u0000' != '\u0000', 0, '\u0000');
        Class1783 class1783 = a;
        class1783.buttonList.clear();
        class1783.buttonList.add(new GuiButton(0, a.eventButton / 2 - 154, a.width - 52, 100, 20, "Use"));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 50, a.width - 52, 100, 20, "Direct Login"));
        a.buttonList.add(new GuiButton(2, a.eventButton / 2 + 54, a.width - 52, 100, 20, "Generate"));
        a.buttonList.add(new GuiButton(3, a.eventButton / 2 - 154, a.width - 28, 57, 20, "Star"));
        a.buttonList.add(new GuiButton(4, a.eventButton / 2 - 91, a.width - 28, 57, 20, "Add"));
        a.buttonList.add(new GuiButton(5, a.eventButton / 2 - 28, a.width - 28, 57, 20, "Edit"));
        a.buttonList.add(new GuiButton(6, a.eventButton / 2 + 35, a.width - 28, 57, 20, "Delete"));
        a.buttonList.add(new GuiButton(7, a.eventButton / 2 + 97, a.width - 28, 57, 20, "Cancel"));
        a.buttonList.add(new GuiButton(8, 8, 8, 80, 20, "Import Alts"));
        a.buttonList.add(new GuiButton(10, a.eventButton - 88, 8, 80, 20, "MCLeaks"));
        a.buttonList.add(new GuiButton(11, a.eventButton - 172, 8, 80, 20, "Clear All"));
    }

    public void method2410(GuiButton a) {
        Class1783 a2;
        if (!a.enabled) {
            return;
        }
        if (a.width == 0) {
            Class483 a3 = (Class483)AltManagerScreen.list.get(altManagerScreen.method279());
            if (a3.isFlag2()) {
                Class1156.method447(a3.getText3());
                a2.mc.displayGuiScreen(new GuiMultiplayer(a2.guiScreen));
                return;
            }
            String a4 = Class1156.method443(a3.getText3(), a3.method2133());
            System.out.println(new StringBuilder().insert(0, "Result: ").append(a4).toString());
            if (a4 == null) {
                Class1783 class1783 = a2;
                class1783.mc.displayGuiScreen(new GuiMultiplayer(a2.guiScreen));
                a3.method2138(class1783.mc.getSession().getUsername());
                Flux.fluxClient.getAltStorage().method2759();
                return;
            }
        } else {
            if (a.width == 1) {
                a2.mc.displayGuiScreen(new DirectLoginScreen(a2));
                return;
            }
            if (a.width == 2) {
                ((GuiButton)a2.buttonList.get((int)2)).enabled = false;
                Class1783 a5 = a2;
                new Thread(new Class1001(a2, a5)).start();
                return;
            }
            if (a.width == 3) {
                Class483 a6;
                a6.setFlag3(!(a6 = (Class483)AltManagerScreen.list.get(altManagerScreen.method279())).isFlag3());
                AltManagerScreen.method278();
                Flux.fluxClient.getAltStorage().method2759();
                return;
            }
            if (a.width == 4) {
                a2.mc.displayGuiScreen(new AddAltScreen(a2));
                return;
            }
            if (a.width == 5) {
                Class483 a7 = (Class483)AltManagerScreen.list.get(altManagerScreen.method279());
                a2.mc.displayGuiScreen(new EditAltScreen(a2, a7));
                return;
            }
            if (a.width == 6) {
                Class483 a8 = (Class483)AltManagerScreen.list.get(altManagerScreen.method279());
                String a9 = "Are you sure you want to remove this alt?";
                String a10 = new StringBuilder().insert(0, "\"").append(a8.method2140()).append("\" will be lost forever.").toString();
                a2.mc.displayGuiScreen(new GuiYesNo(a2, a9, a10, "Delete", "Cancel", 1));
                return;
            }
            if (a.width == 7) {
                Class1783 class1783 = a2;
                class1783.mc.displayGuiScreen(class1783.guiScreen);
                return;
            }
            if (a.width == 8) {
                new Thread(new Class1926(a2)).start();
                return;
            }
            if (a.width == 9) {
                return;
            }
            if (a.width == 10) {
                a2.mc.displayGuiScreen(new Class379(a2));
                return;
            }
            if (a.width == 11) {
                String a11 = "Are you sure you want to remove EVERY alt?";
                String a12 = (Object)((Object)EnumChatFormatting.WHITE) + "" + (Object)((Object)EnumChatFormatting.RED) + "All alts" + (Object)((Object)EnumChatFormatting.BOLD) + " will be lost forever.";
                a2.mc.displayGuiScreen(new GuiYesNo(a2, a11, a12, "Delete All", "Cancel", 2));
                return;
            }
            if (a.width == 12) {
                try {
                    Class<?> a13 = Class.forName("java.awt.Desktop");
                    Object a14 = a13.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
                    Class[] classArray = new Class[1];
                    classArray[0] = URI.class;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = new URI("https://superalts.com/");
                    a13.getMethod("browse", classArray).invoke(a14, objectArray);
                    return;
                }
                catch (Throwable a15) {
                    a15.printStackTrace();
                }
            }
        }
    }

    public void method2411(char a, int a2) {
        block3: {
            Class1783 a3;
            block2: {
                if (a2 == 28) break block2;
                if (a2 != 156) break block3;
            }
            Class1783 class1783 = a3;
            class1783.method2410((GuiButton)class1783.buttonList.get(0));
        }
    }

    public void method2412(int a, int a2, float a3) {
        Class1783 class1783;
        Class1783 a4;
        Class1783 class17832 = a4;
        class17832();
        altManagerScreen.method2723(a, a2, a3);
        Class1783 class17833 = a4;
        class17833.drawCenteredString(class17832.fontRendererObj, new StringBuilder().insert(0, "Current name: \u00a7a").append(Minecraft.getMinecraft().getSession().getUsername()).toString(), class17833.eventButton / 2, 4, 0xFFFFFF);
        class17832.drawCenteredString(class17832.fontRendererObj, new StringBuilder().insert(0, "Alts: ").append(AltManagerScreen.list.size()).toString(), a4.eventButton / 2, 14, 0xA0A0A0);
        class17832.drawCenteredString(class17832.fontRendererObj, new StringBuilder().insert(0, "Premium: ").append(AltManagerScreen.intValue3).append(", Cracked: ").append(AltManagerScreen.intValue2).toString(), a4.eventButton / 2, 24, 0xA0A0A0);
        if (Class1235.map.isEmpty()) {
            ((GuiButton)a4.buttonList.get((int)2)).enabled = false;
            class1783 = a4;
        } else {
            ((GuiButton)a4.buttonList.get((int)2)).enabled = true;
            class1783 = a4;
        }
        super.drawScreen(a, a2, a3);
    }

    public Class1783(GuiScreen guiScreen) {
        Class1783 a;
        a.guiScreen = guiScreen;
    }
}

