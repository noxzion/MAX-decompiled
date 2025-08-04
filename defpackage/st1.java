package defpackage;

import android.content.Context;
import android.util.Range;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class st1 {
    public static final qt1 D = new qt1();
    public final HashSet A;
    public final Context B;
    public final HashMap C;
    public wu1 a;
    public int b;
    public b3b c;
    public bq6 d;
    public kp6 e;
    public h2f f;
    public a6c g;
    public final HashMap h;
    public v2b i;
    public final zq4 j;
    public final zq4 k;
    public final Range l;
    public qb7 m;
    public f4b n;
    public ybf o;
    public a3b p;
    public final ydc q;
    public final rgc r;
    public final boolean s;
    public boolean t;
    public final tw5 u;
    public final tw5 v;
    public final vb9 w;
    public final e3 x;
    public final e3 y;
    public final e3 z;

    public st1(Context context) {
        e4b e4bVar = e4b.f;
        oy1 oy1VarM = x87.M(context);
        sr1 sr1Var = new sr1(5);
        oy1 oy1VarN = ct0.N(oy1VarM, new e3(sr1Var), pa2.j());
        this.a = wu1.c;
        this.b = 3;
        this.g = null;
        this.h = new HashMap();
        this.i = y5c.j0;
        zq4 zq4Var = zq4.c;
        this.j = zq4Var;
        this.k = zq4Var;
        this.l = va0.f;
        this.s = true;
        this.t = true;
        this.u = new tw5();
        this.v = new tw5();
        this.w = new vb9(0);
        this.x = new e3();
        this.y = new e3();
        this.z = new e3();
        this.A = new HashSet();
        this.C = new HashMap();
        Context contextG = fja.g(context);
        this.B = contextG;
        hp6 hp6Var = new hp6(2);
        c(hp6Var);
        zq4 zq4Var2 = this.k;
        hp6Var.b.j(qq6.A, zq4Var2);
        this.c = hp6Var.b();
        hp6 hp6Var2 = new hp6(1);
        c(hp6Var2);
        this.d = hp6Var2.a();
        this.e = d(null, null, null);
        this.f = e();
        rb7 rb7Var = (rb7) this;
        pt1 pt1Var = new pt1(0, rb7Var);
        ct0.N(oy1VarN, new e3(pt1Var), pa2.A());
        this.q = new ydc(contextG);
        this.r = new rgc(28, rb7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(defpackage.a3b r7, defpackage.ybf r8) {
        /*
            r6 = this;
            defpackage.gt0.i()
            a3b r0 = r6.p
            if (r0 == r7) goto Le
            r6.p = r7
            b3b r0 = r6.c
            r0.G(r7)
        Le:
            ybf r7 = r6.o
            r0 = 0
            if (r7 == 0) goto L37
            int r7 = r6.g(r8)
            r1 = -1
            if (r7 == r1) goto L21
            ii5 r2 = new ii5
            r3 = 1
            r2.<init>(r7, r3)
            goto L22
        L21:
            r2 = r0
        L22:
            ybf r7 = r6.o
            int r7 = r6.g(r7)
            if (r7 == r1) goto L31
            ii5 r1 = new ii5
            r3 = 1
            r1.<init>(r7, r3)
            goto L32
        L31:
            r1 = r0
        L32:
            if (r2 == r1) goto L35
            goto L37
        L35:
            r7 = 0
            goto L38
        L37:
            r7 = 1
        L38:
            r6.o = r8
            ydc r8 = r6.q
            vd6 r1 = defpackage.pa2.A()
            rgc r2 = r6.r
            java.lang.Object r3 = r8.b
            monitor-enter(r3)
            java.lang.Object r4 = r8.c     // Catch: java.lang.Throwable -> L51
            sfc r4 = (defpackage.sfc) r4     // Catch: java.lang.Throwable -> L51
            boolean r4 = r4.canDetectOrientation()     // Catch: java.lang.Throwable -> L51
            if (r4 != 0) goto L53
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            goto L67
        L51:
            r6 = move-exception
            goto L70
        L53:
            java.lang.Object r4 = r8.o     // Catch: java.lang.Throwable -> L51
            java.util.HashMap r4 = (java.util.HashMap) r4     // Catch: java.lang.Throwable -> L51
            tfc r5 = new tfc     // Catch: java.lang.Throwable -> L51
            r5.<init>(r2, r1)     // Catch: java.lang.Throwable -> L51
            r4.put(r2, r5)     // Catch: java.lang.Throwable -> L51
            java.lang.Object r8 = r8.c     // Catch: java.lang.Throwable -> L51
            sfc r8 = (defpackage.sfc) r8     // Catch: java.lang.Throwable -> L51
            r8.enable()     // Catch: java.lang.Throwable -> L51
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
        L67:
            if (r7 == 0) goto L6c
            r6.r()
        L6c:
            r6.q(r0)
            return
        L70:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st1.a(a3b, ybf):void");
    }

    public final void b() {
        gt0.i();
        f4b f4bVar = this.n;
        if (f4bVar != null) {
            f4bVar.a(this.c, this.d, this.e, this.f);
        }
        this.c.G(null);
        this.m = null;
        this.p = null;
        this.o = null;
        ydc ydcVar = this.q;
        rgc rgcVar = this.r;
        synchronized (ydcVar.b) {
            try {
                tfc tfcVar = (tfc) ((HashMap) ydcVar.o).get(rgcVar);
                if (tfcVar != null) {
                    tfcVar.c.set(false);
                    ((HashMap) ydcVar.o).remove(rgcVar);
                }
                if (((HashMap) ydcVar.o).isEmpty()) {
                    ((sfc) ydcVar.c).disable();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(hp6 hp6Var) {
        ybf ybfVar = this.o;
        if (ybfVar != null) {
            int iG = g(ybfVar);
            ii5 ii5Var = iG != -1 ? new ii5(iG, 1) : null;
            if (ii5Var != null) {
                hp6Var.c(new ibc(ii5Var, null, 0));
            }
        }
    }

    public final kp6 d(Integer num, Integer num2, Integer num3) {
        hp6 hp6Var = new hp6(0);
        fc9 fc9Var = hp6Var.b;
        if (num != null) {
            fc9Var.j(np6.b, num);
        }
        if (num2 != null) {
            fc9Var.j(np6.c, num2);
        }
        if (num3 != null) {
            fc9Var.j(np6.X, num3);
        }
        c(hp6Var);
        np6 np6Var = new np6(hga.a(fc9Var));
        br6.A(np6Var);
        return new kp6(np6Var);
    }

    public final h2f e() {
        int iG;
        hs1 hs1Var = y5c.n0;
        jg8 jg8VarA = z90.a();
        v2b v2bVar = this.i;
        e07.o(v2bVar, "The specified quality selector can't be null.");
        mb0 mb0Var = (mb0) jg8VarA.c;
        if (mb0Var == null) {
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }
        lb0 lb0Var = new lb0();
        lb0Var.a = mb0Var.a;
        lb0Var.b = mb0Var.b;
        lb0Var.c = mb0Var.c;
        lb0Var.d = Integer.valueOf(mb0Var.d);
        lb0Var.a = v2bVar;
        jg8VarA.c = lb0Var.a();
        ybf ybfVar = this.o;
        if (ybfVar != null && this.i == y5c.j0 && (iG = g(ybfVar)) != -1) {
            mb0 mb0Var2 = (mb0) jg8VarA.c;
            if (mb0Var2 == null) {
                throw new IllegalStateException("Property \"videoSpec\" has not been set");
            }
            lb0 lb0Var2 = new lb0();
            lb0Var2.a = mb0Var2.a;
            lb0Var2.b = mb0Var2.b;
            lb0Var2.c = mb0Var2.c;
            lb0Var2.d = Integer.valueOf(mb0Var2.d);
            lb0Var2.d = Integer.valueOf(iG);
            jg8VarA.c = lb0Var2.a();
        }
        hp6 hp6Var = new hp6(new y5c(null, jg8VarA.i(), hs1Var, hs1Var));
        z80 z80Var = pye.p0;
        Range range = this.l;
        fc9 fc9Var = hp6Var.b;
        fc9Var.j(z80Var, range);
        fc9Var.j(br6.E, 0);
        fc9Var.j(qq6.A, this.j);
        return new h2f(new i2f(hga.a(fc9Var)));
    }

    public final tnc f() {
        snc sncVar = snc.b;
        HashMap map = this.C;
        if (map.get(sncVar) != null) {
            return (tnc) map.get(sncVar);
        }
        snc sncVar2 = snc.a;
        if (map.get(sncVar2) != null) {
            return (tnc) map.get(sncVar2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.ybf r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L5
            r1 = r0
            goto Lb
        L5:
            int r1 = r6.c
            int r1 = defpackage.z3d.O(r1)
        Lb:
            f4b r2 = r5.n
            if (r2 != 0) goto L11
            r2 = r0
            goto L1f
        L11:
            wu1 r3 = r5.a
            e4b r2 = r2.a
            fcc r2 = r2.e(r3)
            fu1 r2 = r2.a
            int r2 = r2.b()
        L1f:
            f4b r3 = r5.n
            r4 = 1
            if (r3 != 0) goto L26
        L24:
            r5 = r4
            goto L38
        L26:
            wu1 r5 = r5.a
            e4b r3 = r3.a
            fcc r5 = r3.e(r5)
            fu1 r5 = r5.a
            int r5 = r5.g()
            if (r5 != r4) goto L37
            goto L24
        L37:
            r5 = r0
        L38:
            int r5 = defpackage.z3d.x(r1, r2, r5)
            android.util.Rational r6 = r6.b
            r1 = 90
            if (r5 == r1) goto L46
            r1 = 270(0x10e, float:3.78E-43)
            if (r5 != r1) goto L54
        L46:
            android.util.Rational r5 = new android.util.Rational
            int r1 = r6.getDenominator()
            int r6 = r6.getNumerator()
            r5.<init>(r1, r6)
            r6 = r5
        L54:
            android.util.Rational r5 = new android.util.Rational
            r1 = 4
            r2 = 3
            r5.<init>(r1, r2)
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L62
            return r0
        L62:
            android.util.Rational r5 = new android.util.Rational
            r0 = 16
            r1 = 9
            r5.<init>(r0, r1)
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L72
            return r4
        L72:
            r5 = -1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st1.g(ybf):int");
    }

    public final boolean h() {
        return this.m != null;
    }

    public final boolean i() {
        return this.n != null;
    }

    public final void j(f4b f4bVar) {
        this.n = f4bVar;
        r();
        q(null);
    }

    public final void k(wu1 wu1Var) {
        gt0.i();
        if (this.a == wu1Var) {
            return;
        }
        Integer numB = wu1Var.b();
        if (this.d.H() == 3 && numB != null && numB.intValue() != 0) {
            throw new IllegalStateException("Not a front camera despite setting FLASH_MODE_SCREEN");
        }
        wu1 wu1Var2 = this.a;
        this.a = wu1Var;
        f4b f4bVar = this.n;
        if (f4bVar == null) {
            return;
        }
        f4bVar.a(this.c, this.d, this.e, this.f);
        q(new dr1((rb7) this, 5, wu1Var2));
    }

    public final void l(int i) {
        gt0.i();
        int i2 = this.b;
        if (i == i2) {
            return;
        }
        this.b = i;
        gt0.i();
        if ((this.b & 4) == 0) {
            gt0.i();
            a6c a6cVar = this.g;
            if (a6cVar != null && !a6cVar.a.get()) {
                gt0.i();
                a6c a6cVar2 = this.g;
                if (a6cVar2 != null) {
                    a6cVar2.close();
                    this.g = null;
                }
            }
        }
        q(new n30(i2, 5, (rb7) this));
    }

    public final void m(int i) {
        gt0.i();
        if (i == 3) {
            Integer numB = this.a.b();
            if (numB != null && numB.intValue() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
            tnc tncVarF = f();
            if (tncVarF == null) {
                bq6 bq6Var = this.d;
                qt1 qt1Var = D;
                bq6Var.getClass();
                wnc wncVar = new wnc(qt1Var);
                bq6Var.u = wncVar;
                bq6Var.d().g(wncVar);
            } else {
                bq6 bq6Var2 = this.d;
                bq6Var2.getClass();
                wnc wncVar2 = new wnc(tncVarF.b);
                bq6Var2.u = wncVar2;
                bq6Var2.d().g(wncVar2);
                tncVarF.a.name();
            }
        }
        bq6 bq6Var3 = this.d;
        bq6Var3.getClass();
        if (i != 0 && i != 1 && i != 2) {
            if (i != 3) {
                throw new IllegalArgumentException(wn6.h(i, "Invalid flash mode: "));
            }
            if (bq6Var3.u.a == null) {
                throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
            }
            if (bq6Var3.c() != null) {
                hu1 hu1VarC = bq6Var3.c();
                if ((hu1VarC != null ? hu1VarC.p().g() : -1) != 0) {
                    throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
                }
            }
        }
        synchronized (bq6Var3.q) {
            bq6Var3.s = i;
            bq6Var3.K();
        }
    }

    public final void n(v2b v2bVar) {
        gt0.i();
        this.i = v2bVar;
        if (i()) {
            this.n.a(this.f);
        }
        this.f = e();
        q(null);
    }

    public final ch7 o(float f) {
        gt0.i();
        if (h()) {
            return ((ot1) this.m.c.F0.d).d(f);
        }
        return this.z.g(Float.valueOf(f));
    }

    public abstract qb7 p();

    public final void q(Runnable runnable) {
        uh8 uh8Var;
        uh8 uh8Var2;
        try {
            this.m = p();
            if (h()) {
                yh7 yh7VarR = this.m.c.G0.b.r();
                tw5 tw5Var = this.u;
                yh7 yh7Var = tw5Var.m;
                if (yh7Var != null && (uh8Var2 = (uh8) tw5Var.l.c(yh7Var)) != null) {
                    uh8Var2.a.j(uh8Var2);
                }
                tw5Var.m = yh7VarR;
                tw5Var.l(yh7VarR, new mr1(2, tw5Var));
                yh7 yh7VarE = this.m.c.G0.b.e();
                tw5 tw5Var2 = this.v;
                yh7 yh7Var2 = tw5Var2.m;
                if (yh7Var2 != null && (uh8Var = (uh8) tw5Var2.l.c(yh7Var2)) != null) {
                    uh8Var.a.j(uh8Var);
                }
                tw5Var2.m = yh7VarE;
                tw5Var2.l(yh7VarE, new mr1(2, tw5Var2));
                e3 e3Var = this.x;
                e3Var.getClass();
                gt0.i();
                yia yiaVar = (yia) e3Var.a;
                if (yiaVar != null) {
                    Boolean bool = (Boolean) yiaVar.b;
                    boolean zBooleanValue = bool.booleanValue();
                    gt0.i();
                    ch7 ch7VarG = !h() ? e3Var.g(bool) : ((ot1) this.m.c.F0.d).k(zBooleanValue);
                    sn1 sn1Var = (sn1) ((yia) e3Var.a).a;
                    Objects.requireNonNull(sn1Var);
                    ct0.C(ch7VarG, sn1Var);
                    e3Var.a = null;
                }
                e3 e3Var2 = this.y;
                e3Var2.getClass();
                gt0.i();
                yia yiaVar2 = (yia) e3Var2.a;
                if (yiaVar2 != null) {
                    Float f = (Float) yiaVar2.b;
                    float fFloatValue = f.floatValue();
                    gt0.i();
                    ch7 ch7VarG2 = !h() ? e3Var2.g(f) : ((ot1) this.m.c.F0.d).b(fFloatValue);
                    sn1 sn1Var2 = (sn1) ((yia) e3Var2.a).a;
                    Objects.requireNonNull(sn1Var2);
                    ct0.C(ch7VarG2, sn1Var2);
                    e3Var2.a = null;
                }
                e3 e3Var3 = this.z;
                e3Var3.getClass();
                gt0.i();
                yia yiaVar3 = (yia) e3Var3.a;
                if (yiaVar3 != null) {
                    ch7 ch7VarO = o(((Float) yiaVar3.b).floatValue());
                    sn1 sn1Var3 = (sn1) ((yia) e3Var3.a).a;
                    Objects.requireNonNull(sn1Var3);
                    ct0.C(ch7VarO, sn1Var3);
                    e3Var3.a = null;
                }
            }
        } catch (RuntimeException e) {
            if (runnable != null) {
                runnable.run();
            }
            throw e;
        }
    }

    public final void r() {
        if (i()) {
            this.n.a(this.c);
        }
        hp6 hp6Var = new hp6(2);
        c(hp6Var);
        hp6Var.b.j(qq6.A, this.k);
        b3b b3bVarB = hp6Var.b();
        this.c = b3bVarB;
        a3b a3bVar = this.p;
        if (a3bVar != null) {
            b3bVarB.G(a3bVar);
        }
        gt0.i();
        Integer numValueOf = Integer.valueOf(this.d.p);
        if (i()) {
            this.n.a(this.d);
        }
        int iH = this.d.H();
        hp6 hp6Var2 = new hp6(1);
        hp6Var2.b.j(cq6.b, numValueOf);
        c(hp6Var2);
        this.d = hp6Var2.a();
        m(iH);
        Integer num = (Integer) ((np6) this.e.f).d(np6.b, 0);
        num.intValue();
        Integer num2 = (Integer) ((np6) this.e.f).d(np6.c, 6);
        num2.intValue();
        Integer numValueOf2 = Integer.valueOf(this.e.G());
        gt0.i();
        if (i()) {
            this.n.a(this.e);
        }
        this.e = d(num, num2, numValueOf2);
        if (i()) {
            this.n.a(this.f);
        }
        this.f = e();
    }
}
