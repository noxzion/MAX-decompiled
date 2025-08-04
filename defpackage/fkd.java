package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class fkd implements ck8 {
    public final long a;
    public final ch2 b;
    public final pae c;
    public final long d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final AtomicInteger h;
    public final grd i;
    public final grd j;
    public final t0c k;
    public final t0c l;

    public fkd(long j, ch2 ch2Var, f03 f03Var, t97 t97Var, t97 t97Var2, t97 t97Var3, pae paeVar, t97 t97Var4) {
        this.a = j;
        this.b = ch2Var;
        this.c = paeVar;
        this.d = ((lqc) f03Var).s();
        this.e = t97Var;
        this.f = t97Var2;
        this.g = t97Var3;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.h = atomicInteger;
        grd grdVarA = hrd.a(Integer.valueOf(atomicInteger.get()));
        this.i = grdVarA;
        n3a n3aVar = (n3a) paeVar;
        ContextScope contextScopeA = n1g.a(n3aVar.a());
        grd grdVarA2 = hrd.a(null);
        this.j = grdVarA2;
        grd grdVarA3 = hrd.a(null);
        this.k = new t0c(grdVarA3);
        this.l = ez3.d0(ez3.h0(grdVarA, new zl5((Continuation) null, this, 8)), contextScopeA, ucd.a, hw4.a);
        xs7.E(contextScopeA, null, null, new dkd(t97Var, this, t97Var4, null), 3);
        ez3.N(ez3.J(new ck5(new w09(ez3.z(ez3.x(grdVarA2, 200L)), this, 9), new tg9(2, grdVarA3, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 13), 5), n3aVar.b()), contextScopeA);
    }

    @Override // defpackage.ck8
    public final void a(String str) {
        this.j.setValue(str);
    }

    @Override // defpackage.ck8
    public final pj5 b() {
        return this.k;
    }

    @Override // defpackage.ck8
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ck8
    public final t0c d() {
        return this.l;
    }

    @Override // defpackage.ck8
    public final void e() {
        this.i.m(null, Integer.valueOf(this.h.incrementAndGet()));
    }
}
