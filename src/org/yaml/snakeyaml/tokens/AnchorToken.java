/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public final class AnchorToken
extends Token {
    private final String value;

    public Token$ID getTokenId() {
        return Token$ID.Comment;
    }

    public String getValue() {
        AnchorToken a;
        return a.value;
    }

    /*
     * WARNING - void declaration
     */
    public AnchorToken(String string, Mark mark, Mark mark2) {
        super((Mark)a2, (Mark)a);
        void a;
        void a2;
        AnchorToken a3;
        a3.value = string;
    }

    public String getArguments() {
        AnchorToken a;
        return new StringBuilder().insert(0, "value=").append(a.value).toString();
    }
}

