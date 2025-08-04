package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q7b extends taf {
    public static final /* synthetic */ k77[] J0 = {new hc9(q7b.class, "goToProfileJob", "getGoToProfileJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, q7b.class, "disableActionClickJob", "getDisableActionClickJob()Lkotlinx/coroutines/Job;")};
    public final t97 A0;
    public final grd B0;
    public final grd C0;
    public final boolean D0;
    public final l05 E0;
    public final l05 F0;
    public final e3 G0;
    public final e3 H0;
    public final t0c I0;
    public final boolean X;
    public final bv2 Y;
    public final ap3 Z;
    public final long b;
    public final long c;
    public final b7b o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public q7b(long j, long j2, b7b b7bVar, boolean z, bv2 bv2Var, ap3 ap3Var, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.b = j;
        this.c = j2;
        this.o = b7bVar;
        this.X = z;
        this.Y = bv2Var;
        this.Z = ap3Var;
        this.w0 = t97Var;
        this.x0 = t97Var3;
        this.y0 = t97Var2;
        this.z0 = t97Var4;
        this.A0 = t97Var5;
        Continuation continuation = null;
        grd grdVarA = hrd.a(null);
        this.B0 = grdVarA;
        this.C0 = hrd.a(null);
        this.D0 = b7bVar == b7b.c;
        this.E0 = new l05(0);
        this.F0 = new l05(0);
        this.G0 = hwf.t();
        this.H0 = hwf.t();
        if (z) {
            ez3.N(ez3.J(new ck5(new nl5(new djc(new m7b(new v11(new ik5(((aw2) bv2Var).m(j), 2), new ik5(ap3Var.c(j2), 2), c7b.w0, 4), null, this)), 0), new d7b(this, null), 5), ((n3a) u()).a()), this.a);
        } else {
            ez3.N(ez3.J(new ck5(new djc(new o7b(new v11(new ik5(((aw2) bv2Var).m(j), 2), new ik5(ap3Var.c(j2), 2), new c3(this, continuation, 26), 4), null, this)), new e7b(this, null), 5), ((n3a) u()).a()), this.a);
        }
        this.I0 = ez3.d0(ez3.J(ez3.z(new w09(new ik5(grdVarA, 2), this, 7)), ((n3a) u()).a()), this.a, ucd.a, new f7b());
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.q7b r29, defpackage.i22 r30, defpackage.tf3 r31, boolean r32, kotlin.coroutines.Continuation r33) {
        /*
            Method dump skipped, instructions count: 743
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7b.q(q7b, i22, tf3, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void r() {
        i22 i22Var;
        int iM;
        grd grdVar = this.B0;
        z6b z6bVar = (z6b) grdVar.getValue();
        boolean z = this.X;
        if (z6bVar != null && !z6bVar.a && !z6bVar.b && !z6bVar.c && !z6bVar.d && !z6bVar.e && !z6bVar.f && !z) {
            taf.o(this.F0, new u6b(new hge(i8a.M0), null));
            return;
        }
        if (hhd.f(this.C0.getValue(), grdVar.getValue())) {
            if (!z) {
                return;
            }
            if (this.o != b7b.c) {
                return;
            }
        }
        z6b z6bVar2 = (z6b) grdVar.getValue();
        if (z6bVar2 == null || (i22Var = (i22) ((aw2) this.Y).m(this.b).a.getValue()) == null) {
            return;
        }
        long j = i22Var.b.a;
        if (z) {
            i22 i22VarS = s();
            boolean zG = i22VarS != null ? i22VarS.G() : false;
            y6b y6bVar = z6bVar2.i;
            iM = d8.m(zG ? false : y6bVar.a, z6bVar2.l.a, z6bVar2.m.a, z6bVar2.k.a, z6bVar2.j.a, !zG, z6bVar2.f, zG ? z6bVar2.g.a : false, zG ? z6bVar2.h.a : false, zG ? y6bVar.a : false);
        } else {
            iM = d8.m(z6bVar2.b, z6bVar2.e, z6bVar2.a, z6bVar2.d, z6bVar2.c, true, z6bVar2.f, false, false, false);
        }
        xs7.E(this.a, ((n3a) u()).b(), null, new g7b(this, j, iM, null), 2);
    }

    public final i22 s() {
        return (i22) ((aw2) this.Y).m(this.b).a.getValue();
    }

    public final tf3 t() {
        return (tf3) this.Z.c(this.c).a.getValue();
    }

    public final pae u() {
        return (pae) this.x0.getValue();
    }

    public final void v(long j, boolean z) {
        z6b z6bVar;
        y6b y6bVar;
        String strP;
        jge jgeVar;
        long j2 = f8a.D;
        boolean z2 = false;
        l05 l05Var = this.F0;
        if (j == j2) {
            i22 i22VarS = s();
            hge hgeVar = (i22VarS == null || !i22VarS.G()) ? new hge(i8a.T0) : new hge(i8a.T0);
            i22 i22VarS2 = s();
            if (i22VarS2 == null || !i22VarS2.G()) {
                int i = i8a.R0;
                i22 i22VarS3 = s();
                strP = i22VarS3 != null ? i22VarS3.p() : null;
                jgeVar = new jge(i, cs.g0(new Object[]{strP != null ? strP : ""}));
            } else {
                int i2 = i8a.q1;
                tf3 tf3VarT = t();
                String strD = tf3VarT != null ? tf3VarT.d() : null;
                if (strD == null) {
                    strD = "";
                }
                i22 i22VarS4 = s();
                strP = i22VarS4 != null ? i22VarS4.p() : null;
                jgeVar = new jge(i2, cs.g0(new Object[]{strD, strP != null ? strP : ""}));
            }
            taf.o(l05Var, new t6b(hgeVar, jgeVar, p23.B(new kc3(f8a.H, new hge(i8a.Q0), 4, false), new kc3(f8a.G, new hge(i8a.P0), 2, false))));
            return;
        }
        if (j != f8a.M) {
            if (z) {
                w();
                return;
            }
            return;
        }
        boolean z3 = this.X;
        grd grdVar = this.B0;
        if (z3 && (z6bVar = (z6b) grdVar.getValue()) != null && (y6bVar = z6bVar.l) != null && y6bVar.a) {
            z2 = true;
        }
        z6b z6bVar2 = (z6b) grdVar.getValue();
        if (z6bVar2 == null || z6bVar2.e || z2) {
            return;
        }
        taf.o(l05Var, new u6b(new hge(i8a.O0), null));
    }

    public final void w() {
        if (this.X) {
            qod qodVarD = xs7.D(this.a, ((n3a) u()).a(), ru3.b, new i7b(this, null));
            this.H0.o1(this, J0[1], qodVarD);
        }
    }

    public final void x() {
        if (hhd.f(this.C0.getValue(), this.B0.getValue())) {
            taf.o(this.E0, v03.b);
        } else {
            taf.o(this.F0, new t6b(new hge(i8a.U), null, p23.B(new kc3(f8a.d0, new hge(i8a.V), 3, false), new kc3(f8a.c0, new hge(i8a.T), 2, false))));
        }
    }
}
