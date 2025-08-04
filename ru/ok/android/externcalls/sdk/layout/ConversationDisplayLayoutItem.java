package ru.ok.android.externcalls.sdk.layout;

import defpackage.o3f;

/* loaded from: classes2.dex */
public final class ConversationDisplayLayoutItem {
    private final o3f layout;
    private final ConversationVideoTrackParticipantKey videoTrackParticipantKey;

    public ConversationDisplayLayoutItem(ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKey, o3f o3fVar) {
        this.videoTrackParticipantKey = conversationVideoTrackParticipantKey;
        this.layout = o3fVar;
    }

    public o3f getLayout() {
        return this.layout;
    }

    public ConversationVideoTrackParticipantKey getVideoTrackParticipantKey() {
        return this.videoTrackParticipantKey;
    }
}
