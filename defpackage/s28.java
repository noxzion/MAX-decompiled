package defpackage;

import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public abstract class s28 {
    public static void a(e28 e28Var, bza bzaVar) {
        zya zyaVar = bzaVar.a;
        zyaVar.getClass();
        LogSessionId logSessionId = zyaVar.a;
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        e28Var.b.setString("log-session-id", logSessionId.getStringId());
    }
}
