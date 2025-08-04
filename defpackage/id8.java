package defpackage;

import android.content.ComponentName;
import android.media.session.MediaSession;

/* loaded from: classes.dex */
public abstract class id8 {
    public static void a(vc8 vc8Var, ComponentName componentName) {
        MediaSession mediaSession = vc8Var.a.a;
        mediaSession.getClass();
        mediaSession.setMediaButtonBroadcastReceiver(componentName);
    }
}
