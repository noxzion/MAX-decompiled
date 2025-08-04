package defpackage;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.layout.ConversationVideoTrackParticipantKey;

/* loaded from: classes.dex */
public final class rb1 {
    public final t97 a;

    public rb1(t97 t97Var) {
        this.a = t97Var;
    }

    public final me1 a(Conversation conversation, ConversationParticipant conversationParticipant, boolean z, boolean z2) {
        int i;
        le1 le1VarB = xja.b(conversationParticipant.getExternalId());
        k88 audioOptionState = conversationParticipant.getAudioOptionState();
        k88 videoOptionState = conversationParticipant.getVideoOptionState();
        k88 screenshareOptionState = conversationParticipant.getScreenshareOptionState();
        boolean zIsAudioEnabled = conversationParticipant.isAudioEnabled();
        boolean zBooleanValue = (z && conversationParticipant.isScreenCaptureEnabled()) ? ((Boolean) ((nnc) this.a.getValue()).b.getValue()).booleanValue() : false;
        t8f t8fVar = new t8f(conversationParticipant.isVideoEnabled(), new ConversationVideoTrackParticipantKey.Builder().setParticipantId(conversationParticipant.getExternalId()).setType(w8f.a).build(), z);
        t8f t8fVar2 = new t8f(conversationParticipant.isScreenCaptureEnabled(), new ConversationVideoTrackParticipantKey.Builder().setParticipantId(conversationParticipant.getExternalId()).setType(w8f.b).build(), false);
        boolean zIsCallAccepted = conversationParticipant.isCallAccepted();
        long acceptCallEpochMs = conversationParticipant.getAcceptCallEpochMs();
        boolean zIsConnected = conversationParticipant.isConnected();
        boolean zIsPrimarySpeaker = conversationParticipant.isPrimarySpeaker();
        boolean zIsTalking = conversationParticipant.isTalking();
        boolean zIsHandRaised = conversation.getParticipantStatesManager().isHandRaised(conversationParticipant.getExternalId());
        boolean zIsCreator = conversationParticipant.isCreator();
        boolean zIsAdmin = conversationParticipant.isAdmin();
        List<t69> movies = conversationParticipant.getMovies();
        boolean zHasRegisteredPeers = conversationParticipant.hasRegisteredPeers();
        boolean z3 = conversation.getParticipantMediaStat(conversationParticipant) != null;
        int iOrdinal = conversationParticipant.getNetworkStatus().ordinal();
        if (iOrdinal == 0) {
            i = 1;
        } else if (iOrdinal == 1) {
            i = 2;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = 3;
        }
        return new me1(le1VarB, audioOptionState, videoOptionState, screenshareOptionState, zIsAudioEnabled, zBooleanValue, t8fVar, t8fVar2, zIsCreator, zIsAdmin, z2, zIsConnected, zIsCallAccepted, acceptCallEpochMs, z, zIsPrimarySpeaker, zIsTalking, zIsHandRaised, zHasRegisteredPeers, z3, movies, i);
    }
}
