/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.init;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockSkull;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.StringUtils;

public final class Bootstrap$7
extends BehaviorDefaultDispenseItem {
    private boolean field_179240_b = true;

    public Bootstrap$7() {
        Bootstrap$7 a;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public ItemStack dispenseStack(IBlockSource a, ItemStack a) {
        block4: {
            block3: {
                block5: {
                    block7: {
                        block6: {
                            v0 = a;
                            a = v0.getWorld();
                            a = BlockDispenser.getFacing(v0.getBlockMetadata());
                            a = v0.getBlockPos().offset(a);
                            a = Blocks.skull;
                            if (!a.isBlockFullCube(a) || !a.canDispenserPlace(a, a, a)) break block3;
                            if (a.scheduledUpdatesAreImmediate) break block4;
                            a.setBlockState(a, a.getDefaultState().withProperty(BlockSkull.FACING, (Comparable)EnumFacing.DOWN), 3);
                            var7_7 = a.getTileEntity(a);
                            if (!(a instanceof TileEntitySkull)) break block5;
                            if (a.getMetadata() != 3) break block6;
                            a = null;
                            if (!a.isItemEnchantable()) ** GOTO lbl28
                            a = a.getTagCompound();
                            if (a.hasKey("SkullOwner", 10)) {
                                a = NBTUtil.readGameProfileFromNBT(a.getCompoundTag("SkullOwner"));
                                v1 = a;
                            } else {
                                if (a.hasKey("SkullOwner", 8) && !StringUtils.isNullOrEmpty(a = a.getString("SkullOwner"))) {
                                    a = new GameProfile((UUID)null, a);
                                }
lbl28:
                                // 4 sources

                                v1 = a;
                            }
                            ((TileEntitySkull)v1).setPlayerProfile(a);
                            v2 = a;
                            break block7;
                        }
                        ((TileEntitySkull)a).setSkullRotation(a.getMetadata());
                        v2 = a;
                    }
                    ((TileEntitySkull)v2).setType(a.rotateX().getIndex() * 4);
                    Blocks.skull.checkWitherSpawn(a, a, (TileEntitySkull)a);
                }
                v3 = a;
                --v3.itemDamage;
                return v3;
            }
            a.field_179240_b = false;
        }
        return a;
    }

    @Override
    public void playDispenseSound(IBlockSource a) {
        Bootstrap$7 a2;
        if (a2.field_179240_b) {
            a.getWorld().playAuxSFX(1000, a.getBlockPos(), 0);
            return;
        }
        a.getWorld().playAuxSFX(1001, a.getBlockPos(), 0);
    }
}

