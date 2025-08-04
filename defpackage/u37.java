package defpackage;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class u37 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ w37 b;

    public /* synthetic */ u37(w37 w37Var, int i) {
        this.a = i;
        this.b = w37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ax4 ax4Var;
        int i;
        switch (this.a) {
            case 0:
                w37 w37Var = this.b;
                w37Var.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                synchronized (w37Var) {
                    ax4Var = w37Var.e;
                    i = w37Var.f;
                    w37Var.e = null;
                    w37Var.f = 0;
                    w37Var.g = 3;
                    w37Var.i = jUptimeMillis;
                }
                try {
                    if (w37.d(ax4Var, i)) {
                        w37Var.b.g(ax4Var, i);
                    }
                    return;
                } finally {
                    ax4.d(ax4Var);
                    w37Var.b();
                }
            default:
                w37 w37Var2 = this.b;
                w37Var2.a.execute(w37Var2.c);
                return;
        }
    }
}
