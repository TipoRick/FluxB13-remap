/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.main;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

public final class Main$1
extends Authenticator {
    public final String a;
    public final String b;

    public Main$1(String string, String string2) {
        Main$1 a;
        a.b = string;
        a.a = string2;
    }

    @Override
    public PasswordAuthentication getPasswordAuthentication() {
        Main$1 a;
        Main$1 main$1 = a;
        return new PasswordAuthentication(main$1.b, main$1.a.toCharArray());
    }
}

