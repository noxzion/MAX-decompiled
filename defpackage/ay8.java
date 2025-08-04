package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ay8 extends l5e implements i26 {
    public final /* synthetic */ zz8 X;
    public final /* synthetic */ g19 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay8(zz8 zz8Var, g19 g19Var, Continuation continuation) {
        super(2, continuation);
        this.X = zz8Var;
        this.Y = g19Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ay8 ay8Var = (ay8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ay8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ay8(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long j = this.Y.a;
        k77[] k77VarArr = zz8.I1;
        this.X.J(j, true, true, false);
        return jue.a;
    }
}
