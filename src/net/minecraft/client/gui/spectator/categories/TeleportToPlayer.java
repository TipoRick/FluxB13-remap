/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Ordering
 */
package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import com.google.common.collect.Ordering;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.PlayerMenuObject;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.categories.TeleportToPlayer$1;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.WorldSettings$GameType;

public class TeleportToPlayer
implements ISpectatorMenuView,
ISpectatorMenuObject {
    private final List field_178673_b = Lists.newArrayList();
    private static final Ordering field_178674_a = Ordering.from((Comparator)new TeleportToPlayer$1());

    @Override
    public void func_178661_a(SpectatorMenu a) {
        TeleportToPlayer a2;
        a.func_178647_a(a2);
    }

    @Override
    public void func_178663_a(float a, int a2) {
        Minecraft.getMinecraft().getTextureManager().deleteTexture(GuiSpectator.field_175267_f);
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 0.0f, 0.0f, 16, 16, 256.0f, 256.0f);
    }

    @Override
    public IChatComponent func_178670_b() {
        return new ChatComponentText("Select a player to teleport to");
    }

    public TeleportToPlayer() {
        a(field_178674_a.sortedCopy((Iterable)Minecraft.getMinecraft().getNetHandler().getPlayerInfoMap()));
        TeleportToPlayer a;
    }

    @Override
    public List func_178669_a() {
        TeleportToPlayer a;
        return a.field_178673_b;
    }

    @Override
    public boolean func_178662_A_() {
        TeleportToPlayer a;
        if (!a.field_178673_b.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public IChatComponent getSpectatorName() {
        return new ChatComponentText("Teleport to player");
    }

    public TeleportToPlayer(Collection a) {
        TeleportToPlayer a2;
        for (NetworkPlayerInfo a3 : field_178674_a.sortedCopy((Iterable)a)) {
            if (a3.getGameType() == WorldSettings$GameType.SPECTATOR) continue;
            a2.field_178673_b.add(new PlayerMenuObject(a3.getGameProfile()));
        }
    }
}

