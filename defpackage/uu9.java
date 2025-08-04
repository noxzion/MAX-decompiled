package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class uu9 extends ms9 {
    public final tc3 a;
    public final int b;
    public su9 c;

    public uu9(tc3 tc3Var) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.a = tc3Var;
        this.b = 1;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        su9 su9Var;
        boolean z;
        synchronized (this) {
            try {
                su9Var = this.c;
                if (su9Var == null) {
                    su9Var = new su9(this);
                    this.c = su9Var;
                }
                long j = su9Var.b + 1;
                su9Var.b = j;
                if (su9Var.c || j != this.b) {
                    z = false;
                } else {
                    z = true;
                    su9Var.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.a(new tu9(bw9Var, this, su9Var));
        if (z) {
            this.a.x(su9Var);
        }
    }

    public final void x(su9 su9Var) {
        synchronized (this) {
            try {
                if (this.c == su9Var) {
                    su9Var.getClass();
                    long j = su9Var.b - 1;
                    su9Var.b = j;
                    if (j == 0) {
                        this.c = null;
                        this.a.y();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(su9 su9Var) {
        synchronized (this) {
            try {
                if (su9Var.b == 0 && su9Var == this.c) {
                    this.c = null;
                    xi4 xi4Var = (xi4) su9Var.get();
                    bj4.a(su9Var);
                    if (xi4Var == null) {
                        su9Var.o = true;
                    } else {
                        this.a.y();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
