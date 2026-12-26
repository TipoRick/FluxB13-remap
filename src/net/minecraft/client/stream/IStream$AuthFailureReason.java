/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

public final class IStream$AuthFailureReason
extends Enum {
    public static final /* enum */ IStream$AuthFailureReason ERROR = new IStream$AuthFailureReason("ERROR", 0);
    private static final IStream$AuthFailureReason[] $VALUES;
    public static final /* enum */ IStream$AuthFailureReason INVALID_TOKEN;

    public static IStream$AuthFailureReason valueOf(String a) {
        return Enum.valueOf(IStream$AuthFailureReason.class, a);
    }

    static {
        INVALID_TOKEN = new IStream$AuthFailureReason("INVALID_TOKEN", 1);
        IStream$AuthFailureReason[] iStream$AuthFailureReasonArray = new IStream$AuthFailureReason[2];
        iStream$AuthFailureReasonArray[0] = ERROR;
        iStream$AuthFailureReasonArray[1] = INVALID_TOKEN;
        $VALUES = iStream$AuthFailureReasonArray;
    }

    public static IStream$AuthFailureReason[] values() {
        return (IStream$AuthFailureReason[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IStream$AuthFailureReason() {
        void var2_-1;
        void var1_-1;
        IStream$AuthFailureReason a;
    }
}

