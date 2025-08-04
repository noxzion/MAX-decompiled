package defpackage;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final /* synthetic */ class d54 {
    public final /* synthetic */ f54 a;

    public final void a(int i) {
        f54 f54Var = this.a;
        synchronized (f54Var) {
            int i2 = f54Var.i;
            if (i2 == 0 || f54Var.e) {
                if (i2 == i) {
                    return;
                }
                f54Var.i = i;
                if (i != 1 && i != 0 && i != 8) {
                    f54Var.l = f54Var.c(i);
                    f54Var.d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    f54Var.d(f54Var.f > 0 ? (int) (jElapsedRealtime - f54Var.g) : 0, f54Var.h, f54Var.l);
                    f54Var.g = jElapsedRealtime;
                    f54Var.h = 0L;
                    f54Var.k = 0L;
                    f54Var.j = 0L;
                    wjd wjdVar = f54Var.c;
                    wjdVar.c.clear();
                    wjdVar.d = -1;
                    wjdVar.e = 0;
                    wjdVar.f = 0;
                }
            }
        }
    }
}
