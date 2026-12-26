/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.demo;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class DemoWorldManager
extends ItemInWorldManager {
    private boolean field_73105_c;
    private boolean demoTimeExpired;
    private int field_73104_e;
    private int field_73102_f;

    @Override
    public boolean tryUseItem(EntityPlayer a, World a2, ItemStack a3) {
        DemoWorldManager a4;
        if (a4.field_73105_c) {
            a4.sendDemoReminder();
            return false;
        }
        return super.tryUseItem(a, a2, a3);
    }

    @Override
    public void onBlockClicked(BlockPos a, EnumFacing a2) {
        DemoWorldManager a3;
        if (a3.field_73105_c) {
            a3.sendDemoReminder();
            return;
        }
        super.onBlockClicked(a, a2);
    }

    public boolean tryHarvestBlock(BlockPos a) {
        DemoWorldManager a2;
        if (a2.field_73105_c) {
            return false;
        }
        return super.removeBlock(a);
    }

    public DemoWorldManager(World a) {
        super(a);
        DemoWorldManager a2;
    }

    @Override
    public void blockRemoving(BlockPos a) {
        DemoWorldManager a2;
        if (!a2.field_73105_c) {
            super.blockRemoving(a);
        }
    }

    @Override
    public void updateBlockRemoving() {
        DemoWorldManager a;
        DemoWorldManager demoWorldManager = a;
        super.cancelDestroyingBlock();
        ++demoWorldManager.field_73102_f;
        long a2 = demoWorldManager.field_73105_c.getTotalWorldTime();
        long a3 = a2 / 24000L + 1L;
        if (!demoWorldManager.demoTimeExpired) {
            if (a.field_73102_f > 20) {
                a.demoTimeExpired = true;
                a.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 0.0f));
            }
        }
        a.field_73105_c = a2 > 120500L;
        if (a.field_73105_c) {
            ++a.field_73104_e;
        }
        if (a2 % 24000L == 500L) {
            if (a3 <= 6L) {
                a.thisPlayerMP.addChatComponentMessage(new ChatComponentTranslation(new StringBuilder().insert(0, "demo.day.").append(a3).toString(), new Object[0]));
                return;
            }
        } else if (a3 == 1L) {
            if (a2 == 100L) {
                a.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 101.0f));
                return;
            }
            if (a2 == 175L) {
                a.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 102.0f));
                return;
            }
            if (a2 == 250L) {
                a.thisPlayerMP.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(5, 103.0f));
                return;
            }
        } else if (a3 == 5L && a2 % 24000L == 22000L) {
            a.thisPlayerMP.addChatComponentMessage(new ChatComponentTranslation("demo.day.warning", new Object[0]));
        }
    }

    private void sendDemoReminder() {
        DemoWorldManager a;
        if (a.field_73104_e > 100) {
            a.thisPlayerMP.addChatComponentMessage(new ChatComponentTranslation("demo.reminder", new Object[0]));
            a.field_73104_e = 0;
        }
    }

    @Override
    public boolean activateBlockOrUseItem(EntityPlayer a, World a2, ItemStack a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        DemoWorldManager a9;
        if (a9.field_73105_c) {
            a9.sendDemoReminder();
            return false;
        }
        return super.activateBlockOrUseItem(a, a2, a3, a4, a5, a6, a7, a8);
    }
}

