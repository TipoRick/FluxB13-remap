/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.creativetab;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs$1;
import net.minecraft.creativetab.CreativeTabs$10;
import net.minecraft.creativetab.CreativeTabs$11;
import net.minecraft.creativetab.CreativeTabs$12;
import net.minecraft.creativetab.CreativeTabs$2;
import net.minecraft.creativetab.CreativeTabs$3;
import net.minecraft.creativetab.CreativeTabs$4;
import net.minecraft.creativetab.CreativeTabs$5;
import net.minecraft.creativetab.CreativeTabs$6;
import net.minecraft.creativetab.CreativeTabs$7;
import net.minecraft.creativetab.CreativeTabs$8;
import net.minecraft.creativetab.CreativeTabs$9;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public abstract class CreativeTabs {
    public static final CreativeTabs[] creativeTabArray = new CreativeTabs[12];
    private boolean hasScrollbar;
    private final int tabIndex;
    private boolean drawTitle;
    public static final CreativeTabs tabBlock;
    public static final CreativeTabs tabDecorations;
    private final String tabLabel;
    public static final CreativeTabs tabRedstone;
    public static final CreativeTabs tabTransport;
    public static final CreativeTabs tabMisc;
    public static final CreativeTabs tabAllSearch;
    private EnumEnchantmentType[] enchantmentTypes;
    public static final CreativeTabs tabFood;
    public static final CreativeTabs tabTools;
    public static final CreativeTabs tabCombat;
    private ItemStack iconItemStack;
    public static final CreativeTabs tabBrewing;
    public static final CreativeTabs tabMaterials;
    public static final CreativeTabs tabInventory;
    private String theTexture;

    public ItemStack getIconItemStack() {
        CreativeTabs a;
        if (a.iconItemStack == null) {
            CreativeTabs creativeTabs = a;
            a.iconItemStack = new ItemStack(a.getTabIconItem(), 1, a.getTabColumn());
        }
        return a.iconItemStack;
    }

    public String getTabLabel() {
        CreativeTabs a;
        return a.theTexture;
    }

    public CreativeTabs setNoTitle() {
        CreativeTabs a;
        a.hasScrollbar = false;
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public CreativeTabs(int n, String string) {
        void a;
        CreativeTabs a2;
        CreativeTabs creativeTabs = a2;
        CreativeTabs creativeTabs2 = a2;
        a2.theTexture = "items.png";
        creativeTabs2.hasScrollbar = true;
        creativeTabs2.drawTitle = true;
        creativeTabs.tabIndex = a;
        creativeTabs.tabLabel = string;
        CreativeTabs.creativeTabArray[a] = a2;
    }

    public String getTranslatedTabLabel() {
        CreativeTabs a;
        return new StringBuilder().insert(0, "itemGroup.").append(a.getBackgroundImageName()).toString();
    }

    static {
        tabDecorations = new CreativeTabs$7(0, "buildingBlocks");
        tabFood = new CreativeTabs$5(1, "decorations");
        tabRedstone = new CreativeTabs$2(2, "redstone");
        tabMisc = new CreativeTabs$4(3, "transportation");
        EnumEnchantmentType[] enumEnchantmentTypeArray = new EnumEnchantmentType[1];
        enumEnchantmentTypeArray[0] = EnumEnchantmentType.ARMOR_FEET;
        tabMaterials = new CreativeTabs$10(4, "misc").setRelevantEnchantmentTypes(enumEnchantmentTypeArray);
        tabBlock = new CreativeTabs$11(5, "search").setBackgroundImageName("item_search.png");
        tabInventory = new CreativeTabs$12(6, "food");
        EnumEnchantmentType[] enumEnchantmentTypeArray2 = new EnumEnchantmentType[3];
        enumEnchantmentTypeArray2[0] = EnumEnchantmentType.BREAKABLE;
        enumEnchantmentTypeArray2[1] = EnumEnchantmentType.ALL;
        enumEnchantmentTypeArray2[2] = EnumEnchantmentType.ARMOR_HEAD;
        tabAllSearch = new CreativeTabs$6(7, "tools").setRelevantEnchantmentTypes(enumEnchantmentTypeArray2);
        EnumEnchantmentType[] enumEnchantmentTypeArray3 = new EnumEnchantmentType[7];
        enumEnchantmentTypeArray3[0] = EnumEnchantmentType.FISHING_ROD;
        enumEnchantmentTypeArray3[1] = EnumEnchantmentType.ARMOR_TORSO;
        enumEnchantmentTypeArray3[2] = EnumEnchantmentType.DIGGER;
        enumEnchantmentTypeArray3[3] = EnumEnchantmentType.ARMOR;
        enumEnchantmentTypeArray3[4] = EnumEnchantmentType.ARMOR_LEGS;
        enumEnchantmentTypeArray3[5] = EnumEnchantmentType.WEAPON;
        enumEnchantmentTypeArray3[6] = EnumEnchantmentType.BOW;
        tabTransport = new CreativeTabs$9(8, "combat").setRelevantEnchantmentTypes(enumEnchantmentTypeArray3);
        tabCombat = new CreativeTabs$3(9, "brewing");
        tabBrewing = new CreativeTabs$8(10, "materials");
        tabTools = new CreativeTabs$1(11, "inventory").setBackgroundImageName("inventory.png").setNoTitle().setNoScrollbar();
    }

    public void displayAllReleventItems(List a) {
        CreativeTabs a2;
        for (Item a3 : Item.itemRegistry) {
            if (a3 == null || a3.getCreativeTab() != a2) continue;
            Item item = a3;
            item.getSubItems(item, a2, a);
        }
        if (a2.getRelevantEnchantmentTypes() != null) {
            CreativeTabs creativeTabs = a2;
            creativeTabs.addEnchantmentBooksToList(a, creativeTabs.getRelevantEnchantmentTypes());
        }
    }

    public boolean drawInForegroundOfTab() {
        CreativeTabs a;
        return a.hasScrollbar;
    }

    public void addEnchantmentBooksToList(List a, EnumEnchantmentType ... a2) {
        int n;
        Enchantment[] enchantmentArray = Enchantment.enchantmentsBookList;
        int n2 = Enchantment.enchantmentsBookList.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Enchantment a3 = enchantmentArray[n];
            if (a3 != null && a3.type != null) {
                int a4;
                boolean a5 = false;
                int n4 = a4 = 0;
                while (n4 < a2.length && !a5) {
                    if (a3.type == a2[a4]) {
                        a5 = true;
                    }
                    n4 = ++a4;
                }
                if (a5) {
                    Enchantment enchantment = a3;
                    a.add(Items.enchanted_book.getEnchantedItemStack(new EnchantmentData(enchantment, enchantment.getWeight())));
                }
            }
            n3 = ++n;
        }
    }

    public abstract Item getTabIconItem();

    public EnumEnchantmentType[] getRelevantEnchantmentTypes() {
        CreativeTabs a;
        return a.enchantmentTypes;
    }

    public boolean shouldHidePlayerInventory() {
        CreativeTabs a;
        return a.drawTitle;
    }

    public CreativeTabs setBackgroundImageName(String a) {
        CreativeTabs a2;
        a2.theTexture = a;
        return a2;
    }

    public CreativeTabs setRelevantEnchantmentTypes(EnumEnchantmentType ... a) {
        CreativeTabs a2;
        a2.enchantmentTypes = a;
        return a2;
    }

    public String getBackgroundImageName() {
        CreativeTabs a;
        return a.tabLabel;
    }

    public boolean hasRelevantEnchantmentType(EnumEnchantmentType a) {
        int n;
        CreativeTabs a2;
        if (a2.enchantmentTypes == null) {
            return false;
        }
        EnumEnchantmentType[] enumEnchantmentTypeArray = a2.enchantmentTypes;
        int n2 = a2.enchantmentTypes.length;
        int n3 = n = 0;
        while (n3 < n2) {
            if (enumEnchantmentTypeArray[n] == a) {
                return true;
            }
            n3 = ++n;
        }
        return false;
    }

    public CreativeTabs setNoScrollbar() {
        CreativeTabs a;
        a.drawTitle = false;
        return a;
    }

    public boolean isTabInFirstRow() {
        CreativeTabs a;
        if (a.tabIndex < 6) {
            return true;
        }
        return false;
    }

    public int getTabIndex() {
        CreativeTabs a;
        return a.tabIndex;
    }

    public int getIconItemDamage() {
        CreativeTabs a;
        return a.tabIndex % 6;
    }

    public int getTabColumn() {
        return 0;
    }
}

