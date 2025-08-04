package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ct7 extends l5e implements i26 {
    public final /* synthetic */ ez2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct7(ez2 ez2Var, Continuation continuation) {
        super(2, continuation);
        this.X = ez2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ct7 ct7Var = (ct7) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ct7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ct7(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k4b k4bVar = k4b.w0;
        k4b.w0.Y.a(new d6c(6, this.X));
        return jue.a;
    }
}
