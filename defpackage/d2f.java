package defpackage;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class d2f extends ps1 {
    public boolean a = true;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ sn1 c;
    public final /* synthetic */ y1d d;

    public d2f(AtomicBoolean atomicBoolean, sn1 sn1Var, y1d y1dVar) {
        this.b = atomicBoolean;
        this.c = sn1Var;
        this.d = y1dVar;
    }

    @Override // defpackage.ps1
    public final void b(int i, ws1 ws1Var) {
        Object obj;
        if (this.a) {
            this.a = false;
            ws1Var.getTimestamp();
            SystemClock.uptimeMillis();
            SystemClock.elapsedRealtime();
        }
        AtomicBoolean atomicBoolean = this.b;
        if (atomicBoolean.get() || (obj = ws1Var.e().a.get("androidx.camera.video.VideoCapture.streamUpdate")) == null) {
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        sn1 sn1Var = this.c;
        if (iIntValue == sn1Var.hashCode() && sn1Var.b(null) && !atomicBoolean.getAndSet(true)) {
            pa2.A().execute(new zbe(this, 7, this.d));
        }
    }
}
