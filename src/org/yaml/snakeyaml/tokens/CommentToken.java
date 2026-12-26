/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public final class CommentToken
extends Token {
    public Token$ID getTokenId() {
        return Token$ID.Whitespace;
    }

    public CommentToken(Mark a, Mark a2) {
        super(a, a2);
        CommentToken a3;
    }
}

