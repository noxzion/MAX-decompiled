package defpackage;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qi3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ hj3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi3(int i, hj3 hj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.Z = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qi3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qi3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        jue jueVar = jue.a;
        if (i2 == 0) {
            wx3.H(obj);
            hj3 hj3Var = this.Z;
            int i3 = this.Y;
            if (i3 == 256) {
                xs7.E(hj3Var.a, ((n3a) hj3Var.q()).b(), null, new ui3(hj3Var, false, null), 2);
            } else if (i3 == 128) {
                this.X = 1;
                if (hj3.n(hj3Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else if (i3 == f8a.e0) {
                this.X = 2;
                if (hj3.n(hj3Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else if (i3 == 64) {
                this.X = 3;
                hcd hcdVar = hj3Var.d;
                hj3Var.c().getClass();
                hge hgeVar = new hge(i8a.h0);
                lg7 lg7VarC = hwf.c();
                Iterator it = cs4.a.iterator();
                while (true) {
                    u1 u1Var = (u1) it;
                    if (u1Var.hasNext()) {
                        fze fzeVar = (fze) u1Var.next();
                        int iOrdinal = fzeVar.ordinal();
                        if (iOrdinal == 0) {
                            i = f8a.b;
                        } else if (iOrdinal == 1) {
                            i = f8a.c;
                        } else {
                            if (iOrdinal != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i = f8a.d;
                        }
                        lg7VarC.add(new kc3(i, new dge(h8a.a, fzeVar.b), 2, false));
                    } else {
                        Object objA = hcdVar.a(new d9b(hgeVar, null, hwf.a(lg7VarC)), this);
                        if (objA != pu3Var) {
                            objA = jueVar;
                        }
                        if (objA == pu3Var) {
                            return pu3Var;
                        }
                    }
                }
            } else if (i3 == 512) {
                this.X = 4;
                hcd hcdVar2 = hj3Var.d;
                ds4 ds4VarC = hj3Var.c();
                boolean zQ = ((ep1) ((so1) hj3Var.u.getValue())).q();
                ds4VarC.getClass();
                hge hgeVar2 = new hge(i8a.z0);
                hge hgeVar3 = zQ ? new hge(i8a.x0) : null;
                lg7 lg7VarC2 = hwf.c();
                lg7VarC2.add(new kc3(f8a.k0, zQ ? new hge(i8a.w0) : new hge(i8a.y0), 1, false));
                lg7VarC2.add(new kc3(f8a.e, new hge(i8a.E0), 2, false));
                Object objA2 = hcdVar2.a(new d9b(hgeVar2, hgeVar3, hwf.a(lg7VarC2)), this);
                if (objA2 != pu3Var) {
                    objA2 = jueVar;
                }
                if (objA2 == pu3Var) {
                    return pu3Var;
                }
            } else if (i3 == f8a.v0) {
                hcd hcdVar3 = hj3Var.d;
                u8b u8bVar = new u8b(hj3Var.n, d8b.o);
                this.X = 5;
                if (hcdVar3.a(u8bVar, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
