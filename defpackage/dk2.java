package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dk2 extends h5b {
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final String k;
    public final t97 l;
    public final r7e m;
    public final r7e n;
    public final t97 o;
    public final t97 p;
    public final t97 q;
    public final t97 r;
    public final t97 s;
    public final AtomicLong t;

    public dk2(long j, ou3 ou3Var) {
        super(j);
        i6b i6bVar = i6b.a;
        t97 t97VarC = i6bVar.c();
        this.f = t97VarC;
        this.g = i6bVar.e();
        t97 t97VarF = i6bVar.f();
        this.h = t97VarF;
        this.i = i6bVar.g();
        this.j = i6bVar.d();
        this.k = dk2.class.getName();
        this.l = i6bVar.getAccessor().d(gg7.class);
        this.m = new r7e(new p22(24));
        this.n = new r7e(new p22(25));
        this.o = i6bVar.getAccessor().d(vy1.class);
        this.p = i6bVar.b();
        this.q = ez3.O(3, new p22(26));
        this.r = ez3.O(3, new p22(27));
        this.s = i6bVar.getAccessor().d(l47.class);
        this.t = new AtomicLong();
        ez3.N(ez3.J(new ck5(new ik5(new bc(new djc(new ck2(new ik5(((aw2) ((bv2) t97VarC.getValue())).m(j), 2), null, ou3Var, this)), 11, this), 2), new hp0(2, this, dk2.class, "emitState", "emitState(Lone/me/profile/viewmodel/logic/Profile$State;)V", 4, 7), 5), ((n3a) ((pae) t97VarF.getValue())).a()), ou3Var);
    }

    @Override // defpackage.h5b
    public final cfb A(long j) {
        String strD;
        tf3 tf3Var = (tf3) ((ap3) this.g.getValue()).c(j).a.getValue();
        if (tf3Var == null || (strD = tf3Var.d()) == null) {
            return null;
        }
        q5b q5bVar = (q5b) this.r.getValue();
        int iK = k();
        q5bVar.getClass();
        int iT = hr1.t(iK);
        if (iT == 0) {
            return new xeb(new jge(l8a.j2, cs.g0(new Object[]{strD})), null, p23.B(new kc3(j8a.A0, new hge(l8a.d2), 1, false), new kc3(j8a.C0, new hge(l8a.f2), 1, false), new kc3(j8a.B0, new hge(l8a.e2), 2, false)), jjd.j(new wia("profile:participant_id_for_action", Long.valueOf(j))));
        }
        if (iT == 1 || iT == 2 || iT == 3) {
            return q5bVar.c();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.h5b
    public final void D(Continuation continuation) {
    }

    public final i22 E() {
        return (i22) ((aw2) ((bv2) this.f.getValue())).m(this.a).a.getValue();
    }

    @Override // defpackage.h5b
    public final void a(Continuation continuation) {
    }

    @Override // defpackage.h5b
    public final boolean b() {
        i22 i22VarE = E();
        if (i22VarE != null) {
            return i22VarE.a();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.h5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r7, android.graphics.RectF r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.wj2
            if (r0 == 0) goto L13
            r0 = r9
            wj2 r0 = (defpackage.wj2) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            wj2 r0 = new wj2
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            jue r3 = defpackage.jue.a
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            java.util.concurrent.atomic.AtomicLong r6 = r0.o
            defpackage.wx3.H(r9)
            goto L59
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            defpackage.wx3.H(r9)
            i22 r9 = r6.E()
            if (r9 != 0) goto L3d
            return r3
        L3d:
            d10 r8 = defpackage.iu7.i(r8)
            java.util.concurrent.atomic.AtomicLong r2 = r6.t
            t97 r6 = r6.o
            java.lang.Object r6 = r6.getValue()
            vy1 r6 = (defpackage.vy1) r6
            r0.o = r2
            r0.Z = r4
            long r4 = r9.a
            java.lang.Long r9 = r6.a(r4, r7, r8)
            if (r9 != r1) goto L58
            return r1
        L58:
            r6 = r2
        L59:
            java.lang.Number r9 = (java.lang.Number) r9
            long r7 = r9.longValue()
            r6.set(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk2.c(java.lang.String, android.graphics.RectF, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.h5b
    public final void d() {
    }

    @Override // defpackage.h5b
    public final t81 e() {
        return new rdb(this.a, r6b.c);
    }

    @Override // defpackage.h5b
    public final long g() {
        return this.t.get();
    }

    @Override // defpackage.h5b
    public final String h() {
        o62 o62Var;
        i22 i22VarE = E();
        if (i22VarE == null || (o62Var = i22VarE.b) == null) {
            return null;
        }
        return o62Var.I;
    }

    @Override // defpackage.h5b
    public final Long i() {
        return Long.valueOf(this.a);
    }

    @Override // defpackage.h5b
    public final Long j() {
        i22 i22VarE = E();
        if (i22VarE != null) {
            return Long.valueOf(i22VarE.b.a);
        }
        return null;
    }

    @Override // defpackage.h5b
    public final int k() {
        i22 i22VarE = E();
        return (i22VarE == null || !i22VarE.G()) ? 1 : 3;
    }

    @Override // defpackage.h5b
    public final r6b l() {
        return r6b.c;
    }

    @Override // defpackage.h5b
    public final long m() {
        return this.a;
    }

    @Override // defpackage.h5b
    public final Object n(Continuation continuation) {
        return E();
    }

    @Override // defpackage.h5b
    public final boolean p() {
        i22 i22VarE = E();
        return i22VarE != null && i22VarE.G();
    }

    @Override // defpackage.h5b
    public final boolean q() {
        i22 i22VarE = E();
        return i22VarE != null && i22VarE.a0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.h5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.xj2
            if (r0 == 0) goto L13
            r0 = r7
            xj2 r0 = (defpackage.xj2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            xj2 r0 = new xj2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            defpackage.wx3.H(r7)
            goto L69
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            defpackage.wx3.H(r7)
            goto L65
        L37:
            defpackage.wx3.H(r7)
            i22 r7 = r6.E()
            if (r7 == 0) goto L66
            boolean r7 = r7.P()
            if (r7 != r4) goto L66
            i22 r7 = r6.E()
            if (r7 == 0) goto L53
            o62 r7 = r7.b
            if (r7 == 0) goto L53
            java.lang.String r7 = r7.I
            goto L54
        L53:
            r7 = r5
        L54:
            t97 r6 = r6.s
            java.lang.Object r6 = r6.getValue()
            l47 r6 = (defpackage.l47) r6
            r0.Y = r4
            java.lang.Object r6 = r6.a(r7, r0)
            if (r6 != r1) goto L65
            return r1
        L65:
            return r5
        L66:
            r0.Y = r3
            r7 = r5
        L69:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk2.t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.h5b
    public final jue u() {
        i22 i22VarE = E();
        g5b g5bVar = (g5b) this.e.a.getValue();
        jue jueVar = jue.a;
        if (i22VarE == null || g5bVar == null) {
            return jueVar;
        }
        List listG = i22VarE.g();
        String strF = i22VarE.f(fj0.b, ej0.a);
        l5b l5bVar = g5bVar.a;
        f(g5b.a(g5bVar, new l5b(l5bVar.a, l5bVar.b, listG, strF, l5bVar.e, l5bVar.f, l5bVar.g, l5bVar.h, l5bVar.i, l5bVar.j), null, 6));
        return jueVar;
    }

    @Override // defpackage.h5b
    public final Object v(long j, boolean z, Continuation continuation) throws Throwable {
        Object objU = xs7.U(((n3a) ((pae) this.h.getValue())).b(), new yj2(this, j, z, null), continuation);
        return objU == pu3.a ? objU : jue.a;
    }

    @Override // defpackage.h5b
    public final a34 x() {
        y76 y76Var = r6b.b;
        kdb.c.getClass();
        return new a34(":profile/avatars?id=" + this.a + "&type=local_chat");
    }

    @Override // defpackage.h5b
    public final cfb y() {
        l5b l5bVar;
        CharSequence charSequence;
        g5b g5bVar = (g5b) this.e.a.getValue();
        if (g5bVar == null || (l5bVar = g5bVar.a) == null || (charSequence = l5bVar.e) == null) {
            return null;
        }
        int iK = k();
        i22 i22VarE = E();
        t97 t97Var = this.r;
        if (i22VarE == null || !i22VarE.b()) {
            q5b q5bVar = (q5b) t97Var.getValue();
            i22 i22VarE2 = E();
            return q5bVar.a(iK, charSequence, i22VarE2 != null && i22VarE2.Y());
        }
        q5b q5bVar2 = (q5b) t97Var.getValue();
        q5bVar2.getClass();
        int iT = hr1.t(iK);
        if (iT == 0) {
            jge jgeVar = new jge(l8a.n1, cs.g0(new Object[]{charSequence}));
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(new kc3(j8a.Q, new hge(l8a.k1), 1, false));
            lg7VarC.add(new kc3(j8a.y, new hge(l8a.l1), 3, false));
            return new xeb(jgeVar, null, hwf.a(lg7VarC), null);
        }
        if (iT == 1) {
            return q5bVar2.c();
        }
        if (iT != 2) {
            if (iT == 3) {
                return q5bVar2.c();
            }
            throw new NoWhenBranchMatchedException();
        }
        jge jgeVar2 = new jge(l8a.j1, cs.g0(new Object[]{charSequence}));
        hge hgeVar = new hge(l8a.i1);
        lg7 lg7VarC2 = hwf.c();
        lg7VarC2.add(new kc3(j8a.Q, new hge(l8a.k1), 1, false));
        lg7VarC2.add(new kc3(j8a.y, new hge(l8a.l1), 3, false));
        return new xeb(jgeVar2, hgeVar, hwf.a(lg7VarC2), null);
    }

    @Override // defpackage.h5b
    public final cfb z(int i, long j) {
        i22 i22VarE = E();
        if (i22VarE == null || !i22VarE.Y() || j == ((lqc) ((f03) this.j.getValue())).s()) {
            return null;
        }
        l6b l6bVar = (l6b) this.q.getValue();
        l6bVar.getClass();
        lg7 lg7VarC = hwf.c();
        lg7VarC.add((pq3) l6bVar.k.getValue());
        return new zeb(j, hwf.a(lg7VarC), i);
    }
}
