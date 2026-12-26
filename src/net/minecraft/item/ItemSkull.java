/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.item;

import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.BlockSkull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemSkull
extends Item {
    private static final String[] skullTypes;

    @Override
    public int getMetadata(int a) {
        return a;
    }

    @Override
    public void getSubItems(Item a, CreativeTabs a2, List a3) {
        int a4;
        int n = a4 = 0;
        while (n < skullTypes.length) {
            a3.add(new ItemStack(a, 1, a4++));
            n = a4;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean updateItemStackNBT(NBTTagCompound nBTTagCompound) {
        ItemSkull a;
        void a2;
        void v0 = a2;
        super.updateItemStackNBT((NBTTagCompound)v0);
        if (v0.hasKey("SkullOwner", 8) && a2.getString("SkullOwner").length() > 0) {
            GameProfile a3 = new GameProfile((UUID)null, a2.getString("SkullOwner"));
            a3 = TileEntitySkull.updateGameprofile(a3);
            a2.setTag("SkullOwner", NBTUtil.writeGameProfile(new NBTTagCompound(), a3));
            return true;
        }
        return false;
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        ItemSkull a2;
        int a3 = a.getMetadata();
        if (a3 < 0 || a3 >= skullTypes.length) {
            a3 = 0;
        }
        return new StringBuilder().insert(0, super.getUnlocalizedName()).append(".").append(skullTypes[a3]).toString();
    }

    @Override
    public String getItemStackDisplayName(ItemStack a) {
        ItemSkull a2;
        if (a.getMetadata() == 3 && a.isItemEnchantable()) {
            if (a.getTagCompound().hasKey("SkullOwner", 8)) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a.getTagCompound().getString("SkullOwner");
                return StatCollector.translateToLocalFormatted("item.skull.player.name", objectArray);
            }
            if (a.getTagCompound().hasKey("SkullOwner", 10)) {
                NBTTagCompound a3 = a.getTagCompound().getCompoundTag("SkullOwner");
                if (a3.hasKey("Name", 8)) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a3.getString("Name");
                    return StatCollector.translateToLocalFormatted("item.skull.player.name", objectArray);
                }
            }
        }
        return super.getPotionEffect(a);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a, World a, BlockPos a, EnumFacing a, float a, float a, float a) {
        block9: {
            block10: {
                block12: {
                    block11: {
                        if (a == EnumFacing.SOUTH) {
                            return false;
                        }
                        if (!a.getBlockState(a).getBlock().isReplaceable(a, a)) {
                            if (!a.getBlockState(a).getBlock().getMaterial().getCanBurn()) {
                                return false;
                            }
                            a = a.offset(a);
                        }
                        if (!a.canPlayerEdit(a, a, a)) {
                            return false;
                        }
                        if (!Blocks.skull.canPlaceBlockAt(a, a)) {
                            return false;
                        }
                        if (a.scheduledUpdatesAreImmediate) break block9;
                        a.setBlockState(a, Blocks.skull.getDefaultState().withProperty(BlockSkull.FACING, (Comparable)a), 3);
                        a = 0;
                        if (a == EnumFacing.DOWN) {
                            a = MathHelper.floor_double((double)(a.experienceTotal * 16.0f / 360.0f) + 0.5) & 15;
                        }
                        if (!((a = a.getTileEntity(a)) instanceof TileEntitySkull)) break block10;
                        a = (TileEntitySkull)a;
                        if (a.getMetadata() != 3) break block11;
                        a = null;
                        if (!a.isItemEnchantable()) ** GOTO lbl48
                        a = a.getTagCompound();
                        v0 = a;
                        if (a.hasKey("SkullOwner", 10)) {
                            a = NBTUtil.readGameProfileFromNBT(v0.getCompoundTag("SkullOwner"));
                            v1 = a;
                        } else {
                            if (v0.hasKey("SkullOwner", 8) && a.getString("SkullOwner").length() > 0) {
                                a = new GameProfile((UUID)null, a.getString("SkullOwner"));
                            }
lbl48:
                            // 4 sources

                            v1 = a;
                        }
                        v1.setPlayerProfile(a);
                        v2 = a;
                        break block12;
                    }
                    v3 = a;
                    v2 = v3;
                    v3.setSkullRotation(a.getMetadata());
                }
                v2.setType(a);
                Blocks.skull.checkWitherSpawn(a, a, a);
            }
            --a.itemDamage;
        }
        return true;
    }

    public ItemSkull() {
        ItemSkull a;
        ItemSkull itemSkull = a;
        itemSkull.setCreativeTab(CreativeTabs.tabFood);
        a.setMaxDamage(0);
        a.setHasSubtypes(true);
    }

    static {
        String[] stringArray = new String[5];
        stringArray[0] = "skeleton";
        stringArray[1] = "wither";
        stringArray[2] = "zombie";
        stringArray[3] = "char";
        stringArray[4] = "creeper";
        skullTypes = stringArray;
    }
}

