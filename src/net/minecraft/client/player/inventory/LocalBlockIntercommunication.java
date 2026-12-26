/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.player.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.IInteractionObject;

public class LocalBlockIntercommunication
implements IInteractionObject {
    private String guiID;
    private IChatComponent displayName;

    @Override
    public String getName() {
        LocalBlockIntercommunication a;
        return a.displayName.getFormattedText();
    }

    @Override
    public boolean hasCustomName() {
        return true;
    }

    @Override
    public String getGuiID() {
        LocalBlockIntercommunication a;
        return a.guiID;
    }

    @Override
    public IChatComponent getDisplayName() {
        LocalBlockIntercommunication a;
        return a.displayName;
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        throw new UnsupportedOperationException();
    }

    /*
     * WARNING - void declaration
     */
    public LocalBlockIntercommunication(String string, IChatComponent iChatComponent) {
        void a;
        LocalBlockIntercommunication a2;
        LocalBlockIntercommunication localBlockIntercommunication = a2;
        localBlockIntercommunication.guiID = a;
        localBlockIntercommunication.displayName = iChatComponent;
    }
}

