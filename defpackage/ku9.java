package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ku9 extends ms9 {
    public final qmc a;
    public final long b;
    public final long c;
    public final TimeUnit o;

    public ku9(long j, long j2, TimeUnit timeUnit, qmc qmcVar) {
        this.b = j;
        this.c = j2;
        this.o = timeUnit;
        this.a = qmcVar;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        ju9 ju9Var = new ju9(bw9Var);
        bw9Var.d(ju9Var);
        qmc qmcVar = this.a;
        if (!(qmcVar instanceof xpe)) {
            bj4.e(ju9Var, qmcVar.d(ju9Var, this.b, this.c, this.o));
        } else {
            ((xpe) qmcVar).getClass();
            wpe wpeVar = new wpe();
            bj4.e(ju9Var, wpeVar);
            wpeVar.d(ju9Var, this.b, this.c, this.o);
        }
    }
}
