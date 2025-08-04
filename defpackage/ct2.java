package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final /* synthetic */ class ct2 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fu2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ct2(fu2 fu2Var, long j, int i) {
        this.a = i;
        this.b = fu2Var;
        this.c = j;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        ru3 ru3Var = ru3.c;
        int i = 0;
        int i2 = 1;
        jue jueVar = jue.a;
        long j = this.c;
        fu2 fu2Var = this.b;
        jba jbaVar = (jba) obj;
        switch (this.a) {
            case 0:
                int iOrdinal = jbaVar.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    xs7.D(fu2Var.a, ((n3a) fu2Var.Y).b().plus(sk9.a), ru3Var, new du2(fu2Var, j, null));
                } else if (iOrdinal == 3) {
                    fu2Var.getClass();
                    taf.o(fu2Var.R0, new aed(new hge(h2a.t), new ct2(fu2Var, j, i)));
                }
                return jueVar;
            case 1:
                int iOrdinal2 = jbaVar.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    xs7.D(fu2Var.a, ((n3a) fu2Var.Y).b().plus(sk9.a), ru3Var, new du2(fu2Var, j, null));
                    y8c.a((y8c) fu2Var.Z.getValue(), j);
                } else if (iOrdinal2 != 2) {
                    if (iOrdinal2 == 3) {
                        fu2Var.getClass();
                        taf.o(fu2Var.R0, new aed(new hge(h2a.s), new ct2(fu2Var, j, i2)));
                    } else if (iOrdinal2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return jueVar;
            default:
                if (jbaVar != jba.X) {
                    k77[] k77VarArr = fu2.Z0;
                    ((luf) fu2Var.I0.getValue()).a(new f0d(j, false));
                }
                return jueVar;
        }
    }
}
