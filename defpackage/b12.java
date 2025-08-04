package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b12 extends w02 {
    public final k26 X;

    public b12(k26 k26Var, pj5 pj5Var, hu3 hu3Var, int i, int i2) {
        super(pj5Var, hu3Var, i, i2);
        this.X = k26Var;
    }

    @Override // defpackage.p02
    public final p02 j(hu3 hu3Var, int i, int i2) {
        return new b12(this.X, this.o, hu3Var, i, i2);
    }

    @Override // defpackage.w02
    public final Object m(rj5 rj5Var, Continuation continuation) {
        Object objF = n1g.f(new a12(this, rj5Var, null), continuation);
        return objF == pu3.a ? objF : jue.a;
    }
}
