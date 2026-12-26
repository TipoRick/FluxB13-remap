/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui.spectator;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.categories.TeleportToPlayer;
import net.minecraft.client.gui.spectator.categories.TeleportToTeam;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class BaseSpectatorGroup
implements ISpectatorMenuView {
    private final List field_178671_a;

    @Override
    public List func_178669_a() {
        BaseSpectatorGroup a;
        return a.field_178671_a;
    }

    @Override
    public IChatComponent func_178670_b() {
        return new ChatComponentText("Press a key to select a command, and again to use it.");
    }

    public BaseSpectatorGroup() {
        BaseSpectatorGroup a;
        BaseSpectatorGroup baseSpectatorGroup = a;
        baseSpectatorGroup.field_178671_a = Lists.newArrayList();
        baseSpectatorGroup.field_178671_a.add(new TeleportToPlayer());
        a.field_178671_a.add(new TeleportToTeam());
    }
}

