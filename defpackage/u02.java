package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u02 extends p02 {
    public final int X;
    public final pj5 o;

    public u02(int i, int i2, int i3, hu3 hu3Var, pj5 pj5Var) {
        super(hu3Var, i2, i3);
        this.o = pj5Var;
        this.X = i;
    }

    @Override // defpackage.p02
    public final String e() {
        return "concurrency=" + this.X;
    }

    @Override // defpackage.p02
    public final Object h(d5b d5bVar, Continuation continuation) {
        int i = hxc.a;
        Object objC = this.o.c(new t02((g37) continuation.getContext().get(xhd.c), new gxc(this.X, 0), d5bVar, new ayc(d5bVar), 0), continuation);
        return objC == pu3.a ? objC : jue.a;
    }

    @Override // defpackage.p02
    public final p02 j(hu3 hu3Var, int i, int i2) {
        return new u02(this.X, i, i2, hu3Var, this.o);
    }

    @Override // defpackage.p02
    public final n1c l(ou3 ou3Var) {
        o02 o02Var = new o02(this, null);
        ru3 ru3Var = ru3.a;
        a5b a5bVar = new a5b(xie.x(ou3Var, this.a), xs7.a(this.b, 1, 4));
        a5bVar.start(ru3Var, a5bVar, o02Var);
        return a5bVar;
    }
}
