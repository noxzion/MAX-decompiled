package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zv9 extends ms9 {
    public final qmc a;
    public final long b;
    public final TimeUnit c;

    public zv9(long j, TimeUnit timeUnit, qmc qmcVar) {
        this.b = j;
        this.c = timeUnit;
        this.a = qmcVar;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        yv9 yv9Var = new yv9(bw9Var);
        bw9Var.d(yv9Var);
        xi4 xi4VarC = this.a.c(yv9Var, this.b, this.c);
        while (!yv9Var.compareAndSet(null, xi4VarC)) {
            if (yv9Var.get() != null) {
                if (yv9Var.get() == bj4.a) {
                    xi4VarC.f();
                    return;
                }
                return;
            }
        }
    }
}
