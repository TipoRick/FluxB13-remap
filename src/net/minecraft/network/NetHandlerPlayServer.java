/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.primitives.Doubles
 *  com.google.common.primitives.Floats
 *  com.google.common.util.concurrent.Futures
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.util.concurrent.GenericFutureListener
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.network;

import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Floats;
import com.google.common.util.concurrent.Futures;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer$EnumChatVisibility;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemEditableBook;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemWritableBook;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.NetHandlerPlayServer$1;
import net.minecraft.network.NetHandlerPlayServer$2;
import net.minecraft.network.NetHandlerPlayServer$3;
import net.minecraft.network.NetHandlerPlayServer$4;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus$EnumState;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S08PacketPlayerPosLook$EnumFlags;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.stats.AchievementList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.ReportedException;
import net.minecraft.world.WorldServer;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class1406;

public class NetHandlerPlayServer
implements INetHandlerPlayServer,
ITickable {
    private int networkTickCount;
    private int field_175090_f;
    private int floatingTickCount;
    private int field_147378_h;
    public EntityPlayerMP playerEntity;
    private int chatSpamThresholdCount;
    private double lastPosX;
    private long lastPingTime;
    private long lastSentPingPacket;
    private int itemDropThreshold;
    private boolean field_147366_g;
    private final MinecraftServer serverController;
    private double lastPosY;
    private double lastPosZ;
    private boolean hasMoved;
    private static final Logger logger = LogManager.getLogger();
    private IntHashMap field_147372_n;
    public final NetworkManager netManager;

    public void update() {
        NetHandlerPlayServer a;
        NetHandlerPlayServer netHandlerPlayServer = a;
        netHandlerPlayServer.hasMoved = false;
        ++netHandlerPlayServer.networkTickCount;
        netHandlerPlayServer.serverController.c.endStartSection("keepAlive");
        if ((long)netHandlerPlayServer.networkTickCount - a.lastPingTime > 40L) {
            NetHandlerPlayServer netHandlerPlayServer2 = a;
            netHandlerPlayServer2.lastPingTime = netHandlerPlayServer2.networkTickCount;
            netHandlerPlayServer2.lastSentPingPacket = netHandlerPlayServer2.currentTimeMillis();
            netHandlerPlayServer2.field_147378_h = (int)netHandlerPlayServer2.lastSentPingPacket;
            NetHandlerPlayServer netHandlerPlayServer3 = a;
            netHandlerPlayServer2.sendPacket(new S00PacketKeepAlive(a.field_147378_h));
        }
        NetHandlerPlayServer netHandlerPlayServer4 = a;
        netHandlerPlayServer4.serverController.c.<clinit>();
        if (netHandlerPlayServer4.itemDropThreshold > 0) {
            --a.itemDropThreshold;
        }
        if (a.floatingTickCount > 0) {
            --a.floatingTickCount;
        }
        if (a.playerEntity.getLastActiveTime() > 0L && a.serverController.aI() > 0) {
            if (MinecraftServer.az() - a.playerEntity.getLastActiveTime() > (long)(a.serverController.aI() * 1000 * 60)) {
                a.handleSlashCommand("You have been idle for too long!");
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processUpdateSign(C12PacketUpdateSign c12PacketUpdateSign) {
        NetHandlerPlayServer a;
        void a2;
        NetHandlerPlayServer netHandlerPlayServer = this;
        void v1 = a2;
        NetHandlerPlayServer netHandlerPlayServer2 = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v1, netHandlerPlayServer2, netHandlerPlayServer2.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.closeContainer();
        WorldServer a3 = netHandlerPlayServer.serverController.a(a.playerEntity.experience);
        BlockPos a4 = v1.getPosition();
        if (a3.isWater(a4)) {
            int a5;
            TileEntity a6 = a3.getTileEntity(a4);
            if (!(a6 instanceof TileEntitySign)) {
                return;
            }
            TileEntitySign a7 = (TileEntitySign)a6;
            if (!a7.getIsEditable() || a7.getPlayer() != a.playerEntity) {
                a.serverController.j(new StringBuilder().insert(0, "Player ").append(a.playerEntity.getName()).append(" just tried to change non-editable sign").toString());
                return;
            }
            IChatComponent[] a8 = a2.getLines();
            int n = a5 = 0;
            while (n < a8.length) {
                int n2 = a5;
                ChatComponentText chatComponentText = new ChatComponentText(EnumChatFormatting.getTextWithoutFormattingCodes(a8[a5].getFormattedText()));
                a7.signText[n2] = chatComponentText;
                n = ++a5;
            }
            a7.updateContainingBlockInfo();
            a3.notifyLightSet(a4);
        }
    }

    private void kickPlayerFromServer(String a) {
        NetHandlerPlayServer a2;
        a2.serverController.P().executeCommand(a2.playerEntity, a);
    }

    public void setPlayerLocation(double a, double a2, double a3, float a4, float a5) {
        NetHandlerPlayServer a6;
        a6.setPlayerLocation(a, a2, a3, a4, a5, Collections.emptySet());
    }

    @Override
    public void processChatMessage(C01PacketChatMessage a) {
        NetHandlerPlayServer netHandlerPlayServer;
        int a2;
        NetHandlerPlayServer a3;
        NetHandlerPlayServer netHandlerPlayServer2 = a3;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer2, netHandlerPlayServer2.playerEntity.getServerForPlayer());
        if (netHandlerPlayServer2.playerEntity.getChatVisibility() == EntityPlayer$EnumChatVisibility.HIDDEN) {
            ChatComponentTranslation a4 = new ChatComponentTranslation("chat.cannotSend", new Object[0]);
            a4.getChatStyle().setColor(EnumChatFormatting.RED);
            a3.sendPacket(new S02PacketChat(a4));
            return;
        }
        a3.playerEntity.closeContainer();
        String a5 = a.getMessage();
        a5 = StringUtils.normalizeSpace((String)a5);
        int n = a2 = 0;
        while (n < a5.length()) {
            if (!Class1406.method910(a5.charAt(a2))) {
                a3.handleSlashCommand("Illegal characters in chat");
                return;
            }
            n = ++a2;
        }
        if (a5.startsWith("/")) {
            NetHandlerPlayServer netHandlerPlayServer3 = a3;
            netHandlerPlayServer = netHandlerPlayServer3;
            netHandlerPlayServer3.kickPlayerFromServer(a5);
        } else {
            Object[] objectArray = new Object[2];
            objectArray[0] = a3.playerEntity.getDisplayName();
            objectArray[1] = a5;
            ChatComponentTranslation a6 = new ChatComponentTranslation("chat.type.text", objectArray);
            NetHandlerPlayServer netHandlerPlayServer4 = a3;
            netHandlerPlayServer = netHandlerPlayServer4;
            netHandlerPlayServer4.serverController.ap().sendChatMsgImpl(a6, false);
        }
        netHandlerPlayServer.itemDropThreshold += 20;
        if (a3.itemDropThreshold > 200 && !a3.serverController.ap().canSendCommands(a3.playerEntity.getGameProfile())) {
            a3.handleSlashCommand("disconnect.spam");
        }
    }

    public void sendPacket(Packet a) {
        Object a2;
        NetHandlerPlayServer a3;
        if (a instanceof S02PacketChat) {
            S02PacketChat a4 = (S02PacketChat)a;
            a2 = a3.playerEntity.getChatVisibility();
            if (a2 == EntityPlayer$EnumChatVisibility.HIDDEN) {
                return;
            }
            if (a2 == EntityPlayer$EnumChatVisibility.FULL && !a4.isChat()) {
                return;
            }
        }
        try {
            a3.netManager.sendPacket(a);
            return;
        }
        catch (Throwable a5) {
            a2 = CrashReport.makeCrashReport(a5, "Sending packet");
            ((CrashReport)a2).makeCategory("Packet being sent").addCrashSectionCallable("Packet class", new NetHandlerPlayServer$3(a3, a));
            throw new ReportedException((CrashReport)a2);
        }
    }

    @Override
    public void processEnchantItem(C11PacketEnchantItem a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, a2.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.closeContainer();
        if (netHandlerPlayServer.playerEntity.inventoryContainer.dragMode == a.getWindowId() && a2.playerEntity.inventoryContainer.canInteractWith(a2.playerEntity) && !a2.playerEntity.canPlayersAttack()) {
            a2.playerEntity.inventoryContainer.enchantItem(a2.playerEntity, a.getButton());
            a2.playerEntity.inventoryContainer.resetDrag();
        }
    }

    public NetworkManager getNetworkManager() {
        NetHandlerPlayServer a;
        return a.netManager;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void processVanilla250Packet(C17PacketCustomPayload c17PacketCustomPayload) {
        void a;
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        if ("MC|BEdit".equals(a.getChannelName())) {
            PacketBuffer a3 = new PacketBuffer(Unpooled.wrappedBuffer((ByteBuf)a.getBufferData()));
            try {
                ItemStack a4 = a3.readItemStackFromBuffer();
                if (a4 == null) return;
                if (!ItemWritableBook.isNBTValid(a4.getTagCompound())) {
                    throw new IOException("Invalid book tag!");
                }
                ItemStack a5 = a2.playerEntity.inventory.getItemStack();
                if (a5 == null) {
                    return;
                }
                if (a4.getItem() != Items.record_11 || a4.getItem() != a5.getItem()) return;
                a5.setTagInfo("pages", a4.getTagCompound().getTagList("pages", 8));
                return;
            }
            catch (Exception a6) {
                logger.error("Couldn't handle book info", (Throwable)a6);
                return;
            }
            finally {
                a3.release();
            }
        }
        if ("MC|BSign".equals(a.getChannelName())) {
            PacketBuffer a7 = new PacketBuffer(Unpooled.wrappedBuffer((ByteBuf)a.getBufferData()));
            try {
                ItemStack a8 = a7.readItemStackFromBuffer();
                if (a8 == null) return;
                if (!ItemEditableBook.validBookTagContents(a8.getTagCompound())) {
                    throw new IOException("Invalid book tag!");
                }
                ItemStack a9 = a2.playerEntity.inventory.getItemStack();
                if (a9 == null) {
                    return;
                }
                if (a8.getItem() != Items.spawn_egg || a9.getItem() != Items.record_11) return;
                ItemStack itemStack = a9;
                a9.setTagInfo("author", new NBTTagString(a2.playerEntity.getName()));
                itemStack.setTagInfo("title", new NBTTagString(a8.getTagCompound().getString("title")));
                itemStack.setTagInfo("pages", a8.getTagCompound().getTagList("pages", 8));
                itemStack(Items.spawn_egg);
                return;
            }
            catch (Exception a10) {
                logger.error("Couldn't sign book", (Throwable)a10);
                return;
            }
            finally {
                a7.release();
            }
        }
        if ("MC|TrSel".equals(a.getChannelName())) {
            try {
                int a11 = a.getBufferData().readInt();
                Container a12 = a2.playerEntity.inventoryContainer;
                if (!(a12 instanceof ContainerMerchant)) return;
                ((ContainerMerchant)a12).setCurrentRecipeIndex(a11);
                return;
            }
            catch (Exception a13) {
                logger.error("Couldn't select trade", (Throwable)a13);
                return;
            }
        }
        if ("MC|AdvCdm".equals(a.getChannelName())) {
            NetHandlerPlayServer netHandlerPlayServer2 = a2;
            if (!a2.serverController.ao()) {
                netHandlerPlayServer2.playerEntity.addChatComponentMessage(new ChatComponentTranslation("advMode.notEnabled", new Object[0]));
                return;
            }
            if (netHandlerPlayServer2.playerEntity.canCommandSenderUseCommand(2, "") && a2.playerEntity.managedPosX.isCreativeMode) {
                PacketBuffer a14 = a.getBufferData();
                try {
                    Object a15;
                    byte a16 = a14.readByte();
                    CommandBlockLogic a17 = null;
                    if (a16 == 0) {
                        a15 = a2.playerEntity.worldObj.getTileEntity(new BlockPos(a14.readInt(), a14.readInt(), a14.readInt()));
                        if (a15 instanceof TileEntityCommandBlock) {
                            a17 = ((TileEntityCommandBlock)a15).getCommandBlockLogic();
                        }
                    } else if (a16 == 1 && (a15 = a2.playerEntity.worldObj.getEntityByID(a14.readInt())) instanceof EntityMinecartCommandBlock) {
                        a17 = ((EntityMinecartCommandBlock)a15).getCommandBlockLogic();
                    }
                    PacketBuffer packetBuffer = a14;
                    a15 = packetBuffer.readStringFromBuffer(packetBuffer.readableBytes());
                    boolean a18 = packetBuffer.readBoolean();
                    if (a17 == null) return;
                    boolean bl = a18;
                    a17.setName((String)a15);
                    a17.setTrackOutput(bl);
                    if (!bl) {
                        a17.setLastOutput(null);
                    }
                    a17.<clinit>();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a15;
                    a2.playerEntity.addChatComponentMessage(new ChatComponentTranslation("advMode.setCommand.success", objectArray));
                    return;
                }
                catch (Exception a19) {
                    logger.error("Couldn't set command block", (Throwable)a19);
                    return;
                }
                finally {
                    a14.release();
                }
            }
            a2.playerEntity.addChatComponentMessage(new ChatComponentTranslation("advMode.notAllowed", new Object[0]));
            return;
        }
        if ("MC|Beacon".equals(a.getChannelName())) {
            if (!(a2.playerEntity.inventoryContainer instanceof ContainerBeacon)) return;
            try {
                void a20;
                PacketBuffer a21;
                PacketBuffer packetBuffer = a21 = a.getBufferData();
                int a22 = packetBuffer.readInt();
                int a23 = packetBuffer.readInt();
                ContainerBeacon a24 = (ContainerBeacon)a2.playerEntity.inventoryContainer;
                Slot a25 = a24.getSlot(0);
                if (!a25.getHasStack()) return;
                a25.decrStackSize(1);
                IInventory iInventory = a24.func_180611_e();
                void v7 = a20;
                v7.setField(1, a22);
                v7.setField(2, a23);
                a20.markDirty();
                return;
            }
            catch (Exception a26) {
                logger.error("Couldn't set beacon", (Throwable)a26);
                return;
            }
        }
        if (!"MC|ItemName".equals(a.getChannelName()) || !(a2.playerEntity.inventoryContainer instanceof ContainerRepair)) return;
        ContainerRepair a27 = (ContainerRepair)a2.playerEntity.inventoryContainer;
        if (a.getBufferData() != null) {
            if (a.getBufferData().readableBytes() >= 1) {
                String a28 = Class1406.method911(a.getBufferData().readStringFromBuffer(Short.MAX_VALUE));
                if (a28.length() > 30) return;
                a27.updateItemName(a28);
                return;
            }
        }
        a27.updateItemName("");
    }

    @Override
    public void processPlayerAbilities(C13PacketPlayerAbilities a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.managedPosX.disableDamage = a.isFlying() && a2.playerEntity.managedPosX.isFlying;
    }

    @Override
    public void processClickWindow(C0EPacketClickWindow a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, a2.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.closeContainer();
        if (netHandlerPlayServer.playerEntity.inventoryContainer.dragMode == a.getWindowId() && a2.playerEntity.inventoryContainer.canInteractWith(a2.playerEntity)) {
            int a3;
            if (a2.playerEntity.canPlayersAttack()) {
                int a4;
                ArrayList a5 = Lists.newArrayList();
                int n = a4 = 0;
                while (n < a2.playerEntity.inventoryContainer.crafters.size()) {
                    Object e = a2.playerEntity.inventoryContainer.crafters.get(a4);
                    a5.add(((Slot)e).getStack());
                    n = ++a4;
                }
                NetHandlerPlayServer netHandlerPlayServer2 = a2;
                netHandlerPlayServer2.playerEntity.updateCraftingInventory(netHandlerPlayServer2.playerEntity.inventoryContainer, a5);
                return;
            }
            ItemStack a6 = a2.playerEntity.inventoryContainer.slotClick(a.getSlotId(), a.getMode(), a.getUsedButton(), a2.playerEntity);
            NetHandlerPlayServer netHandlerPlayServer3 = a2;
            if (ItemStack.areItemsEqual(a.getClickedItem(), a6)) {
                netHandlerPlayServer3.playerEntity.playerNetServerHandler.sendPacket(new S32PacketConfirmTransaction(a.getWindowId(), a.getActionNumber(), true));
                NetHandlerPlayServer netHandlerPlayServer4 = a2;
                netHandlerPlayServer4.playerEntity.chatColours = true;
                netHandlerPlayServer4.playerEntity.inventoryContainer.resetDrag();
                netHandlerPlayServer4.playerEntity.<clinit>();
                netHandlerPlayServer4.playerEntity.chatColours = false;
                return;
            }
            netHandlerPlayServer3.field_147372_n.addKey(a2.playerEntity.inventoryContainer.dragMode, a.getActionNumber());
            NetHandlerPlayServer netHandlerPlayServer5 = a2;
            netHandlerPlayServer5.playerEntity.playerNetServerHandler.sendPacket(new S32PacketConfirmTransaction(a.getWindowId(), a.getActionNumber(), false));
            netHandlerPlayServer5.playerEntity.inventoryContainer.setCanCraft(a2.playerEntity, false);
            ArrayList a7 = Lists.newArrayList();
            int n = a3 = 0;
            while (n < a2.playerEntity.inventoryContainer.crafters.size()) {
                Object e = a2.playerEntity.inventoryContainer.crafters.get(a3);
                a7.add(((Slot)e).getStack());
                n = ++a3;
            }
            NetHandlerPlayServer netHandlerPlayServer6 = a2;
            netHandlerPlayServer6.playerEntity.updateCraftingInventory(netHandlerPlayServer6.playerEntity.inventoryContainer, a7);
        }
    }

    @Override
    public void processClientSettings(C15PacketClientSettings a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.handleClientSettings(a);
    }

    private boolean func_183006_b(C03PacketPlayer a) {
        if (!(Doubles.isFinite((double)a.getPositionX()) && Doubles.isFinite((double)a.getPositionY()) && Doubles.isFinite((double)a.getPositionZ()) && Floats.isFinite((float)a.getYaw()) && Floats.isFinite((float)a.getPitch()))) {
            return true;
        }
        return false;
    }

    @Override
    public void handleResourcePackStatus(C19PacketResourcePackStatus a) {
    }

    @Override
    public void processKeepAlive(C00PacketKeepAlive a) {
        NetHandlerPlayServer a2;
        if (a.getKey() == a2.field_147378_h) {
            int a3 = (int)(a2.currentTimeMillis() - a2.lastSentPingPacket);
            a2.playerEntity.lastFoodLevel = (a2.playerEntity.lastFoodLevel * 3 + a3) / 4;
        }
    }

    @Override
    public void handleSpectate(C18PacketSpectate a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        if (netHandlerPlayServer.playerEntity.canPlayersAttack()) {
            Entity entity;
            Entity a3;
            block6: {
                int n;
                a3 = null;
                WorldServer[] worldServerArray = a2.serverController.d;
                int n2 = a2.serverController.d.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    WorldServer a4 = worldServerArray[n];
                    if (a4 != null && (a3 = a.getEntity(a4)) != null) {
                        entity = a3;
                        break block6;
                    }
                    n3 = ++n;
                }
                entity = a3;
            }
            if (entity != null) {
                NetHandlerPlayServer netHandlerPlayServer2 = a2;
                a2.playerEntity.removeEntity(netHandlerPlayServer2.playerEntity);
                netHandlerPlayServer2.playerEntity.onEnchantmentCritical(null);
                if (a3.worldObj != a2.playerEntity.worldObj) {
                    WorldServer a5 = a2.playerEntity.getServerForPlayer();
                    WorldServer a6 = (WorldServer)a3.worldObj;
                    NetHandlerPlayServer netHandlerPlayServer3 = a2;
                    a2.playerEntity.experience = a3.dimension;
                    NetHandlerPlayServer netHandlerPlayServer4 = a2;
                    NetHandlerPlayServer netHandlerPlayServer5 = a2;
                    netHandlerPlayServer5.sendPacket(new S07PacketRespawn(netHandlerPlayServer5.playerEntity.experience, a5.getDifficulty(), a5.getWorldInfo().getTerrainType(), a2.playerEntity.theItemInWorldManager.getGameType()));
                    a5.joinEntityInSurroundings(netHandlerPlayServer3.playerEntity);
                    a2.playerEntity.startMinecartRidingCoordinate = false;
                    Entity entity2 = a3;
                    netHandlerPlayServer3.playerEntity.setLocationAndAngles(a3.lastTickPosX, a3.motionY, a3.posZ, entity2.prevDistanceWalkedModified, entity2.stepHeight);
                    if (a2.playerEntity.isPlayerSleeping()) {
                        NetHandlerPlayServer netHandlerPlayServer6 = a2;
                        a5.updateEntityWithOptionalForce(netHandlerPlayServer6.playerEntity, false);
                        a6.spawnEntityInWorld(netHandlerPlayServer6.playerEntity);
                        a6.updateEntityWithOptionalForce(a2.playerEntity, false);
                    }
                    NetHandlerPlayServer netHandlerPlayServer7 = a2;
                    netHandlerPlayServer7.playerEntity(a6);
                    NetHandlerPlayServer netHandlerPlayServer8 = a2;
                    netHandlerPlayServer7.serverController.ap().updateTimeAndWeatherForPlayer(netHandlerPlayServer8.playerEntity, a5);
                    netHandlerPlayServer8.playerEntity.setPositionAndUpdate(a3.lastTickPosX, a3.motionY, a3.posZ);
                    netHandlerPlayServer7.playerEntity.theItemInWorldManager.setWorld(a6);
                    netHandlerPlayServer7.serverController.ap().preparePlayer(a2.playerEntity, a6);
                    netHandlerPlayServer7.serverController.ap().writePlayerData(a2.playerEntity);
                    return;
                }
                a2.playerEntity.setPositionAndUpdate(a3.lastTickPosX, a3.motionY, a3.posZ);
            }
        }
    }

    private long currentTimeMillis() {
        return System.nanoTime() / 1000000L;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processTabComplete(C14PacketTabComplete a) {
        Iterator iterator;
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        ArrayList a3 = Lists.newArrayList();
        NetHandlerPlayServer netHandlerPlayServer2 = a2;
        Iterator iterator2 = iterator = netHandlerPlayServer2.serverController.a(netHandlerPlayServer2.playerEntity, a.getMessage(), a.getTargetBlock()).iterator();
        while (iterator2.hasNext()) {
            void a4;
            String string = (String)iterator.next();
            iterator2 = iterator;
            a3.add(a4);
        }
        ArrayList arrayList = a3;
        a2.playerEntity.playerNetServerHandler.sendPacket(new S3APacketTabComplete(arrayList.toArray(new String[arrayList.size()])));
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void processEntityAction(C0BPacketEntityAction a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.closeContainer();
        switch (a.getAction()) {
            case STOP_SNEAKING: {
                a2.playerEntity.setSilent(true);
                return;
            }
            case START_SNEAKING: {
                a2.playerEntity.setSilent(false);
                return;
            }
            case STOP_SPRINTING: {
                a2.playerEntity.setJumping(true);
                return;
            }
            case START_SPRINTING: {
                a2.playerEntity.setJumping(false);
                return;
            }
            case OPEN_INVENTORY: {
                a2.playerEntity.wakeUpPlayer(false, true, true);
                a2.field_147366_g = false;
                return;
            }
            case STOP_SLEEPING: {
                if (!(a2.playerEntity.arrowHitTimer instanceof EntityHorse)) break;
                ((EntityHorse)a2.playerEntity.arrowHitTimer).setTemper(a.getAuxData());
                return;
            }
            case RIDING_JUMP: {
                if (!(a2.playerEntity.arrowHitTimer instanceof EntityHorse)) break;
                ((EntityHorse)a2.playerEntity.arrowHitTimer).mountTo(a2.playerEntity);
                return;
            }
            default: {
                throw new IllegalArgumentException("Invalid client command!");
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public void processClientStatus(C16PacketClientStatus c16PacketClientStatus) {
        NetHandlerPlayServer a;
        void a2;
        void v0 = a2;
        NetHandlerPlayServer netHandlerPlayServer = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        this.playerEntity.closeContainer();
        C16PacketClientStatus$EnumState a3 = v0.getStatus();
        switch (NetHandlerPlayServer$4.field_180224_a[a3.ordinal()]) {
            case 1: {
                if (a.playerEntity.isChangingQuantityOnly) {
                    a.playerEntity = a.serverController.ap().recreatePlayerEntity(a.playerEntity, 0, true);
                    return;
                }
                if (a.playerEntity.getServerForPlayer().getWorldInfo().areCommandsAllowed()) {
                    if (a.serverController.W() && a.playerEntity.getName().equals(a.serverController.j())) {
                        NetHandlerPlayServer netHandlerPlayServer2 = a;
                        netHandlerPlayServer2.playerEntity.playerNetServerHandler.handleSlashCommand("You have died. Game over, man, it's game over!");
                        netHandlerPlayServer2.serverController.w();
                        return;
                    }
                    UserListBansEntry a4 = new UserListBansEntry(a.playerEntity.getGameProfile(), (Date)null, "(You just lost the game)", (Date)null, "Death in Hardcore");
                    NetHandlerPlayServer netHandlerPlayServer3 = a;
                    netHandlerPlayServer3.serverController.ap().getBannedPlayers().addEntry(a4);
                    netHandlerPlayServer3.playerEntity.playerNetServerHandler.handleSlashCommand("You have died. Game over, man, it's game over!");
                    return;
                }
                if (a.playerEntity.getSoundPitch() > 0.0f) {
                    return;
                }
            }
            a.playerEntity = a.serverController.ap().recreatePlayerEntity(a.playerEntity, 0, false);
            return;
            case 2: {
                a.playerEntity.getStatFile().func_150876_a(a.playerEntity);
                return;
            }
            case 3: {
                a.playerEntity.triggerAchievement(AchievementList.openInventory);
                return;
            }
        }
    }

    public NetHandlerPlayServer(MinecraftServer a, NetworkManager a2, EntityPlayerMP a3) {
        NetHandlerPlayServer a4;
        NetHandlerPlayServer netHandlerPlayServer = a4;
        NetHandlerPlayServer netHandlerPlayServer2 = a4;
        netHandlerPlayServer2.field_147372_n = new IntHashMap();
        netHandlerPlayServer.field_147366_g = true;
        netHandlerPlayServer.serverController = a;
        a4.netManager = a2;
        a4.netManager.setNetHandler(a4);
        a4.playerEntity = a3;
        a3.playerNetServerHandler = a4;
    }

    @Override
    public void processPlayerBlockPlacement(C08PacketPlayerBlockPlacement a) {
        Object a2;
        boolean bl;
        NetHandlerPlayServer a3;
        C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement = a;
        NetHandlerPlayServer netHandlerPlayServer = a3;
        C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement2 = a;
        NetHandlerPlayServer netHandlerPlayServer2 = a3;
        PacketThreadUtil.checkThreadAndEnqueue(c08PacketPlayerBlockPlacement2, netHandlerPlayServer2, netHandlerPlayServer2.playerEntity.getServerForPlayer());
        WorldServer a4 = netHandlerPlayServer.serverController.a(a3.playerEntity.experience);
        ItemStack a5 = netHandlerPlayServer.playerEntity.inventory.getItemStack();
        boolean a6 = false;
        BlockPos a7 = c08PacketPlayerBlockPlacement2.getPosition();
        EnumFacing a8 = EnumFacing.getHorizontal(c08PacketPlayerBlockPlacement.getPlacedBlockDirection());
        a3.playerEntity.closeContainer();
        if (c08PacketPlayerBlockPlacement.getPlacedBlockDirection() == 255) {
            if (a5 == null) {
                return;
            }
            a3.playerEntity.theItemInWorldManager.tryUseItem(a3.playerEntity, a4, a5);
            bl = a6;
        } else if (a7.getX() < a3.serverController.I() - 1 || a8 != EnumFacing.DOWN && a7.getX() < a3.serverController.I()) {
            if (a3.field_147366_g && a3.playerEntity.getDistanceSq((double)a7.getY() + 0.5, (double)a7.getX() + 0.5, (double)a7.getZ() + 0.5) < 64.0 && !a3.serverController.a(a4, a7, a3.playerEntity) && a4.getWorldBorder().contains(a7)) {
                a3.playerEntity.theItemInWorldManager.activateBlockOrUseItem(a3.playerEntity, a4, a5, a7, a8, a.getPlacedBlockOffsetX(), a.getPlacedBlockOffsetY(), a.getPlacedBlockOffsetZ());
            }
            bl = a6 = true;
        } else {
            Object[] objectArray = new Object[1];
            objectArray[0] = a3.serverController.I();
            a2 = new ChatComponentTranslation("build.tooHigh", objectArray);
            ((ChatComponentStyle)a2).getChatStyle().setColor(EnumChatFormatting.RED);
            a3.playerEntity.playerNetServerHandler.sendPacket(new S02PacketChat((IChatComponent)a2));
            a6 = true;
            bl = a6;
        }
        if (bl) {
            NetHandlerPlayServer netHandlerPlayServer3 = a3;
            netHandlerPlayServer3.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(a4, a7));
            netHandlerPlayServer3.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(a4, a7.offset(a8)));
        }
        if ((a5 = a3.playerEntity.inventory.getItemStack()) != null && a5.itemDamage == 0) {
            a3.playerEntity.inventory.mainInventory[a3.playerEntity.inventory.currentItem] = null;
            a5 = null;
        }
        if (a5 == null || a5.getMaxStackSize() == 0) {
            NetHandlerPlayServer netHandlerPlayServer4 = a3;
            netHandlerPlayServer4.playerEntity.chatColours = true;
            NetHandlerPlayServer netHandlerPlayServer5 = a3;
            netHandlerPlayServer4.playerEntity.inventory.mainInventory[a3.playerEntity.inventory.currentItem] = ItemStack.copyItemStack(netHandlerPlayServer5.playerEntity.inventory.mainInventory[a3.playerEntity.inventory.currentItem]);
            a2 = netHandlerPlayServer5.playerEntity.inventoryContainer.getSlotFromInventory(a3.playerEntity.inventory, a3.playerEntity.inventory.currentItem);
            netHandlerPlayServer4.playerEntity.inventoryContainer.resetDrag();
            netHandlerPlayServer4.playerEntity.chatColours = false;
            if (!ItemStack.areItemsEqual(netHandlerPlayServer4.playerEntity.inventory.getItemStack(), a.getStack())) {
                NetHandlerPlayServer netHandlerPlayServer6 = a3;
                NetHandlerPlayServer netHandlerPlayServer7 = a3;
                netHandlerPlayServer7.sendPacket(new S2FPacketSetSlot(netHandlerPlayServer7.playerEntity.inventoryContainer.dragMode, ((Slot)a2).slotNumber, a3.playerEntity.inventory.getItemStack()));
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processUseEntity(C02PacketUseEntity c02PacketUseEntity) {
        NetHandlerPlayServer a;
        void a2;
        void v0 = a2;
        NetHandlerPlayServer netHandlerPlayServer = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        Entity a3 = v0.getEntityFromWorld(this.serverController.a(a.playerEntity.experience));
        a.playerEntity.closeContainer();
        if (a3 != null) {
            boolean a4 = a.playerEntity.method1993(a3);
            double a5 = 36.0;
            if (!a4) {
                a5 = 9.0;
            }
            if (a.playerEntity.getDistanceSqToEntity(a3) < a5) {
                if (a2.getAction() == C02PacketUseEntity$Action.ATTACK) {
                    a.playerEntity.interactWith(a3);
                    return;
                }
                if (a2.getAction() == C02PacketUseEntity$Action.INTERACT_AT) {
                    a3.interactAt(a.playerEntity, a2.getHitVec());
                    return;
                }
                if (a2.getAction() == C02PacketUseEntity$Action.INTERACT) {
                    if (a3 instanceof EntityItem || a3 instanceof EntityXPOrb || a3 instanceof EntityArrow || a3 == a.playerEntity) {
                        NetHandlerPlayServer netHandlerPlayServer2 = a;
                        netHandlerPlayServer2.handleSlashCommand("Attempting to attack an invalid entity");
                        netHandlerPlayServer2.serverController.j(new StringBuilder().insert(0, "Player ").append(a.playerEntity.getName()).append(" tried to attack an invalid entity").toString());
                        return;
                    }
                    a.playerEntity.setSpectatingEntity(a3);
                }
            }
        }
    }

    @Override
    public void processConfirmTransaction(C0FPacketConfirmTransaction a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        Short a3 = (Short)netHandlerPlayServer.field_147372_n.lookup(a2.playerEntity.inventoryContainer.dragMode);
        if (a3 != null && a.getUid() == a3.shortValue() && a2.playerEntity.inventoryContainer.dragMode == a.getWindowId() && !a2.playerEntity.inventoryContainer.canInteractWith(a2.playerEntity) && !a2.playerEntity.canPlayersAttack()) {
            a2.playerEntity.inventoryContainer.setCanCraft(a2.playerEntity, true);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public void processPlayerDigging(C07PacketPlayerDigging c07PacketPlayerDigging) {
        NetHandlerPlayServer a;
        void a2;
        void v0 = a2;
        NetHandlerPlayServer netHandlerPlayServer = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        WorldServer a3 = this.serverController.a(a.playerEntity.experience);
        BlockPos a4 = v0.getPosition();
        a.playerEntity.closeContainer();
        switch (a2.getStatus()) {
            case DROP_ITEM: {
                if (!a.playerEntity.canPlayersAttack()) {
                    a.playerEntity.dropOneItem(false);
                }
                return;
            }
            case STOP_DESTROY_BLOCK: {
                if (!a.playerEntity.canPlayersAttack()) {
                    a.playerEntity.dropOneItem(true);
                }
                return;
            }
            case ABORT_DESTROY_BLOCK: {
                a.playerEntity.setInWeb();
                return;
            }
            case DROP_ALL_ITEMS: 
            case RELEASE_USE_ITEM: 
            case START_DESTROY_BLOCK: {
                WorldServer worldServer;
                NetHandlerPlayServer netHandlerPlayServer2 = a;
                reference var4_4 = netHandlerPlayServer2.playerEntity.mcServer - ((double)a4.getY() + 0.5);
                reference var6_5 = netHandlerPlayServer2.playerEntity.chatVisibility - ((double)a4.getX() + 0.5) + 1.5;
                reference var8_6 = netHandlerPlayServer2.playerEntity.loadedChunks - ((double)a4.getZ() + 0.5);
                reference v5 = var4_4;
                v5 = var6_5;
                v5 = var8_6;
                if (v3 * v3 + v4 * v4 + v5 * v5 > 36.0) {
                    return;
                }
                if (a4.getX() >= a.serverController.I()) {
                    return;
                }
                if (a2.getStatus() == C07PacketPlayerDigging$Action.DROP_ALL_ITEMS) {
                    if (!a.serverController.a(a3, a4, a.playerEntity) && a3.getWorldBorder().contains(a4)) {
                        a.playerEntity.theItemInWorldManager.onBlockClicked(a4, a2.getFacing());
                        return;
                    }
                    a.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(a3, a4));
                    return;
                }
                if (a2.getStatus() == C07PacketPlayerDigging$Action.START_DESTROY_BLOCK) {
                    worldServer = a3;
                    a.playerEntity.theItemInWorldManager.blockRemoving(a4);
                } else {
                    if (a2.getStatus() == C07PacketPlayerDigging$Action.RELEASE_USE_ITEM) {
                        a.playerEntity.theItemInWorldManager.updateBlockRemoving();
                    }
                    worldServer = a3;
                }
                if (worldServer.getBlockState(a4).getBlock().getMaterial() != Material.clay) {
                    a.playerEntity.playerNetServerHandler.sendPacket(new S23PacketBlockChange(a3, a4));
                }
                return;
            }
        }
        throw new IllegalArgumentException("Invalid player action");
    }

    @Override
    public void handleAnimation(C0APacketAnimation a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, a2.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.closeContainer();
        netHandlerPlayServer.playerEntity.setBeenAttacked();
    }

    /*
     * WARNING - void declaration
     */
    public void setPlayerLocation(double d, double d2, double d3, float f, float f2, Set set) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        NetHandlerPlayServer a7;
        NetHandlerPlayServer netHandlerPlayServer = a7;
        NetHandlerPlayServer netHandlerPlayServer2 = a7;
        netHandlerPlayServer2.field_147366_g = false;
        netHandlerPlayServer2.lastPosY = a6;
        netHandlerPlayServer.lastPosX = a5;
        netHandlerPlayServer.lastPosZ = a4;
        if (set.contains((Object)S08PacketPlayerPosLook$EnumFlags.X)) {
            a7.lastPosY += a7.playerEntity.mcServer;
        }
        if (a3.contains((Object)S08PacketPlayerPosLook$EnumFlags.Z)) {
            a7.lastPosX += a7.playerEntity.chatVisibility;
        }
        if (a3.contains((Object)S08PacketPlayerPosLook$EnumFlags.X_ROT)) {
            a7.lastPosZ += a7.playerEntity.loadedChunks;
        }
        void a8 = a2;
        void a9 = a;
        if (a3.contains((Object)S08PacketPlayerPosLook$EnumFlags.Y)) {
            a8 = a2 + a7.playerEntity.experienceTotal;
        }
        if (a3.contains((Object)S08PacketPlayerPosLook$EnumFlags.Y_ROT)) {
            a9 = a + a7.playerEntity.isJumping;
        }
        NetHandlerPlayServer netHandlerPlayServer3 = a7;
        netHandlerPlayServer3.playerEntity.setPositionAndRotation(netHandlerPlayServer3.lastPosY, a7.lastPosX, a7.lastPosZ, (float)a8, (float)a9);
        netHandlerPlayServer3.playerEntity.playerNetServerHandler.sendPacket(new S08PacketPlayerPosLook((double)a6, (double)a5, (double)a4, (float)a2, (float)a, (Set)a3));
    }

    @Override
    public void processCloseWindow(C0DPacketCloseWindow a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.getNextWindowId();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void processCreativeInventoryAction(C10PacketCreativeInventoryAction a) {
        block13: {
            v0 = a;
            PacketThreadUtil.checkThreadAndEnqueue(a, v0, v0.playerEntity.getServerForPlayer());
            if (!v0.playerEntity.theItemInWorldManager.survivalOrAdventure()) break block13;
            a = a.getSlotId() < 0;
            a = a.getStack();
            if (a != null && a.isItemEnchantable()) {
                if (a.getTagCompound().hasKey("BlockEntityTag", 10) && (a = a.getTagCompound().getCompoundTag("BlockEntityTag")).hasKey("x") && a.hasKey("y") && a.hasKey("z") && (a = a.playerEntity.worldObj.getTileEntity(a = new BlockPos(a.getInteger("x"), a.getInteger("y"), a.getInteger("z")))) != null) {
                    var7_10 = new NBTTagCompound();
                    v1 = a;
                    a.readFromNBT((NBTTagCompound)v1);
                    a.removeTag("x");
                    v1.removeTag("y");
                    v1.removeTag("z");
                    a.setTagInfo("BlockEntityTag", (NBTBase)a);
                }
            }
            if (a.getSlotId() < 1) ** GOTO lbl-1000
            if (a.getSlotId() < 36 + InventoryPlayer.getTotalArmorValue()) {
                v2 = true;
            } else lbl-1000:
            // 2 sources

            {
                v2 = false;
            }
            a = v2;
            a = a == null || a.getItem() != null;
            if (a == null) ** GOTO lbl-1000
            if (a.getMetadata() >= 0) {
                ** if (a.itemDamage > 64 || a.itemDamage <= 0) goto lbl-1000
            }
            ** GOTO lbl-1000
lbl-1000:
            // 2 sources

            {
                v3 = true;
                ** GOTO lbl45
            }
lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
lbl45:
            // 2 sources

            a = v3;
            if (a && a && a) {
                v4 = a;
                if (a == null) {
                    v4.playerEntity.openContainer.putStackInSlot(a.getSlotId(), null);
                    v5 = a;
                } else {
                    v4.playerEntity.openContainer.putStackInSlot(a.getSlotId(), a);
                    v5 = a;
                }
                v5.playerEntity.openContainer.setCanCraft(a.playerEntity, true);
                return;
            }
            if (a && a && a) {
                if (a.floatingTickCount < 200) {
                    v6 = a;
                    v6.floatingTickCount += 20;
                    a = v6.playerEntity.dropPlayerItemWithRandomChoice(a, true);
                    if (a != null) {
                        a.setDefaultPickupDelay();
                    }
                }
            }
        }
    }

    @Override
    public void onDisconnect(IChatComponent a) {
        NetHandlerPlayServer a2;
        logger.info(new StringBuilder().insert(0, a2.playerEntity.getName()).append(" lost connection: ").append(a).toString());
        a2.serverController.A();
        Object[] objectArray = new Object[1];
        objectArray[0] = a2.playerEntity.getDisplayName();
        ChatComponentTranslation a3 = new ChatComponentTranslation("multiplayer.player.left", objectArray);
        NetHandlerPlayServer netHandlerPlayServer = a2;
        a3.getChatStyle().setColor(EnumChatFormatting.DARK_GRAY);
        a2.serverController.ap().sendChatMsg(a3);
        netHandlerPlayServer.playerEntity.sendEndCombat();
        netHandlerPlayServer.serverController.ap().playerLoggedOut(a2.playerEntity);
        if (netHandlerPlayServer.serverController.W() && a2.playerEntity.getName().equals(a2.serverController.j())) {
            logger.info("Stopping singleplayer server as player logged out");
            a2.serverController.run();
        }
    }

    public void handleSlashCommand(String a) {
        NetHandlerPlayServer a2;
        ChatComponentText a3 = new ChatComponentText(a);
        a2.netManager.sendPacket(new S40PacketDisconnect(a3), new NetHandlerPlayServer$1(a2, a3), new GenericFutureListener[0]);
        NetHandlerPlayServer netHandlerPlayServer = a2;
        netHandlerPlayServer.netManager.checkDisconnected();
        Futures.getUnchecked((Future)netHandlerPlayServer.serverController.a(new NetHandlerPlayServer$2(a2)));
    }

    @Override
    public void processPlayer(C03PacketPlayer a) {
        NetHandlerPlayServer a2;
        C03PacketPlayer c03PacketPlayer = a;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(c03PacketPlayer, netHandlerPlayServer, a2.playerEntity.getServerForPlayer());
        if (netHandlerPlayServer.func_183006_b(c03PacketPlayer)) {
            a2.handleSlashCommand("Invalid move packet received");
            return;
        }
        NetHandlerPlayServer netHandlerPlayServer2 = a2;
        WorldServer a3 = netHandlerPlayServer2.serverController.a(a2.playerEntity.experience);
        a2.hasMoved = true;
        if (!netHandlerPlayServer2.playerEntity.isChangingQuantityOnly) {
            NetHandlerPlayServer netHandlerPlayServer3 = a2;
            MinecraftServer a4 = netHandlerPlayServer3.playerEntity.mcServer;
            EntityPlayer$EnumChatVisibility a5 = netHandlerPlayServer3.playerEntity.chatVisibility;
            List a6 = netHandlerPlayServer3.playerEntity.loadedChunks;
            double a7 = 0.0;
            C03PacketPlayer c03PacketPlayer2 = a;
            double a8 = c03PacketPlayer2.getPositionX() - a2.lastPosY;
            double a9 = c03PacketPlayer2.getPositionY() - a2.lastPosX;
            double a10 = c03PacketPlayer2.getPositionZ() - a2.lastPosZ;
            if (c03PacketPlayer2.isOnGround()) {
                double d3 = a8;
                d3 = a9;
                d3 = a10;
                a7 = d * d + d2 * d2 + d3 * d3;
                if (!a2.field_147366_g && a7 < 0.25) {
                    a2.field_147366_g = true;
                }
            }
            if (a2.field_147366_g) {
                reference v24;
                NetHandlerPlayServer netHandlerPlayServer4 = a2;
                netHandlerPlayServer4.field_175090_f = netHandlerPlayServer4.networkTickCount;
                if (netHandlerPlayServer4.playerEntity.arrowHitTimer != null) {
                    NetHandlerPlayServer netHandlerPlayServer5 = a2;
                    float a11 = netHandlerPlayServer5.playerEntity.experienceTotal;
                    float a12 = netHandlerPlayServer5.playerEntity.isJumping;
                    netHandlerPlayServer5.playerEntity.arrowHitTimer.entityInit();
                    MinecraftServer a13 = netHandlerPlayServer5.playerEntity.mcServer;
                    EntityPlayer$EnumChatVisibility a14 = netHandlerPlayServer5.playerEntity.chatVisibility;
                    List a15 = netHandlerPlayServer5.playerEntity.loadedChunks;
                    if (a.getRotating()) {
                        C03PacketPlayer c03PacketPlayer3 = a;
                        a11 = c03PacketPlayer3.getPitch();
                        a12 = c03PacketPlayer3.getYaw();
                    }
                    NetHandlerPlayServer netHandlerPlayServer6 = a2;
                    netHandlerPlayServer6.playerEntity.xpCooldown = a.isMoving();
                    netHandlerPlayServer6.playerEntity.setPlayerHealthUpdated();
                    netHandlerPlayServer6.playerEntity.setPositionAndRotation((double)a13, (double)a14, (double)a15, a11, a12);
                    if (netHandlerPlayServer6.playerEntity.arrowHitTimer != null) {
                        a2.playerEntity.arrowHitTimer.entityInit();
                    }
                    NetHandlerPlayServer netHandlerPlayServer7 = a2;
                    netHandlerPlayServer7.serverController.ap().playerLoggedIn(a2.playerEntity);
                    if (netHandlerPlayServer7.playerEntity.arrowHitTimer != null) {
                        if (a7 > 4.0) {
                            NetHandlerPlayServer netHandlerPlayServer8 = a2;
                            Entity a16 = netHandlerPlayServer8.playerEntity.arrowHitTimer;
                            netHandlerPlayServer8.playerEntity.playerNetServerHandler.sendPacket(new S18PacketEntityTeleport(a16));
                            netHandlerPlayServer8.setPlayerLocation((double)netHandlerPlayServer8.playerEntity.mcServer, (double)a2.playerEntity.chatVisibility, (double)a2.playerEntity.loadedChunks, a2.playerEntity.experienceTotal, a2.playerEntity.isJumping);
                        }
                        a2.playerEntity.arrowHitTimer.invulnerable = true;
                    }
                    if (a2.field_147366_g) {
                        NetHandlerPlayServer netHandlerPlayServer9 = a2;
                        netHandlerPlayServer9.lastPosY = (double)netHandlerPlayServer9.playerEntity.mcServer;
                        netHandlerPlayServer9.lastPosX = (double)netHandlerPlayServer9.playerEntity.chatVisibility;
                        netHandlerPlayServer9.lastPosZ = (double)netHandlerPlayServer9.playerEntity.loadedChunks;
                    }
                    a3.updateEntity(a2.playerEntity);
                    return;
                }
                if (a2.playerEntity.canTriggerWalking()) {
                    NetHandlerPlayServer netHandlerPlayServer10 = a2;
                    netHandlerPlayServer10.playerEntity.setPlayerHealthUpdated();
                    NetHandlerPlayServer netHandlerPlayServer11 = a2;
                    netHandlerPlayServer10.playerEntity.setPositionAndRotation(netHandlerPlayServer11.lastPosY, a2.lastPosX, a2.lastPosZ, a2.playerEntity.experienceTotal, a2.playerEntity.isJumping);
                    a3.updateEntity(netHandlerPlayServer11.playerEntity);
                    return;
                }
                NetHandlerPlayServer netHandlerPlayServer12 = a2;
                EntityPlayer$EnumChatVisibility a17 = netHandlerPlayServer12.playerEntity.chatVisibility;
                netHandlerPlayServer12.lastPosY = (double)netHandlerPlayServer12.playerEntity.mcServer;
                netHandlerPlayServer12.lastPosX = (double)netHandlerPlayServer12.playerEntity.chatVisibility;
                netHandlerPlayServer12.lastPosZ = (double)netHandlerPlayServer12.playerEntity.loadedChunks;
                Object a18 = netHandlerPlayServer12.playerEntity.mcServer;
                Object a19 = netHandlerPlayServer12.playerEntity.chatVisibility;
                Object a20 = netHandlerPlayServer12.playerEntity.loadedChunks;
                float a21 = netHandlerPlayServer12.playerEntity.experienceTotal;
                float a22 = netHandlerPlayServer12.playerEntity.isJumping;
                if (a.isOnGround() && a.getPositionY() == -999.0) {
                    a(false);
                }
                if (a.isOnGround()) {
                    C03PacketPlayer c03PacketPlayer4 = a;
                    a18 = c03PacketPlayer4.getPositionX();
                    a19 = c03PacketPlayer4.getPositionY();
                    a20 = c03PacketPlayer4.getPositionZ();
                    if (Math.abs(c03PacketPlayer4.getPositionX()) > 3.0E7 || Math.abs(a.getPositionZ()) > 3.0E7) {
                        a2.handleSlashCommand("Illegal position");
                        return;
                    }
                }
                if (a.getRotating()) {
                    C03PacketPlayer c03PacketPlayer5 = a;
                    a21 = c03PacketPlayer5.getPitch();
                    a22 = c03PacketPlayer5.getYaw();
                }
                NetHandlerPlayServer netHandlerPlayServer13 = a2;
                netHandlerPlayServer13.playerEntity.setPlayerHealthUpdated();
                netHandlerPlayServer13.playerEntity.setPositionAndRotation(a2.lastPosY, a2.lastPosX, a2.lastPosZ, a21, a22);
                if (!netHandlerPlayServer13.field_147366_g) {
                    return;
                }
                reference var27_22 = a18 - a2.playerEntity.mcServer;
                Object a24 = a19 - a2.playerEntity.chatVisibility;
                reference var31_24 = a20 - a2.playerEntity.loadedChunks;
                double a26 = a2.playerEntity.flyToggleTimer * a2.playerEntity.flyToggleTimer + a2.playerEntity.currentWindowId * a2.playerEntity.currentWindowId + a2.playerEntity.prevPosX * a2.playerEntity.prevPosX;
                reference v23 = var27_22;
                v23 = a24;
                v23 = var31_24;
                reference var35_26 = v21 * v21 + v22 * v22 + v23 * v23;
                if (!(!(v24 - a26 > 100.0) || a2.serverController.W() && a2.serverController.j().equals(a2.playerEntity.getName()))) {
                    logger.warn(new StringBuilder().insert(0, a2.playerEntity.getName()).append(" moved too quickly! ").append((double)var27_22).append(",").append((double)a24).append(",").append((double)var31_24).append(" (").append((double)var27_22).append(", ").append((double)a24).append(", ").append((double)var31_24).append(")").toString());
                    NetHandlerPlayServer netHandlerPlayServer14 = a2;
                    netHandlerPlayServer14.setPlayerLocation(a2.lastPosY, netHandlerPlayServer14.lastPosX, a2.lastPosZ, a2.playerEntity.experienceTotal, a2.playerEntity.isJumping);
                    return;
                }
                float a28 = 0.0625f;
                NetHandlerPlayServer netHandlerPlayServer15 = a2;
                boolean a29 = a3.getEntitiesWithinAABBExcludingEntity(a2.playerEntity, netHandlerPlayServer15.playerEntity.getEntityBoundingBox().addCoord(a28, a28, a28)).isEmpty();
                if (netHandlerPlayServer15.playerEntity.xpCooldown && !a.isMoving() && a24 > 0.0) {
                    a2.playerEntity.preparePlayerToSpawn();
                }
                a2.playerEntity.setPositionAndUpdate((double)var27_22, (double)a24, (double)var31_24);
                a2.playerEntity.xpCooldown = a.isMoving();
                var27_22 = a18 - a2.playerEntity.mcServer;
                a24 = a19 - a2.playerEntity.chatVisibility;
                if (a24 > -0.5 || a24 < 0.5) {
                    a24 = 0.0;
                }
                var31_24 = a20 - a2.playerEntity.loadedChunks;
                reference v27 = var27_22;
                Object object = a24;
                reference v29 = var31_24;
                var35_26 = v27 * v27 + object * object + v29 * v29;
                boolean a30 = false;
                if (var35_26 > 0.0625 && !a2.playerEntity.canTriggerWalking() && !a2.playerEntity.theItemInWorldManager.survivalOrAdventure()) {
                    a30 = true;
                    logger.warn(new StringBuilder().insert(0, a2.playerEntity.getName()).append(" moved wrongly!").toString());
                }
                NetHandlerPlayServer netHandlerPlayServer16 = a2;
                netHandlerPlayServer16.playerEntity.setPositionAndRotation((double)a18, (double)a19, (double)a20, a21, a22);
                netHandlerPlayServer16.playerEntity.addMountedMovementStat((double)(a2.playerEntity.mcServer - a4), (double)(a2.playerEntity.chatVisibility - a5), (double)(a2.playerEntity.loadedChunks - a6));
                if (!netHandlerPlayServer16.playerEntity.renderOffsetZ) {
                    NetHandlerPlayServer netHandlerPlayServer17 = a2;
                    boolean a31 = a3.getEntitiesWithinAABBExcludingEntity(netHandlerPlayServer17.playerEntity, netHandlerPlayServer17.playerEntity.getEntityBoundingBox().addCoord(a28, a28, a28)).isEmpty();
                    if (a29 && (a30 || !a31) && !a2.playerEntity.canTriggerWalking()) {
                        NetHandlerPlayServer netHandlerPlayServer18 = a2;
                        netHandlerPlayServer18.setPlayerLocation(a2.lastPosY, netHandlerPlayServer18.lastPosX, a2.lastPosZ, a21, a22);
                        return;
                    }
                }
                NetHandlerPlayServer netHandlerPlayServer19 = a2;
                AxisAlignedBB a32 = netHandlerPlayServer19.playerEntity.getEntityBoundingBox().offset(a28, a28, a28).contract(0.0, -0.55, 0.0);
                if (!(netHandlerPlayServer19.serverController.ad() || a2.playerEntity.managedPosX.isFlying || a3.isFlammableWithin(a32))) {
                    if (a24 >= -0.03125) {
                        NetHandlerPlayServer netHandlerPlayServer20 = a2;
                        ++netHandlerPlayServer20.chatSpamThresholdCount;
                        if (netHandlerPlayServer20.chatSpamThresholdCount > 80) {
                            logger.warn(new StringBuilder().insert(0, a2.playerEntity.getName()).append(" was kicked for floating too long!").toString());
                            a2.handleSlashCommand("Flying is not enabled on this server");
                            return;
                        }
                    }
                } else {
                    a2.chatSpamThresholdCount = 0;
                }
                NetHandlerPlayServer netHandlerPlayServer21 = a2;
                netHandlerPlayServer21.playerEntity.xpCooldown = a.isMoving();
                netHandlerPlayServer21.serverController.ap().playerLoggedIn(a2.playerEntity);
                netHandlerPlayServer21.playerEntity.handleFalling((double)(a2.playerEntity.chatVisibility - a17), a.isMoving());
                return;
            }
            NetHandlerPlayServer netHandlerPlayServer22 = a2;
            if (netHandlerPlayServer22.networkTickCount - netHandlerPlayServer22.field_175090_f > 20) {
                NetHandlerPlayServer netHandlerPlayServer23 = a2;
                netHandlerPlayServer23.setPlayerLocation(a2.lastPosY, netHandlerPlayServer23.lastPosX, a2.lastPosZ, a2.playerEntity.experienceTotal, a2.playerEntity.isJumping);
            }
        }
    }

    @Override
    public void processInput(C0CPacketInput a) {
        NetHandlerPlayServer a2;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        netHandlerPlayServer.playerEntity.setEntityActionState(a.getForwardSpeed(), a.getStrafeSpeed(), a.isJumping(), a.isSneaking());
    }

    @Override
    public void processHeldItemChange(C09PacketHeldItemChange a) {
        NetHandlerPlayServer a2;
        C09PacketHeldItemChange c09PacketHeldItemChange = a;
        NetHandlerPlayServer netHandlerPlayServer = a2;
        PacketThreadUtil.checkThreadAndEnqueue(c09PacketHeldItemChange, netHandlerPlayServer, netHandlerPlayServer.playerEntity.getServerForPlayer());
        if (c09PacketHeldItemChange.getSlotId() >= 0 && a.getSlotId() < InventoryPlayer.getTotalArmorValue()) {
            a2.playerEntity.inventory.currentItem = a.getSlotId();
            a2.playerEntity.closeContainer();
            return;
        }
        logger.warn(new StringBuilder().insert(0, a2.playerEntity.getName()).append(" tried to set an invalid carried item").toString());
    }
}

