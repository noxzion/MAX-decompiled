package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class sv9 extends w2 {
    public final long b;
    public final TimeUnit c;
    public final qmc o;

    public sv9(nv9 nv9Var, long j, TimeUnit timeUnit, qmc qmcVar) {
        super(nv9Var);
        this.b = j;
        this.c = timeUnit;
        this.o = qmcVar;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        this.a.a(new rv9(new zyc(bw9Var), this.b, this.c, this.o.a()));
    }
}
