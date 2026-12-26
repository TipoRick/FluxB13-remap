/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import org.yaml.snakeyaml.events.ImplicitTuple;

public class RecipeFireworks
implements IRecipe {
    private ItemStack field_92102_a;

    public RecipeFireworks() {
        RecipeFireworks a;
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
    public ItemStack getRecipeOutput() {
        RecipeFireworks a;
        return a.field_92102_a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean matches(InventoryCrafting inventoryCrafting, World world) {
        Object a;
        void a2;
        int a3;
        a10.field_92102_a = null;
        int a4 = 0;
        int a5 = 0;
        int a6 = 0;
        int a7 = 0;
        int a8 = 0;
        int a9 = 0;
        int n = a3 = 0;
        while (n < a2.getWidth()) {
            a = a2.getStackInSlot(a3);
            if (a != null) {
                if (((ItemStack)a).getItem() == Items.speckled_melon) {
                    ++a5;
                } else if (((ItemStack)a).getItem() == Items.diamond_shovel) {
                    ++a7;
                } else if (((ItemStack)a).getItem() == Items.flint_and_steel) {
                    ++a6;
                } else if (((ItemStack)a).getItem() == Items.gunpowder) {
                    ++a4;
                } else if (((ItemStack)a).getItem() == Items.golden_horse_armor) {
                    ++a8;
                } else if (((ItemStack)a).getItem() == Items.blaze_powder) {
                    ++a8;
                } else if (((ItemStack)a).getItem() == Items.iron_door) {
                    ++a9;
                } else if (((ItemStack)a).getItem() == Items.apple) {
                    ++a9;
                } else if (((ItemStack)a).getItem() == Items.cooked_porkchop) {
                    ++a9;
                } else {
                    if (((ItemStack)a).getItem() != Items.record_strad) {
                        return false;
                    }
                    ++a9;
                }
            }
            n = ++a3;
        }
        a8 = a8 + a6 + a9;
        if (a5 <= 3) {
            if (a4 <= 1) {
                RecipeFireworks a10;
                if (a5 >= 1) {
                    if (a4 == 1 && a8 == 0) {
                        ItemStack itemStack;
                        RecipeFireworks recipeFireworks = a10;
                        itemStack.setItem(Items.record_stal);
                        recipeFireworks.field_92102_a = itemStack;
                        if (a7 > 0) {
                            int a11;
                            NBTTagCompound a12 = new NBTTagCompound();
                            a = new NBTTagCompound();
                            NBTTagList a13 = new NBTTagList();
                            int n2 = a11 = 0;
                            while (n2 < a2.getWidth()) {
                                ItemStack a14 = a2.getStackInSlot(a11);
                                if (a14 != null && a14.getItem() == Items.diamond_shovel && a14.isItemEnchantable()) {
                                    if (a14.getTagCompound().hasKey("Explosion", 10)) {
                                        a13.appendTag(a14.getTagCompound().getCompoundTag(ImplicitTuple.method711("`~UjJuLiK")));
                                    }
                                }
                                n2 = ++a11;
                            }
                            ((NBTTagCompound)a).setTag("Explosions", a13);
                            ((NBTTagCompound)a).setByte(ImplicitTuple.method711("@IoBnQ"), (byte)a5);
                            a12.setTag("Fireworks", (NBTBase)a);
                            a10.field_92102_a.readFromNBT(a12);
                        }
                        return true;
                    }
                }
                if (a5 == 1 && a4 == 0 && a7 == 0 && a6 > 0) {
                    if (a9 <= 1) {
                        int a15;
                        int a16;
                        ItemStack itemStack;
                        RecipeFireworks recipeFireworks = a10;
                        itemStack.setItem(Items.diamond_shovel);
                        recipeFireworks.field_92102_a = itemStack;
                        NBTTagCompound a17 = new NBTTagCompound();
                        a = new NBTTagCompound();
                        int a18 = 0;
                        ArrayList a19 = Lists.newArrayList();
                        int n3 = a16 = 0;
                        while (n3 < a2.getWidth()) {
                            ItemStack a20 = a2.getStackInSlot(a16);
                            if (a20 != null) {
                                if (a20.getItem() == Items.flint_and_steel) {
                                    a19.add(ItemDye.dyeColors[a20.getMetadata() & 0xF]);
                                } else if (a20.getItem() == Items.golden_horse_armor) {
                                    ((NBTTagCompound)a).setBoolean(ImplicitTuple.method711("cjLeNcW"), true);
                                } else if (a20.getItem() == Items.blaze_powder) {
                                    ((NBTTagCompound)a).setBoolean("Trail", true);
                                } else if (a20.getItem() == Items.iron_door) {
                                    a18 = 1;
                                } else if (a20.getItem() == Items.apple) {
                                    a18 = 4;
                                } else if (a20.getItem() == Items.cooked_porkchop) {
                                    a18 = 2;
                                } else if (a20.getItem() == Items.record_strad) {
                                    a18 = 3;
                                }
                            }
                            n3 = ++a16;
                        }
                        int[] a22 = new int[a19.size()];
                        int n4 = a15 = 0;
                        while (n4 < a22.length) {
                            int n5 = a15++;
                            a22[n5] = (Integer)a19.get(n5);
                            n4 = a15;
                        }
                        ((NBTTagCompound)a).setIntArray(ImplicitTuple.method711("EJjJtV"), a22);
                        ((NBTTagCompound)a).setByte("Type", (byte)a18);
                        a17.setTag(ImplicitTuple.method711("`~UjJuLiK"), (NBTBase)a);
                        a10.field_92102_a.readFromNBT(a17);
                        return true;
                    }
                }
                if (a5 == 0 && a4 == 0) {
                    if (a7 == 1 && a6 > 0 && a6 == a8) {
                        int a21;
                        int a22;
                        ArrayList a23 = Lists.newArrayList();
                        int n6 = a22 = 0;
                        while (n6 < a2.getWidth()) {
                            ItemStack a24 = a2.getStackInSlot(a22);
                            if (a24 != null) {
                                if (a24.getItem() == Items.flint_and_steel) {
                                    a23.add(ItemDye.dyeColors[a24.getMetadata() & 0xF]);
                                } else if (a24.getItem() == Items.diamond_shovel) {
                                    RecipeFireworks recipeFireworks = a10;
                                    recipeFireworks.field_92102_a = a24.copy();
                                    recipeFireworks.field_92102_a.itemDamage = 1;
                                }
                            }
                            n6 = ++a22;
                        }
                        int[] a32 = new int[a23.size()];
                        int n7 = a21 = 0;
                        while (n7 < a32.length) {
                            int n8 = a21++;
                            a32[n8] = (Integer)a23.get(n8);
                            n7 = a21;
                        }
                        if (a10.field_92102_a != null && a10.field_92102_a.isItemEnchantable()) {
                            NBTTagCompound a25 = a10.field_92102_a.getTagCompound().getCompoundTag("Explosion");
                            if (a25 == null) {
                                return false;
                            }
                            a25.setIntArray(ImplicitTuple.method711("@Db@EJjJtV"), a32);
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
        }
        return false;
    }

    @Override
    public int getRecipeSize() {
        return 10;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting a) {
        RecipeFireworks a2;
        return a2.field_92102_a.copy();
    }
}

