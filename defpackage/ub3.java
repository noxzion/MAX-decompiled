package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ub3 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ub3 ub3Var = (ub3) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ub3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ub3 ub3Var = new ub3(2, continuation);
        ub3Var.X = obj;
        return ub3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        c9d.c.P1().b(":settings/privacy", null);
        return jue.a;
    }
}
