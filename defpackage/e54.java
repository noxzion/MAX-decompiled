package defpackage;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final /* synthetic */ class e54 {
    public final /* synthetic */ g54 a;

    public final void a(int i) {
        g54 g54Var = this.a;
        synchronized (g54Var) {
            int i2 = g54Var.m;
            if (i2 == 0 || g54Var.d) {
                if (i2 == i) {
                    return;
                }
                g54Var.m = i;
                if (i != 1 && i != 0 && i != 8) {
                    g54Var.k = g54Var.b(i);
                    g54Var.c.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    g54Var.c(g54Var.f > 0 ? (int) (jElapsedRealtime - g54Var.g) : 0, g54Var.h, g54Var.k);
                    g54Var.g = jElapsedRealtime;
                    g54Var.h = 0L;
                    g54Var.j = 0L;
                    g54Var.i = 0L;
                    wjd wjdVar = g54Var.e;
                    wjdVar.c.clear();
                    wjdVar.d = -1;
                    wjdVar.e = 0;
                    wjdVar.f = 0;
                }
            }
        }
    }
}
