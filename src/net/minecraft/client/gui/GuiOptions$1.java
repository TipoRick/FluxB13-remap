/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptions;

public class GuiOptions$1
extends GuiButton {
    public final GuiOptions field_146130_o;

    @Override
    public void playPressSound(SoundHandler a) {
        SoundCategory[] soundCategoryArray = new SoundCategory[5];
        soundCategoryArray[0] = SoundCategory.PLAYERS;
        soundCategoryArray[1] = SoundCategory.BLOCKS;
        soundCategoryArray[2] = SoundCategory.MUSIC;
        soundCategoryArray[3] = SoundCategory.WEATHER;
        soundCategoryArray[4] = SoundCategory.MOBS;
        SoundEventAccessorComposite a2 = a.getRandomSoundFromCategories(soundCategoryArray);
        if (a2 != null) {
            a.stopSound(PositionedSoundRecord.create(a2.getSoundEventLocation(), 0.5f));
        }
    }

    /*
     * WARNING - void declaration
     */
    public GuiOptions$1(GuiOptions guiOptions, int n, int n2, int n3, int n4, int n5, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiOptions$1 a6;
        void a7;
        a6.field_146130_o = a7;
        super(n, (int)a5, (int)a4, (int)a3, (int)a2, (String)a);
    }
}

