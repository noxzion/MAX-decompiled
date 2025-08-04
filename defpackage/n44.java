package defpackage;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public abstract class n44 {
    public static void a(AudioTrack audioTrack, bza bzaVar) {
        zya zyaVar = bzaVar.a;
        zyaVar.getClass();
        LogSessionId logSessionId = zyaVar.a;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        audioTrack.setLogSessionId(logSessionId);
    }
}
