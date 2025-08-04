package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jy0 extends l5e implements i26 {
    public final /* synthetic */ py0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy0(py0 py0Var, Continuation continuation) {
        super(2, continuation);
        this.X = py0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jy0 jy0Var = (jy0) n((kj3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jy0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jy0(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = py0.G0;
        this.X.j();
        return jue.a;
    }
}
