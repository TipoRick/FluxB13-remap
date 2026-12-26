/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.client.renderer.chunk.SetVisibility;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import today.flux.misc.Class2798;
import today.flux.misc.Class2914;
import today.flux.misc.Class889;
import today.flux.module.implement.Render.XRay;

public class VisGraph {
    private final BitSet field_178612_d;
    private static final int field_178616_a;
    private static final int field_178614_b;
    private static final int[] field_178613_e;
    private static final int field_178615_c;
    private int field_178611_f;

    public static VisGraph() {
        int a;
        field_178615_c = (int)Math.pow(16.0, 0.0);
        field_178616_a = (int)Math.pow(16.0, 1.0);
        field_178614_b = (int)Math.pow(16.0, 2.0);
        field_178613_e = new int[1352];
        boolean a2 = false;
        boolean a3 = true;
        int a4 = 0;
        int n = a = 0;
        while (true) {
            int a5;
            if (n >= 16) break;
            int n2 = a5 = 0;
            while (true) {
                int a6;
                if (n2 >= 16) break;
                int n3 = a6 = 0;
                while (true) {
                    block6: {
                        block5: {
                            if (n3 >= 16) break;
                            if (a == 0) break block5;
                            if (a == 15 || a5 == 0) break block5;
                            if (a5 == 15 || a6 == 0) break block5;
                            if (a6 != 15) break block6;
                        }
                        VisGraph.field_178613_e[a4++] = VisGraph.getIndex(a, a5, a6);
                    }
                    n3 = ++a6;
                }
                n2 = ++a5;
            }
            n = ++a;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private int func_178603_a(int a, EnumFacing a2) {
        switch (Class2914.array[a2.ordinal()]) {
            case 1: {
                if ((a >> 8 & 0xF) == 0) {
                    return -1;
                }
                return a - field_178614_b;
            }
            case 2: {
                if ((a >> 8 & 0xF) == 15) {
                    return -1;
                }
                return a + field_178614_b;
            }
            case 3: {
                if ((a >> 4 & 0xF) == 0) {
                    return -1;
                }
                return a - field_178616_a;
            }
            case 4: {
                if ((a >> 4 & 0xF) == 15) {
                    return -1;
                }
                return a + field_178616_a;
            }
            case 5: {
                if ((a >> 0 & 0xF) == 0) {
                    return -1;
                }
                return a - field_178615_c;
            }
            case 6: {
                if ((a >> 0 & 0xF) == 15) {
                    return -1;
                }
                return a + field_178615_c;
            }
        }
        return -1;
    }

    private void func_178610_a(int a, Set a2) {
        int n;
        int n2;
        int a3 = a >> 0 & 0xF;
        if (a3 == 0) {
            n2 = a;
            a2.add(EnumFacing.UP);
        } else {
            if (a3 == 15) {
                a2.add(EnumFacing.EAST);
            }
            n2 = a;
        }
        int a4 = n2 >> 8 & 0xF;
        if (a4 == 0) {
            n = a;
            a2.add(EnumFacing.SOUTH);
        } else {
            if (a4 == 15) {
                a2.add(EnumFacing.DOWN);
            }
            n = a;
        }
        int a5 = n >> 4 & 0xF;
        if (a5 == 0) {
            a2.add(EnumFacing.WEST);
            return;
        }
        if (a5 == 15) {
            a2.add(EnumFacing.NORTH);
        }
    }

    private static int getIndex(BlockPos a) {
        return VisGraph.getIndex(a.getY() & 0xF, a.getX() & 0xF, a.getZ() & 0xF);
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

    public SetVisibility computeVisibility() {
        int n;
        VisGraph a;
        SetVisibility a2 = new SetVisibility();
        if (4096 - a.field_178611_f < 256) {
            SetVisibility setVisibility = a2;
            setVisibility.setAllVisible(true);
            return setVisibility;
        }
        if (a.field_178611_f == 0) {
            SetVisibility setVisibility = a2;
            setVisibility.setAllVisible(false);
            return setVisibility;
        }
        int[] nArray = field_178613_e;
        int n2 = field_178613_e.length;
        int n3 = n = 0;
        while (n3 < n2) {
            int a3 = nArray[n];
            if (!a.field_178612_d.get(a3)) {
                a2.setManyVisible(a.func_178604_a(a3));
            }
            n3 = ++n;
        }
        return a2;
    }

    public Set func_178609_b(BlockPos a) {
        VisGraph a2;
        return a2.func_178604_a(VisGraph.getIndex(a));
    }

    public void func_178606_a(BlockPos a) {
        VisGraph a2;
        if (Class2798.xRay.isEnabled() && !XRay.flag || Class2798.caveFinder.isEnabled() || Class2798.freecam.isEnabled()) {
            return;
        }
        VisGraph visGraph = a2;
        visGraph.field_178612_d.set(VisGraph.getIndex(a), true);
        --visGraph.field_178611_f;
    }

    private static int getIndex(int a, int a2, int a3) {
        return a << 0 | a2 << 8 | a3 << 4;
    }

    private Set func_178604_a(int a) {
        VisGraph a2;
        EnumSet<EnumFacing> a3 = EnumSet.noneOf(EnumFacing.class);
        ArrayDeque<Integer> a4 = new ArrayDeque<Integer>(384);
        a4.add(Class889.method2272(a));
        a2.field_178612_d.set(a, true);
        while (!a4.isEmpty()) {
            int n;
            int a5 = (Integer)a4.poll();
            a2.func_178610_a(a5, a3);
            EnumFacing[] enumFacingArray = EnumFacing.array;
            int n2 = EnumFacing.array.length;
            int n3 = n = 0;
            while (n3 < n2) {
                EnumFacing a6 = enumFacingArray[n];
                int a7 = a2.func_178603_a(a5, a6);
                if (a7 >= 0 && !a2.field_178612_d.get(a7)) {
                    int n4 = a7;
                    a2.field_178612_d.set(n4, true);
                    a4.add(Class889.method2272(n4));
                }
                n3 = ++n;
            }
        }
        return a3;
    }
}

