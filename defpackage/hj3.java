package defpackage;

import android.graphics.RectF;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hj3 extends bs4 {
    public final r7e A;
    public final AtomicBoolean B;
    public final p87 C;
    public final p87 D;
    public final long n;
    public final t97 o;
    public final t97 p;
    public final t97 q;
    public final t97 r;
    public final t97 s;
    public final t97 t;
    public final t97 u;
    public final t97 v;
    public final t97 w;
    public final t97 x;
    public final ijb y;
    public final t97 z;

    public hj3(long j, ou3 ou3Var) {
        super(ou3Var);
        this.n = j;
        z7b z7bVar = z7b.a;
        r7e r7eVarD = z7bVar.getAccessor().d(ap3.class);
        this.o = r7eVarD;
        this.p = z7bVar.c();
        this.q = z7bVar.getAccessor().d(f03.class);
        this.r = z7bVar.getAccessor().d(qpc.class);
        this.s = z7bVar.d();
        this.t = z7bVar.getAccessor().d(zy9.class);
        this.u = z7bVar.getAccessor().d(so1.class);
        this.v = z7bVar.getAccessor().d(dn3.class);
        this.w = z7bVar.getAccessor().d(cn3.class);
        this.x = z7bVar.getAccessor().d(xf3.class);
        this.y = new ijb(z7bVar.getAccessor().d(d8a.class));
        this.z = z7bVar.b();
        this.A = new r7e(new xd3(3));
        this.B = new AtomicBoolean(false);
        this.C = new p87(p23.B(new cb7(), new yc(), new fk9()));
        this.D = new p87(o23.j0(p23.B(new cb7(), new yc(), new fk9()), new ew4()));
        ez3.N(ez3.J(new ck5(new bc(new djc(new bj3(new ik5(((ap3) r7eVarD.getValue()).c(j), 2), null, this)), 15, this), new pi3(this, null), 5), ((n3a) q()).b()), ou3Var);
    }

    public static final Object n(hj3 hj3Var, Continuation continuation) {
        Object objA;
        boolean z = hj3Var.B.get();
        jue jueVar = jue.a;
        pu3 pu3Var = pu3.a;
        hcd hcdVar = hj3Var.d;
        if (z) {
            hj3Var.c().getClass();
            objA = hcdVar.a(new d9b(new hge(i8a.c0), new hge(i8a.b0), p23.B(new kc3(f8a.f0, new hge(i8a.a0), 1, false), new kc3(f8a.g0, new hge(i8a.Z), 2, false))), continuation);
            if (objA != pu3Var) {
                return jueVar;
            }
        } else {
            tf3 tf3Var = (tf3) ((ap3) hj3Var.o.getValue()).c(hj3Var.n).a.getValue();
            String strD = tf3Var != null ? tf3Var.d() : null;
            if (strD == null) {
                strD = "";
            }
            hj3Var.c().getClass();
            jge jgeVar = new jge(i8a.H0, cs.g0(new Object[]{strD}));
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(new kc3(f8a.f, new hge(i8a.G0), 1, false));
            lg7VarC.add(new kc3(f8a.e, new hge(i8a.E0), 2, false));
            objA = hcdVar.a(new d9b(jgeVar, null, hwf.a(lg7VarC)), continuation);
            if (objA != pu3Var) {
                return jueVar;
            }
        }
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.sr4 o(defpackage.hj3 r20, defpackage.tf3 r21) {
        /*
            r0 = r20
            r1 = r21
            java.lang.String r2 = "6M"
            t97 r3 = r0.q
            java.lang.Object r3 = r3.getValue()
            f03 r3 = (defpackage.f03) r3
            lqc r3 = (defpackage.lqc) r3
            java.lang.String r3 = r3.p()
            fj0 r4 = defpackage.fj0.c
            java.lang.String r6 = r1.q(r3, r4)
            long r7 = r21.n()
            java.lang.CharSequence r10 = r21.m()
            java.lang.String r9 = r21.e()
            java.lang.String r12 = r21.f()
            oi3 r3 = r1.a
            ni3 r4 = r3.c
            java.lang.String r14 = r4.o
            java.lang.String r4 = r4.p
            if (r4 == 0) goto L52
            int r4 = r4.length()
            if (r4 != 0) goto L3b
            goto L52
        L3b:
            ni3 r3 = r3.c
            java.lang.String r3 = r3.p
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r3 = r3.getLastPathSegment()
            if (r3 != 0) goto L4b
            java.lang.String r3 = ""
        L4b:
            lge r4 = new lge
            r4.<init>(r3)
        L50:
            r15 = r4
            goto L5a
        L52:
            int r3 = defpackage.i8a.k2
            hge r4 = new hge
            r4.<init>(r3)
            goto L50
        L5a:
            long r3 = r21.o()
            java.lang.String r16 = java.lang.String.valueOf(r3)
            t97 r0 = r0.r
            java.lang.Object r0 = r0.getValue()
            qpc r0 = (defpackage.qpc) r0
            kp r0 = (defpackage.kp) r0
            x97 r0 = r0.g
            java.lang.String r1 = "app.privacy.inactive.ttl"
            java.lang.String r0 = r0.getString(r1, r2)
            fze r1 = defpackage.fze.TTL_6M
            if (r0 == 0) goto La2
            r3 = -1
            int r4 = r0.hashCode()
            switch(r4) {
                case 1596: goto L95;
                case 1658: goto L8a;
                case 1751: goto L81;
                default: goto L80;
            }
        L80:
            goto L9f
        L81:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L88
            goto L9f
        L88:
            r3 = 2
            goto L9f
        L8a:
            java.lang.String r2 = "3M"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L93
            goto L9f
        L93:
            r3 = 1
            goto L9f
        L95:
            java.lang.String r2 = "1M"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L9e
            goto L9f
        L9e:
            r3 = 0
        L9f:
            switch(r3) {
                case 0: goto Laa;
                case 1: goto La5;
                case 2: goto La2;
                default: goto La2;
            }
        La2:
            r17 = r1
            goto Lad
        La5:
            fze r0 = defpackage.fze.TTL_3M
        La7:
            r17 = r0
            goto Lad
        Laa:
            fze r0 = defpackage.fze.TTL_1M
            goto La7
        Lad:
            sr4 r0 = new sr4
            r11 = 0
            r13 = 0
            r18 = 0
            r19 = 0
            r5 = r0
            r5.<init>(r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj3.o(hj3, tf3):sr4");
    }

    public static final void p(hj3 hj3Var, long j) {
        Object value;
        sr4 sr4VarC;
        grd grdVar;
        Object value2;
        grd grdVar2 = hj3Var.j;
        do {
            value = grdVar2.getValue();
            sr4 sr4Var = (sr4) value;
            if (sr4Var != null) {
                sr4VarC = sr4.c(sr4Var, null, null, null, null, null, null, null, j != 0, Long.valueOf(j), 2047);
            } else {
                sr4VarC = null;
            }
        } while (!grdVar2.b(value, sr4VarC));
        do {
            grdVar = hj3Var.c;
            value2 = grdVar.getValue();
        } while (!grdVar.b(value2, hj3Var.f().a(hj3Var)));
    }

    @Override // defpackage.bs4
    public final void a(int i) {
        xs7.E(this.a, ((n3a) q()).a(), null, new qi3(i, this, null), 2);
    }

    @Override // defpackage.bs4
    public final void b() {
    }

    @Override // defpackage.bs4
    public final boolean d() {
        return this.B.get();
    }

    @Override // defpackage.bs4
    public final long e() {
        return this.n;
    }

    @Override // defpackage.bs4
    public final void g(int i) {
        if (i == f8a.b) {
            r(fze.TTL_1M);
            return;
        }
        if (i == f8a.c) {
            r(fze.TTL_3M);
            return;
        }
        if (i == f8a.d) {
            r(fze.TTL_6M);
            return;
        }
        int i2 = f8a.f0;
        ou3 ou3Var = this.a;
        if (i == i2) {
            xs7.E(ou3Var, ((n3a) q()).b(), null, new ui3(this, true, null), 2);
            return;
        }
        if (i == f8a.f) {
            xs7.E(ou3Var, ((n3a) q()).b().plus(sk9.a), null, new ti3(this, null), 2);
        } else if (i == f8a.k0) {
            ((ep1) ((so1) this.u.getValue())).v();
            xs7.E(ou3Var, ((n3a) q()).b(), null, new wi3(this, null), 2);
        }
    }

    @Override // defpackage.bs4
    public final Object h(String str, RectF rectF, Continuation continuation) {
        this.m.set(((gy9) ((pk) this.z.getValue())).G(str, iu7.i(rectF)));
        Object objA = this.d.a(new e9b(new hge(i8a.q), new Integer(phc.m)), continuation);
        return objA == pu3.a ? objA : jue.a;
    }

    @Override // defpackage.bs4
    public final jue i() {
        tf3 tf3Var = (tf3) ((ap3) this.o.getValue()).c(this.n).a.getValue();
        jue jueVar = jue.a;
        if (tf3Var == null) {
            return jueVar;
        }
        grd grdVar = this.b;
        x7b x7bVar = (x7b) grdVar.getValue();
        grdVar.setValue(x7bVar != null ? x7b.a(x7bVar, tf3Var.q(((lqc) ((f03) this.q.getValue())).p(), fj0.c), false, 126) : null);
        return jueVar;
    }

    @Override // defpackage.bs4
    public final void j() {
        xs7.E(this.a, ((n3a) q()).b(), null, new xi3(this, null), 2);
    }

    @Override // defpackage.bs4
    public final void k() {
        xs7.E(this.a, ((n3a) q()).a(), null, new yi3(this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bs4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj3.l(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.bs4
    public final void m(int i, String str) {
        Object value;
        sr4 sr4Var;
        Object value2;
        sr4 sr4Var2;
        Object value3;
        sr4 sr4Var3;
        grd grdVar = this.j;
        if (i == 1) {
            do {
                value3 = grdVar.getValue();
                sr4Var3 = (sr4) value3;
            } while (!grdVar.b(value3, sr4Var3 != null ? sr4.c(sr4Var3, str, null, null, null, null, null, null, false, null, 8171) : null));
        } else if (i == 2) {
            do {
                value2 = grdVar.getValue();
                sr4Var2 = (sr4) value2;
            } while (!grdVar.b(value2, sr4Var2 != null ? sr4.c(sr4Var2, null, null, str, null, null, null, null, false, null, 8095) : null));
        } else if (i == 4) {
            do {
                value = grdVar.getValue();
                sr4Var = (sr4) value;
            } while (!grdVar.b(value, sr4Var != null ? sr4.c(sr4Var, null, null, null, null, str, null, null, false, null, 8063) : null));
        }
    }

    public final pae q() {
        return (pae) this.s.getValue();
    }

    public final void r(fze fzeVar) {
        grd grdVar;
        Object value;
        sr4 sr4Var;
        do {
            grdVar = this.j;
            value = grdVar.getValue();
            sr4Var = (sr4) value;
        } while (!grdVar.b(value, sr4Var != null ? sr4.c(sr4Var, null, null, null, null, null, null, fzeVar, false, null, 7167) : null));
    }

    public final boolean s(p87 p87Var) {
        Object value;
        sr4 sr4Var;
        grd grdVar;
        Object value2;
        String str;
        sr4 sr4Var2;
        String str2;
        grd grdVar2 = this.j;
        sr4 sr4Var3 = (sr4) grdVar2.getValue();
        String str3 = sr4Var3 != null ? sr4Var3.c : null;
        if (str3 == null) {
            str3 = "";
        }
        r33 r33VarA = p87Var.a(1, str3);
        sr4 sr4Var4 = (sr4) grdVar2.getValue();
        String str4 = sr4Var4 != null ? sr4Var4.f : null;
        r33 r33VarA2 = p87Var.a(2, str4 != null ? str4 : "");
        sr4 sr4Var5 = (sr4) grdVar2.getValue();
        if (sr4Var5 != null && (str = sr4Var5.c) != null && h0e.c0(str) && (sr4Var2 = (sr4) grdVar2.getValue()) != null && (str2 = sr4Var2.f) != null && !h0e.c0(str2)) {
            r33VarA = new r33(Collections.singletonList(new hge(rhc.m0)));
        }
        boolean z = r33VarA == null && r33VarA2 == null;
        do {
            value = grdVar2.getValue();
            sr4Var = (sr4) value;
        } while (!grdVar2.b(value, sr4Var != null ? sr4.c(sr4Var, null, r33VarA, null, r33VarA2, null, null, null, false, null, 8111) : null));
        do {
            grdVar = this.c;
            value2 = grdVar.getValue();
        } while (!grdVar.b(value2, f().a(this)));
        return z;
    }
}
