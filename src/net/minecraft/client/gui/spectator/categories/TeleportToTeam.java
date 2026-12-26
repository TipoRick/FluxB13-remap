/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.categories.TeleportToTeam$TeamSelectionObject;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class TeleportToTeam
implements ISpectatorMenuView,
ISpectatorMenuObject {
    private final List field_178672_a = Lists.newArrayList();

    @Override
    public IChatComponent func_178670_b() {
        return new ChatComponentText("Select a team to teleport to");
    }

    @Override
    public void func_178663_a(float a, int a2) {
        Minecraft.getMinecraft().getTextureManager().deleteTexture(GuiSpectator.field_175267_f);
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 16.0f, 0.0f, 16, 16, 256.0f, 256.0f);
    }

    @Override
    public IChatComponent getSpectatorName() {
        return new ChatComponentText("Teleport to team member");
    }

    public TeleportToTeam() {
        Iterator iterator;
        TeleportToTeam a;
        Iterator iterator2 = iterator = Minecraft.getMinecraft().theWorld.getScoreboard().getScoreObjectives().iterator();
        while (iterator2.hasNext()) {
            ScorePlayerTeam a2 = (ScorePlayerTeam)iterator.next();
            iterator2 = iterator;
            a.field_178672_a.add(new TeleportToTeam$TeamSelectionObject(a, a2));
        }
    }

    @Override
    public void func_178661_a(SpectatorMenu a) {
        TeleportToTeam a2;
        a.func_178647_a(a2);
    }

    @Override
    public boolean func_178662_A_() {
        TeleportToTeam a;
        Iterator iterator = a.field_178672_a.iterator();
        while (iterator.hasNext()) {
            if (!((ISpectatorMenuObject)iterator.next()).func_178662_A_()) continue;
            return true;
        }
        return false;
    }

    @Override
    public List func_178669_a() {
        TeleportToTeam a;
        return a.field_178672_a;
    }
}

