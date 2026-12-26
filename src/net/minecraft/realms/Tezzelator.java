/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.realms.RealmsBufferBuilder;
import net.minecraft.realms.RealmsVertexFormat;

public class Tezzelator {
    public static final Tezzelator instance;
    public static Tessellator t;

    public RealmsBufferBuilder color(int a, int a2, int a3, int a4) {
        return new RealmsBufferBuilder(t.getWorldRenderer().color(a, a2, a3, a4));
    }

    public Tezzelator() {
        Tezzelator a;
    }

    public void end() {
        t.getWorldRenderer().noColor();
    }

    public void endVertex() {
        t.<clinit>();
    }

    public Tezzelator vertex(double a, double a2, double a3) {
        Tezzelator a4;
        t.getWorldRenderer().pos(a, a2, a3);
        return a4;
    }

    public void tex2(short a, short a2) {
        t.getWorldRenderer().lightmap(a, a2);
    }

    public void offset(double a, double a2, double a3) {
        t.getWorldRenderer().putPosition(a, a2, a3);
    }

    public void color(float a, float a2, float a3, float a4) {
        t.getWorldRenderer().color(a, a2, a3, a4);
    }

    public void normal(float a, float a2, float a3) {
        t.getWorldRenderer().normal(a, a2, a3);
    }

    public void begin(int a, RealmsVertexFormat a2) {
        t.getWorldRenderer().begin(a, a2.getVertexFormat());
    }

    public Tezzelator tex(double a, double a2) {
        Tezzelator a3;
        t.getWorldRenderer().tex(a, a2);
        return a3;
    }

    static {
        t = Tessellator.getInstance();
        instance = new Tezzelator();
    }
}

