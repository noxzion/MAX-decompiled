package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class lza {
    public final jza a;
    public final hza b;
    public final z7e c;
    public int d;
    public Object e;
    public final Looper f;
    public boolean g;
    public boolean h;
    public boolean i;

    public lza(hza hzaVar, qi0 qi0Var, vje vjeVar, int i, z7e z7eVar, Looper looper) {
        this.b = hzaVar;
        this.a = qi0Var;
        this.f = looper;
        this.c = z7eVar;
    }

    public final synchronized void a(long j) {
        boolean z;
        oyb.k(this.g);
        oyb.k(this.f.getThread() != Thread.currentThread());
        this.c.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        while (true) {
            z = this.i;
            if (z || j <= 0) {
                break;
            }
            this.c.getClass();
            wait(j);
            this.c.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z) {
        this.h = z | this.h;
        this.i = true;
        notifyAll();
    }

    public final void c() {
        oyb.k(!this.g);
        this.g = true;
        z45 z45Var = (z45) this.b;
        synchronized (z45Var) {
            if (!z45Var.P0 && z45Var.y0.getThread().isAlive()) {
                z45Var.w0.a(14, this).b();
                return;
            }
            ez3.j0("Ignoring messages sent after release.");
            b(false);
        }
    }
}
