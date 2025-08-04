package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class v4d extends taf {
    public static final /* synthetic */ k77[] K0;
    public final yd3 A0;
    public final l05 B0;
    public final l05 C0;
    public final grd D0;
    public final t0c E0;
    public final grd F0;
    public final t0c G0;
    public final AtomicReference H0;
    public final AtomicLong I0;
    public final e3 J0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final q0a b;
    public final w76 c;
    public final t97 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    static {
        hc9 hc9Var = new hc9(v4d.class, "sectionItemsJob", "getSectionItemsJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        K0 = new k77[]{hc9Var};
    }

    public v4d(t97 t97Var, t97 t97Var2, q0a q0aVar, w76 w76Var, sab sabVar, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, ap3 ap3Var, t97 t97Var8) {
        r7e r7eVarD = s7d.a.getAccessor().d(xzc.class);
        this.b = q0aVar;
        this.c = w76Var;
        this.o = t97Var;
        this.X = t97Var2;
        this.Y = t97Var3;
        this.Z = t97Var4;
        this.w0 = t97Var6;
        this.x0 = t97Var5;
        this.y0 = t97Var7;
        this.z0 = t97Var8;
        yd3 yd3Var = new yd3();
        yd3Var.b = ez3.O(3, new vfc(15));
        yd3Var.a = ez3.O(3, new vfc(16));
        yd3Var.c = ez3.O(3, new vfc(17));
        yd3Var.d = ez3.O(3, new r9c(2, r7eVarD));
        yd3Var.e = ez3.O(3, new vfc(18));
        yd3Var.f = ez3.O(3, new vfc(19));
        this.A0 = yd3Var;
        this.B0 = new l05(0);
        this.C0 = new l05(0);
        grd grdVarA = hrd.a(u9d.h);
        this.D0 = grdVarA;
        this.E0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(hw4.a);
        this.F0 = grdVarA2;
        this.G0 = new t0c(grdVarA2);
        this.H0 = new AtomicReference();
        this.I0 = new AtomicLong();
        this.J0 = hwf.t();
        q();
        xs7.E(this.a, ((n3a) ((pae) t97Var3.getValue())).a(), null, new l4d(t97Var, ap3Var, this, null), 2);
        ez3.N(new ck5(new s0c(sabVar.a), new m4d(this, null), 5), this.a);
    }

    public final void q() {
        qod qodVarD = xs7.D(this.a, ((n3a) r()).a(), ru3.b, new p4d(this, null));
        this.J0.o1(this, K0[0], qodVarD);
    }

    public final pae r() {
        return (pae) this.Y.getValue();
    }

    public final g2b s() {
        return (g2b) this.o.getValue();
    }

    public final Long t() {
        long j = ((u9d) this.E0.a.getValue()).a;
        Long lValueOf = Long.valueOf(j);
        if (j != -1) {
            return lValueOf;
        }
        return null;
    }

    public final void u() {
        if (!((qna) this.Z.getValue()).b(qna.l)) {
            taf.o(this.B0, n8d.b);
        } else {
            xs7.E(this.a, ((n3a) r()).b(), null, new u4d(this, null), 2);
        }
    }

    public final void v() {
        this.H0.set(null);
        taf.o(this.B0, new t8d(new hge(zaa.n), Integer.valueOf(phc.J)));
    }

    public final void w() {
        this.H0.set(null);
        taf.o(this.B0, new t8d(new hge(zaa.p), Integer.valueOf(phc.J)));
    }
}
