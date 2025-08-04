package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class w37 {
    public final Executor a;
    public final v37 b;
    public final u37 c = new u37(this, 0);
    public final u37 d = new u37(this, 1);
    public ax4 e = null;
    public int f = 0;
    public int g = 1;
    public long h = 0;
    public long i = 0;

    public w37(Executor executor, v37 v37Var) {
        this.a = executor;
        this.b = v37Var;
    }

    public static boolean d(ax4 ax4Var, int i) {
        return ah0.a(i) || ah0.l(i, 4) || ax4.m0(ax4Var);
    }

    public final void a(long j) {
        u37 u37Var = this.d;
        if (j <= 0) {
            u37Var.run();
            return;
        }
        if (js.e == null) {
            js.e = Executors.newSingleThreadScheduledExecutor();
        }
        js.e.schedule(u37Var, j, TimeUnit.MILLISECONDS);
    }

    public final void b() {
        boolean z;
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                z = true;
                if (this.g == 4) {
                    jMax = Math.max(this.i + 100, jUptimeMillis);
                    this.h = jUptimeMillis;
                    this.g = 2;
                } else {
                    this.g = 1;
                    jMax = 0;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            a(jMax - jUptimeMillis);
        }
    }

    public final void c() {
        boolean z;
        long j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (d(this.e, this.f)) {
                    int iT = hr1.t(this.g);
                    if (iT != 0) {
                        if (iT == 2) {
                            this.g = 4;
                        }
                        z = false;
                        j = 0;
                    } else {
                        long jMax = Math.max(this.i + 100, jUptimeMillis);
                        this.h = jUptimeMillis;
                        this.g = 2;
                        z = true;
                        j = jMax;
                    }
                    if (z) {
                        a(j - jUptimeMillis);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(ax4 ax4Var, int i) {
        ax4 ax4Var2;
        if (!d(ax4Var, i)) {
            return false;
        }
        synchronized (this) {
            ax4Var2 = this.e;
            this.e = ax4.a(ax4Var);
            this.f = i;
        }
        ax4.d(ax4Var2);
        return true;
    }
}
