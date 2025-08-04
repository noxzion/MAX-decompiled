package defpackage;

import android.os.SystemClock;
import org.webrtc.Size;

/* loaded from: classes2.dex */
public final class xu1 implements yu1 {
    public final xwb a;
    public final lje b = new lje();
    public volatile Size c = new Size(0, 0);
    public long d = SystemClock.elapsedRealtime();

    public xu1(xwb xwbVar) {
        this.a = xwbVar;
    }

    public final String toString() {
        return "fps estimation: " + this.b.b() + ", frame size: " + this.c;
    }
}
