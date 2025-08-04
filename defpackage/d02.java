package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d02 extends l5e implements i26 {
    public final /* synthetic */ e02 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d02(e02 e02Var, Continuation continuation) {
        super(2, continuation);
        this.X = e02Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        d02 d02Var = (d02) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        d02Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d02(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        e02 e02Var = this.X;
        ((aw2) ((bv2) e02Var.o.getValue())).l().Q(e02Var.b);
        taf.o(e02Var.Z, xdb.b);
        return jue.a;
    }
}
