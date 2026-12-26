/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.SettableFuture
 */
package net.minecraft.client.resources;

import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import net.minecraft.client.resources.ResourcePackRepository;

public class ResourcePackRepository$3
implements FutureCallback {
    public final ResourcePackRepository field_177326_c;
    public final SettableFuture field_177325_b;
    public final File field_177327_a;

    public void onFailure(Throwable a) {
        ResourcePackRepository$3 a2;
        a2.field_177325_b.setException(a);
    }

    /*
     * WARNING - void declaration
     */
    public ResourcePackRepository$3(ResourcePackRepository resourcePackRepository, File file, SettableFuture settableFuture) {
        ResourcePackRepository$3 a;
        void a2;
        a.field_177326_c = a2;
        a.field_177327_a = file;
        a.field_177325_b = settableFuture;
    }

    public void onSuccess(Object a) {
        ResourcePackRepository$3 a2;
        ResourcePackRepository$3 resourcePackRepository$3 = a2;
        resourcePackRepository$3.field_177326_c.setResourcePackInstance(resourcePackRepository$3.field_177327_a);
        a2.field_177325_b.set(null);
    }
}

