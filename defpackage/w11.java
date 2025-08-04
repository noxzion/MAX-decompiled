package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w11 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ x11 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w11(long j, x11 x11Var, Continuation continuation) {
        super(2, continuation);
        this.Y = x11Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w11) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w11(this.Z, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        long j = this.Z;
        x11 x11Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = x11.p;
            bv2 bv2Var = (bv2) x11Var.b.getValue();
            this.X = 1;
            obj = ((aw2) bv2Var).u(j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jueVar;
            }
            wx3.H(obj);
        }
        i22 i22Var = (i22) obj;
        if (i22Var == null) {
            return jueVar;
        }
        k77[] k77VarArr2 = x11.p;
        aw2 aw2Var = (aw2) ((bv2) x11Var.b.getValue());
        long j2 = i22Var.a;
        x11Var.n.o1(x11Var, x11.p[1], x11Var.a(ez3.Q(aw2Var.m(j2), new v11(new jz(((rj3) x11Var.h.getValue()).a(), j, 1), x11Var, i22Var, 0)), j2));
        if (((di3) x11Var.g.getValue()).m(j)) {
            r59 r59Var = (r59) x11Var.i.getValue();
            int i2 = zp4.o;
            long jP = mt0.P(30, eq4.SECONDS);
            this.X = 2;
            if (r59Var.s(this.Z, jP, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jueVar;
    }
}
