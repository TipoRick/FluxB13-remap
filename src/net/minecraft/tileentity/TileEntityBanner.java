/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner$EnumBannerPattern;
import net.minecraft.util.BlockPos;

public class TileEntityBanner
extends TileEntity {
    private int baseColor;
    private NBTTagList patterns;
    private boolean field_175119_g;
    private String patternResourceLocation;
    private List patternList;
    private List colorList;

    public static int getBaseColor(ItemStack a) {
        NBTTagCompound a2 = a.getSubCompound("BlockEntityTag", false);
        if (a2 != null && a2.hasKey("Patterns")) {
            return a2.getTagList("Patterns", 10).getTagType();
        }
        return 0;
    }

    private TileEntityBanner() {
        TileEntityBanner a;
        if (a.patternList == null || a.colorList == null || a.patternResourceLocation == null) {
            if (!a.field_175119_g) {
                a.patternResourceLocation = "";
                return;
            }
            TileEntityBanner tileEntityBanner = a;
            tileEntityBanner.patternList = Lists.newArrayList();
            tileEntityBanner.colorList = Lists.newArrayList();
            tileEntityBanner.patternList.add(TileEntityBanner$EnumBannerPattern.HALF_VERTICAL);
            TileEntityBanner tileEntityBanner2 = a;
            tileEntityBanner2.colorList.add(EnumDyeColor.byDyeDamage(tileEntityBanner2.baseColor));
            TileEntityBanner tileEntityBanner3 = a;
            a.patternResourceLocation = "b" + a.baseColor;
            if (tileEntityBanner.patterns != null) {
                int a2;
                int n = a2 = 0;
                while (n < a.patterns.getTagType()) {
                    NBTTagCompound a3 = a.patterns.getCompoundTagAt(a2);
                    TileEntityBanner$EnumBannerPattern a4 = TileEntityBanner$EnumBannerPattern.getPatternByID(a3.getString("Pattern"));
                    if (a4 != null) {
                        a.patternList.add(a4);
                        int a5 = a3.getInteger("Color");
                        a.colorList.add(EnumDyeColor.byDyeDamage(a5));
                        TileEntityBanner tileEntityBanner4 = a;
                        a.patternResourceLocation = a.patternResourceLocation + a4.getPatternName() + a5;
                    }
                    n = ++a2;
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void func_181020_a(NBTTagCompound nBTTagCompound, int n, NBTTagList nBTTagList) {
        void a;
        NBTTagCompound a2;
        a2.setInteger("Base", (int)a);
        if (nBTTagList != null) {
            void a3;
            a2.setTag("Patterns", (NBTBase)a3);
        }
    }

    public NBTTagList func_181021_d() {
        TileEntityBanner a;
        return a.patterns;
    }

    public String func_175116_e() {
        TileEntityBanner a;
        TileEntityBanner tileEntityBanner = a;
        tileEntityBanner();
        return tileEntityBanner.patternResourceLocation;
    }

    public int getBaseColor() {
        TileEntityBanner a;
        return a.baseColor;
    }

    @Override
    public void writeToNBT(NBTTagCompound a) {
        TileEntityBanner a2;
        TileEntityBanner tileEntityBanner = a2;
        NBTTagCompound nBTTagCompound = a;
        super.readFromNBT(nBTTagCompound);
        TileEntityBanner.func_181020_a(nBTTagCompound, tileEntityBanner.baseColor, a2.patterns);
    }

    /*
     * Unable to fully structure code
     */
    public void setItemValues(ItemStack var1_1) {
        a.patterns = null;
        if (!var1_1.isItemEnchantable()) ** GOTO lbl-1000
        if (a.getTagCompound().hasKey("BlockEntityTag", 10)) {
            a = a.getTagCompound().getCompoundTag("BlockEntityTag");
            if (a.hasKey("Patterns")) {
                a.patterns = (NBTTagList)a.getTagList("Patterns", 10).copy();
            }
            a.baseColor = a.hasKey("Base", 99) ? a.getInteger("Base") : a.getMetadata() & 15;
        } else lbl-1000:
        // 2 sources

        {
            a.baseColor = a.getMetadata() & 15;
        }
        v0 = a;
        a.patternList = null;
        v0.colorList = null;
        v0.patternResourceLocation = "";
        a.field_175119_g = true;
    }

    public static int getPatterns(ItemStack a) {
        NBTTagCompound a2 = a.getSubCompound("BlockEntityTag", false);
        if (a2 != null && a2.hasKey("Base")) {
            return a2.getInteger("Base");
        }
        return a.getMetadata();
    }

    public void initializeBannerData() {
        TileEntityBanner a;
        super.validate();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        TileEntityBanner a2;
        TileEntityBanner tileEntityBanner = a2;
        TileEntityBanner tileEntityBanner2 = a2;
        TileEntityBanner tileEntityBanner3 = a2;
        void v3 = a;
        super.writeToNBT((NBTTagCompound)v3);
        tileEntityBanner3.baseColor = v3.getInteger("Base");
        tileEntityBanner3.patterns = a.getTagList("Patterns", 10);
        tileEntityBanner2.patternList = null;
        tileEntityBanner2.colorList = null;
        tileEntityBanner.patternResourceLocation = null;
        tileEntityBanner.field_175119_g = true;
    }

    public List getPatternList() {
        TileEntityBanner a;
        TileEntityBanner tileEntityBanner = a;
        tileEntityBanner();
        return tileEntityBanner.patternList;
    }

    @Override
    public Packet getDescriptionPacket() {
        TileEntityBanner a;
        NBTTagCompound a2 = new NBTTagCompound();
        a.writeToNBT(a2);
        return new S35PacketUpdateTileEntity((BlockPos)a.field_175119_g, 6, a2);
    }

    public static void removeBannerData(ItemStack a) {
        NBTTagCompound a2 = a.getSubCompound("BlockEntityTag", false);
        if (a2 != null) {
            if (a2.hasKey("Patterns", 9)) {
                NBTTagList a3 = a2.getTagList("Patterns", 10);
                if (a3.getTagType() > 0) {
                    NBTTagList nBTTagList = a3;
                    nBTTagList.removeTag(nBTTagList.getTagType() - 1);
                    if (nBTTagList.hasNoTags()) {
                        ItemStack itemStack = a;
                        itemStack.getTagCompound().removeTag("BlockEntityTag");
                        if (itemStack.getTagCompound().hasNoTags()) {
                            a.readFromNBT(null);
                        }
                    }
                }
            }
        }
    }

    public List getColorList() {
        TileEntityBanner a;
        TileEntityBanner tileEntityBanner = a;
        tileEntityBanner();
        return tileEntityBanner.colorList;
    }
}

