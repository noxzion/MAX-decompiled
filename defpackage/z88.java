package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class z88 {
    public final g44 c;
    public final zd6 d;
    public final r34 e;
    public long f;
    public int g;
    public boolean h;
    public u88 i;
    public u88 j;
    public u88 k;
    public int l;
    public Object m;
    public long n;
    public final qje a = new qje();
    public final tje b = new tje();
    public List o = new ArrayList();

    public z88(g44 g44Var, h8e h8eVar, r34 r34Var) {
        this.c = g44Var;
        this.d = h8eVar;
        this.e = r34Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.se8 m(defpackage.vje r15, java.lang.Object r16, long r17, long r19, defpackage.tje r21, defpackage.qje r22) {
        /*
            r0 = r15
            r1 = r17
            r3 = r21
            r4 = r16
            r5 = r22
            r15.h(r4, r5)
            int r6 = r5.c
            r15.o(r6, r3)
            int r6 = r15.b(r16)
            r8 = r4
        L16:
            w8 r4 = r5.g
            int r4 = r4.b
            r7 = -1
            if (r4 == 0) goto L70
            r9 = 1
            r10 = 0
            if (r4 != r9) goto L27
            boolean r11 = r5.h(r10)
            if (r11 != 0) goto L70
        L27:
            w8 r11 = r5.g
            int r11 = r11.e
            boolean r11 = r5.i(r11)
            if (r11 == 0) goto L70
            r11 = 0
            int r13 = r5.c(r11)
            if (r13 == r7) goto L3a
            goto L70
        L3a:
            long r13 = r5.d
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 != 0) goto L41
            goto L61
        L41:
            int r13 = r4 + (-1)
            boolean r13 = r5.h(r13)
            if (r13 == 0) goto L4b
            r13 = 2
            goto L4c
        L4b:
            r13 = r9
        L4c:
            int r4 = r4 - r13
        L4d:
            if (r10 > r4) goto L5b
            w8 r13 = r5.g
            u8 r13 = r13.a(r10)
            long r13 = r13.h
            long r11 = r11 + r13
            int r10 = r10 + 1
            goto L4d
        L5b:
            long r13 = r5.d
            int r4 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r4 > 0) goto L70
        L61:
            int r4 = r3.o
            if (r6 > r4) goto L70
            r15.g(r6, r5, r9)
            java.lang.Object r8 = r5.b
            r8.getClass()
            int r6 = r6 + 1
            goto L16
        L70:
            r15.h(r8, r5)
            int r9 = r5.c(r1)
            if (r9 != r7) goto L85
            int r0 = r5.b(r1)
            se8 r1 = new se8
            r2 = r19
            r1.<init>(r8, r2, r0)
            return r1
        L85:
            r2 = r19
            int r10 = r5.f(r9)
            se8 r0 = new se8
            r13 = -1
            r7 = r0
            r11 = r19
            r7.<init>(r8, r9, r10, r11, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z88.m(vje, java.lang.Object, long, long, tje, qje):se8");
    }

    public final u88 a() {
        u88 u88Var = this.i;
        if (u88Var == null) {
            return null;
        }
        if (u88Var == this.j) {
            this.j = u88Var.l;
        }
        u88Var.g();
        int i = this.l - 1;
        this.l = i;
        if (i == 0) {
            this.k = null;
            u88 u88Var2 = this.i;
            this.m = u88Var2.b;
            this.n = u88Var2.f.a.d;
        }
        this.i = this.i.l;
        k();
        return this.i;
    }

    public final void b() {
        if (this.l == 0) {
            return;
        }
        u88 u88Var = this.i;
        oyb.l(u88Var);
        this.m = u88Var.b;
        this.n = u88Var.f.a.d;
        while (u88Var != null) {
            u88Var.g();
            u88Var = u88Var.l;
        }
        this.i = null;
        this.k = null;
        this.j = null;
        this.l = 0;
        k();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.x88 c(defpackage.vje r23, defpackage.u88 r24, long r25) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z88.c(vje, u88, long):x88");
    }

    public final x88 d(vje vjeVar, u88 u88Var, long j) {
        x88 x88Var = u88Var.f;
        long j2 = (u88Var.o + x88Var.e) - j;
        if (x88Var.g) {
            return c(vjeVar, u88Var, j2);
        }
        se8 se8Var = x88Var.a;
        Object obj = se8Var.a;
        qje qjeVar = this.a;
        vjeVar.h(obj, qjeVar);
        boolean zB = se8Var.b();
        Object obj2 = se8Var.a;
        if (!zB) {
            int i = se8Var.e;
            if (i != -1 && qjeVar.h(i)) {
                return c(vjeVar, u88Var, j2);
            }
            int iF = qjeVar.f(i);
            boolean z = qjeVar.i(i) && qjeVar.e(i, iF) == 3;
            if (iF != qjeVar.g.a(i).b && !z) {
                return f(vjeVar, se8Var.a, se8Var.e, iF, x88Var.e, se8Var.d);
            }
            vjeVar.h(obj2, qjeVar);
            long jD = qjeVar.d(i);
            return g(vjeVar, se8Var.a, jD == Long.MIN_VALUE ? qjeVar.d : qjeVar.g.a(i).h + jD, x88Var.e, se8Var.d);
        }
        w8 w8Var = qjeVar.g;
        int i2 = se8Var.b;
        int i3 = w8Var.a(i2).b;
        if (i3 != -1) {
            int iA = qjeVar.g.a(i2).a(se8Var.c);
            if (iA < i3) {
                return f(vjeVar, se8Var.a, i2, iA, x88Var.c, se8Var.d);
            }
            long jLongValue = x88Var.c;
            if (jLongValue == -9223372036854775807L) {
                Pair pairK = vjeVar.k(this.b, qjeVar, qjeVar.c, -9223372036854775807L, Math.max(0L, j2));
                if (pairK != null) {
                    jLongValue = ((Long) pairK.second).longValue();
                }
            }
            vjeVar.h(obj2, qjeVar);
            int i4 = se8Var.b;
            long jD2 = qjeVar.d(i4);
            return g(vjeVar, se8Var.a, Math.max(jD2 == Long.MIN_VALUE ? qjeVar.d : qjeVar.g.a(i4).h + jD2, jLongValue), x88Var.c, se8Var.d);
        }
        return null;
    }

    public final x88 e(vje vjeVar, se8 se8Var, long j, long j2) {
        vjeVar.h(se8Var.a, this.a);
        if (!se8Var.b()) {
            return g(vjeVar, se8Var.a, j2, j, se8Var.d);
        }
        return f(vjeVar, se8Var.a, se8Var.b, se8Var.c, j, se8Var.d);
    }

    public final x88 f(vje vjeVar, Object obj, int i, int i2, long j, long j2) {
        se8 se8Var = new se8(obj, i, i2, j2, -1);
        qje qjeVar = this.a;
        long jA = vjeVar.h(obj, qjeVar).a(i, i2);
        long j3 = i2 == qjeVar.f(i) ? qjeVar.g.c : 0L;
        return new x88(se8Var, (jA == -9223372036854775807L || j3 < jA) ? j3 : Math.max(0L, jA - 1), j, -9223372036854775807L, jA, qjeVar.i(i), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.x88 g(defpackage.vje r27, java.lang.Object r28, long r29, long r31, long r33) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z88.g(vje, java.lang.Object, long, long, long):x88");
    }

    public final x88 h(vje vjeVar, x88 x88Var) {
        se8 se8Var = x88Var.a;
        boolean zB = se8Var.b();
        int i = se8Var.e;
        boolean z = !zB && i == -1;
        boolean zJ = j(vjeVar, se8Var);
        boolean zI = i(vjeVar, se8Var, z);
        Object obj = x88Var.a.a;
        qje qjeVar = this.a;
        vjeVar.h(obj, qjeVar);
        long jD = (se8Var.b() || i == -1) ? -9223372036854775807L : qjeVar.d(i);
        boolean zB2 = se8Var.b();
        int i2 = se8Var.b;
        return new x88(se8Var, x88Var.b, x88Var.c, jD, zB2 ? qjeVar.a(i2, se8Var.c) : (jD == -9223372036854775807L || jD == Long.MIN_VALUE) ? qjeVar.d : jD, se8Var.b() ? qjeVar.i(i2) : i != -1 && qjeVar.i(i), z, zJ, zI);
    }

    public final boolean i(vje vjeVar, se8 se8Var, boolean z) {
        int iB = vjeVar.b(se8Var.a);
        if (vjeVar.n(vjeVar.g(iB, this.a, false).c, this.b, 0L).i) {
            return false;
        }
        return vjeVar.d(iB, this.a, this.b, this.g, this.h) == -1 && z;
    }

    public final boolean j(vje vjeVar, se8 se8Var) {
        if (!(!se8Var.b() && se8Var.e == -1)) {
            return false;
        }
        Object obj = se8Var.a;
        return vjeVar.n(vjeVar.h(obj, this.a).c, this.b, 0L).o == vjeVar.b(obj);
    }

    public final void k() {
        ts6 ts6VarI = ws6.i();
        for (u88 u88Var = this.i; u88Var != null; u88Var = u88Var.l) {
            ts6VarI.a(u88Var.f.a);
        }
        u88 u88Var2 = this.j;
        ((h8e) this.d).d(new px4(this, ts6VarI, u88Var2 == null ? null : u88Var2.f.a, 12));
    }

    public final boolean l(u88 u88Var) {
        oyb.l(u88Var);
        boolean z = false;
        if (u88Var.equals(this.k)) {
            return false;
        }
        this.k = u88Var;
        while (true) {
            u88Var = u88Var.l;
            if (u88Var == null) {
                break;
            }
            if (u88Var == this.j) {
                this.j = this.i;
                z = true;
            }
            u88Var.g();
            this.l--;
        }
        u88 u88Var2 = this.k;
        u88Var2.getClass();
        if (u88Var2.l != null) {
            u88Var2.b();
            u88Var2.l = null;
            u88Var2.c();
        }
        k();
        return z;
    }

    public final se8 n(vje vjeVar, Object obj, long j) {
        long jO;
        int iB;
        Object obj2 = obj;
        qje qjeVar = this.a;
        int i = vjeVar.h(obj2, qjeVar).c;
        Object obj3 = this.m;
        if (obj3 == null || (iB = vjeVar.b(obj3)) == -1 || vjeVar.g(iB, qjeVar, false).c != i) {
            u88 u88Var = this.i;
            while (true) {
                if (u88Var == null) {
                    u88 u88Var2 = this.i;
                    while (true) {
                        if (u88Var2 != null) {
                            int iB2 = vjeVar.b(u88Var2.b);
                            if (iB2 != -1 && vjeVar.g(iB2, qjeVar, false).c == i) {
                                jO = u88Var2.f.a.d;
                                break;
                            }
                            u88Var2 = u88Var2.l;
                        } else {
                            jO = o(obj2);
                            if (jO == -1) {
                                jO = this.f;
                                this.f = 1 + jO;
                                if (this.i == null) {
                                    this.m = obj2;
                                    this.n = jO;
                                }
                            }
                        }
                    }
                } else {
                    if (u88Var.b.equals(obj2)) {
                        jO = u88Var.f.a.d;
                        break;
                    }
                    u88Var = u88Var.l;
                }
            }
        } else {
            jO = this.n;
        }
        vjeVar.h(obj2, qjeVar);
        int i2 = qjeVar.c;
        tje tjeVar = this.b;
        vjeVar.o(i2, tjeVar);
        boolean z = false;
        for (int iB3 = vjeVar.b(obj); iB3 >= tjeVar.n; iB3--) {
            vjeVar.g(iB3, qjeVar, true);
            boolean z2 = qjeVar.g.b > 0;
            z |= z2;
            if (qjeVar.c(qjeVar.d) != -1) {
                obj2 = qjeVar.b;
                obj2.getClass();
            }
            if (z && (!z2 || qjeVar.d != 0)) {
                break;
            }
        }
        return m(vjeVar, obj2, j, jO, this.b, this.a);
    }

    public final long o(Object obj) {
        for (int i = 0; i < this.o.size(); i++) {
            u88 u88Var = (u88) this.o.get(i);
            if (u88Var.b.equals(obj)) {
                return u88Var.f.a.d;
            }
        }
        return -1L;
    }

    public final boolean p(vje vjeVar) {
        u88 u88Var;
        u88 u88Var2 = this.i;
        if (u88Var2 == null) {
            return true;
        }
        int iB = vjeVar.b(u88Var2.b);
        while (true) {
            iB = vjeVar.d(iB, this.a, this.b, this.g, this.h);
            while (true) {
                u88Var2.getClass();
                u88Var = u88Var2.l;
                if (u88Var == null || u88Var2.f.g) {
                    break;
                }
                u88Var2 = u88Var;
            }
            if (iB == -1 || u88Var == null || vjeVar.b(u88Var.b) != iB) {
                break;
            }
            u88Var2 = u88Var;
        }
        boolean zL = l(u88Var2);
        u88Var2.f = h(vjeVar, u88Var2.f);
        return !zL;
    }

    public final boolean q(vje vjeVar, long j, long j2) {
        x88 x88VarH;
        u88 u88Var = this.i;
        u88 u88Var2 = null;
        while (u88Var != null) {
            x88 x88Var = u88Var.f;
            if (u88Var2 == null) {
                x88VarH = h(vjeVar, x88Var);
            } else {
                x88 x88VarD = d(vjeVar, u88Var2, j);
                if (x88VarD == null) {
                    return !l(u88Var2);
                }
                if (x88Var.b != x88VarD.b || !x88Var.a.equals(x88VarD.a)) {
                    return !l(u88Var2);
                }
                x88VarH = x88VarD;
            }
            u88Var.f = x88VarH.a(x88Var.c);
            long j3 = x88Var.e;
            if (j3 != -9223372036854775807L) {
                long j4 = x88VarH.e;
                if (j3 != j4) {
                    u88Var.i();
                    return (l(u88Var) || (u88Var == this.j && !u88Var.f.f && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : u88Var.o + j4) ? 1 : (j2 == ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : u88Var.o + j4) ? 0 : -1)) >= 0))) ? false : true;
                }
            }
            u88Var2 = u88Var;
            u88Var = u88Var.l;
        }
        return true;
    }
}
