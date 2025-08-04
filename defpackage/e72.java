package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e72 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ n72 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e72(int i, n72 n72Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.Z = n72Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e72) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e72(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        switch (i) {
            case 0:
                wx3.H(obj);
                int i2 = f8a.u;
                n72 n72Var = this.Z;
                int i3 = this.Y;
                if (i3 == i2) {
                    i22 i22VarP = n72Var.p();
                    if (i22VarP == null || !i22VarP.b()) {
                        this.X = 2;
                        n72.n(n72Var);
                        if (jueVar == pu3Var) {
                            return pu3Var;
                        }
                    } else {
                        hcd hcdVar = n72Var.d;
                        n72Var.c().getClass();
                        d9b d9bVar = new d9b(new hge(i8a.P), null, p23.B(new kc3(f8a.t, new hge(i8a.O), 1, false), new kc3(f8a.s, new hge(i8a.N), 2, false)));
                        this.X = 1;
                        if (hcdVar.a(d9bVar, this) == pu3Var) {
                            return pu3Var;
                        }
                    }
                } else if (i3 == f8a.q) {
                    i22 i22VarP2 = n72Var.p();
                    if (i22VarP2 == null || !i22VarP2.b()) {
                        this.X = 4;
                        n72.n(n72Var);
                        if (jueVar == pu3Var) {
                            return pu3Var;
                        }
                    } else {
                        hcd hcdVar2 = n72Var.d;
                        n72Var.c().getClass();
                        d9b d9bVar2 = new d9b(new hge(i8a.I), new hge(i8a.H), p23.B(new kc3(f8a.p, new hge(i8a.G), 1, false), new kc3(f8a.o, new hge(i8a.F), 2, false)));
                        this.X = 3;
                        if (hcdVar2.a(d9bVar2, this) == pu3Var) {
                            return pu3Var;
                        }
                    }
                } else if (i3 == f8a.t || i3 == f8a.p) {
                    this.X = 5;
                    n72.n(n72Var);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i3 == f8a.m || i3 == f8a.j) {
                    this.X = 6;
                    k77[] k77VarArr = n72.E;
                    Object objU = xs7.U(((n3a) n72Var.q()).b(), new b72(n72Var, null), this);
                    if (objU != pu3Var) {
                        objU = jueVar;
                    }
                    if (objU == pu3Var) {
                        return pu3Var;
                    }
                } else if (i3 == f8a.C || i3 == f8a.y) {
                    this.X = 7;
                    k77[] k77VarArr2 = n72.E;
                    n72Var.y.o1(n72Var, n72.E[0], xs7.D(n72Var.a, ((n3a) n72Var.q()).b(), ru3.b, new d72(n72Var, null)));
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i3 == f8a.A || i3 == f8a.w) {
                    hcd hcdVar3 = n72Var.d;
                    s8b.c.getClass();
                    a34 a34Var = new a34(":profile/change-owner?chat_id=" + n72Var.n + "&leave_chat=true");
                    this.X = 8;
                    if (hcdVar3.a(a34Var, this) == pu3Var) {
                        return pu3Var;
                    }
                }
                return jueVar;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                wx3.H(obj);
                return jueVar;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
