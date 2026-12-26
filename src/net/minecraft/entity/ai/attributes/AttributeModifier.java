/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.apache.commons.lang3.Validate
 */
package net.minecraft.entity.ai.attributes;

import io.netty.util.internal.ThreadLocalRandom;
import java.util.Random;
import java.util.UUID;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.Validate;

public class AttributeModifier {
    private final double amount;
    private final int operation;
    private final String name;
    private boolean isSaved;
    private final UUID id;

    public AttributeModifier(String a, double a2, int a3) {
        a4(MathHelper.getRandomUuid((Random)ThreadLocalRandom.current()), a, a2, a3);
        AttributeModifier a4;
    }

    public UUID getID() {
        AttributeModifier a;
        return a.id;
    }

    public double getAmount() {
        AttributeModifier a;
        return a.amount;
    }

    public String getName() {
        AttributeModifier a;
        return new StringBuilder().insert(0, "AttributeModifier{amount=").append(a.amount).append(", operation=").append(a.operation).append(", name='").append(a.name).append('\'').append(", id=").append(a.id).append(", serialize=").append(a.isSaved).append('}').toString();
    }

    public AttributeModifier setSaved(boolean a) {
        AttributeModifier a2;
        a2.isSaved = a;
        return a2;
    }

    public int getOperation() {
        AttributeModifier a;
        if (a.id != null) {
            return a.id.hashCode();
        }
        return 0;
    }

    public boolean equals(Object a) {
        AttributeModifier a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            AttributeModifier a3 = (AttributeModifier)a;
            if (a2.id != null ? !a2.id.equals(a3.id) : a3.id != null) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static String method3171(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 2 << 1;
        int cfr_ignored_0 = 4 << 3 ^ (3 ^ 5);
        int n5 = 4 << 4 ^ 3;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public boolean isSaved() {
        AttributeModifier a;
        return a.isSaved;
    }

    public String toString() {
        AttributeModifier a;
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    public AttributeModifier(UUID uUID, String string, double d, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        AttributeModifier a5;
        AttributeModifier attributeModifier = a5;
        AttributeModifier attributeModifier2 = a5;
        a5.isSaved = true;
        attributeModifier2.id = a4;
        attributeModifier2.name = a3;
        attributeModifier.amount = a2;
        attributeModifier.operation = a;
        Validate.notEmpty((CharSequence)string, (String)"Modifier name cannot be empty", (Object[])new Object[0]);
        Validate.inclusiveBetween((long)0L, (long)2L, (long)((long)a), (String)"Invalid operation");
    }

    public int hashCode() {
        AttributeModifier a;
        return a.operation;
    }
}

