/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSnooper$List;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;

public class GuiSnooper
extends GuiScreen {
    private final List field_146604_g;
    private GuiButton field_146605_t;
    private GuiSnooper$List field_146606_s;
    private final GameSettings game_settings_2;
    private String[] field_146607_r;
    private String field_146610_i;
    private final List field_146609_h;
    private final GuiScreen field_146608_a;

    @Override
    public void initGui() throws IOException {
        GuiSnooper a;
        GuiSnooper guiSnooper = a;
        super.handleKeyboardInput();
        guiSnooper.field_146606_s.bindAmountScrolled();
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiSnooper a2;
            if (a.width == 2) {
                GuiSnooper guiSnooper = a2;
                guiSnooper.game_settings_2.loadOptions();
                guiSnooper.game_settings_2.loadOptions();
                ((Minecraft)((Object)guiSnooper.field_146606_s)).displayGuiScreen(a2.field_146608_a);
            }
            if (a.width == 1) {
                a2.game_settings_2.method2905(GameSettings$Options.gameSettings$Options10, 1);
                a2.field_146605_t.displayString = a2.game_settings_2.getKeyBinding(GameSettings$Options.gameSettings$Options10);
            }
        }
    }

    public static List access$000(GuiSnooper a) {
        return a.field_146604_g;
    }

    /*
     * WARNING - void declaration
     */
    public GuiSnooper(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        GuiSnooper a2;
        GuiSnooper guiSnooper = a2;
        a2.field_146609_h = Lists.newArrayList();
        a2.field_146604_g = Lists.newArrayList();
        guiSnooper.field_146608_a = a;
        guiSnooper.game_settings_2 = gameSettings;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        int n3;
        void a;
        void a2;
        void a3;
        GuiSnooper a4;
        GuiSnooper guiSnooper = a4;
        GuiSnooper guiSnooper2 = a4;
        guiSnooper2();
        guiSnooper2.field_146606_s.drawScreen((int)a3, (int)a2, (float)a);
        GuiSnooper guiSnooper3 = a4;
        guiSnooper.drawCenteredString(guiSnooper.fontRendererObj, guiSnooper3.field_146610_i, guiSnooper3.eventButton / 2, 8, 0xFFFFFF);
        int a5 = 22;
        String[] stringArray = guiSnooper.field_146607_r;
        int n4 = guiSnooper.field_146607_r.length;
        int n5 = n3 = 0;
        while (n5 < n4) {
            void a6;
            String string = stringArray[n3];
            GuiSnooper guiSnooper4 = a4;
            guiSnooper4.drawCenteredString(a4.fontRendererObj, (String)a6, guiSnooper4.eventButton / 2, a5, 0x808080);
            a5 += a4.fontRendererObj.FONT_HEIGHT;
            n5 = ++n3;
        }
        super.drawScreen((int)a3, (int)a2, (float)a);
    }

    @Override
    public void handleMouseInput() {
        Map.Entry a;
        Iterator iterator;
        GuiSnooper a2;
        Iterator iterator2;
        a2.field_146610_i = I18n.format("options.snooper.title", new Object[0]);
        String a3 = I18n.format("options.snooper.desc", new Object[0]);
        ArrayList a4 = Lists.newArrayList();
        Iterator iterator3 = iterator2 = a2.fontRendererObj.listFormattedStringToWidth(a3, a2.eventButton - 30).iterator();
        while (iterator3.hasNext()) {
            Object a5 = iterator2.next();
            a4.add((String)a5);
            iterator3 = iterator2;
        }
        ArrayList arrayList = a4;
        a2.field_146607_r = arrayList.toArray(new String[arrayList.size()]);
        GuiSnooper guiSnooper = a2;
        guiSnooper.field_146609_h.clear();
        guiSnooper.field_146604_g.clear();
        a2.field_146605_t = new GuiButton(1, a2.eventButton / 2 - 152, a2.width - 30, 150, 20, a2.game_settings_2.getKeyBinding(GameSettings$Options.gameSettings$Options10));
        guiSnooper.buttonList.add(a2.field_146605_t);
        a2.buttonList.add(new GuiButton(2, a2.eventButton / 2 + 2, a2.width - 30, 150, 20, I18n.format("gui.done", new Object[0])));
        boolean a6 = ((Minecraft)((Object)a2.field_146606_s)).getIntegratedServer() != null && ((Minecraft)((Object)a2.field_146606_s)).getIntegratedServer().av() != null;
        Iterator iterator4 = iterator = new TreeMap(((Minecraft)((Object)a2.field_146606_s)).getPlayerUsageSnooper().getCurrentStats()).entrySet().iterator();
        while (iterator4.hasNext()) {
            a = iterator.next();
            a2.field_146609_h.add((a6 ? "C " : "") + (String)a.getKey());
            GuiSnooper guiSnooper2 = a2;
            guiSnooper2.field_146604_g.add(guiSnooper2.fontRendererObj.wrapFormattedStringToWidth((String)a.getValue(), a2.eventButton - 220));
            iterator4 = iterator;
        }
        if (a6) {
            iterator = new TreeMap(((Minecraft)((Object)a2.field_146606_s)).getIntegratedServer().av().getCurrentStats()).entrySet().iterator();
            Iterator iterator5 = iterator;
            while (iterator5.hasNext()) {
                a = iterator.next();
                a2.field_146609_h.add(new StringBuilder().insert(0, "S ").append((String)a.getKey()).toString());
                GuiSnooper guiSnooper3 = a2;
                guiSnooper3.field_146604_g.add(guiSnooper3.fontRendererObj.wrapFormattedStringToWidth((String)a.getValue(), a2.eventButton - 220));
                iterator5 = iterator;
            }
        }
        a2.field_146606_s = new GuiSnooper$List(a2);
    }

    public static List access$100(GuiSnooper a) {
        return a.field_146609_h;
    }
}

