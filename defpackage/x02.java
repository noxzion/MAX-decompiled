package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x02 extends w02 {
    public x02(int i, int i2, int i3, hu3 hu3Var, pj5 pj5Var) {
        super(pj5Var, (i3 & 2) != 0 ? bw4.a : hu3Var, (i3 & 4) != 0 ? -3 : i, (i3 & 8) != 0 ? 1 : i2);
    }

    @Override // defpackage.p02
    public final p02 j(hu3 hu3Var, int i, int i2) {
        return new x02(this.o, hu3Var, i, i2);
    }

    @Override // defpackage.p02
    public final pj5 k() {
        return this.o;
    }

    @Override // defpackage.w02
    public final Object m(rj5 rj5Var, Continuation continuation) {
        Object objC = this.o.c(rj5Var, continuation);
        return objC == pu3.a ? objC : jue.a;
    }
}
