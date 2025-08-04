package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class mo5 extends an5 {
    public final qmc b;
    public final long c;
    public final TimeUnit o;

    public mo5(long j, TimeUnit timeUnit, qmc qmcVar) {
        this.c = j;
        this.o = timeUnit;
        this.b = qmcVar;
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        lo5 lo5Var = new lo5(b1eVar);
        b1eVar.e(lo5Var);
        xi4 xi4VarC = this.b.c(lo5Var, this.c, this.o);
        while (!lo5Var.compareAndSet(null, xi4VarC)) {
            if (lo5Var.get() != null) {
                if (lo5Var.get() == bj4.a) {
                    xi4VarC.f();
                    return;
                }
                return;
            }
        }
    }
}
