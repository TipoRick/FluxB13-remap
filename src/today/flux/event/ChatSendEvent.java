/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import com.darkmagician6.eventapi.events.callables.EventCancellable;

public class ChatSendEvent
extends EventCancellable {
    public String text;

    public ChatSendEvent(String string) {
        ChatSendEvent a;
        a.text = string;
    }
}

