package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class zad implements mua {
    public final b9 a;
    public final ijb b;
    public final j54 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final grd g;
    public final t0c h;
    public final hcd i;
    public final s0c j;
    public final qe4 k;
    public ou3 l;
    public boolean m;

    public zad(b9 b9Var, ijb ijbVar, j54 j54Var, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = b9Var;
        this.b = ijbVar;
        this.c = j54Var;
        this.d = t97Var;
        this.e = t97Var2;
        this.f = t97Var3;
        grd grdVarA = hrd.a(null);
        this.g = grdVarA;
        this.h = new t0c(grdVarA);
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 5);
        this.i = hcdVarB;
        this.j = new s0c(hcdVarB);
        this.k = new qe4(17);
        if (b9Var == null) {
            throw new IllegalStateException("ShareData is null".toString());
        }
    }

    @Override // defpackage.mua
    public final void a() {
        this.l = null;
    }

    @Override // defpackage.mua
    public final void b(zta ztaVar) {
        ((AtomicReference) this.c.X).updateAndGet(new zx0(10, ztaVar));
    }

    @Override // defpackage.mua
    public final void c(ou3 ou3Var) {
        this.l = ou3Var;
        xs7.E(ou3Var, ((n3a) ((pae) this.d.getValue())).b(), null, new xad(this, null), 2);
    }

    @Override // defpackage.mua
    public final void e(long j) {
        ((AtomicReference) this.c.X).updateAndGet(new axc(j));
    }
}
