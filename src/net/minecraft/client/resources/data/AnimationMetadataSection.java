/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.resources.data;

import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.data.AnimationFrame;
import net.minecraft.client.resources.data.IMetadataSerializer$1;

public class AnimationMetadataSection
implements IMetadataSerializer$1 {
    private final boolean interpolate;
    private final int frameWidth;
    private final int frameHeight;
    private final int frameTime;
    private final List animationFrames;

    public boolean frameHasTime(int a) {
        AnimationMetadataSection a2;
        if (!((AnimationFrame)a2.animationFrames.get(a)).hasNoTime()) {
            return true;
        }
        return false;
    }

    public int getFrameTimeSingle(int a) {
        AnimationMetadataSection a2;
        return ((AnimationFrame)a2.animationFrames.get(a)).getFrameTime();
    }

    public int getFrameIndex(int a) {
        AnimationMetadataSection a2;
        AnimationFrame a3 = a2.getAnimationFrame(a);
        if (a3.hasNoTime()) {
            return a2.frameWidth;
        }
        return a3.getFrameIndex();
    }

    private AnimationFrame getAnimationFrame(int a) {
        AnimationMetadataSection a2;
        return (AnimationFrame)a2.animationFrames.get(a);
    }

    public int getFrameHeight() {
        AnimationMetadataSection a;
        return a.animationFrames.size();
    }

    public int getFrameWidth() {
        AnimationMetadataSection a;
        return a.frameTime;
    }

    public int getFrameCount() {
        AnimationMetadataSection a;
        return a.frameWidth;
    }

    /*
     * WARNING - void declaration
     */
    public AnimationMetadataSection(List list, int n, int n2, int n3, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        AnimationMetadataSection a5;
        AnimationMetadataSection animationMetadataSection = a5;
        AnimationMetadataSection animationMetadataSection2 = a5;
        a5.animationFrames = a4;
        animationMetadataSection2.frameTime = a3;
        animationMetadataSection2.frameHeight = a2;
        animationMetadataSection.frameWidth = a;
        animationMetadataSection.interpolate = bl;
    }

    public int getFrameTime() {
        AnimationMetadataSection a;
        return a.frameHeight;
    }

    public boolean isInterpolate() {
        AnimationMetadataSection a;
        return a.interpolate;
    }

    public Set getFrameIndexSet() {
        AnimationMetadataSection a;
        Iterator iterator;
        HashSet a2 = Sets.newHashSet();
        Iterator iterator2 = iterator = a.animationFrames.iterator();
        while (iterator2.hasNext()) {
            AnimationFrame a3 = (AnimationFrame)iterator.next();
            iterator2 = iterator;
            a2.add(a3.getFrameTime());
        }
        return a2;
    }
}

