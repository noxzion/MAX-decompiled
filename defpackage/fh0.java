package defpackage;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class fh0 implements qz3 {
    public final boolean a;
    public final ArrayList b = new ArrayList(1);
    public int c;
    public yz3 o;

    public fh0(boolean z) {
        this.a = z;
    }

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        cqeVar.getClass();
        ArrayList arrayList = this.b;
        if (arrayList.contains(cqeVar)) {
            return;
        }
        arrayList.add(cqeVar);
        this.c++;
    }

    public final void b(int i) {
        yz3 yz3Var = this.o;
        int i2 = oze.a;
        for (int i3 = 0; i3 < this.c; i3++) {
            cqe cqeVar = (cqe) this.b.get(i3);
            boolean z = this.a;
            g54 g54Var = (g54) cqeVar;
            synchronized (g54Var) {
                e8c e8cVar = g54.n;
                if (z && (yz3Var.i & 8) != 8) {
                    g54Var.h += i;
                }
            }
        }
    }

    public final void c() {
        yz3 yz3Var = this.o;
        int i = oze.a;
        for (int i2 = 0; i2 < this.c; i2++) {
            cqe cqeVar = (cqe) this.b.get(i2);
            boolean z = this.a;
            g54 g54Var = (g54) cqeVar;
            synchronized (g54Var) {
                try {
                    e8c e8cVar = g54.n;
                    if (z && (yz3Var.i & 8) != 8) {
                        oyb.k(g54Var.f > 0);
                        g54Var.c.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i3 = (int) (jElapsedRealtime - g54Var.g);
                        g54Var.i += i3;
                        long j = g54Var.j;
                        long j2 = g54Var.h;
                        g54Var.j = j + j2;
                        if (i3 > 0) {
                            g54Var.e.a((int) Math.sqrt(j2), (j2 * 8000.0f) / i3);
                            if (g54Var.i >= 2000 || g54Var.j >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                                g54Var.k = (long) g54Var.e.b();
                            }
                            g54Var.c(i3, g54Var.h, g54Var.k);
                            g54Var.g = jElapsedRealtime;
                            g54Var.h = 0L;
                        }
                        g54Var.f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.o = null;
    }

    public final void d() {
        for (int i = 0; i < this.c; i++) {
            ((cqe) this.b.get(i)).getClass();
        }
    }

    public final void e(yz3 yz3Var) {
        this.o = yz3Var;
        for (int i = 0; i < this.c; i++) {
            cqe cqeVar = (cqe) this.b.get(i);
            boolean z = this.a;
            g54 g54Var = (g54) cqeVar;
            synchronized (g54Var) {
                try {
                    e8c e8cVar = g54.n;
                    if (z && (yz3Var.i & 8) != 8) {
                        if (g54Var.f == 0) {
                            g54Var.c.getClass();
                            g54Var.g = SystemClock.elapsedRealtime();
                        }
                        g54Var.f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
