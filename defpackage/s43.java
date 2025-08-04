package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s43 extends l5e implements i26 {
    public final /* synthetic */ a53 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s43(a53 a53Var, Continuation continuation) {
        super(2, continuation);
        this.X = a53Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        s43 s43Var = (s43) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        s43Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new s43(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        a53 a53Var = this.X;
        a53Var.getClass();
        qod qodVarE = xs7.E(a53Var.k, null, ru3.b, new y43(a53Var, null), 1);
        a53Var.l.o1(a53Var, a53.m[0], qodVarE);
        return jue.a;
    }
}
