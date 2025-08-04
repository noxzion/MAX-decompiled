package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class xo3 implements mua {
    public static final /* synthetic */ k77[] h;
    public final j54 a;
    public final t97 b;
    public final t97 c;
    public ou3 d;
    public final e3 e = hwf.t();
    public final hcd f;
    public final s0c g;

    static {
        hc9 hc9Var = new hc9(xo3.class, "collectJob", "getCollectJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        h = new k77[]{hc9Var};
    }

    public xo3(j54 j54Var, t97 t97Var, t97 t97Var2) {
        this.a = j54Var;
        this.b = t97Var;
        this.c = t97Var2;
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 5);
        this.f = hcdVarB;
        this.g = new s0c(hcdVarB);
    }

    @Override // defpackage.mua
    public final void a() {
        this.d = null;
    }

    @Override // defpackage.mua
    public final void b(zta ztaVar) {
        ((AtomicReference) this.a.X).updateAndGet(new zx0(10, ztaVar));
    }

    @Override // defpackage.mua
    public final void c(ou3 ou3Var) {
        this.d = ou3Var;
    }

    @Override // defpackage.mua
    public final void e(long j) {
        ((AtomicReference) this.a.X).updateAndGet(new axc(j));
    }
}
