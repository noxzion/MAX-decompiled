package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h72 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ n72 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h72(n72 n72Var, Continuation continuation) {
        super(2, continuation);
        this.Y = n72Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h72) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h72(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        d9b d9bVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            n72 n72Var = this.Y;
            boolean z = n72Var.B;
            grd grdVar = n72Var.b;
            if (z) {
                ds4 ds4VarC = n72Var.c();
                x7b x7bVar = (x7b) grdVar.getValue();
                boolean z2 = (x7bVar == null || x7bVar.a == null) ? false : true;
                ds4VarC.getClass();
                hge hgeVar = new hge(i8a.l);
                lg7 lg7VarC = hwf.c();
                lg7VarC.add(new kc3(f8a.a0, new hge(i8a.s), 3, false));
                lg7VarC.add(new kc3(f8a.Z, new hge(i8a.r), 3, false));
                if (z2) {
                    lg7VarC.add(new kc3(f8a.X, new hge(i8a.o), 1, false));
                }
                lg7VarC.add(new kc3(f8a.W, new hge(i8a.k), 2, false));
                d9bVar = new d9b(hgeVar, null, hwf.a(lg7VarC));
            } else {
                ds4 ds4VarC2 = n72Var.c();
                x7b x7bVar2 = (x7b) grdVar.getValue();
                boolean z3 = (x7bVar2 == null || x7bVar2.a == null) ? false : true;
                ds4VarC2.getClass();
                hge hgeVar2 = new hge(i8a.m);
                lg7 lg7VarC2 = hwf.c();
                lg7VarC2.add(new kc3(f8a.a0, new hge(i8a.s), 3, false));
                lg7VarC2.add(new kc3(f8a.Z, new hge(i8a.r), 3, false));
                if (z3) {
                    lg7VarC2.add(new kc3(f8a.X, new hge(i8a.o), 1, false));
                }
                lg7VarC2.add(new kc3(f8a.W, new hge(i8a.k), 2, false));
                d9bVar = new d9b(hgeVar2, null, hwf.a(lg7VarC2));
            }
            hcd hcdVar = n72Var.d;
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
