package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class n72 extends bs4 {
    public static final /* synthetic */ k77[] E = {new hc9(n72.class, "leaveChatJob", "getLeaveChatJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, n72.class, "deleteChatJob", "getDeleteChatJob()Lkotlinx/coroutines/Job;")};
    public final p87 A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final long n;
    public final AtomicBoolean o;
    public volatile boolean p;
    public final t97 q;
    public final t97 r;
    public final t97 s;
    public final t97 t;
    public final t97 u;
    public final t97 v;
    public final t97 w;
    public final t97 x;
    public final e3 y;
    public final e3 z;

    public n72(long j, ou3 ou3Var) {
        super(ou3Var);
        this.n = j;
        this.o = new AtomicBoolean(false);
        z7b z7bVar = z7b.a;
        this.q = z7bVar.b();
        t97 t97VarC = z7bVar.c();
        this.r = t97VarC;
        this.s = z7bVar.d();
        this.t = z7bVar.getAccessor().d(y8c.class);
        this.u = z7bVar.getAccessor().d(luf.class);
        this.v = z7bVar.getAccessor().d(xy1.class);
        this.w = z7bVar.getAccessor().d(vy1.class);
        this.x = z7bVar.getAccessor().d(x8c.class);
        this.y = hwf.t();
        this.z = hwf.t();
        this.A = new p87(p23.B(new cb7(), new ew4()));
        i22 i22VarP = p();
        this.B = i22VarP != null && i22VarP.G();
        i22 i22VarP2 = p();
        this.C = i22VarP2 != null && i22VarP2.a0();
        i22 i22VarP3 = p();
        this.D = i22VarP3 != null && i22VarP3.r();
        ez3.N(ez3.J(new ck5(new bc(new djc(new k72(new ik5(((aw2) ((bv2) t97VarC.getValue())).m(j), 2), null, this)), 9, this), new z62(this, null), 5), ((n3a) q()).a()), ou3Var);
    }

    public static final void n(n72 n72Var) {
        qod qodVarD = xs7.D(n72Var.a, ((n3a) n72Var.q()).b(), ru3.b, new c72(n72Var, null));
        n72Var.z.o1(n72Var, E[1], qodVarD);
    }

    public static final rr4 o(n72 n72Var, i22 i22Var) {
        n72Var.getClass();
        String strF = i22Var.f(fj0.c, ej0.a);
        long j = i22Var.b.a;
        i22Var.i0();
        return new rr4(strF, j, i22Var.B0, i22Var.p(), null, i22Var.j(), i22Var.b.r0);
    }

    @Override // defpackage.bs4
    public final void a(int i) {
        xs7.E(this.a, ((n3a) q()).a(), null, new a72(i, this, null), 2);
    }

    @Override // defpackage.bs4
    public final void b() {
        k77[] k77VarArr = E;
        k77 k77Var = k77VarArr[1];
        e3 e3Var = this.z;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[1], null);
        k77 k77Var2 = k77VarArr[0];
        e3 e3Var2 = this.y;
        g37 g37Var2 = (g37) e3Var2.T0(this, k77Var2);
        if (g37Var2 != null) {
            g37Var2.cancel(null);
        }
        e3Var2.o1(this, k77VarArr[0], null);
    }

    @Override // defpackage.bs4
    public final boolean d() {
        return this.p;
    }

    @Override // defpackage.bs4
    public final long e() {
        return this.n;
    }

    @Override // defpackage.bs4
    public final void g(int i) {
        xs7.E(this.a, ((n3a) q()).a(), null, new e72(i, this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bs4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r7, android.graphics.RectF r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.f72
            if (r0 == 0) goto L13
            r0 = r9
            f72 r0 = (defpackage.f72) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            f72 r0 = new f72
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
            i22 r9 = r6.p()
            if (r9 != 0) goto L3d
            return r3
        L3d:
            d10 r8 = defpackage.iu7.i(r8)
            java.util.concurrent.atomic.AtomicLong r2 = r6.m
            t97 r6 = r6.w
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n72.h(java.lang.String, android.graphics.RectF, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.bs4
    public final jue i() {
        x7b x7bVarA;
        i22 i22VarP = p();
        jue jueVar = jue.a;
        if (i22VarP == null) {
            return jueVar;
        }
        grd grdVar = this.b;
        x7b x7bVar = (x7b) grdVar.getValue();
        if (x7bVar != null) {
            x7bVarA = x7b.a(x7bVar, i22VarP.b.b(fj0.c, ej0.a), false, 126);
        } else {
            x7bVarA = null;
        }
        grdVar.setValue(x7bVarA);
        return jueVar;
    }

    @Override // defpackage.bs4
    public final void j() {
        xs7.E(this.a, ((n3a) q()).b(), null, new g72(this, null), 2);
    }

    @Override // defpackage.bs4
    public final void k() {
        xs7.E(this.a, ((n3a) q()).a(), null, new h72(this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bs4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.l72
            if (r0 == 0) goto L13
            r0 = r11
            l72 r0 = (defpackage.l72) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            l72 r0 = new l72
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            defpackage.wx3.H(r11)
            goto La3
        L28:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L30:
            defpackage.wx3.H(r11)
            grd r11 = r10.j
            java.lang.Object r2 = r11.getValue()
            rr4 r2 = (defpackage.rr4) r2
            if (r2 != 0) goto L40
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        L40:
            i22 r4 = r10.p()
            if (r4 != 0) goto L49
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        L49:
            java.lang.Object r5 = r11.getValue()
            rr4 r5 = (defpackage.rr4) r5
            r6 = 0
            if (r5 == 0) goto L55
            java.lang.String r5 = r5.d
            goto L56
        L55:
            r5 = r6
        L56:
            if (r5 != 0) goto L5a
            java.lang.String r5 = ""
        L5a:
            p87 r7 = r10.A
            r8 = 3
            r33 r5 = r7.a(r8, r5)
            if (r5 != 0) goto L65
            r7 = r3
            goto L66
        L65:
            r7 = 0
        L66:
            java.lang.Object r8 = r11.getValue()
            rr4 r8 = (defpackage.rr4) r8
            if (r8 == 0) goto L75
            r9 = 111(0x6f, float:1.56E-43)
            rr4 r5 = defpackage.rr4.c(r8, r6, r5, r6, r9)
            goto L76
        L75:
            r5 = r6
        L76:
            r11.setValue(r5)
            ur4 r11 = r10.f()
            java.util.List r11 = r11.a(r10)
            grd r5 = r10.c
            r5.setValue(r11)
            if (r7 != 0) goto L8b
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        L8b:
            pae r11 = r10.q()
            n3a r11 = (defpackage.n3a) r11
            ju3 r11 = r11.b()
            m72 r5 = new m72
            r5.<init>(r2, r10, r4, r6)
            r0.Y = r3
            java.lang.Object r10 = defpackage.xs7.U(r11, r5, r0)
            if (r10 != r1) goto La3
            return r1
        La3:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n72.l(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.bs4
    public final void m(int i, String str) {
        rr4 rr4Var;
        grd grdVar = this.j;
        if (i == 131072) {
            rr4 rr4Var2 = (rr4) grdVar.getValue();
            if (rr4Var2 == null) {
                return;
            }
            grdVar.m(null, rr4.c(rr4Var2, str, null, null, 103));
            return;
        }
        if (i != 4 || (rr4Var = (rr4) grdVar.getValue()) == null) {
            return;
        }
        grdVar.m(null, rr4.c(rr4Var, null, null, str, 95));
    }

    public final i22 p() {
        return (i22) ((aw2) ((bv2) this.r.getValue())).m(this.n).a.getValue();
    }

    public final pae q() {
        return (pae) this.s.getValue();
    }
}
