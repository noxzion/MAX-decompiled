package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class kza {
    public final iza a;
    public final y45 b;
    public final y7e c;
    public int d;
    public Object e;
    public final Looper f;
    public boolean g;
    public boolean h;
    public boolean i;

    public kza(y45 y45Var, iza izaVar, uje ujeVar, int i, y7e y7eVar, Looper looper) {
        this.b = y45Var;
        this.a = izaVar;
        this.f = looper;
        this.c = y7eVar;
    }

    public final synchronized void a(long j) {
        boolean z;
        swb.h(this.g);
        swb.h(this.f.getThread() != Thread.currentThread());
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
        swb.h(!this.g);
        this.g = true;
        y45 y45Var = this.b;
        synchronized (y45Var) {
            if (!y45Var.N0 && y45Var.x0.isAlive()) {
                y45Var.w0.a(14, this).b();
                return;
            }
            b(false);
        }
    }
}
