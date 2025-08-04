package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class pz1 extends taf {
    public static final /* synthetic */ k77[] y0;
    public final grd X;
    public final t0c Y;
    public final l05 Z;
    public final dz1 b;
    public final grd c;
    public final t0c o;
    public final l05 w0;
    public final e3 x0;

    static {
        hc9 hc9Var = new hc9(pz1.class, "submitChangesJob", "getSubmitChangesJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        y0 = new k77[]{hc9Var};
    }

    public pz1(long j, d8b d8bVar, c8b c8bVar) {
        dz1 o42Var;
        int iOrdinal = d8bVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            o42Var = new o42(j, this.a, c8bVar);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            o42Var = new yh3(j, this.a);
        }
        this.b = o42Var;
        t97 t97VarD = z7b.a.d();
        grd grdVarA = hrd.a(hw4.a);
        this.c = grdVarA;
        this.o = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.X = grdVarA2;
        this.Y = new t0c(grdVarA2);
        this.Z = new l05(0);
        this.w0 = new l05(0);
        this.x0 = hwf.t();
        ez3.N(ez3.J(new ck5(new ik5(o42Var.f(), 2), new kz1(this, null), 5), ((n3a) ((pae) t97VarD.getValue())).a()), this.a);
        ez3.N(ez3.J(new ck5(o42Var.e, new lz1(this, null), 5), ((n3a) ((pae) t97VarD.getValue())).a()), this.a);
        ez3.N(ez3.J(new ck5(o42Var.f, new mz1(this, null), 5), ((n3a) ((pae) t97VarD.getValue())).c()), this.a);
    }

    @Override // defpackage.taf
    public final void p() {
        this.b.b();
    }
}
