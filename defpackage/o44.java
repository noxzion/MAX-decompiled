package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public abstract class o44 {
    public static void a(AudioTrack audioTrack, cza czaVar) {
        aza azaVar = czaVar.b;
        azaVar.getClass();
        LogSessionId logSessionId = azaVar.a;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        audioTrack.setLogSessionId(logSessionId);
    }
}
