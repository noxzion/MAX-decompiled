package ru.ok.android.externcalls.sdk.watch_together.internal.commands;

import defpackage.a79;
import defpackage.ac9;
import defpackage.c79;
import defpackage.hhd;
import defpackage.mfd;
import defpackage.nef;
import defpackage.ps;
import defpackage.qb1;
import defpackage.s16;
import defpackage.u16;
import defpackage.w69;
import defpackage.x66;
import defpackage.zn1;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.exceptions.ConversationNotPreparedException;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.externcalls.sdk.watch_together.WatchTogetherError;
import ru.ok.android.externcalls.sdk.watch_together.exceptions.WatchTogetherException;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JZ\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010$J=\u0010&\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b&\u0010'J=\u0010(\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b(\u0010'J=\u0010)\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b)\u0010'JP\u0010-\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,JE\u0010.\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b.\u0010/JM\u00104\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00068"}, d2 = {"Lru/ok/android/externcalls/sdk/watch_together/internal/commands/WatchTogetherCommandExecutorImpl;", "Lru/ok/android/externcalls/sdk/watch_together/internal/commands/WatchTogetherCommandsExecutor;", "Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;", "signalingProvider", "Lkotlin/Function0;", "Lqb1;", "mediaOptionsDelegate", "<init>", "(Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;Ls16;)V", "Lkotlin/Function1;", "", "Ljue;", "onError", "Lmfd;", "getSignalingOrPassExceptionToOnError", "(Lu16;)Lmfd;", "", "method", "Lorg/json/JSONObject;", "errorResponse", "parseErrorResponse", "(Ljava/lang/String;Lorg/json/JSONObject;Lu16;)V", "value", "Lc79;", "parseMovieType", "(Ljava/lang/String;)Lc79;", "Lw69;", "movieId", "Lk79;", "volume", "La79;", "meta", "", "moveToAdminOnHangup", "onSuccess", "play-yj_a6ag", "(Lw69;FLa79;ZLs16;Lu16;)V", "play", "stop", "(Lw69;Ls16;Lu16;)V", "pause", "resume", "isMuted", "setVolume-F2PwOSs", "(Lw69;FZLs16;Lu16;)V", "setVolume", "setMuted", "(Lw69;ZLs16;Lu16;)V", "", "position", "Ljava/util/concurrent/TimeUnit;", "unit", "setPosition", "(Lw69;JLjava/util/concurrent/TimeUnit;Ls16;Lu16;)V", "Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;", "Ls16;", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class WatchTogetherCommandExecutorImpl implements WatchTogetherCommandsExecutor {
    private final s16 mediaOptionsDelegate;
    private final SignalingProvider signalingProvider;

    public WatchTogetherCommandExecutorImpl(SignalingProvider signalingProvider, s16 s16Var) {
        this.signalingProvider = signalingProvider;
        this.mediaOptionsDelegate = s16Var;
    }

    private final mfd getSignalingOrPassExceptionToOnError(u16 onError) {
        mfd signaling = this.signalingProvider.getSignaling();
        if (signaling != null) {
            return signaling;
        }
        if (onError != null) {
            onError.invoke(new ConversationNotPreparedException());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseErrorResponse(String method, JSONObject errorResponse, u16 onError) {
        String strOptString = errorResponse.optString("error");
        WatchTogetherError watchTogetherError = (hhd.f(strOptString, "movie-limit-exceeded") || hhd.f(strOptString, "movie-not-found")) ? WatchTogetherError.LIMIT_EXCEEDED : WatchTogetherError.UNKNOWN_ERROR;
        WatchTogetherError watchTogetherError2 = watchTogetherError;
        if (onError != null) {
            onError.invoke(new WatchTogetherException(watchTogetherError2, "Error response for " + method + " command " + errorResponse, null, 4, null));
        }
    }

    private final c79 parseMovieType(String value) {
        if (hhd.f(value, "MOVIE")) {
            return c79.a;
        }
        if (hhd.f(value, "STREAM")) {
            return c79.b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pause$lambda$4(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void play_yj_a6ag$lambda$0(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resume$lambda$6(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMuted$lambda$10(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPosition$lambda$12(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setVolume_F2PwOSs$lambda$8(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$2(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    public void pause(w69 movieId, s16 onSuccess, u16 onError) throws JSONException {
        mfd signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(onError);
        if (signalingOrPassExceptionToOnError == null) {
            return;
        }
        long j = movieId.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "update-movie");
        jSONObject.put("movieId", j);
        jSONObject.put("pause", true);
        signalingOrPassExceptionToOnError.d(new x66(jSONObject), false, new ps(22, onSuccess), new nef(this, onError, 1));
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    /* renamed from: play-yj_a6ag */
    public void mo123playyj_a6ag(w69 movieId, float volume, a79 meta, boolean moveToAdminOnHangup, s16 onSuccess, u16 onError) throws JSONException {
        qb1 qb1Var = (qb1) this.mediaOptionsDelegate.invoke();
        if (qb1Var != null) {
            if (qb1.d(new zn1(0, 12, ac9.class, qb1Var.i, "movieSharingState", "getMovieSharingState()Lru/ok/android/webrtc/media_options/MediaOptionState;"))) {
                mfd signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(onError);
                if (signalingOrPassExceptionToOnError == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("command", "add-movie");
                jSONObject.put("movieId", movieId.a);
                jSONObject.put("gain", volume);
                jSONObject.put("moveToAdminOnHangup", moveToAdminOnHangup);
                signalingOrPassExceptionToOnError.d(new x66(jSONObject), false, new ps(24, onSuccess), new nef(this, onError, 4));
                return;
            }
        }
        if (onError != null) {
            onError.invoke(new WatchTogetherException(WatchTogetherError.PLAY_NOT_ALLOWED, "Play not allowed due to media option", null, 4, null));
        }
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    public void resume(w69 movieId, s16 onSuccess, u16 onError) throws JSONException {
        mfd signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(onError);
        if (signalingOrPassExceptionToOnError == null) {
            return;
        }
        long j = movieId.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "update-movie");
        jSONObject.put("movieId", j);
        jSONObject.put("pause", false);
        signalingOrPassExceptionToOnError.d(new x66(jSONObject), false, new ps(20, onSuccess), new nef(this, onError, 2));
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    public void setMuted(w69 movieId, boolean isMuted, s16 onSuccess, u16 onError) throws JSONException {
        mfd signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(onError);
        if (signalingOrPassExceptionToOnError == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "update-movie");
        jSONObject.put("movieId", movieId.a);
        jSONObject.put("mute", isMuted);
        signalingOrPassExceptionToOnError.d(new x66(jSONObject), false, new ps(25, onSuccess), new nef(this, onError, 5));
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    public void setPosition(w69 movieId, long position, TimeUnit unit, s16 onSuccess, u16 onError) throws JSONException {
        mfd signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(onError);
        if (signalingOrPassExceptionToOnError == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "update-movie");
        jSONObject.put("movieId", movieId.a);
        jSONObject.put("offset", unit.toSeconds(position));
        signalingOrPassExceptionToOnError.d(new x66(jSONObject), false, new ps(23, onSuccess), new nef(this, onError, 3));
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    /* renamed from: setVolume-F2PwOSs */
    public void mo124setVolumeF2PwOSs(w69 movieId, float volume, boolean isMuted, s16 onSuccess, u16 onError) throws JSONException {
        mfd signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(onError);
        if (signalingOrPassExceptionToOnError == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "update-movie");
        jSONObject.put("movieId", movieId.a);
        jSONObject.put("gain", volume);
        jSONObject.put("mute", isMuted);
        signalingOrPassExceptionToOnError.d(new x66(jSONObject), false, new ps(21, onSuccess), new nef(this, onError, 0));
    }

    @Override // ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandsExecutor
    public void stop(w69 movieId, s16 onSuccess, u16 onError) throws JSONException {
        mfd signalingOrPassExceptionToOnError = getSignalingOrPassExceptionToOnError(onError);
        if (signalingOrPassExceptionToOnError == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "remove-movie");
        jSONObject.put("movieId", movieId.a);
        signalingOrPassExceptionToOnError.d(new x66(jSONObject), false, new ps(26, onSuccess), new nef(this, onError, 6));
    }
}
