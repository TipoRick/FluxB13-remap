/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item.crafting;

import net.minecraft.client.gui.GuiKeyBindingList$1;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityBanner$EnumBannerPattern;
import net.minecraft.world.World;

public class RecipesBanners$RecipeAddPattern
implements IRecipe {
    @Override
    public boolean matches(InventoryCrafting a, World a2) {
        RecipesBanners$RecipeAddPattern a3;
        int a4;
        boolean a5 = false;
        int n = a4 = 0;
        while (n < a.getWidth()) {
            ItemStack a6 = a.getStackInSlot(a4);
            if (a6 != null && a6.getItem() == Items.iron_ingot) {
                if (a5) {
                    return false;
                }
                if (TileEntityBanner.getBaseColor(a6) >= 6) {
                    return false;
                }
                a5 = true;
            }
            n = ++a4;
        }
        if (!a5) {
            return false;
        }
        if (a3.func_179533_c(a) != null) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack[] getRemainingItems(InventoryCrafting a) {
        int a2;
        ItemStack[] a3 = new ItemStack[a.getWidth()];
        int n = a2 = 0;
        while (n < a3.length) {
            ItemStack a4 = a.getStackInSlot(a2);
            if (a4 != null && a4.getItem().isDamageable()) {
                ItemStack itemStack;
                itemStack.setItem(a4.getItem().setFull3D());
                a3[a2] = itemStack;
            }
            n = ++a2;
        }
        return a3;
    }

    @Override
    public int getRecipeSize() {
        return 10;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return null;
    }

    private RecipesBanners$RecipeAddPattern() {
        RecipesBanners$RecipeAddPattern a;
    }

    public RecipesBanners$RecipeAddPattern(GuiKeyBindingList.1 a) {
        a2();
        RecipesBanners$RecipeAddPattern a2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        RecipesBanners$RecipeAddPattern recipesBanners$RecipeAddPattern;
        ItemStack a2;
        block7: {
            RecipesBanners$RecipeAddPattern a3;
            int a4;
            a2 = null;
            int n = a4 = 0;
            while (n < a.getWidth()) {
                ItemStack a5 = a.getStackInSlot(a4);
                if (a5 != null && a5.getItem() == Items.iron_ingot) {
                    a2 = a5.copy();
                    recipesBanners$RecipeAddPattern = a3;
                    a2.itemDamage = 1;
                    break block7;
                }
                n = ++a4;
            }
            recipesBanners$RecipeAddPattern = a3;
        }
        TileEntityBanner$EnumBannerPattern a6 = recipesBanners$RecipeAddPattern.func_179533_c(a);
        if (a6 != null) {
            void a7;
            ItemStack itemStack;
            Object a8;
            int a9;
            block8: {
                int a10;
                a9 = 0;
                int n = a10 = 0;
                while (n < a.getWidth()) {
                    a8 = a.getStackInSlot(a10);
                    if (a8 != null && ((ItemStack)a8).getItem() == Items.flint_and_steel) {
                        itemStack = a2;
                        a9 = ((ItemStack)a8).getMetadata();
                        break block8;
                    }
                    n = ++a10;
                }
                itemStack = a2;
            }
            NBTTagCompound a11 = itemStack.getSubCompound("BlockEntityTag", true);
            a8 = null;
            if (a11.hasKey("Patterns", 9)) {
                a8 = a11.getTagList("Patterns", 10);
            } else {
                a8 = new NBTTagList();
                a11.setTag("Patterns", (NBTBase)a8);
            }
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            void v4 = a7;
            v4.setString("Pattern", a6.getPatternName());
            v4.setInteger("Color", a9);
            ((NBTTagList)a8).appendTag((NBTBase)v4);
        }
        return a2;
    }

    private TileEntityBanner$EnumBannerPattern func_179533_c(InventoryCrafting a) {
        int n;
        TileEntityBanner$EnumBannerPattern[] tileEntityBanner$EnumBannerPatternArray = TileEntityBanner$EnumBannerPattern.values();
        int n2 = tileEntityBanner$EnumBannerPatternArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            TileEntityBanner$EnumBannerPattern a2 = tileEntityBanner$EnumBannerPatternArray[n];
            if (a2.hasCraftingStack()) {
                int a3;
                int a4;
                int a5;
                boolean a6 = true;
                if (a2.hasValidCrafting()) {
                    int n4;
                    block21: {
                        a5 = 0;
                        a4 = 0;
                        int n5 = a3 = 0;
                        while (n5 < a.getWidth() && a6) {
                            ItemStack a7 = a.getStackInSlot(a3);
                            if (a7 != null && a7.getItem() != Items.iron_ingot) {
                                if (a7.getItem() == Items.flint_and_steel) {
                                    if (a4 != 0) {
                                        a6 = false;
                                        n4 = a5;
                                        break block21;
                                    }
                                    a4 = 1;
                                } else {
                                    if (a5 != 0 || !a7.isItemStackEqual(a2.getCraftingStack())) {
                                        a6 = false;
                                        n4 = a5;
                                        break block21;
                                    }
                                    a5 = 1;
                                }
                            }
                            n5 = ++a3;
                        }
                        n4 = a5;
                    }
                    if (n4 == 0) {
                        a6 = false;
                    }
                } else if (a.getWidth() == a2.getCraftingLayers().length * a2.getCraftingLayers()[0].length()) {
                    a5 = -1;
                    int n6 = a4 = 0;
                    while (n6 < a.getWidth() && a6) {
                        a3 = a4 / 3;
                        int a8 = a4 % 3;
                        ItemStack a9 = a.getStackInSlot(a4);
                        if (a9 != null && a9.getItem() != Items.iron_ingot) {
                            if (a9.getItem() != Items.flint_and_steel) {
                                a6 = false;
                                break;
                            }
                            if (a5 != -1 && a5 != a9.getMetadata()) {
                                a6 = false;
                                break;
                            }
                            if (a2.getCraftingLayers()[a3].charAt(a8) == ' ') {
                                a6 = false;
                                break;
                            }
                            a5 = a9.getMetadata();
                        } else if (a2.getCraftingLayers()[a3].charAt(a8) != ' ') {
                            a6 = false;
                            break;
                        }
                        n6 = ++a4;
                    }
                } else {
                    a6 = false;
                }
                if (a6) {
                    return a2;
                }
            }
            n3 = ++n;
        }
        return null;
    }
}

