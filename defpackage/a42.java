package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a42 extends l5e implements i26 {
    public final /* synthetic */ int X;
    public final /* synthetic */ o42 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a42(int i, o42 o42Var, Continuation continuation) {
        super(2, continuation);
        this.X = i;
        this.Y = o42Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a42 a42Var = (a42) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a42Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a42(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (this.X == f8a.E0) {
            k77[] k77VarArr = o42.x;
            o42 o42Var = this.Y;
            qod qodVarE = xs7.E(o42Var.b, ((n3a) o42Var.p()).b(), null, new y32(o42Var, false, null), 2);
            o42Var.s.o1(o42Var, o42.x[0], qodVarE);
        }
        return jue.a;
    }
}
