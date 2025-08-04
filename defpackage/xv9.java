package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class xv9 extends w2 {
    public final nv9 X;
    public final long b;
    public final TimeUnit c;
    public final qmc o;

    public xv9(ms9 ms9Var, long j, TimeUnit timeUnit, qmc qmcVar) {
        super(ms9Var);
        this.b = j;
        this.c = timeUnit;
        this.o = qmcVar;
        this.X = null;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        nv9 nv9Var = this.X;
        nv9 nv9Var2 = this.a;
        qmc qmcVar = this.o;
        if (nv9Var == null) {
            vv9 vv9Var = new vv9(bw9Var, this.b, this.c, qmcVar.a());
            bw9Var.d(vv9Var);
            xi4 xi4VarC = vv9Var.o.c(new io5(0L, vv9Var), vv9Var.b, vv9Var.c);
            bw1 bw1Var = vv9Var.X;
            bw1Var.getClass();
            bj4.c(bw1Var, xi4VarC);
            nv9Var2.a(vv9Var);
            return;
        }
        uv9 uv9Var = new uv9(bw9Var, this.b, this.c, qmcVar.a());
        bw9Var.d(uv9Var);
        xi4 xi4VarC2 = uv9Var.o.c(new io5(0L, uv9Var), uv9Var.b, uv9Var.c);
        bw1 bw1Var2 = uv9Var.X;
        bw1Var2.getClass();
        bj4.c(bw1Var2, xi4VarC2);
        nv9Var2.a(uv9Var);
    }
}
