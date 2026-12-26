/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.stats;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.IStatStringFormat;
import net.minecraft.stats.StatBase;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StatCollector;

public class Achievement
extends StatBase {
    private IStatStringFormat statStringFormatter;
    public final Achievement parentAchievement;
    private boolean isSpecial;
    private final String achievementDescription;
    public final ItemStack theItemStack;
    public final int displayColumn;
    public final int displayRow;

    @Override
    public Achievement func_150953_b(Class a) {
        Achievement a2;
        return (Achievement)super.func_150953_b(a);
    }

    public Achievement setStatStringFormatter(IStatStringFormat a) {
        Achievement a2;
        a2.statStringFormatter = a;
        return a2;
    }

    @Override
    public boolean isAchievement() {
        Achievement a;
        return a.isSpecial;
    }

    public Achievement(String a, String a2, int a3, int a4, Block a5, Achievement a6) {
        a7(a, a2, a3, a4, new ItemStack(a5), a6);
        Achievement a7;
    }

    public Achievement(String a, String a2, int a3, int a4, Item a5, Achievement a6) {
        Achievement a7;
        ItemStack itemStack;
        itemStack.setItem(a5);
        a7(a, a2, a3, a4, itemStack, a6);
    }

    @Override
    public Achievement initIndependentStat() {
        Achievement a;
        a.isSpecial = true;
        return a;
    }

    public Achievement setSpecial() {
        Achievement a;
        Achievement achievement = a;
        super.registerStat();
        AchievementList.achievementList.add(achievement);
        return achievement;
    }

    public String getDescription() {
        Achievement a;
        if (a.statStringFormatter != null) {
            Achievement achievement = a;
            return achievement.statStringFormatter.formatString(StatCollector.translateToLocal(achievement.achievementDescription));
        }
        return StatCollector.translateToLocal(a.achievementDescription);
    }

    @Override
    public IChatComponent getStatName() {
        Achievement a;
        IChatComponent a2 = super.getStatName();
        a2.getChatStyle().setColor(a.isAchievement() ? EnumChatFormatting.DARK_BLUE : EnumChatFormatting.BLUE);
        return a2;
    }

    public Achievement(String a, String a2, int a3, int a4, ItemStack a5, Achievement a6) {
        super(a, new ChatComponentTranslation(new StringBuilder().insert(0, "achievement.").append(a2).toString(), new Object[0]));
        Achievement a7;
        Achievement achievement = a7;
        a7.theItemStack = a5;
        Achievement achievement2 = a7;
        achievement2.achievementDescription = "achievement." + a2 + ".desc";
        achievement.displayColumn = a3;
        achievement.displayRow = a4;
        if (a3 < AchievementList.minDisplayRow) {
            AchievementList.minDisplayRow = a3;
        }
        if (a4 < AchievementList.maxDisplayColumn) {
            AchievementList.maxDisplayColumn = a4;
        }
        if (a3 > AchievementList.minDisplayColumn) {
            AchievementList.minDisplayColumn = a3;
        }
        if (a4 > AchievementList.maxDisplayRow) {
            AchievementList.maxDisplayRow = a4;
        }
        a7.parentAchievement = a6;
    }

    @Override
    public Achievement registerStat() {
        Achievement a;
        a.parentAchievement = (Achievement)true;
        return a;
    }

    public boolean getSpecial() {
        return true;
    }
}

