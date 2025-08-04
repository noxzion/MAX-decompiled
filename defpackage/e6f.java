package defpackage;

import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Size;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class e6f extends HandlerThread {
    public final /* synthetic */ h6f X;
    public final Size a;
    public final zq4 b;
    public final long c;
    public final AtomicReference o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6f(h6f h6fVar, Size size, zq4 zq4Var) {
        super("videomsg-gl-thread");
        this.X = h6fVar;
        this.a = size;
        this.b = zq4Var;
        this.c = SystemClock.elapsedRealtime();
        this.o = new AtomicReference();
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        String str = this.X.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.j(SystemClock.elapsedRealtime() - this.c, "onLooperPrepared, GL thread startup took=", " ms"), null);
        }
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        udd.H(this.X.a, "run, previewSize=" + this.a + ", dynamicRange=" + this.b, null);
        if (this.X.b.get()) {
            udd.T(this.X.a, "run, video message processor was requested to exit during startup GL thread, skip GL initialization!", new Object[0]);
        } else {
            try {
                h6f.d(this.X, this.a, this.b);
            } catch (Exception e) {
                udd.s(this.X.a, "GL initialization failed", e);
                this.o.set(e);
            }
        }
        super.run();
        String str = this.X.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.Z, str, "run, GL thread finished", null);
        }
    }
}
