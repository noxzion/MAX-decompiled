package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class ii9 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final ContextScope f;
    public final hcd g;
    public final s0c h;
    public final grd i;
    public final t0c j;
    public volatile String k;

    public ii9(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = t97Var;
        this.b = t97Var3;
        this.c = t97Var4;
        this.d = t97Var5;
        this.e = t97Var6;
        this.f = n1g.a(((n3a) ((pae) t97Var2.getValue())).b());
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 4);
        this.g = hcdVarB;
        this.h = new s0c(hcdVarB);
        grd grdVarA = hrd.a(null);
        this.i = grdVarA;
        this.j = new t0c(grdVarA);
    }

    public final void a() {
        this.k = null;
        hba hbaVar = (hba) this.e.getValue();
        hbaVar.h(new hge(cic.s));
        hbaVar.f(new vba(phc.J));
        hbaVar.j();
    }

    public final void b() {
        this.k = null;
        hba hbaVar = (hba) this.e.getValue();
        hbaVar.h(new hge(cic.u));
        hbaVar.f(new vba(phc.J));
        hbaVar.j();
    }
}
