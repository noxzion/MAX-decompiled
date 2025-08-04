package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vu6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ bv6 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu6(bv6 bv6Var, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = bv6Var;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vu6 vu6Var = (vu6) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vu6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vu6 vu6Var = new vu6(this.Y, this.Z, continuation);
        vu6Var.X = obj;
        return vu6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        bv6 bv6Var = this.Y;
        qod qodVarE = xs7.E(ou3Var, null, null, new tu6(bv6Var, null), 3);
        int i = this.Z;
        qodVarE.invokeOnCompletion(new su6(i, 0));
        xs7.E(ou3Var, null, null, new uu6(bv6Var, null), 3).invokeOnCompletion(new su6(i, 1));
        return jue.a;
    }
}
