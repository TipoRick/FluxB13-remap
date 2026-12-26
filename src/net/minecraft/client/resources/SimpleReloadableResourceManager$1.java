/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.client.resources;

import com.google.common.base.Function;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.SimpleReloadableResourceManager;

public class SimpleReloadableResourceManager$1
implements Function {
    public final SimpleReloadableResourceManager field_130076_a;

    public SimpleReloadableResourceManager$1(SimpleReloadableResourceManager a) {
        SimpleReloadableResourceManager$1 a2;
        a2.field_130076_a = a;
    }

    public String apply(IResourcePack a) {
        return a.getPackName();
    }
}

