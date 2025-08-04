package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sve extends l5e implements i26 {
    public int X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ tve Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sve(boolean z, tve tveVar, Continuation continuation) {
        super(2, continuation);
        this.Y = z;
        this.Z = tveVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sve) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sve(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        tve tveVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            eze ezeVar = new eze();
            boolean z = this.Y;
            ezeVar.u = Boolean.valueOf(z);
            if (z) {
                ezeVar.o = 3;
                ezeVar.p = 3;
                ezeVar.v = 3;
            }
            pk pkVar = (pk) tveVar.a.getValue();
            pn2 pn2Var = new pn2(null, 0L, new ra3(new gze(ezeVar)), false);
            this.X = 1;
            obj = ((gy9) pkVar).K(pn2Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        gze gzeVar = ((la3) obj).o;
        if (gzeVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ((kp) ((ip) tveVar.b.getValue())).w(gzeVar);
        if (hhd.f(gzeVar.u, Boolean.FALSE)) {
            i03 i03Var = (i03) ((f03) tveVar.c.getValue());
            i03Var.l("app.pin_" + i03Var.s(), null);
        }
        oa3 oa3Var = (oa3) tveVar.f.getValue();
        oa3Var.getClass();
        xs7.E(oa3Var.b, null, null, new na3(oa3Var, null), 3);
        return jue.a;
    }
}
