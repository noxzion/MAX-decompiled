package defpackage;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class fgb extends taf {
    public static final /* synthetic */ k77[] X0 = {new hc9(fgb.class, "leaveChatJob", "getLeaveChatJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, fgb.class, "attacheClickJob", "getAttacheClickJob()Lkotlinx/coroutines/Job;"), new hc9(fgb.class, "openCallJob", "getOpenCallJob()Lkotlinx/coroutines/Job;"), new hc9(fgb.class, "linkInterceptJob", "getLinkInterceptJob()Lkotlinx/coroutines/Job;")};
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final d4b D0;
    public final l05 E0;
    public final l05 F0;
    public final e3 G0;
    public final e3 H0;
    public final e3 I0;
    public final e3 J0;
    public final t97 K0;
    public final t97 L0;
    public final t97 M0;
    public final grd N0;
    public final t0c O0;
    public final grd P0;
    public final t0c Q0;
    public final grd R0;
    public final t0c S0;
    public final h5b T0;
    public final AtomicReference U0;
    public final Context V0;
    public boolean W0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final r6b b;
    public final t97 c;
    public final t97 o;
    public final pab w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public fgb(long j, r6b r6bVar, boolean z) {
        h5b dk2Var;
        this.b = r6bVar;
        String name = fgb.class.getName();
        i6b i6bVar = i6b.a;
        t97 t97VarE = i6bVar.e();
        this.c = i6bVar.c();
        this.o = i6bVar.getAccessor().d(y8c.class);
        this.X = i6bVar.getAccessor().d(luf.class);
        this.Y = i6bVar.f();
        this.Z = i6bVar.getAccessor().d(oec.class);
        pab pabVar = (pab) i6bVar.getAccessor().c(pab.class);
        this.w0 = pabVar;
        this.x0 = i6bVar.getAccessor().d(qna.class);
        this.y0 = i6bVar.d();
        this.z0 = i6bVar.getAccessor().d(xzc.class);
        this.A0 = i6bVar.getAccessor().d(mg5.class);
        this.B0 = i6bVar.getAccessor().d(ef7.class);
        this.C0 = i6bVar.getAccessor().d(gg7.class);
        this.D0 = new d4b((bd) i6bVar.getAccessor().c(bd.class), 1, (f03) i6bVar.getAccessor().c(f03.class));
        this.E0 = new l05(0);
        this.F0 = new l05(0);
        this.G0 = hwf.t();
        this.H0 = hwf.t();
        this.I0 = hwf.t();
        this.J0 = hwf.t();
        this.K0 = ez3.O(3, new k6b(12));
        this.L0 = ez3.O(3, new k6b(13));
        this.M0 = ez3.O(3, new k6b(14));
        hw4 hw4Var = hw4.a;
        grd grdVarA = hrd.a(hw4Var);
        this.N0 = grdVarA;
        this.O0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(hw4Var);
        this.P0 = grdVarA2;
        this.Q0 = new t0c(grdVarA2);
        grd grdVarA3 = hrd.a(null);
        this.R0 = grdVarA3;
        this.S0 = new t0c(grdVarA3);
        this.U0 = new AtomicReference();
        this.V0 = (Context) i6bVar.getAccessor().c(Context.class);
        udd.q(name, "inited by " + r6bVar + ":#" + j);
        int iOrdinal = r6bVar.ordinal();
        if (iOrdinal == 0) {
            i22 i22Var = (i22) ((aw2) t()).m(j).a.getValue();
            tf3 tf3VarK = i22Var != null ? i22Var.k() : null;
            if (i22Var == null || !i22Var.F()) {
                dk2Var = (i22Var == null || !i22Var.J() || tf3VarK == null) ? new dk2(j, this.a) : new ym3(tf3VarK.n(), this.a, z);
            } else {
                if (tf3VarK == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                dk2Var = new jp0(tf3VarK.n(), this.a);
            }
        } else if (iOrdinal == 1) {
            dk2Var = new jzc(j);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            tf3 tf3Var = (tf3) ((ap3) ((r7e) t97VarE).getValue()).c(j).a.getValue();
            dk2Var = (tf3Var == null || !tf3Var.t()) ? new ym3(j, this.a, z) : new jp0(j, this.a);
        }
        this.T0 = dk2Var;
        ez3.N(ez3.J(new ck5(new ik5(dk2Var.e, 2), new lfb(this, null), 5), ((n3a) u()).a()), this.a);
        ez3.N(new ck5(new s0c(pabVar.b), new mfb(this, null), 5), this.a);
    }

    public final void A() {
        taf.o(this.E0, new web(new hge(l8a.o0), new kfb(this, 0)));
    }

    public final void B() {
        xeb xebVar;
        xeb xebVar2;
        l5b l5bVar = (l5b) this.R0.getValue();
        CharSequence charSequence = l5bVar != null ? l5bVar.e : null;
        if (charSequence == null) {
            charSequence = "";
        }
        int iK = this.T0.k();
        if (iK == 0) {
            return;
        }
        q5b q5bVar = (q5b) this.L0.getValue();
        q5bVar.getClass();
        int iT = hr1.t(iK);
        if (iT != 0) {
            if (iT == 1) {
                hge hgeVar = new hge(l8a.L0);
                hge hgeVar2 = new hge(l8a.M0);
                lg7 lg7VarC = hwf.c();
                lg7VarC.add(new kc3(j8a.B, new hge(l8a.K0), 1, false));
                lg7VarC.add(q5bVar.b());
                xebVar2 = new xeb(hgeVar, hgeVar2, hwf.a(lg7VarC), null);
            } else if (iT == 2) {
                hge hgeVar3 = new hge(l8a.J0);
                hge hgeVar4 = new hge(l8a.I0);
                lg7 lg7VarC2 = hwf.c();
                lg7VarC2.add(new kc3(j8a.r, new hge(l8a.h0), 1, false));
                lg7VarC2.add(new kc3(j8a.A, new hge(l8a.H0), 1, false));
                lg7VarC2.add(q5bVar.b());
                xebVar2 = new xeb(hgeVar3, hgeVar4, hwf.a(lg7VarC2), null);
            } else {
                if (iT != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                xebVar = q5bVar.c();
            }
            xebVar = xebVar2;
        } else {
            jge jgeVar = new jge(l8a.N0, cs.g0(new Object[]{charSequence}));
            lg7 lg7VarC3 = hwf.c();
            lg7VarC3.add(new kc3(j8a.r, new hge(l8a.h0), 1, false));
            lg7VarC3.add(new kc3(j8a.B, new hge(l8a.K0), 1, false));
            lg7VarC3.add(q5bVar.b());
            xebVar = new xeb(jgeVar, null, hwf.a(lg7VarC3), null);
        }
        taf.o(this.E0, xebVar);
    }

    public final void C(boolean z) {
        taf.o(this.E0, new web(new hge(z ? l8a.m0 : l8a.p0), new g91(this, z, 2)));
    }

    public final void D() {
        this.U0.set(null);
        taf.o(this.E0, new bfb(new hge(l8a.X), Integer.valueOf(phc.J)));
    }

    @Override // defpackage.taf
    public final void p() {
        this.T0.d();
        pab pabVar = this.w0;
        pabVar.a.f(pabVar);
        k77[] k77VarArr = X0;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.G0;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
        k77 k77Var2 = k77VarArr[1];
        e3 e3Var2 = this.H0;
        g37 g37Var2 = (g37) e3Var2.T0(this, k77Var2);
        if (g37Var2 != null) {
            g37Var2.cancel(null);
        }
        e3Var2.o1(this, k77VarArr[1], null);
    }

    public final void q() {
        Long lI = this.T0.i();
        if (lI != null) {
            taf.o(this.E0, new web(new hge(l8a.A0), new yo3(this, lI.longValue(), 1)));
        }
    }

    public final String r() {
        String strH = this.T0.h();
        if (strH == null) {
            return "";
        }
        if (hhd.y()) {
            taf.o(this.E0, new bfb(new hge(l8a.q1), Integer.valueOf(phc.v)));
        }
        return strH;
    }

    public final void s() {
        Long lI;
        if (this.W0 || (lI = this.T0.i()) == null) {
            return;
        }
        long jLongValue = lI.longValue();
        this.W0 = true;
        xs7.D(this.a, ((n3a) u()).b().plus(sk9.a), ru3.c, new rfb(this, jLongValue, null));
    }

    public final bv2 t() {
        return (bv2) this.c.getValue();
    }

    public final pae u() {
        return (pae) this.Y.getValue();
    }

    public final void v(String str) {
        qod qodVarD = xs7.D(this.a, ((n3a) u()).b(), ru3.b, new sfb(this, str, null));
        this.J0.o1(this, X0[3], qodVarD);
    }

    public final void w(boolean z) {
        l7c l7cVar = new l7c();
        h5b h5bVar = this.T0;
        r6b r6bVarL = h5bVar.l();
        if (r6bVarL == null) {
            return;
        }
        l7cVar.a = r6bVarL;
        k7c k7cVar = new k7c();
        k7cVar.a = h5bVar.m();
        qod qodVarN = taf.n(this, null, ru3.b, new yfb(l7cVar, k7cVar, this, z, null), 1);
        this.I0.o1(this, X0[2], qodVarN);
    }

    public final void x(int i, String str, sf7 sf7Var) {
        String str2;
        h5b h5bVar = this.T0;
        char c = 4;
        char c2 = h5bVar.p() ? (char) 4 : h5bVar instanceof jp0 ? (char) 2 : h5bVar.r() ? (char) 1 : (char) 3;
        long jM = h5bVar.m();
        d4b d4bVar = this.D0;
        d4bVar.getClass();
        int iT = hr1.t(bm3.u(str) ? 3 : bm3.v(str) ? 2 : 1);
        if (iT != 0) {
            if (iT == 1) {
                c = 3;
            } else {
                if (iT != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                c = 2;
            }
        } else if (sf7Var != sf7.X) {
            c = 1;
        }
        int i2 = 1;
        if (c != 1) {
            i2 = 2;
            if (c != 2) {
                i2 = 3;
                if (c != 3) {
                    i2 = 4;
                    if (c != 4) {
                        throw null;
                    }
                }
            }
        }
        wia wiaVar = new wia("element_type", Integer.valueOf(i2));
        wia wiaVar2 = new wia("source_id", Long.valueOf(jM));
        int i3 = 1;
        if (c2 != 1) {
            i3 = 2;
            if (c2 != 2) {
                i3 = 3;
                if (c2 != 3) {
                    i3 = 4;
                    if (c2 != 4) {
                        throw null;
                    }
                }
            }
        }
        Map mapT = ju7.T(wiaVar, wiaVar2, new wia("source_type", Integer.valueOf(i3)));
        a07 a07Var = new a07();
        a07Var.a = System.currentTimeMillis();
        a07Var.c = "CHAT_PROFILE_CLICKABLE_ELEMENT_ACTIONS";
        if (i == 1) {
            str2 = "clicked_clickable_element";
        } else if (i == 2) {
            str2 = "clicked_open_context_menu";
        } else if (i == 3) {
            str2 = "clicked_copy";
        } else {
            if (i != 4) {
                throw null;
            }
            str2 = "clicked_in_context_menu";
        }
        a07Var.o = str2;
        f03 f03Var = (f03) d4bVar.c;
        a07Var.b = ((lqc) f03Var).s();
        a07Var.c(mapT);
        a07Var.X = ((i03) f03Var).D();
        ((bd) d4bVar.b).j(a07Var.d());
    }

    public final void y() {
        if (!((qna) this.x0.getValue()).b(qna.l)) {
            taf.o(this.E0, ueb.a);
        } else {
            xs7.E(this.a, ((n3a) u()).b(), null, new bgb(this, null), 2);
        }
    }

    public final void z() {
        this.U0.set(null);
        taf.o(this.E0, new bfb(new hge(l8a.X), Integer.valueOf(phc.J)));
    }
}
