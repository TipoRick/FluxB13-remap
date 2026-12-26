/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.potion;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.IntegerCache;

public class PotionHelper {
    public static final String field_77924_a;
    public static final String sugarEffect;
    public static final String ghastTearEffect;
    public static final String spiderEyeEffect;
    public static final String fermentedSpiderEyeEffect;
    public static final String speckledMelonEffect;
    public static final String blazePowderEffect;
    public static final String magmaCreamEffect;
    private static final String[] potionPrefixes;
    public static final String redstoneEffect;
    private static final Map potionRequirements;
    public static final String glowstoneEffect;
    public static final String gunpowderEffect;
    public static final String goldenCarrotEffect;
    private static final Map potionAmplifiers;
    private static final Map DATAVALUE_COLORS;
    public static final String pufferfishEffect;
    public static final String rabbitFootEffect;

    /*
     * Unable to fully structure code
     */
    public static int applyIngredient(int a, String a) {
        a = 0;
        a = a.length();
        a = false;
        a = false;
        a = false;
        a = false;
        a = 0;
        v0 = a = a;
        while (v0 < a) {
            a = a.charAt(a);
            if (a < '0') ** GOTO lbl-1000
            if (a <= '9') {
                a *= 10;
                a += a - 48;
                a = true;
            } else if (a == '!') {
                if (a) {
                    a = PotionHelper.brewBitOperations(a, a, a, a, a);
                    a = false;
                    a = false;
                    a = false;
                    a = false;
                    a = 0;
                }
                a = true;
            } else if (a == '-') {
                if (a) {
                    a = PotionHelper.brewBitOperations(a, a, a, a, a);
                    a = false;
                    a = false;
                    a = false;
                    a = false;
                    a = 0;
                }
                a = true;
            } else if (a == '+') {
                if (a) {
                    a = PotionHelper.brewBitOperations(a, a, a, a, a);
                    a = false;
                    a = false;
                    a = false;
                    a = false;
                    a = 0;
                }
            } else if (a == '&') {
                if (a) {
                    a = PotionHelper.brewBitOperations(a, a, a, a, a);
                    a = false;
                    a = false;
                    a = false;
                    a = false;
                    a = 0;
                }
                a = true;
            }
            v0 = ++a;
        }
        if (a) {
            a = PotionHelper.brewBitOperations(a, a, a, a, a);
        }
        return a & 32767;
    }

    public static boolean checkFlag(int a, int a2) {
        if ((a & 1 << a2) != 0) {
            return true;
        }
        return false;
    }

    public static int calcPotionLiquidColor(Collection a) {
        int a2 = 3694022;
        if (a != null && !a.isEmpty()) {
            float a3 = 0.0f;
            float a4 = 0.0f;
            float a5 = 0.0f;
            float a6 = 0.0f;
            for (PotionEffect a7 : a) {
                int a8;
                if (!a7.getIsShowParticles()) continue;
                int a9 = Potion.potionTypes[a7.getDuration()].getId();
                int n = a8 = 0;
                while (n <= a7.getAmplifier()) {
                    a3 += (float)(a9 >> 16 & 0xFF) / 255.0f;
                    a4 += (float)(a9 >> 8 & 0xFF) / 255.0f;
                    a5 += (float)(a9 >> 0 & 0xFF) / 255.0f;
                    a6 += 1.0f;
                    n = ++a8;
                }
            }
            if (a6 == 0.0f) {
                return 0;
            }
            a3 = a3 / a6 * 255.0f;
            a4 = a4 / a6 * 255.0f;
            a5 = a5 / a6 * 255.0f;
            return (int)a3 << 16 | (int)a4 << 8 | (int)a5;
        }
        return a2;
    }

    private static int brewBitOperations(int a, int a2, boolean a3, boolean a4, boolean a5) {
        if (a5) {
            if (!PotionHelper.checkFlag(a, a2)) {
                return 0;
            }
        } else {
            if (a3) {
                return a &= ~(1 << a2);
            }
            if (a4) {
                int n = a;
                if ((a & 1 << a2) == 0) {
                    a = n | 1 << a2;
                    return a;
                }
                a = n & ~(1 << a2);
                return a;
            }
            a |= 1 << a2;
        }
        return a;
    }

    private static int getPotionPrefixIndex(int a) {
        int a2 = 0;
        int n = a;
        while (n > 0) {
            int n2 = a;
            ++a2;
            n = a = n2 & n2 - 1;
        }
        return a2;
    }

    public static int func_77908_a(int a, int a2, int a3, int a4, int a5, int a6) {
        int n;
        int n2;
        if (PotionHelper.checkFlag(a, a2)) {
            n2 = 16;
            n = a;
        } else {
            n2 = 0;
            n = a;
        }
        return n2 | (PotionHelper.checkFlag(n, a3) ? 8 : 0) | (PotionHelper.checkFlag(a, a4) ? 4 : 0) | (PotionHelper.checkFlag(a, a5) ? 2 : 0) | (PotionHelper.checkFlag(a, a6) ? 1 : 0);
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

    private static int func_77904_a(boolean a, boolean a2, boolean a3, int a4, int a5, int a6, int a7) {
        boolean bl;
        int a8;
        block3: {
            block7: {
                block4: {
                    block6: {
                        block5: {
                            block2: {
                                a8 = 0;
                                if (!a) break block2;
                                a8 = PotionHelper.isFlagSet(a7, a5);
                                bl = a2;
                                break block3;
                            }
                            if (a4 == -1) break block4;
                            if (a4 != 0 || PotionHelper.getPotionPrefixIndex(a7) != a5) break block5;
                            a8 = 1;
                            bl = a2;
                            break block3;
                        }
                        if (a4 != 1 || PotionHelper.getPotionPrefixIndex(a7) <= a5) break block6;
                        a8 = 1;
                        bl = a2;
                        break block3;
                    }
                    if (a4 != 2 || PotionHelper.getPotionPrefixIndex(a7) >= a5) break block7;
                    a8 = 1;
                    bl = a2;
                    break block3;
                }
                a8 = PotionHelper.isFlagUnset(a7, a5);
            }
            bl = a2;
        }
        if (bl) {
            a8 *= a6;
        }
        if (a3) {
            a8 *= -1;
        }
        return a8;
    }

    public static boolean getAreAmbient(Collection a) {
        Iterator iterator = a.iterator();
        while (iterator.hasNext()) {
            if (((PotionEffect)iterator.next()).getIsPotionDurationMax()) continue;
            return false;
        }
        return true;
    }

    public static int countSetFlags(int a) {
        return PotionHelper.func_77908_a(a, 5, 4, 3, 2, 1);
    }

    public static String getPotionPrefix(int a) {
        int a2 = PotionHelper.countSetFlags(a);
        return potionPrefixes[a2];
    }

    private static int isFlagSet(int a, int a2) {
        if (PotionHelper.checkFlag(a, a2)) {
            return 0;
        }
        return 1;
    }

    static {
        redstoneEffect = "-0+1-2-3&4-4+13";
        goldenCarrotEffect = "+0-1-2-3&4-4+13";
        blazePowderEffect = "-0-1+2-3&4-4+13";
        glowstoneEffect = "-0+3-4+13";
        field_77924_a = "+0-1+2-3&4-4+13";
        speckledMelonEffect = "+0-1-2+3&4-4+13";
        ghastTearEffect = "+0+1-2-3&4-4+13";
        pufferfishEffect = "-5+6-7";
        fermentedSpiderEyeEffect = "+5-6-7";
        spiderEyeEffect = "+14&13-13";
        gunpowderEffect = "-0+1+2-3+13&4-4";
        sugarEffect = "+0-1+2+3+13&4-4";
        rabbitFootEffect = "+0+1-2+3&4-4+13";
        magmaCreamEffect = null;
        potionAmplifiers = Maps.newHashMap();
        potionRequirements = Maps.newHashMap();
        DATAVALUE_COLORS = Maps.newHashMap();
        String[] stringArray = new String[32];
        stringArray[0] = "potion.prefix.mundane";
        stringArray[1] = "potion.prefix.uninteresting";
        stringArray[2] = "potion.prefix.bland";
        stringArray[3] = "potion.prefix.clear";
        stringArray[4] = "potion.prefix.milky";
        stringArray[5] = "potion.prefix.diffuse";
        stringArray[6] = "potion.prefix.artless";
        stringArray[7] = "potion.prefix.thin";
        stringArray[8] = "potion.prefix.awkward";
        stringArray[9] = "potion.prefix.flat";
        stringArray[10] = "potion.prefix.bulky";
        stringArray[11] = "potion.prefix.bungling";
        stringArray[12] = "potion.prefix.buttered";
        stringArray[13] = "potion.prefix.smooth";
        stringArray[14] = "potion.prefix.suave";
        stringArray[15] = "potion.prefix.debonair";
        stringArray[16] = "potion.prefix.thick";
        stringArray[17] = "potion.prefix.elegant";
        stringArray[18] = "potion.prefix.fancy";
        stringArray[19] = "potion.prefix.charming";
        stringArray[20] = "potion.prefix.dashing";
        stringArray[21] = "potion.prefix.refined";
        stringArray[22] = "potion.prefix.cordial";
        stringArray[23] = "potion.prefix.sparkling";
        stringArray[24] = "potion.prefix.potent";
        stringArray[25] = "potion.prefix.foul";
        stringArray[26] = "potion.prefix.odorless";
        stringArray[27] = "potion.prefix.rank";
        stringArray[28] = "potion.prefix.harsh";
        stringArray[29] = "potion.prefix.acrid";
        stringArray[30] = "potion.prefix.gross";
        stringArray[31] = "potion.prefix.stinky";
        potionPrefixes = stringArray;
        potionAmplifiers.put(Potion.regeneration.getLiquidColor(), "0 & !1 & !2 & !3 & 0+6");
        potionAmplifiers.put(Potion.harm.getLiquidColor(), "!0 & 1 & !2 & !3 & 1+6");
        potionAmplifiers.put(Potion.weakness.getLiquidColor(), "0 & 1 & !2 & !3 & 0+6");
        potionAmplifiers.put(Potion.field_180143_D.getLiquidColor(), "0 & !1 & 2 & !3");
        potionAmplifiers.put(Potion.field_180146_G.getLiquidColor(), "!0 & !1 & 2 & !3 & 2+6");
        potionAmplifiers.put(Potion.wither.getLiquidColor(), "!0 & !1 & !2 & 3 & 3+6");
        potionAmplifiers.put(Potion.field_180151_b.getLiquidColor(), "!0 & !1 & 2 & 3");
        potionAmplifiers.put(Potion.field_180145_F.getLiquidColor(), "!0 & 1 & !2 & 3 & 3+6");
        potionAmplifiers.put(Potion.waterBreathing.getLiquidColor(), "0 & !1 & !2 & 3 & 3+6");
        potionAmplifiers.put(Potion.jump.getLiquidColor(), "!0 & 1 & 2 & !3 & 2+6");
        potionAmplifiers.put(Potion.resistance.getLiquidColor(), "!0 & 1 & 2 & 3 & 2+6");
        potionAmplifiers.put(Potion.invisibility.getLiquidColor(), "0 & !1 & 2 & 3 & 2+6");
        potionAmplifiers.put(Potion.heal.getLiquidColor(), "0 & 1 & !2 & 3 & 3+6");
        potionRequirements.put(Potion.harm.getLiquidColor(), "5");
        potionRequirements.put(Potion.healthBoost.getLiquidColor(), "5");
        potionRequirements.put(Potion.waterBreathing.getLiquidColor(), "5");
        potionRequirements.put(Potion.regeneration.getLiquidColor(), "5");
        potionRequirements.put(Potion.field_180151_b.getLiquidColor(), "5");
        potionRequirements.put(Potion.field_180143_D.getLiquidColor(), "5");
        potionRequirements.put(Potion.moveSpeed.getLiquidColor(), "5");
        potionRequirements.put(Potion.field_180146_G.getLiquidColor(), "5");
        potionRequirements.put(Potion.heal.getLiquidColor(), "5");
    }

    /*
     * Unable to fully structure code
     */
    private static int parsePotionEffects(String a, int a, int a, int a) {
        block22: {
            if (a >= a.length() || a < 0 || a >= a) break block22;
            a = a.indexOf(124, a);
            if (a >= 0 && a < a) {
                a = PotionHelper.parsePotionEffects(a, a, a - 1, a);
                if (a > 0) {
                    return a;
                }
                a = PotionHelper.parsePotionEffects(a, a + 1, a, a);
                if (a > 0) {
                    return a;
                }
                return 0;
            }
            a = a.indexOf(38, a);
            if (a >= 0 && a < a) {
                a = PotionHelper.parsePotionEffects(a, a, a - 1, a);
                if (a <= 0) {
                    return 0;
                }
                a = PotionHelper.parsePotionEffects(a, a + 1, a, a);
                if (a <= 0) {
                    return 0;
                }
                if (a > a) {
                    return a;
                }
                return a;
            }
            a = false;
            a = false;
            a = false;
            a = false;
            a = false;
            a = -1;
            a = 0;
            a = 0;
            a = 0;
            v0 = a = a;
            while (v0 < a) {
                block24: {
                    block27: {
                        block26: {
                            block25: {
                                block23: {
                                    a = a.charAt(a);
                                    if (a < '0') break block23;
                                    if (a > '9') break block23;
                                    if (a) {
                                        a = a - 48;
                                        a = true;
                                    } else {
                                        a *= 10;
                                        a += a - 48;
                                        a = true;
                                    }
                                    break block24;
                                }
                                if (a != '*') break block25;
                                a = true;
                                break block24;
                            }
                            if (a != '!') break block26;
                            if (a) {
                                a += PotionHelper.func_77904_a(a, a, a, a, a, a, a);
                                a = false;
                                a = false;
                                a = false;
                                a = false;
                                a = false;
                                a = 0;
                                a = 0;
                                a = -1;
                            }
                            a = true;
                            break block24;
                        }
                        if (a != '-') break block27;
                        if (a) {
                            a += PotionHelper.func_77904_a(a, a, a, a, a, a, a);
                            a = false;
                            a = false;
                            a = false;
                            a = false;
                            a = false;
                            a = 0;
                            a = 0;
                            a = -1;
                        }
                        a = true;
                        break block24;
                    }
                    if (a == '=') ** GOTO lbl-1000
                    if (a == '<') ** GOTO lbl-1000
                    if (a != '>') {
                        if (a == '+' && a) {
                            a += PotionHelper.func_77904_a(a, a, a, a, a, a, a);
                            a = false;
                            a = false;
                            a = false;
                            a = false;
                            a = false;
                            a = 0;
                            a = 0;
                            a = -1;
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        if (a) {
                            a += PotionHelper.func_77904_a(a, a, a, a, a, a, a);
                            a = false;
                            a = false;
                            a = false;
                            a = false;
                            a = false;
                            a = 0;
                            a = 0;
                            a = -1;
                        }
                        if (a == '=') {
                            a = 0;
                        } else if (a == '<') {
                            a = 2;
                        } else if (a == '>') {
                            a = 1;
                        }
                    }
                }
                v0 = ++a;
            }
            if (a) {
                a += PotionHelper.func_77904_a(a, a, a, a, a, a, a);
            }
            return a;
        }
        return 0;
    }

    public static int getLiquidColor(int a, boolean a2) {
        Integer a3 = IntegerCache.getInteger(a);
        if (!a2) {
            if (DATAVALUE_COLORS.containsKey(a3)) {
                return (Integer)DATAVALUE_COLORS.get(a3);
            }
            int a4 = PotionHelper.calcPotionLiquidColor(PotionHelper.getPotionEffects(a3, false));
            DATAVALUE_COLORS.put(a3, a4);
            return a4;
        }
        return PotionHelper.calcPotionLiquidColor(PotionHelper.getPotionEffects(a3, true));
    }

    private static int isFlagUnset(int a, int a2) {
        if (PotionHelper.checkFlag(a, a2)) {
            return 1;
        }
        return 0;
    }

    public static List getPotionEffects(int a, boolean a2) {
        int n;
        ArrayList a3 = null;
        Potion[] potionArray = Potion.potionTypes;
        int n2 = Potion.potionTypes.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String a4;
            Potion a5 = potionArray[n];
            if (a5 != null && (!a5.isUsable() || a2) && (a4 = (String)potionAmplifiers.get(a5.getLiquidColor())) != null) {
                String string = a4;
                int a6 = PotionHelper.parsePotionEffects(string, 0, string.length(), a);
                if (a6 > 0) {
                    ArrayList arrayList;
                    int a7 = 0;
                    String a8 = (String)potionRequirements.get(a5.getLiquidColor());
                    if (a8 != null) {
                        String string2 = a8;
                        a7 = PotionHelper.parsePotionEffects(string2, 0, string2.length(), a);
                        if (a7 < 0) {
                            a7 = 0;
                        }
                    }
                    if (a5.isInstant()) {
                        a6 = 1;
                        arrayList = a3;
                    } else {
                        a6 = 1200 * (a6 * 3 + (a6 - 1) * 2);
                        a6 >>= a7;
                        a6 = (int)Math.round((double)a6 * a5.getEffectiveness());
                        if ((a & 0x4000) != 0) {
                            a6 = (int)Math.round((double)a6 * 0.75 + 0.5);
                        }
                        arrayList = a3;
                    }
                    if (arrayList == null) {
                        a3 = Lists.newArrayList();
                    }
                    PotionEffect a9 = new PotionEffect(a5.getLiquidColor(), a6, a7);
                    if ((a & 0x4000) != 0) {
                        a9.setPotionDurationMax(true);
                    }
                    a3.add(a9);
                }
            }
            n3 = ++n;
        }
        return a3;
    }
}

