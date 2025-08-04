package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ym3 extends h5b {
    public final boolean f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public a53 m;
    public final sp2 n;
    public final t97 o;
    public final t97 p;
    public final qg4 q;
    public final t97 r;
    public final grd s;

    public ym3(long j, ou3 ou3Var, boolean z) {
        super(j);
        this.f = z;
        i6b i6bVar = i6b.a;
        t97 t97VarE = i6bVar.e();
        this.g = t97VarE;
        this.h = i6bVar.c();
        r7e r7eVarD = i6bVar.getAccessor().d(s2b.class);
        this.i = r7eVarD;
        this.j = i6bVar.getAccessor().d(xf3.class);
        this.k = i6bVar.getAccessor().d(ch3.class);
        this.l = i6bVar.getAccessor().d(mn3.class);
        t97 t97VarF = i6bVar.f();
        this.n = new sp2();
        this.o = ez3.O(3, new xd3(5));
        this.p = ez3.O(3, new xd3(6));
        qg4 qg4VarA = ((o5b) i6bVar.getAccessor().c(o5b.class)).a(j);
        this.q = qg4VarA;
        this.r = i6bVar.getAccessor().d(r59.class);
        grd grdVarA = hrd.a(hw4.a);
        this.s = grdVarA;
        a53 a53Var = new a53(j);
        this.m = a53Var;
        ez3.N(new ck5(a53Var.i, new um3(this, null), 5), ou3Var);
        ez3.N(ez3.J(new ck5(ez3.s(new ik5(ez3.H(((ap3) t97VarE.getValue()).c(j), new wm3(this, j, null)), 2), new t0c(((q2b) ((s2b) r7eVarD.getValue()).a.getValue()).d().c(j)), new t0c(grdVarA), new vm3(this, (Continuation) null)), new hp0(2, this, ym3.class, "emitState", "emitState(Lone/me/profile/viewmodel/logic/Profile$State;)V", 4, 12), 5), ((n3a) ((pae) t97VarF.getValue())).a()), ou3Var);
        ez3.N(ez3.J(new ck5(new s0c(qg4VarA.d), new hp0(2, this, ym3.class, "handleProfileEvent", "handleProfileEvent(Lone/me/profile/viewmodel/logic/DialogProfileEvent;)V", 4, 13), 5), ((n3a) ((pae) t97VarF.getValue())).a()), ou3Var);
    }

    @Override // defpackage.h5b
    public final void D(Continuation continuation) {
        ((mn3) this.l.getValue()).a(this.a);
    }

    public final wia E(tf3 tf3Var) {
        List listA;
        o62 o62Var;
        udd.q(ym3.class.getName(), "buildAppBarAndItems " + tf3Var);
        l5b l5bVar = new l5b(tf3Var.n(), tf3Var.c(), tf3Var.r(), tf3Var.p(fj0.b), tf3Var.d(), tf3Var.m(), new lge(((q2b) ((s2b) this.i.getValue()).a.getValue()).b(tf3Var)), new lge(ehe.c(tf3Var.j())), tf3Var.s() || tf3Var.k() != 0, tf3Var.u());
        ntc ntcVar = (ntc) this.c.getValue();
        t97 t97Var = this.h;
        aw2 aw2Var = (aw2) ((bv2) t97Var.getValue());
        long j = this.a;
        i22 i22VarQ = aw2Var.q(j);
        ntcVar.getClass();
        lg7 lg7VarC = hwf.c();
        ntcVar.b(lg7VarC, tf3Var, i22VarQ);
        w6a w6aVarA = ntcVar.a();
        CharSequence charSequenceL = tf3Var.l(ntcVar.a());
        w6aVarA.getClass();
        CharSequence charSequenceA = w6aVarA.a(charSequenceL, false, false, true, null, true);
        if (charSequenceA != null && charSequenceA.length() != 0) {
            lg7VarC.add(new hcb(charSequenceA, new hge(tf3Var.t() ? l8a.E : l8a.F)));
        }
        long jO = tf3Var.o();
        wbb wbbVar = null;
        if (jO > 0) {
            loa loaVar = (loa) ntcVar.b.getValue();
            String strValueOf = String.valueOf(jO);
            t97 t97Var2 = ntcVar.c;
            String strA = che.a(loaVar, strValueOf, ((i03) ((f03) t97Var2.getValue())).g.getString("app.location.country.code", null), ((lqc) ((f03) t97Var2.getValue())).q());
            if (strA != null && strA.length() > 1) {
                lg7VarC.add(new lcb(strA));
            }
        }
        lg7VarC.add(new zbb());
        lg7 lg7VarA = hwf.a(lg7VarC);
        gu0 gu0Var = (gu0) this.b.getValue();
        i22 i22VarQ2 = ((aw2) ((bv2) t97Var.getValue())).q(j);
        gu0Var.getClass();
        if (tf3Var.s()) {
            listA = p23.B(new c1a(j8a.o1, Integer.valueOf(l8a.L), (Integer) null, Integer.valueOf(phc.g1), (Integer) null, 52), gu0.c());
        } else {
            lg7 lg7VarC2 = hwf.c();
            if (!this.f) {
                lg7VarC2.add(gu0.d());
            }
            if (!tf3Var.t() && !tf3Var.w() && tf3Var.k() == 0) {
                lg7VarC2.add(new c1a(j8a.l, Integer.valueOf(l8a.k), (Integer) null, Integer.valueOf(phc.c0), (Integer) null, 52));
                lg7VarC2.add(new c1a(j8a.p1, Integer.valueOf(l8a.M), (Integer) null, Integer.valueOf(phc.m2), (Integer) null, 52));
            }
            if (((i22VarQ2 == null || (o62Var = i22VarQ2.b) == null) ? null : o62Var.c) != m62.o && i22VarQ2 != null) {
                lg7VarC2.add(i22VarQ2.S((f03) gu0Var.a.getValue()) ? gu0.a() : gu0.b());
            }
            listA = hwf.a(lg7VarC2);
        }
        l6b l6bVar = (l6b) this.o.getValue();
        l6bVar.getClass();
        lg7 lg7VarC3 = hwf.c();
        lg7VarC3.add((c1a) l6bVar.a.getValue());
        lg7VarC3.add((c1a) l6bVar.b.getValue());
        if (!tf3Var.s()) {
            lg7VarC3.add((c1a) l6bVar.e.getValue());
        }
        lg7VarC3.add((c1a) l6bVar.f.getValue());
        lg7 lg7VarA2 = hwf.a(lg7VarC3);
        if (!tf3Var.c() && !tf3Var.s() && tf3Var.k() == 0) {
            wbbVar = new wbb(l8a.h);
        }
        lg7 lg7VarC4 = hwf.c();
        if ((!listA.isEmpty()) || (!lg7VarA2.isEmpty())) {
            lg7VarC4.add(new vbb(listA, lg7VarA2, true));
        }
        if (wbbVar != null) {
            lg7VarC4.add(wbbVar);
        }
        lg7VarC4.addAll(lg7VarA);
        return new wia(l5bVar, hwf.a(lg7VarC4));
    }

    public final tf3 F() {
        return (tf3) ((ap3) this.g.getValue()).c(this.a).a.getValue();
    }

    @Override // defpackage.h5b
    public final void a(Continuation continuation) {
        ((ch3) this.k.getValue()).a(this.a);
    }

    @Override // defpackage.h5b
    public final void d() {
        qg4 qg4Var = this.q;
        qg4Var.b.f(qg4Var);
        a53 a53Var = this.m;
        if (a53Var != null) {
            r43 r43Var = (r43) a53Var.e.getValue();
            r43Var.a.f(r43Var);
            k77[] k77VarArr = a53.m;
            k77 k77Var = k77VarArr[0];
            e3 e3Var = a53Var.l;
            g37 g37Var = (g37) e3Var.T0(a53Var, k77Var);
            if (g37Var != null) {
                g37Var.cancel(null);
            }
            e3Var.o1(a53Var, k77VarArr[0], null);
        }
        this.m = null;
    }

    @Override // defpackage.h5b
    public final t81 e() {
        return new rdb(this.a, r6b.X);
    }

    @Override // defpackage.h5b
    public final String h() {
        tf3 tf3VarF = F();
        if (tf3VarF != null) {
            return tf3VarF.g();
        }
        return null;
    }

    @Override // defpackage.h5b
    public final Long i() {
        i22 i22VarQ = ((aw2) ((bv2) this.h.getValue())).q(this.a);
        if (i22VarQ != null) {
            return Long.valueOf(i22VarQ.a);
        }
        return null;
    }

    @Override // defpackage.h5b
    public final Long j() {
        i22 i22VarQ = ((aw2) ((bv2) this.h.getValue())).q(this.a);
        if (i22VarQ != null) {
            return Long.valueOf(i22VarQ.b.a);
        }
        return null;
    }

    @Override // defpackage.h5b
    public final int k() {
        return 2;
    }

    @Override // defpackage.h5b
    public final r6b l() {
        return r6b.X;
    }

    @Override // defpackage.h5b
    public final Object n(Continuation continuation) {
        return ((aw2) ((bv2) this.h.getValue())).u(this.a, continuation);
    }

    @Override // defpackage.h5b
    public final String o() {
        tf3 tf3VarF = F();
        if (tf3VarF != null) {
            return Long.valueOf(tf3VarF.o()).toString();
        }
        return null;
    }

    @Override // defpackage.h5b
    public final boolean r() {
        return true;
    }

    @Override // defpackage.h5b
    public final void s() {
        a53 a53Var = this.m;
        if (a53Var != null) {
            qod qodVarE = xs7.E(a53Var.k, null, ru3.b, new y43(a53Var, null), 1);
            a53Var.l.o1(a53Var, a53.m[0], qodVarE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.h5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.xm3
            if (r0 == 0) goto L13
            r0 = r5
            xm3 r0 = (defpackage.xm3) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            xm3 r0 = new xm3
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r5)
            goto L46
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.wx3.H(r5)
            t97 r5 = r4.j
            java.lang.Object r5 = r5.getValue()
            xf3 r5 = (defpackage.xf3) r5
            r0.Y = r3
            long r2 = r4.a
            r5.a(r2)
            jue r4 = defpackage.jue.a
            if (r4 != r1) goto L46
            return r1
        L46:
            bfb r4 = new bfb
            int r5 = defpackage.phc.m
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r5)
            int r5 = defpackage.l8a.D0
            hge r1 = new hge
            r1.<init>(r5)
            r4.<init>(r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym3.t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.h5b
    public final boolean w() {
        a53 a53Var = this.m;
        if (a53Var == null) {
            return false;
        }
        i53 i53Var = (i53) a53Var.h.getValue();
        d53 d53Var = i53Var instanceof d53 ? (d53) i53Var : null;
        return d53Var != null && d53Var.b;
    }

    @Override // defpackage.h5b
    public final a34 x() {
        y76 y76Var = r6b.b;
        kdb.c.getClass();
        return new a34(":profile/avatars?id=" + this.a + "&type=contact");
    }

    @Override // defpackage.h5b
    public final cfb y() {
        l5b l5bVar;
        CharSequence charSequence;
        g5b g5bVar = (g5b) this.e.a.getValue();
        if (g5bVar == null || (l5bVar = g5bVar.a) == null || (charSequence = l5bVar.e) == null) {
            return null;
        }
        return ((q5b) this.p.getValue()).a(2, charSequence, false);
    }
}
