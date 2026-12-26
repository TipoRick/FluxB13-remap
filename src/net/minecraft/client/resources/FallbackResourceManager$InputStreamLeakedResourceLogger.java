/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import net.minecraft.client.resources.FallbackResourceManager;
import net.minecraft.util.ResourceLocation;

public class FallbackResourceManager$InputStreamLeakedResourceLogger
extends InputStream {
    private boolean field_177329_c;
    private final InputStream field_177330_a;
    private final String field_177328_b;

    @Override
    public int read() throws IOException {
        FallbackResourceManager$InputStreamLeakedResourceLogger a;
        return a.field_177330_a.read();
    }

    /*
     * WARNING - void declaration
     */
    public FallbackResourceManager$InputStreamLeakedResourceLogger(InputStream inputStream, ResourceLocation resourceLocation, String string) {
        void a;
        void a2;
        FallbackResourceManager$InputStreamLeakedResourceLogger a3;
        FallbackResourceManager$InputStreamLeakedResourceLogger fallbackResourceManager$InputStreamLeakedResourceLogger = a3;
        fallbackResourceManager$InputStreamLeakedResourceLogger.field_177329_c = false;
        fallbackResourceManager$InputStreamLeakedResourceLogger.field_177330_a = inputStream;
        ByteArrayOutputStream a4 = new ByteArrayOutputStream();
        new Exception().printStackTrace(new PrintStream(a4));
        FallbackResourceManager$InputStreamLeakedResourceLogger fallbackResourceManager$InputStreamLeakedResourceLogger2 = a3;
        fallbackResourceManager$InputStreamLeakedResourceLogger.field_177328_b = "Leaked resource: '" + a2 + "' loaded from pack: '" + (String)a + "'\n" + a4.toString();
    }

    @Override
    public void close() throws IOException {
        FallbackResourceManager$InputStreamLeakedResourceLogger a;
        a.field_177330_a.close();
        a.field_177329_c = true;
    }

    public void finalize() throws Throwable {
        FallbackResourceManager$InputStreamLeakedResourceLogger a;
        if (!a.field_177329_c) {
            FallbackResourceManager.access$000().warn(a.field_177328_b);
        }
        super.finalize();
    }
}

