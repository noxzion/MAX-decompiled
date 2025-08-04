package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class of0 extends l5e implements i26 {
    public final /* synthetic */ qf0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of0(qf0 qf0Var, Continuation continuation) {
        super(2, continuation);
        this.X = qf0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        of0 of0Var = (of0) n((rj5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        of0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new of0(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        qf0 qf0Var = this.X;
        qf0Var.a.registerActivityLifecycleCallbacks(qf0Var.f);
        return jue.a;
    }
}
