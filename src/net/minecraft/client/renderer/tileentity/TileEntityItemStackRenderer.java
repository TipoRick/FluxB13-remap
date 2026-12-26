/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.client.renderer.tileentity;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;

public class TileEntityItemStackRenderer {
    private TileEntityChest field_147717_b;
    private TileEntityEnderChest enderChest;
    private TileEntityChest field_147718_c;
    public static TileEntityItemStackRenderer instance = new TileEntityItemStackRenderer();
    private TileEntitySkull skull;
    private TileEntityBanner banner;

    public TileEntityItemStackRenderer() {
        TileEntityBanner tileEntityBanner;
        TileEntityEnderChest tileEntityEnderChest;
        TileEntityItemStackRenderer a;
        TileEntityItemStackRenderer tileEntityItemStackRenderer = a;
        a.field_147717_b = new TileEntityChest(0);
        TileEntityItemStackRenderer tileEntityItemStackRenderer2 = a;
        tileEntityItemStackRenderer.field_147718_c = new TileEntityChest(1);
        TileEntityItemStackRenderer tileEntityItemStackRenderer3 = a;
        tileEntityEnderChest.invalidate();
        a.enderChest = tileEntityEnderChest;
        TileEntityItemStackRenderer tileEntityItemStackRenderer4 = a;
        tileEntityBanner.initializeBannerData();
        a.banner = tileEntityBanner;
        TileEntityItemStackRenderer tileEntityItemStackRenderer5 = a;
        a.skull = new TileEntitySkull();
    }

    public void renderByItem(ItemStack a) {
        TileEntityItemStackRenderer a2;
        if (a.getItem() == Items.iron_ingot) {
            a2.banner.setItemValues(a);
            TileEntityRendererDispatcher.instance.renderTileEntityAt(a2.banner, 0.0, 0.0, 0.0, 0.0f);
            return;
        }
        if (a.getItem() == Items.record_strad) {
            GameProfile a3 = null;
            if (a.isItemEnchantable()) {
                NBTTagCompound a4 = a.getTagCompound();
                if (a4.hasKey("SkullOwner", 10)) {
                    a3 = NBTUtil.readGameProfileFromNBT(a4.getCompoundTag("SkullOwner"));
                } else if (a4.hasKey("SkullOwner", 8) && a4.getString("SkullOwner").length() > 0) {
                    a3 = new GameProfile((UUID)null, a4.getString("SkullOwner"));
                    a3 = TileEntitySkull.updateGameprofile(a3);
                    NBTTagCompound nBTTagCompound = a4;
                    nBTTagCompound.removeTag("SkullOwner");
                    nBTTagCompound.setTag("SkullOwner", NBTUtil.writeGameProfile(new NBTTagCompound(), a3));
                }
            }
            if (TileEntitySkullRenderer.instance != null) {
                GlStateManager.disableRescaleNormal();
                GlStateManager.translate(-0.5f, 0.0f, -0.5f);
                GlStateManager.scale(2.0f, 2.0f, 2.0f);
                GlStateManager.enableDepth();
                TileEntitySkullRenderer.instance.renderSkull(0.0f, 0.0f, 0.0f, EnumFacing.DOWN, 0.0f, a.getMetadata(), a3, -1);
                GlStateManager.disableFog();
                GlStateManager.pushMatrix();
                return;
            }
        } else {
            Block a5 = Block.getBlockFromItem(a.getItem());
            if (a5 == Blocks.wooden_pressure_plate) {
                TileEntityRendererDispatcher.instance.renderTileEntityAt(a2.enderChest, 0.0, 0.0, 0.0, 0.0f);
                return;
            }
            if (a5 == Blocks.pumpkin) {
                TileEntityRendererDispatcher.instance.renderTileEntityAt(a2.field_147718_c, 0.0, 0.0, 0.0, 0.0f);
                return;
            }
            TileEntityRendererDispatcher.instance.renderTileEntityAt(a2.field_147717_b, 0.0, 0.0, 0.0, 0.0f);
        }
    }
}

