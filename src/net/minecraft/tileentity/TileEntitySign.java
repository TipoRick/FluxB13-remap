/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 */
package net.minecraft.tileentity;

import com.google.gson.JsonParseException;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign$1;
import net.minecraft.tileentity.TileEntitySign$2;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentProcessor;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.world.World;

public class TileEntitySign
extends TileEntity {
    public int lineBeingEdited;
    private final CommandResultStats stats;
    private boolean isEditable;
    public final IChatComponent[] signText;
    private EntityPlayer player;

    @Override
    public Packet getDescriptionPacket() {
        TileEntitySign a;
        IChatComponent[] a2 = new IChatComponent[4];
        System.arraycopy(a.signText, 0, a2, 0, 4);
        TileEntitySign tileEntitySign = a;
        return new S33PacketUpdateSign((World)((Object)tileEntitySign.player), (BlockPos)((Object)tileEntitySign.stats), a2);
    }

    @Override
    public boolean func_183000_F() {
        return true;
    }

    public void setEditable(boolean a) {
        TileEntitySign a2;
        a2.isEditable = a;
        if (!a2.isEditable) {
            a2.player = null;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        TileEntitySign a3;
        super.readFromNBT((NBTTagCompound)a2);
        int n = a = 0;
        while (true) {
            void a4;
            if (n >= 4) break;
            String string = IChatComponent$Serializer.componentToJson(a3.signText[a]);
            StringBuilder stringBuilder = new StringBuilder().append("Text").append(a + 1);
            a2.setString(stringBuilder.toString(), (String)a4);
            n = ++a;
        }
        a3.stats.readStatsFromNBT((NBTTagCompound)a2);
    }

    public TileEntitySign() {
        TileEntitySign a;
        IChatComponent[] iChatComponentArray = new IChatComponent[4];
        iChatComponentArray[0] = new ChatComponentText("");
        iChatComponentArray[1] = new ChatComponentText("");
        iChatComponentArray[2] = new ChatComponentText("");
        iChatComponentArray[3] = new ChatComponentText("");
        a.signText = iChatComponentArray;
        TileEntitySign tileEntitySign = a;
        tileEntitySign.lineBeingEdited = -1;
        tileEntitySign.isEditable = true;
        TileEntitySign tileEntitySign2 = a;
        tileEntitySign.stats = new CommandResultStats();
    }

    public EntityPlayer getPlayer() {
        TileEntitySign a;
        return a.player;
    }

    public static CommandResultStats access$000(TileEntitySign a) {
        return a.stats;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        int a2;
        TileEntitySign a3;
        a3.isEditable = false;
        super.writeToNBT(nBTTagCompound);
        TileEntitySign$1 a4 = new TileEntitySign$1(a3);
        int n = a2 = 0;
        while (true) {
            if (n >= 4) break;
            String a5 = a.getString("Text" + (a2 + 1));
            IChatComponent a6 = IChatComponent$Serializer.jsonToComponent(a5);
            try {
                a3.signText[a2] = ChatComponentProcessor.processComponent(a4, a6, null);
            }
            catch (CommandException a7) {
                try {
                    a3.signText[a2] = a6;
                }
                catch (JsonParseException a8) {
                    a3.signText[a2] = new ChatComponentText(a5);
                }
            }
            n = ++a2;
            continue;
            break;
        }
        a3.stats.writeStatsToNBT((NBTTagCompound)a);
    }

    public boolean executeCommand(EntityPlayer a) {
        int a2;
        TileEntitySign a3;
        TileEntitySign$2 a4 = new TileEntitySign$2(a3, a);
        int n = a2 = 0;
        while (n < a3.signText.length) {
            ClickEvent a5;
            ChatStyle a6;
            ChatStyle chatStyle = a6 = a3.signText[a2] == null ? null : a3.signText[a2].getChatStyle();
            if (a6 != null && a6.getChatClickEvent() != null && (a5 = a6.getChatClickEvent()).getAction() == ClickEvent$Action.OPEN_FILE) {
                MinecraftServer.N().P().executeCommand(a4, a5.toString());
            }
            n = ++a2;
        }
        return true;
    }

    public void setPlayer(EntityPlayer a) {
        a.player = a;
    }

    public boolean getIsEditable() {
        TileEntitySign a;
        return a.isEditable;
    }

    public CommandResultStats getStats() {
        TileEntitySign a;
        return a.stats;
    }
}

