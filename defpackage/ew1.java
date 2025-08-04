package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ew1 implements cw1 {
    public final pj5 a;

    public ew1(pj5 pj5Var) {
        this.a = pj5Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        Object objC = this.a.c(new wi1(rj5Var, 7), continuation);
        return objC == pu3.a ? objC : jue.a;
    }
}
