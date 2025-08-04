package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yi3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hj3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi3(hj3 hj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yi3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yi3(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hj3 hj3Var = this.Y;
            hcd hcdVar = hj3Var.d;
            ds4 ds4VarC = hj3Var.c();
            x7b x7bVar = (x7b) hj3Var.b.getValue();
            boolean z = (x7bVar == null || x7bVar.a == null) ? false : true;
            ds4VarC.getClass();
            hge hgeVar = new hge(i8a.n);
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(new kc3(f8a.Y, new hge(i8a.o1), 3, false));
            lg7VarC.add(new kc3(f8a.a0, new hge(i8a.s), 3, false));
            lg7VarC.add(new kc3(f8a.Z, new hge(i8a.r), 3, false));
            if (z) {
                lg7VarC.add(new kc3(f8a.X, new hge(i8a.o), 1, false));
            }
            lg7VarC.add(new kc3(f8a.W, new hge(i8a.k), 2, false));
            d9b d9bVar = new d9b(hgeVar, null, hwf.a(lg7VarC));
            this.X = 1;
            if (hcdVar.a(d9bVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
