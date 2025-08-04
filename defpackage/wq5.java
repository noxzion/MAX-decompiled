package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class wq5 implements mua {
    public final j54 a;
    public final t97 b;
    public final t97 c;
    public final hcd d;
    public final s0c e;
    public ou3 f;
    public boolean g;

    public wq5(j54 j54Var, t97 t97Var, t97 t97Var2) {
        this.a = j54Var;
        this.b = t97Var;
        this.c = t97Var2;
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 5);
        this.d = hcdVarB;
        this.e = new s0c(hcdVarB);
    }

    @Override // defpackage.mua
    public final void a() {
        this.f = null;
    }

    @Override // defpackage.mua
    public final void b(zta ztaVar) {
        ((AtomicReference) this.a.X).updateAndGet(new zx0(10, ztaVar));
    }

    @Override // defpackage.mua
    public final void c(ou3 ou3Var) {
        this.f = ou3Var;
    }

    @Override // defpackage.mua
    public final void e(long j) {
        ((AtomicReference) this.a.X).updateAndGet(new axc(j));
    }
}
