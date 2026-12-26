/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public interface Scanner {
    public boolean checkToken(Token$ID ... var1);

    public Token peekToken();

    public Token getToken();
}

