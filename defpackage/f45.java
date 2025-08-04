package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;

/* loaded from: classes.dex */
public abstract class f45 {
    public static cza a(Context context, n45 n45Var, boolean z, String str) {
        MediaMetricsManager mediaMetricsManagerG = tp3.g(context.getSystemService("media_metrics"));
        d88 d88Var = mediaMetricsManagerG == null ? null : new d88(context, mediaMetricsManagerG.createPlaybackSession());
        if (d88Var == null) {
            ez3.j0("MediaMetricsService unavailable.");
            return new cza(LogSessionId.LOG_SESSION_ID_NONE, str);
        }
        if (z) {
            n45Var.getClass();
            g44 g44Var = n45Var.H0;
            g44Var.getClass();
            g44Var.Y.a(d88Var);
        }
        return new cza(d88Var.c.getSessionId(), str);
    }
}
