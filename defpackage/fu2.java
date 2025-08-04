package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class fu2 extends taf {
    public static final /* synthetic */ k77[] Z0;
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final t97 E0;
    public final t97 F0;
    public final t97 G0;
    public final t97 H0;
    public final t97 I0;
    public final grd J0;
    public final t0c K0;
    public final grd L0;
    public final grd M0;
    public final t0c N0;
    public final grd O0;
    public final t0c P0;
    public final l05 Q0;
    public final l05 R0;
    public volatile zb9 S0;
    public final yb9 T0;
    public final grd U0;
    public final e3 V0;
    public final hcd W0;
    public final kr2 X;
    public final pj5 X0;
    public final pae Y;
    public qod Y0;
    public final t97 Z;
    public final ok3 b;
    public final String c;
    public final we1 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    static {
        hc9 hc9Var = new hc9(fu2.class, "unblockContactJob", "getUnblockContactJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        Z0 = new k77[]{hc9Var};
    }

    public fu2(ok3 ok3Var, String str, we1 we1Var) {
        r7e r7eVar;
        Object obj;
        ew6 lv1Var;
        tp2 tp2Var = tp2.a;
        kr2 kr2VarA = ((mq2) tp2Var.getAccessor().c(mq2.class)).a(str);
        ab7 ab7Var = (ab7) tp2Var.getAccessor().c(ab7.class);
        pae paeVarD = tp2Var.d();
        r7e r7eVarD = tp2Var.getAccessor().d(n22.class);
        r7e r7eVarD2 = tp2Var.getAccessor().d(y8c.class);
        r7e r7eVarD3 = tp2Var.getAccessor().d(bv2.class);
        r7e r7eVarD4 = tp2Var.getAccessor().d(t52.class);
        r7e r7eVarD5 = tp2Var.getAccessor().d(ch3.class);
        r7e r7eVarD6 = tp2Var.getAccessor().d(mn3.class);
        r7e r7eVarD7 = tp2Var.getAccessor().d(f03.class);
        r7e r7eVarD8 = tp2Var.getAccessor().d(xzc.class);
        r7e r7eVarD9 = tp2Var.getAccessor().d(m0c.class);
        fw6 fw6Var = (fw6) tp2Var.getAccessor().c(fw6.class);
        fw6Var.getClass();
        if (str.equals("all.chat.folder")) {
            obj = "all.chat.folder";
            r7eVar = r7eVarD9;
            lv1Var = new lv1(2, (s5a) fw6Var.a.c(s5a.class));
        } else {
            r7eVar = r7eVarD9;
            obj = "all.chat.folder";
            lv1Var = ew6.L;
        }
        r7e r7eVarD10 = tp2Var.getAccessor().d(v72.class);
        r7e r7eVarD11 = tp2Var.getAccessor().d(r59.class);
        r7e r7eVarD12 = tp2Var.getAccessor().d(lr2.class);
        r7e r7eVarD13 = tp2Var.getAccessor().d(ef7.class);
        r7e r7eVarD14 = tp2Var.getAccessor().d(g5e.class);
        r7e r7eVarD15 = tp2Var.getAccessor().d(luf.class);
        this.b = ok3Var;
        this.c = str;
        this.o = we1Var;
        this.X = kr2VarA;
        this.Y = paeVarD;
        this.Z = r7eVarD2;
        this.w0 = r7eVarD7;
        this.x0 = r7eVarD8;
        this.y0 = r7eVarD3;
        this.z0 = r7eVarD4;
        this.A0 = r7eVarD5;
        this.B0 = r7eVarD6;
        this.C0 = r7eVarD;
        this.D0 = r7eVar;
        this.E0 = r7eVarD10;
        this.F0 = r7eVarD11;
        this.G0 = r7eVarD13;
        this.H0 = r7eVarD14;
        this.I0 = r7eVarD15;
        grd grdVarA = hrd.a(lv1Var.f());
        this.J0 = grdVarA;
        this.K0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(hw4.a);
        this.L0 = grdVarA2;
        grd grdVarA3 = hrd.a(grdVarA2.getValue());
        this.M0 = grdVarA3;
        this.N0 = new t0c(grdVarA3);
        grd grdVarA4 = hrd.a(Boolean.FALSE);
        this.O0 = grdVarA4;
        this.P0 = new t0c(grdVarA4);
        this.Q0 = new l05(0);
        this.R0 = new l05(0);
        this.S0 = tq7.a;
        yb9 yb9Var = pq7.a;
        this.T0 = new yb9();
        this.U0 = hrd.a(0L);
        this.V0 = hwf.t();
        this.W0 = icd.a(20, 20, 2);
        Continuation continuation = null;
        if (hhd.f(str, obj)) {
            q49 q49Var = (q49) ((lr2) r7eVarD12.getValue());
            qod qodVar = q49Var.h;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            u09 u09Var = new u09(new nl5(kr2VarA.C0, 0), 2);
            int i = zp4.o;
            pj5 bcVar = new bc(ez3.J(new ck5(ez3.J(new m49(ez3.y(new m49(vx3.M(u09Var, mt0.P(3, eq4.SECONDS)), q49Var, 0), new vg0(18)), q49Var, 1), q49Var.e), new o49(q49Var, null), 5), q49Var.d), 17, new ao2(3, continuation, 2));
            q49Var.h = ez3.N((cw1) (bcVar instanceof cw1 ? bcVar : new ew1(bcVar)), q49Var.f);
        }
        ez3.N(ez3.J(new ck5(new nt2(new v11(kr2VarA.C0, ab7Var.d, new c3(this, continuation, 7), 4), this, 0), new zv(2, grdVarA, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 11), 5), ((n3a) paeVarD).a()), this.a);
        vqc vqcVar = (vqc) ((xzc) r7eVarD8.getValue());
        vqcVar.getClass();
        if (vqcVar.m(PmsKey.f35fakechats, false)) {
            String strF = ((i03) ((f03) r7eVarD7.getValue())).f("user.Phone", null);
            StringBuilder sb = new StringBuilder();
            int length = strF.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = strF.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            ck5 ck5Var = new ck5(ez3.P(new da1(new v11(this.b.a(), new ck5(new nt2(new nt2(this.U0, this, 1), this, 2), new st2(2, null)), new tt2(3, continuation, 0), 4), new rt2(new zo4(15), 0), this, o0e.H(sb.toString()), 1), new ut2(this, null)), new vt2(this, null));
            n3a n3aVar = (n3a) this.Y;
            pj5 pj5VarJ = ez3.J(ck5Var, n3aVar.a());
            ContextScope contextScope = this.a;
            ez3.N(pj5VarJ, contextScope);
            ez3.N(ez3.J(new ck5(this.K0, new wt2(this, null), 5), n3aVar.a()), contextScope);
        }
        xs7.E(this.a, ((n3a) this.Y).a(), null, new dt2(this, null), 2);
        zi1 zi1Var = new zi1(ez3.z(this.W0), 18);
        int i3 = zp4.o;
        ez3.N(ez3.J(new bc(new ck5(new zi1(new nt2(new q02(new yj5(mt0.P(5, eq4.SECONDS), zi1Var, null), bw4.a, -2, 1, 0), this, 4), 19), new cu2(this, null), 5), 17, new ao2(3, continuation, 1)), ((n3a) this.Y).b().limitedParallelism(1, "missed")), this.a);
        int i4 = 3;
        this.X0 = ez3.J(new zi1(ez3.z(new nt2(new v11(this.J0, ((b92) ((v72) this.E0.getValue())).g(), new z9(i4, continuation, 7), 4), this, i4)), 17), ((n3a) this.Y).a());
    }

    public static final boolean q(fu2 fu2Var, hq2 hq2Var) {
        fu2Var.getClass();
        return hq2Var.a.size() <= 10 && !hq2Var.b;
    }

    public static final bv2 r(fu2 fu2Var) {
        return (bv2) fu2Var.y0.getValue();
    }

    public static final void s(fu2 fu2Var, long j, long j2) {
        t52 t52VarT = fu2Var.t();
        long jE = zp4.e(j2) + ((lqc) ((f03) fu2Var.w0.getValue())).m();
        i22 i22VarB = t52VarT.B(j);
        if (i22VarB != null) {
            t52VarT.l(jE, i22VarB);
            ((gy9) ((pk) t52VarT.p.get())).r(i22VarB.a);
        }
    }

    public final t52 t() {
        return (t52) this.z0.getValue();
    }

    public final void u() {
        grd grdVar = this.U0;
        grdVar.m(null, Long.valueOf(((Number) grdVar.getValue()).longValue() + 1));
    }
}
