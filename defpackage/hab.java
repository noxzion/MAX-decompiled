package defpackage;

import android.app.Application;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class hab extends taf {
    public static final /* synthetic */ k77[] E0;
    public final l05 A0;
    public final l05 B0;
    public final e3 C0;
    public final AtomicReference D0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final bs4 b;
    public final t97 c;
    public final t97 o;
    public final grd w0;
    public final t0c x0;
    public final grd y0;
    public final t0c z0;

    static {
        hc9 hc9Var = new hc9(hab.class, "submitChangesJob", "getSubmitChangesJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        E0 = new k77[]{hc9Var};
    }

    public hab(long j, d8b d8bVar) {
        bs4 n72Var;
        z7b z7bVar = z7b.a;
        this.c = z7bVar.getAccessor().d(xzc.class);
        this.o = z7bVar.d();
        r7e r7eVar = new r7e(new k6b(9));
        this.X = z7bVar.getAccessor().d(qna.class);
        this.Y = z7bVar.getAccessor().d(mg5.class);
        this.Z = z7bVar.getAccessor().d(Application.class);
        z7bVar.c();
        grd grdVarA = hrd.a(hw4.a);
        this.w0 = grdVarA;
        this.x0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.y0 = grdVarA2;
        this.z0 = new t0c(grdVarA2);
        this.A0 = new l05(0);
        this.B0 = new l05(0);
        this.C0 = hwf.t();
        this.D0 = new AtomicReference();
        int iOrdinal = d8bVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            n72Var = new n72(j, this.a);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            n72Var = new hj3(j, this.a);
        }
        this.b = n72Var;
        ez3.N(ez3.J(new ck5(new ik5(n72Var.f, 2), new x9b(this, null), 5), ((n3a) q()).a()), this.a);
        ez3.N(ez3.J(new ck5(n72Var.d, new y9b(this, null), 5), ((n3a) q()).c()), this.a);
        ez3.N(ez3.J(new ck5(n72Var.e, new z9b(this, null), 5), ((n3a) q()).c()), this.a);
        ez3.N(new ck5(new s0c(((p8b) r7eVar.getValue()).a), new gab(this, null), 5), this.a);
    }

    @Override // defpackage.taf
    public final void p() {
        this.b.b();
    }

    public final pae q() {
        return (pae) this.o.getValue();
    }

    public final void r() {
        if (!((qna) this.X.getValue()).b(qna.l)) {
            taf.o(this.A0, t8b.b);
        } else {
            xs7.E(this.a, ((n3a) q()).b(), null, new eab(this, null), 2);
        }
    }

    public final void s() {
        this.D0.set(null);
        taf.o(this.A0, new e9b(new hge(i8a.j), Integer.valueOf(phc.J)));
    }

    public final void t() {
        this.D0.set(null);
        taf.o(this.A0, new e9b(new hge(i8a.p), Integer.valueOf(phc.J)));
    }

    public final void u() {
        qod qodVarE = xs7.E(this.a, null, null, new fab(this, null), 3);
        this.C0.o1(this, E0[0], qodVarE);
    }
}
