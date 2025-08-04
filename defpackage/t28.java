package defpackage;

import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public abstract class t28 {
    public static void a(f28 f28Var, cza czaVar) {
        aza azaVar = czaVar.b;
        azaVar.getClass();
        LogSessionId logSessionId = azaVar.a;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        f28Var.b.setString("log-session-id", logSessionId.getStringId());
    }
}
