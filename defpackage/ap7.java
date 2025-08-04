package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ap7 extends l5e implements i26 {
    public final /* synthetic */ bp7 X;
    public final /* synthetic */ l7c Y;
    public final /* synthetic */ ym8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap7(bp7 bp7Var, l7c l7cVar, ym8 ym8Var, Continuation continuation) {
        super(2, continuation);
        this.X = bp7Var;
        this.Y = l7cVar;
        this.Z = ym8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ap7 ap7Var = (ap7) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ap7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ap7(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bp7 bp7Var = this.X;
        ((to8) bp7Var.i.getValue()).w((vo8) this.Y.a, fu7.g(this.Z.w0, (zpc) bp7Var.q.getValue()));
        return jue.a;
    }
}
