/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Random;

public class EnchantmentNameParts {
    private static final EnchantmentNameParts instance = new EnchantmentNameParts();
    private Random rand;
    private String[] namePartsArray;

    public EnchantmentNameParts() {
        EnchantmentNameParts a;
        EnchantmentNameParts enchantmentNameParts = a;
        a.rand = new Random();
        a.namePartsArray = "the elder scrolls klaatu berata niktu xyzzy bless curse light darkness fire air earth water hot dry cold wet ignite snuff embiggen twist shorten stretch fiddle destroy imbue galvanize enchant free limited range of towards inside sphere cube self other ball mental physical grow shrink demon elemental spirit animal creature beast humanoid undead fresh stale ".split(" ");
    }

    public String generateNewRandomName() {
        int a;
        EnchantmentNameParts a2;
        int a3 = a2.rand.nextInt(2) + 3;
        String a4 = "";
        int n = a = 0;
        while (n < a3) {
            if (a > 0) {
                a4 = new StringBuilder().insert(0, a4).append(" ").toString();
            }
            EnchantmentNameParts enchantmentNameParts = a2;
            a4 = new StringBuilder().insert(0, a4).append(enchantmentNameParts.namePartsArray[enchantmentNameParts.rand.nextInt(a2.namePartsArray.length)]).toString();
            n = ++a;
        }
        return a4;
    }

    public static EnchantmentNameParts getInstance() {
        return instance;
    }

    public void reseedRandomGenerator(long a) {
        EnchantmentNameParts a2;
        a2.rand.setSeed(a);
    }
}

