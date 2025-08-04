package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lb9 extends l5e implements i26 {
    public final /* synthetic */ nb9 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb9(nb9 nb9Var, Continuation continuation) {
        super(2, continuation);
        this.X = nb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lb9 lb9Var = (lb9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lb9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lb9(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        r38 r38Var = this.X.m;
        if (r38Var != null) {
            r38Var.stop();
        }
        return jue.a;
    }
}
