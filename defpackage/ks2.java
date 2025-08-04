package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ks2 extends l5e implements i26 {
    public final /* synthetic */ bt2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks2(bt2 bt2Var, Continuation continuation) {
        super(2, continuation);
        this.X = bt2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ks2 ks2Var = (ks2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ks2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ks2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bt2 bt2Var = this.X;
        i2c i2cVar = bt2Var.b;
        i2cVar.getClass();
        new w63(new yt9(new ps9(ms9.j(i2cVar.a.D(t52.I)), new h2c(i2cVar, 2), 1), new h2c(i2cVar, 5)), 0, new yt9(new ps9(new ps9(ms9.j(i2cVar.b.j(di3.r, di3.t)), new h2c(i2cVar, 6), 1), new h2c(i2cVar, 0), 1), new h2c(i2cVar, 4))).k(i2cVar.c).i(new pn1(new lpa(11), 0, new d74(4)));
        grd grdVar = bt2Var.I0;
        js2 js2Var = (js2) grdVar.getValue();
        dp6 dp6Var = js2Var.c;
        grdVar.m(null, js2.a(js2Var, null, new dp6(dp6Var.a, hw4.a, dp6Var.c), null, false, 27));
        return jue.a;
    }
}
