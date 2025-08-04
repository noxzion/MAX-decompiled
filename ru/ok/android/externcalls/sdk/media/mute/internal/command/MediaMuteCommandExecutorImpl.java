package ru.ok.android.externcalls.sdk.media.mute.internal.command;

import defpackage.ac9;
import defpackage.ge1;
import defpackage.gx0;
import defpackage.j88;
import defpackage.k88;
import defpackage.l88;
import defpackage.lcd;
import defpackage.mfd;
import defpackage.n88;
import defpackage.ocd;
import defpackage.ps;
import defpackage.qs;
import defpackage.s16;
import defpackage.u16;
import defpackage.w2d;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.externcalls.sdk.signaling.SignalingProviderKt;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\"\u0010\f\u001a\u001e\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\f\u0012\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b0\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u000f\u0010\u0010Jc\u0010\u001b\u001a\u00020\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u000e\u0010\u0015\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00042\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ]\u0010\u001f\u001a\u00020\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d2\u000e\u0010\u0015\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00042\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J_\u0010!\u001a\u00020\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\n\u0010\u0015\u001a\u00060\bj\u0002`\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00042\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007H\u0016¢\u0006\u0004\b!\u0010\u001cJS\u0010\"\u001a\u00020\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00042\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\"\u0010#JY\u0010$\u001a\u00020\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d2\n\u0010\u0015\u001a\u00060\bj\u0002`\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00042\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007H\u0016¢\u0006\u0004\b$\u0010 JM\u0010%\u001a\u00020\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00042\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020'2\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R0\u0010\f\u001a\u001e\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\f\u0012\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00101R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lru/ok/android/externcalls/sdk/media/mute/internal/command/MediaMuteCommandExecutorImpl;", "Lru/ok/android/externcalls/sdk/media/mute/internal/command/MediaMuteCommandExecutor;", "Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;", "signalingProvider", "Lkotlin/Function0;", "Lgx0;", "getCall", "Lkotlin/Function1;", "Lru/ok/android/externcalls/sdk/id/ParticipantId;", "Lru/ok/android/externcalls/sdk/id/ExternalId;", "Lge1;", "Lru/ok/android/externcalls/sdk/id/InternalId;", "getInternalId", "Lw2d;", "getActiveRoomId", "<init>", "(Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;Ls16;Lu16;Ls16;)V", "", "Lj88;", "Lk88;", "statesToUpdate", "participantId", "roomId", "Ljue;", "onSuccess", "", "onError", "updateMediaOptions", "(Ljava/util/Map;Lru/ok/android/externcalls/sdk/id/ParticipantId;Lw2d;Ls16;Lu16;)V", "", "mediaOptions", "requestToEnableMedia", "(Ljava/util/Set;Lru/ok/android/externcalls/sdk/id/ParticipantId;Lw2d;Ls16;Lu16;)V", "updateMediaOptionsForParticipant", "updateMediaOptionsForAll", "(Ljava/util/Map;Lw2d;Ls16;Lu16;)V", "requestToEnableMediaForParticipant", "requestToEnableMediaForAll", "(Ljava/util/Set;Lw2d;Ls16;Lu16;)V", "Ll88;", "getMediaOptionsForCall", "(Lw2d;)Ll88;", "getMediaOptionsForCurrentUser", "()Ll88;", "", "mute", "setAudioPlayoutMuted", "(Z)V", "Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;", "Ls16;", "Lu16;", "Ln88;", "paramsCreator", "Ln88;", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class MediaMuteCommandExecutorImpl implements MediaMuteCommandExecutor {
    private final s16 getActiveRoomId;
    private final s16 getCall;
    private final u16 getInternalId;
    private final n88 paramsCreator = new n88();
    private final SignalingProvider signalingProvider;

    public MediaMuteCommandExecutorImpl(SignalingProvider signalingProvider, s16 s16Var, u16 u16Var, s16 s16Var2) {
        this.signalingProvider = signalingProvider;
        this.getCall = s16Var;
        this.getInternalId = u16Var;
        this.getActiveRoomId = s16Var2;
    }

    private final void requestToEnableMedia(Set<? extends j88> mediaOptions, ParticipantId participantId, w2d roomId, s16 onSuccess, u16 onError) {
        mfd mfdVar = SignalingProviderKt.get(this.signalingProvider, onError);
        if (mfdVar == null) {
            return;
        }
        ge1 ge1Var = (ge1) this.getInternalId.invoke(participantId);
        if (participantId != null && ge1Var == null) {
            if (onError != null) {
                onError.invoke(new IllegalStateException("Participant is not prepared"));
                return;
            }
            return;
        }
        try {
            n88 n88Var = this.paramsCreator;
            if (roomId == null) {
                roomId = (w2d) this.getActiveRoomId.invoke();
            }
            n88Var.getClass();
            mfdVar.j(n88.a(mediaOptions, ge1Var, roomId), new ps(5, onSuccess), new qs(7, onError));
        } catch (JSONException e) {
            if (onError != null) {
                onError.invoke(new RuntimeException("Error while creating params", e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestToEnableMedia$lambda$2(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestToEnableMedia$lambda$3(u16 u16Var, JSONObject jSONObject) {
        if (u16Var != null) {
            u16Var.invoke(new RuntimeException("Error response " + jSONObject));
        }
    }

    private final void updateMediaOptions(Map<j88, ? extends k88> statesToUpdate, ParticipantId participantId, w2d roomId, s16 onSuccess, u16 onError) {
        mfd mfdVar = SignalingProviderKt.get(this.signalingProvider, onError);
        if (mfdVar == null) {
            return;
        }
        ge1 ge1Var = (ge1) this.getInternalId.invoke(participantId);
        if (participantId != null && ge1Var == null) {
            if (onError != null) {
                onError.invoke(new IllegalStateException("Participant is not prepared"));
                return;
            }
            return;
        }
        try {
            n88 n88Var = this.paramsCreator;
            if (roomId == null) {
                roomId = (w2d) this.getActiveRoomId.invoke();
            }
            n88Var.getClass();
            mfdVar.j(n88.b(statesToUpdate, ge1Var, roomId), new ps(6, onSuccess), new qs(8, onError));
        } catch (JSONException e) {
            if (onError != null) {
                onError.invoke(new RuntimeException("Error while creating params", e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMediaOptions$lambda$0(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMediaOptions$lambda$1(u16 u16Var, JSONObject jSONObject) {
        if (u16Var != null) {
            u16Var.invoke(new RuntimeException("Error response " + jSONObject));
        }
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor
    public l88 getMediaOptionsForCall(w2d roomId) {
        l88 l88Var;
        gx0 gx0Var = (gx0) this.getCall.invoke();
        if (roomId == null) {
            roomId = (w2d) this.getActiveRoomId.invoke();
        }
        if (gx0Var != null) {
            ac9 ac9VarH = gx0Var.P1.h(roomId);
            l88Var = new l88(ac9VarH.a, ac9VarH.b, ac9VarH.c, ac9VarH.d);
        } else {
            l88Var = null;
        }
        return l88Var == null ? new l88() : l88Var;
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor
    public l88 getMediaOptionsForCurrentUser() {
        l88 l88Var;
        gx0 gx0Var = (gx0) this.getCall.invoke();
        if (gx0Var != null) {
            ac9 ac9Var = gx0Var.P1.i;
            l88Var = new l88(ac9Var.a, ac9Var.b, ac9Var.c, ac9Var.d);
        } else {
            l88Var = null;
        }
        return l88Var == null ? new l88() : l88Var;
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor
    public void requestToEnableMediaForAll(Set<? extends j88> mediaOptions, w2d roomId, s16 onSuccess, u16 onError) {
        requestToEnableMedia(mediaOptions, null, roomId, onSuccess, onError);
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor
    public void requestToEnableMediaForParticipant(Set<? extends j88> mediaOptions, ParticipantId participantId, w2d roomId, s16 onSuccess, u16 onError) {
        requestToEnableMedia(mediaOptions, participantId, roomId, onSuccess, onError);
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor
    public void setAudioPlayoutMuted(boolean mute) {
        gx0 gx0Var = (gx0) this.getCall.invoke();
        if (gx0Var != null) {
            ocd ocdVar = gx0Var.o1;
            ocdVar.getClass();
            ocdVar.a.execute(new lcd(ocdVar, mute, 1));
        }
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor
    public void updateMediaOptionsForAll(Map<j88, ? extends k88> statesToUpdate, w2d roomId, s16 onSuccess, u16 onError) {
        updateMediaOptions(statesToUpdate, null, roomId, onSuccess, onError);
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor
    public void updateMediaOptionsForParticipant(Map<j88, ? extends k88> statesToUpdate, ParticipantId participantId, w2d roomId, s16 onSuccess, u16 onError) {
        updateMediaOptions(statesToUpdate, participantId, roomId, onSuccess, onError);
    }
}
