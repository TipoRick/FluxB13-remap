/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public final class AliasToken
extends Token {
    private final String value;

    public String getValue() {
        AliasToken a;
        return a.value;
    }

    public String getArguments() {
        AliasToken a;
        return new StringBuilder().insert(0, "value=").append(a.value).toString();
    }

    /*
     * WARNING - void declaration
     */
    public AliasToken(String string, Mark mark, Mark mark2) {
        super((Mark)a2, (Mark)a);
        void a;
        void a2;
        AliasToken a3;
        a3.value = string;
    }

    public Token$ID getTokenId() {
        return Token$ID.StreamEnd;
    }
}

