package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class kv9 extends w2 {
    public final boolean X;
    public final long b;
    public final TimeUnit c;
    public final qmc o;

    public kv9(nv9 nv9Var, long j, TimeUnit timeUnit, qmc qmcVar, boolean z) {
        super(nv9Var);
        this.b = j;
        this.c = timeUnit;
        this.o = qmcVar;
        this.X = z;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        zyc zycVar = new zyc(bw9Var);
        boolean z = this.X;
        nv9 nv9Var = this.a;
        if (z) {
            nv9Var.a(new hv9(zycVar, this.b, this.c, this.o));
            return;
        }
        nv9Var.a(new iv9(zycVar, this.b, this.c, this.o));
    }
}
