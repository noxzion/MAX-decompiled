package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a72 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ n72 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a72(int i, n72 n72Var, Continuation continuation) {
        super(2, continuation);
        this.Y = n72Var;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a72) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a72(this.Z, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        d9b d9bVar;
        hge hgeVar;
        d9b d9bVar2;
        pu3 pu3Var = pu3.a;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                n72 n72Var = this.Y;
                rr4 rr4Var = (rr4) n72Var.i.getValue();
                String str = rr4Var != null ? rr4Var.d : null;
                if (str == null) {
                    str = "";
                }
                i22 i22VarP = n72Var.p();
                boolean z = i22VarP != null && i22VarP.b();
                int i = f8a.r;
                hcd hcdVar = n72Var.d;
                int i2 = this.Z;
                if (i2 == i) {
                    ds4 ds4VarC = n72Var.c();
                    i22 i22VarP2 = n72Var.p();
                    boolean z2 = i22VarP2 != null && i22VarP2.b();
                    ds4VarC.getClass();
                    jge jgeVar = new jge(i8a.S, cs.g0(new Object[]{str}));
                    hgeVar = z2 ? new hge(i8a.Q) : null;
                    lg7 lg7VarC = hwf.c();
                    if (z2) {
                        lg7VarC.add(new kc3(f8a.A, new hge(i8a.s0), 1, false));
                    }
                    lg7VarC.add(new kc3(f8a.u, z2 ? new hge(i8a.R) : new hge(i8a.M), 1, false));
                    lg7VarC.add(new kc3(f8a.s, new hge(i8a.N), 2, false));
                    d9b d9bVar3 = new d9b(jgeVar, hgeVar, hwf.a(lg7VarC));
                    this.X = 1;
                    if (hcdVar.a(d9bVar3, this) == pu3Var) {
                        return pu3Var;
                    }
                } else if (i2 == f8a.k) {
                    n72Var.c().getClass();
                    d9b d9bVar4 = new d9b(new jge(i8a.D, cs.g0(new Object[]{str})), null, p23.B(new kc3(f8a.m, new hge(i8a.B), 3, false), new kc3(f8a.l, new hge(i8a.C), 2, false)));
                    this.X = 2;
                    if (hcdVar.a(d9bVar4, this) == pu3Var) {
                        return pu3Var;
                    }
                } else if (i2 == f8a.z) {
                    if (z) {
                        n72Var.c().getClass();
                        d9bVar2 = new d9b(new hge(i8a.u0), new jge(i8a.t0, cs.g0(new Object[]{str})), p23.B(new kc3(f8a.A, new hge(i8a.s0), 1, false), new kc3(f8a.B, new hge(i8a.r0), 2, false)));
                    } else {
                        n72Var.c().getClass();
                        d9bVar2 = new d9b(new hge(i8a.u0), new jge(i8a.t0, cs.g0(new Object[]{str})), p23.B(new kc3(f8a.C, new hge(i8a.q0), 1, false), new kc3(f8a.B, new hge(i8a.r0), 2, false)));
                    }
                    this.X = 3;
                    if (hcdVar.a(d9bVar2, this) == pu3Var) {
                        return pu3Var;
                    }
                } else if (i2 == f8a.n) {
                    ds4 ds4VarC2 = n72Var.c();
                    i22 i22VarP3 = n72Var.p();
                    boolean z3 = i22VarP3 != null && i22VarP3.b();
                    ds4VarC2.getClass();
                    jge jgeVar2 = new jge(i8a.L, cs.g0(new Object[]{str}));
                    hgeVar = z3 ? new hge(i8a.J) : null;
                    lg7 lg7VarC2 = hwf.c();
                    if (z3) {
                        lg7VarC2.add(new kc3(f8a.w, new hge(i8a.n0), 1, false));
                    }
                    lg7VarC2.add(new kc3(f8a.q, z3 ? new hge(i8a.K) : new hge(i8a.E), 1, false));
                    lg7VarC2.add(new kc3(f8a.o, new hge(i8a.F), 2, false));
                    d9b d9bVar5 = new d9b(jgeVar2, hgeVar, hwf.a(lg7VarC2));
                    this.X = 4;
                    if (hcdVar.a(d9bVar5, this) == pu3Var) {
                        return pu3Var;
                    }
                } else if (i2 == f8a.v) {
                    if (z) {
                        n72Var.c().getClass();
                        d9bVar = new d9b(new hge(i8a.p0), new jge(i8a.o0, cs.g0(new Object[]{str})), p23.B(new kc3(f8a.w, new hge(i8a.n0), 1, false), new kc3(f8a.x, new hge(i8a.m0), 2, false)));
                    } else {
                        n72Var.c().getClass();
                        d9bVar = new d9b(new hge(i8a.p0), new jge(i8a.o0, cs.g0(new Object[]{str})), p23.B(new kc3(f8a.y, new hge(i8a.l0), 1, false), new kc3(f8a.x, new hge(i8a.m0), 2, false)));
                    }
                    this.X = 5;
                    if (hcdVar.a(d9bVar, this) == pu3Var) {
                        return pu3Var;
                    }
                } else if (i2 == f8a.h) {
                    n72Var.c().getClass();
                    d9b d9bVar6 = new d9b(new jge(i8a.A, cs.g0(new Object[]{str})), new hge(i8a.z), p23.B(new kc3(f8a.j, new hge(i8a.x), 1, false), new kc3(f8a.i, new hge(i8a.y), 2, false)));
                    this.X = 6;
                    if (hcdVar.a(d9bVar6, this) == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    int i3 = f8a.E;
                    long j = n72Var.n;
                    if (i2 == i3) {
                        s8b.c.getClass();
                        a34 a34Var = new a34(":profile/member_permissions?id=" + j);
                        this.X = 7;
                        if (hcdVar.a(a34Var, this) == pu3Var) {
                            return pu3Var;
                        }
                    } else if (i2 == f8a.g) {
                        u8b u8bVar = new u8b(j, d8b.c);
                        this.X = 8;
                        if (hcdVar.a(u8bVar, this) == pu3Var) {
                            return pu3Var;
                        }
                    } else if (i2 == f8a.h0) {
                        x8b x8bVar = new x8b(j);
                        this.X = 9;
                        if (hcdVar.a(x8bVar, this) == pu3Var) {
                            return pu3Var;
                        }
                    } else if (i2 == f8a.D) {
                        s8b.c.getClass();
                        a34 a34Var2 = new a34(":profile/change-owner?chat_id=" + j + "&leave_chat=false");
                        this.X = 10;
                        if (hcdVar.a(a34Var2, this) == pu3Var) {
                            return pu3Var;
                        }
                    }
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                wx3.H(obj);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return jue.a;
    }
}
