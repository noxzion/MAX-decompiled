package defpackage;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class kyd extends taf {
    public static final /* synthetic */ k77[] G0 = {new hc9(kyd.class, "clearJob", "getClearJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, kyd.class, "deleteStickersJob", "getDeleteStickersJob()Lkotlinx/coroutines/Job;"), new hc9(kyd.class, "deleteSetJob", "getDeleteSetJob()Lkotlinx/coroutines/Job;")};
    public final grd B0;
    public final t0c C0;
    public final t0c D0;
    public final l05 E0;
    public final r7e F0;
    public final pae X;
    public final t97 Y;
    public final t97 Z;
    public final mvd b;
    public final long c;
    public final Context o;
    public final t97 w0;
    public final t97 x0;
    public final e3 y0 = hwf.t();
    public final e3 z0 = hwf.t();
    public final e3 A0 = hwf.t();

    public kyd(mvd mvdVar, long j, Context context, pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        pj5 djcVar;
        pj5 pj5VarC;
        this.b = mvdVar;
        this.c = j;
        this.o = context;
        this.X = paeVar;
        this.Y = t97Var2;
        this.Z = t97Var3;
        this.w0 = t97Var4;
        this.x0 = t97Var6;
        grd grdVarA = hrd.a(hw4.a);
        this.B0 = grdVarA;
        this.C0 = new t0c(grdVarA);
        mvd mvdVar2 = mvd.X;
        if (mvdVar != mvdVar2 || j == -1) {
            djcVar = new djc(new eyd(new wxd(mvdVar == mvd.c ? new hge(sca.q) : new hge(sca.e), null, null, q(false)), null));
        } else {
            rn1 rn1VarC = am7.c(((lud) t97Var5.getValue()).b(j));
            l95 l95Var = (l95) t97Var4.getValue();
            l95Var.getClass();
            f00 f00Var = new f00(j, 15);
            jk0 jk0Var = l95Var.w0;
            jk0Var.getClass();
            djcVar = new w09(new v11(rn1VarC, am7.c(new au9(jk0Var, f00Var, 1)), dyd.w0, 4), this, 11);
        }
        n3a n3aVar = (n3a) paeVar;
        this.D0 = ez3.d0(ez3.J(djcVar, n3aVar.b()), this.a, ucd.a, null);
        this.E0 = new l05(0);
        this.F0 = new r7e(new u5b(29, this));
        if (mvdVar == mvdVar2 && j == -1) {
            String name = kyd.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.Z, name, "Try load stickers from stickerSet by invalid id: -1", null);
            }
            pj5VarC = fw4.a;
        } else {
            int iOrdinal = mvdVar.ordinal();
            if (iOrdinal == 0) {
                pj5VarC = am7.c(((zsd) t97Var.getValue()).a());
            } else if (iOrdinal == 1) {
                pj5VarC = am7.c(((fa5) t97Var3.getValue()).a());
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                pj5VarC = new u09(am7.c(((lud) t97Var5.getValue()).b(j)), 27);
            }
        }
        ez3.N(ez3.J(new ck5(pj5VarC, new kbb(2, this, kyd.class, "processStickers", "processStickers(Ljava/util/List;)V", 4, 18), 5), n3aVar.b()), this.a);
    }

    public final lg7 q(boolean z) {
        lg7 lg7VarC = hwf.c();
        mvd mvdVar = mvd.X;
        mvd mvdVar2 = this.b;
        if (mvdVar2 != mvdVar) {
            lg7VarC.add(new pq3(rca.u, new hge(sca.z), Integer.valueOf(phc.G), Integer.valueOf(j9a.G), 4));
        } else {
            lg7VarC.add(new pq3(rca.i, new hge(sca.f), Integer.valueOf(phc.u), Integer.valueOf(j9a.G), 4));
            if (z) {
                lg7VarC.add(new pq3(rca.j, new hge(sca.m), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F)));
            }
        }
        int iOrdinal = mvdVar2.ordinal();
        Integer numValueOf = iOrdinal != 0 ? iOrdinal != 1 ? null : Integer.valueOf(rca.t) : Integer.valueOf(rca.w);
        if (numValueOf != null) {
            lg7VarC.add(new pq3(numValueOf.intValue(), new hge(sca.D), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F)));
        }
        return hwf.a(lg7VarC);
    }

    public final w99 r() {
        return (w99) this.F0.getValue();
    }

    public final String s(int i) {
        return this.o.getResources().getQuantityString(haa.a, i, Integer.valueOf(i));
    }
}
