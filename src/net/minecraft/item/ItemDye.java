/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class ItemDye
extends Item {
    public static final int[] dyeColors;

    @Override
    public boolean itemInteractionForEntity(ItemStack a, EntityPlayer a2, EntityLivingBase a3) {
        if (a3 instanceof EntitySheep) {
            EntitySheep a4 = (EntitySheep)a3;
            EnumDyeColor a5 = EnumDyeColor.byDyeDamage(a.getMetadata());
            if (!a4.getSheared() && a4.getFleeceColor() != a5) {
                a4.setFleeceColor(a5);
                --a.itemDamage;
            }
            return true;
        }
        return false;
    }

    public static boolean applyBonemeal(ItemStack a, World a2, BlockPos a3) {
        IBlockState a4 = a2.getBlockState(a3);
        if (a4.getBlock() instanceof IGrowable) {
            IGrowable a5 = (IGrowable)((Object)a4.getBlock());
            World world = a2;
            if (a5.canGrow(world, a3, a4, world.scheduledUpdatesAreImmediate)) {
                if (!a2.scheduledUpdatesAreImmediate) {
                    World world2 = a2;
                    if (a5.canUseBonemeal(world2, world2.rand, a3, a4)) {
                        World world3 = a2;
                        a5.grow(world3, world3.rand, a3, a4);
                    }
                    --a.itemDamage;
                }
                return true;
            }
        }
        return false;
    }

    public static ItemDye() {
        int[] nArray = new int[16];
        nArray[0] = 0x1E1B1B;
        nArray[1] = 11743532;
        nArray[2] = 3887386;
        nArray[3] = 5320730;
        nArray[4] = 2437522;
        nArray[5] = 8073150;
        nArray[6] = 2651799;
        nArray[7] = 0xABABAB;
        nArray[8] = 0x434343;
        nArray[9] = 14188952;
        nArray[10] = 4312372;
        nArray[11] = 14602026;
        nArray[12] = 6719955;
        nArray[13] = 12801229;
        nArray[14] = 15435844;
        nArray[15] = 0xF0F0F0;
        dyeColors = nArray;
    }

    public static void spawnBonemealParticles(World a, BlockPos a2, int a3) {
        Block a4;
        if (a3 == 0) {
            a3 = 15;
        }
        if ((a4 = a.getBlockState(a2).getBlock()).getMaterial() != Material.clay) {
            int a5;
            a4.setBlockBoundsBasedOnState(a, a2);
            int n = a5 = 0;
            while (n < a3) {
                double a6 = itemRand.nextGaussian() * 0.02;
                double a7 = itemRand.nextGaussian() * 0.02;
                double a8 = itemRand.nextGaussian() * 0.02;
                a.spawnParticle(EnumParticleTypes.MOB_APPEARANCE, (float)a2.getY() + itemRand.nextFloat(), (double)a2.getX() + (double)itemRand.nextFloat() * a4.getBlockBoundsMinY(), (double)((float)a2.getZ() + itemRand.nextFloat()), a6, a7, a8, new int[0]);
                n = ++a5;
            }
        }
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        ItemDye a2;
        int a3 = a.getMetadata();
        return new StringBuilder().insert(0, super.getUnlocalizedName()).append(".").append(EnumDyeColor.byDyeDamage(a3).getName()).toString();
    }

    @Override
    public void getSubItems(Item a, CreativeTabs a2, List a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            if (n >= 16) break;
            a3.add(new ItemStack(a, 1, a4++));
            n = a4;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        IBlockState a9;
        if (!a2.canPlayerEdit(a4.offset(a5), a5, a)) {
            return false;
        }
        EnumDyeColor a10 = EnumDyeColor.byDyeDamage(a.getMetadata());
        if (a10 == EnumDyeColor.RED) {
            if (ItemDye.applyBonemeal(a, a3, a4)) {
                if (!a3.scheduledUpdatesAreImmediate) {
                    a3.playAuxSFX(2005, a4, 0);
                }
                return true;
            }
        } else if (a10 == EnumDyeColor.WHITE && (a9 = a3.getBlockState(a4)).getBlock() == Blocks.mossy_cobblestone && a9.getValue(BlockPlanks.VARIANT) == BlockPlanks$EnumType.ACACIA) {
            if (a5 == EnumFacing.SOUTH) {
                return false;
            }
            if (a5 == EnumFacing.DOWN) {
                return false;
            }
            if (a3.isBlockFullCube(a4 = a4.offset(a5))) {
                void a11;
                IBlockState iBlockState = Blocks.jukebox.onBlockPlaced(a3, a4, a5, a6, a7, a8, 0, a2);
                a3.setBlockState(a4, (IBlockState)a11, 2);
                if (!a2.capabilities.isCreativeMode) {
                    --a.itemDamage;
                }
            }
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

