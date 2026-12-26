/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.ServerConfigurationManager;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IWorldAccess;
import net.minecraft.world.WorldServer;

public class WorldManager
implements IWorldAccess {
    private MinecraftServer mcServer;
    private WorldServer theWorldServer;

    @Override
    public void broadcastSound(int a, BlockPos a2, int a3) {
        WorldManager a4;
        for (EntityPlayerMP a5 : a4.mcServer.ap().getPlayerList()) {
            if (a5 == null || a5.worldObj != a4.theWorldServer || a5.getPortalCooldown() == a) continue;
            BlockPos blockPos = a2;
            double a6 = (double)blockPos.getY() - a5.mcServer;
            double a7 = (double)blockPos.getX() - a5.chatVisibility;
            double a8 = (double)blockPos.getZ() - a5.loadedChunks;
            double d = a6;
            double d2 = a7;
            double d3 = a8;
            if (!(d * d + d2 * d2 + d3 * d3 < 1024.0)) continue;
            a5.playerNetServerHandler.sendPacket(new S25PacketBlockBreakAnim(a, a2, a3));
        }
    }

    @Override
    public void playSound(String a, double a2, double a3, double a4, float a5, float a6) {
        WorldManager worldManager;
        double d;
        WorldManager a7;
        ServerConfigurationManager serverConfigurationManager = a7.mcServer.ap();
        if (a5 > 1.0f) {
            d = 16.0f * a5;
            worldManager = a7;
        } else {
            d = 16.0;
            worldManager = a7;
        }
        serverConfigurationManager.sendToAllNear(a2, a3, a4, d, worldManager.theWorldServer.provider.getAverageGroundLevel(), new S29PacketSoundEffect(a, a2, a3, a4, a5, a6));
    }

    @Override
    public void markBlockForUpdate(BlockPos a) {
        WorldManager a2;
        a2.theWorldServer.getPlayerManager().markBlockForUpdate(a);
    }

    @Override
    public void onEntityAdded(Entity a) {
        WorldManager a2;
        a2.theWorldServer.getEntityTracker().trackEntity(a);
    }

    @Override
    public void notifyLightSet(BlockPos a) {
    }

    @Override
    public void spawnParticle(int a, boolean a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
    }

    /*
     * WARNING - void declaration
     */
    public WorldManager(MinecraftServer minecraftServer, WorldServer worldServer) {
        void a;
        WorldManager a2;
        WorldManager worldManager = a2;
        worldManager.mcServer = a;
        worldManager.theWorldServer = worldServer;
    }

    @Override
    public void sendBlockBreakProgress(int a, BlockPos a2, int a3) {
        WorldManager a4;
        a4.mcServer.ap().sendPacketToAllPlayers(new S28PacketEffect(a, a2, a3, true));
    }

    @Override
    public void onEntityRemoved(Entity a) {
        WorldManager a2;
        WorldManager worldManager = a2;
        worldManager.theWorldServer.getEntityTracker().untrackEntity(a);
        worldManager.theWorldServer.getScoreboard().func_181140_a(a);
    }

    @Override
    public void playRecord(String a, BlockPos a2) {
    }

    @Override
    public void playSoundToNearExcept(EntityPlayer a, String a2, double a3, double a4, double a5, float a6, float a7) {
        WorldManager worldManager;
        double d;
        WorldManager a8;
        ServerConfigurationManager serverConfigurationManager = a8.mcServer.ap();
        if (a6 > 1.0f) {
            d = 16.0f * a6;
            worldManager = a8;
        } else {
            d = 16.0;
            worldManager = a8;
        }
        serverConfigurationManager.sendToAllNearExcept(a, a3, a4, a5, d, worldManager.theWorldServer.provider.getAverageGroundLevel(), new S29PacketSoundEffect(a2, a3, a4, a5, a6, a7));
    }

    @Override
    public void playAuxSFX(EntityPlayer a, int a2, BlockPos a3, int a4) {
        WorldManager a5;
        a5.mcServer.ap().sendToAllNearExcept(a, a3.getY(), a3.getX(), a3.getZ(), 64.0, a5.theWorldServer.provider.getAverageGroundLevel(), new S28PacketEffect(a2, a3, a4, false));
    }

    @Override
    public void markBlockRangeForRenderUpdate(int a, int a2, int a3, int a4, int a5, int a6) {
    }
}

