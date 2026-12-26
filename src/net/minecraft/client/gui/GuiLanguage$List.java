/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.Language;
import net.minecraft.client.settings.GameSettings$Options;

public class GuiLanguage$List
extends GuiSlot {
    public final GuiLanguage field_148178_k;
    private final Map languageMap;
    private final List langCodeList;

    @Override
    public void drawBackground() {
        GuiLanguage$List a;
        a.field_148178_k();
    }

    @Override
    public boolean isSelected(int a) {
        GuiLanguage$List a2;
        return ((String)a2.langCodeList.get(a)).equals(GuiLanguage.access$000(a2.field_148178_k).getCurrentLanguage().getLanguageCode());
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
        GuiLanguage$List a5;
        GuiLanguage$List guiLanguage$List = a5;
        Language a6 = (Language)guiLanguage$List.languageMap.get(guiLanguage$List.langCodeList.get(a));
        GuiLanguage$List guiLanguage$List2 = a5;
        GuiLanguage.access$000(guiLanguage$List2.field_148178_k).setCurrentLanguage(a6);
        GuiLanguage.access$100((GuiLanguage)guiLanguage$List2.field_148178_k).lastServer = a6.getLanguageCode();
        guiLanguage$List2.mc.updateDisplayMode();
        guiLanguage$List2.field_148178_k.fontRendererObj.setBidiFlag(GuiLanguage.access$000(a5.field_148178_k).isCurrentLocaleUnicode() || GuiLanguage.access$100((GuiLanguage)a5.field_148178_k).flag17);
        a5.field_148178_k.fontRendererObj.setUnicodeFlag(GuiLanguage.access$000(a5.field_148178_k).isCurrentLanguageBidirectional());
        GuiLanguage.access$200((GuiLanguage)a5.field_148178_k).displayString = I18n.format("gui.done", new Object[0]);
        GuiLanguage$List guiLanguage$List3 = a5;
        GuiLanguage.access$300((GuiLanguage)a5.field_148178_k).displayString = GuiLanguage.access$100(guiLanguage$List3.field_148178_k).getKeyBinding(GameSettings$Options.gameSettings$Options59);
        GuiLanguage.access$100(guiLanguage$List3.field_148178_k).loadOptions();
    }

    /*
     * WARNING - void declaration
     */
    public GuiLanguage$List(GuiLanguage guiLanguage, Minecraft minecraft) {
        Iterator iterator;
        void a;
        void a2;
        GuiLanguage$List a3;
        GuiLanguage$List guiLanguage$List = a3;
        a3.field_148178_k = a2;
        super((Minecraft)a, a2.eventButton, a2.width, 32, a2.width - 65 + 4, 18);
        guiLanguage$List.langCodeList = Lists.newArrayList();
        guiLanguage$List.languageMap = Maps.newHashMap();
        Iterator iterator2 = iterator = GuiLanguage.access$000(guiLanguage).getLanguages().iterator();
        while (iterator2.hasNext()) {
            void a4;
            Language language = (Language)iterator.next();
            iterator2 = iterator;
            a3.languageMap.put(a4.getLanguageCode(), a4);
            a3.langCodeList.add(a4.getLanguageCode());
        }
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiLanguage$List a7;
        GuiLanguage$List guiLanguage$List = a7;
        guiLanguage$List.field_148178_k.fontRendererObj.setUnicodeFlag(true);
        GuiLanguage$List guiLanguage$List2 = a7;
        guiLanguage$List.field_148178_k.drawCenteredString(a7.field_148178_k.fontRendererObj, ((Language)guiLanguage$List2.languageMap.get(guiLanguage$List2.langCodeList.get(a))).toString(), a7.left / 2, a3 + 1, 0xFFFFFF);
        a7.field_148178_k.fontRendererObj.setUnicodeFlag(GuiLanguage.access$000(a7.field_148178_k).getCurrentLanguage().isBidirectional());
    }

    @Override
    public int getSize() {
        GuiLanguage$List a;
        return a.getContentHeight() * 18;
    }

    @Override
    public int getContentHeight() {
        GuiLanguage$List a;
        return a.langCodeList.size();
    }
}

