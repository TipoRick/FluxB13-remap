/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.player.inventory;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.LockCode;

public class ContainerLocalMenu
extends InventoryBasic
implements ILockableContainer {
    private Map field_174895_b = Maps.newHashMap();
    private String guiID;

    @Override
    public void setField(int a, int a2) {
        ContainerLocalMenu a3;
        a3.field_174895_b.put(a, a2);
    }

    @Override
    public String getGuiID() {
        ContainerLocalMenu a;
        return a.guiID;
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public LockCode getLockCode() {
        return LockCode.EMPTY_CODE;
    }

    @Override
    public boolean isLocked() {
        return false;
    }

    @Override
    public int getField(int a) {
        ContainerLocalMenu a2;
        if (a2.field_174895_b.containsKey(a)) {
            return (Integer)a2.field_174895_b.get(a);
        }
        return 0;
    }

    @Override
    public int getFieldCount() {
        ContainerLocalMenu a;
        return a.field_174895_b.size();
    }

    /*
     * WARNING - void declaration
     */
    public ContainerLocalMenu(String string, IChatComponent iChatComponent, int n) {
        super((IChatComponent)a2, (int)a);
        void a;
        void a2;
        ContainerLocalMenu a3;
        a3.guiID = string;
    }

    @Override
    public void setLockCode(LockCode a) {
    }
}

