/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module;

public final class Category
extends Enum {
    public static final /* enum */ Category category;
    public static final /* enum */ Category category2;
    private static final Category[] array;
    public static final /* enum */ Category category3;
    public static final /* enum */ Category category4;
    public static final /* enum */ Category category5;
    public static final /* enum */ Category category6;
    public static final /* enum */ Category category7;

    public static Category[] method2459() {
        return (Category[])array.clone();
    }

    static {
        category4 = new Category("Combat", 0);
        category3 = new Category("Movement", 1);
        category5 = new Category("Render", 2);
        category7 = new Category("Player", 3);
        category6 = new Category("World", 4);
        category = new Category("Ghost", 5);
        category2 = new Category("Misc", 6);
        Category[] categoryArray = new Category[7];
        categoryArray[0] = category4;
        categoryArray[1] = category3;
        categoryArray[2] = category5;
        categoryArray[3] = category7;
        categoryArray[4] = category6;
        categoryArray[5] = category;
        categoryArray[6] = category2;
        array = categoryArray;
    }

    public static Category method2460(String a) {
        return Enum.valueOf(Category.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Category() {
        void var2_-1;
        void var1_-1;
        Category a;
    }
}

