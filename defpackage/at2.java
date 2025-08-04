package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class at2 extends l5e implements i26 {
    public final /* synthetic */ bt2 X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at2(bt2 bt2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.X = bt2Var;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        at2 at2Var = (at2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        at2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new at2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = bt2.U0;
        t52 t52VarL = ((aw2) this.X.s()).l();
        tic.a(new c52(t52VarL, this.Y, ((j2b) t52VarL.n).a.m(), 0), t52VarL.z, null, new ak0(19), null);
        return jue.a;
    }
}
