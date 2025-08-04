package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class y88 {
    public final pje a = new pje();
    public final sje b = new sje();
    public final f44 c;
    public final Handler d;
    public long e;
    public int f;
    public boolean g;
    public t88 h;
    public t88 i;
    public t88 j;
    public int k;
    public Object l;
    public long m;

    public y88(f44 f44Var, Handler handler) {
        this.c = f44Var;
        this.d = handler;
    }

    public static re8 l(uje ujeVar, Object obj, long j, long j2, sje sjeVar, pje pjeVar) {
        ujeVar.h(obj, pjeVar);
        ujeVar.o(pjeVar.c, sjeVar);
        int iB = ujeVar.b(obj);
        Object obj2 = obj;
        while (pjeVar.o == 0) {
            v8 v8Var = pjeVar.Z;
            if (v8Var.a <= 0 || !pjeVar.g(v8Var.o) || pjeVar.c(0L) != -1) {
                break;
            }
            int i = iB + 1;
            if (iB >= sjeVar.E0) {
                break;
            }
            ujeVar.g(i, pjeVar, true);
            obj2 = pjeVar.b;
            obj2.getClass();
            iB = i;
        }
        ujeVar.h(obj2, pjeVar);
        int iC = pjeVar.c(j);
        return iC == -1 ? new re8(obj2, j2, pjeVar.b(j)) : new re8(obj2, iC, pjeVar.e(iC), j2, -1);
    }

    public final t88 a() {
        t88 t88Var = this.h;
        if (t88Var == null) {
            return null;
        }
        if (t88Var == this.i) {
            this.i = t88Var.l;
        }
        t88Var.f();
        int i = this.k - 1;
        this.k = i;
        if (i == 0) {
            this.j = null;
            t88 t88Var2 = this.h;
            this.l = t88Var2.b;
            this.m = t88Var2.f.a.d;
        }
        this.h = this.h.l;
        j();
        return this.h;
    }

    public final void b() {
        if (this.k == 0) {
            return;
        }
        t88 t88Var = this.h;
        swb.i(t88Var);
        this.l = t88Var.b;
        this.m = t88Var.f.a.d;
        while (t88Var != null) {
            t88Var.f();
            t88Var = t88Var.l;
        }
        this.h = null;
        this.j = null;
        this.i = null;
        this.k = 0;
        j();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.w88 c(defpackage.uje r24, defpackage.t88 r25, long r26) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y88.c(uje, t88, long):w88");
    }

    public final w88 d(uje ujeVar, re8 re8Var, long j, long j2) {
        ujeVar.h(re8Var.a, this.a);
        if (!re8Var.a()) {
            return f(ujeVar, re8Var.a, j2, j, re8Var.d);
        }
        return e(ujeVar, re8Var.a, re8Var.b, re8Var.c, j, re8Var.d);
    }

    public final w88 e(uje ujeVar, Object obj, int i, int i2, long j, long j2) {
        re8 re8Var = new re8(obj, i, i2, j2, -1);
        pje pjeVar = this.a;
        long jA = ujeVar.h(obj, pjeVar).a(i, i2);
        long j3 = i2 == pjeVar.e(i) ? pjeVar.Z.b : 0L;
        return new w88(re8Var, (jA == -9223372036854775807L || j3 < jA) ? j3 : Math.max(0L, jA - 1), j, -9223372036854775807L, jA, pjeVar.g(i), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.w88 f(defpackage.uje r26, java.lang.Object r27, long r28, long r30, long r32) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y88.f(uje, java.lang.Object, long, long, long):w88");
    }

    public final w88 g(uje ujeVar, w88 w88Var) {
        re8 re8Var = w88Var.a;
        boolean zA = re8Var.a();
        int i = re8Var.e;
        boolean z = !zA && i == -1;
        boolean zI = i(ujeVar, re8Var);
        boolean zH = h(ujeVar, re8Var, z);
        Object obj = w88Var.a.a;
        pje pjeVar = this.a;
        ujeVar.h(obj, pjeVar);
        long j = (re8Var.a() || i == -1) ? -9223372036854775807L : pjeVar.Z.a(i).a;
        boolean zA2 = re8Var.a();
        int i2 = re8Var.b;
        return new w88(re8Var, w88Var.b, w88Var.c, j, zA2 ? pjeVar.a(i2, re8Var.c) : (j == -9223372036854775807L || j == Long.MIN_VALUE) ? pjeVar.o : j, re8Var.a() ? pjeVar.g(i2) : i != -1 && pjeVar.g(i), z, zI, zH);
    }

    public final boolean h(uje ujeVar, re8 re8Var, boolean z) {
        int iB = ujeVar.b(re8Var.a);
        if (ujeVar.n(ujeVar.g(iB, this.a, false).c, this.b, 0L).x0) {
            return false;
        }
        return ujeVar.d(iB, this.a, this.b, this.f, this.g) == -1 && z;
    }

    public final boolean i(uje ujeVar, re8 re8Var) {
        if (!(!re8Var.a() && re8Var.e == -1)) {
            return false;
        }
        Object obj = re8Var.a;
        return ujeVar.n(ujeVar.h(obj, this.a).c, this.b, 0L).E0 == ujeVar.b(obj);
    }

    public final void j() {
        ts6 ts6VarI = ws6.i();
        for (t88 t88Var = this.h; t88Var != null; t88Var = t88Var.l) {
            ts6VarI.a(t88Var.f.a);
        }
        t88 t88Var2 = this.i;
        this.d.post(new px4(this, ts6VarI, t88Var2 == null ? null : t88Var2.f.a, 11));
    }

    public final boolean k(t88 t88Var) {
        boolean z = false;
        swb.h(t88Var != null);
        if (t88Var.equals(this.j)) {
            return false;
        }
        this.j = t88Var;
        while (true) {
            t88Var = t88Var.l;
            if (t88Var == null) {
                break;
            }
            if (t88Var == this.i) {
                this.i = this.h;
                z = true;
            }
            t88Var.f();
            this.k--;
        }
        t88 t88Var2 = this.j;
        if (t88Var2.l != null) {
            t88Var2.b();
            t88Var2.l = null;
            t88Var2.c();
        }
        j();
        return z;
    }

    public final re8 m(uje ujeVar, Object obj, long j) {
        long j2;
        int iB;
        Object obj2 = obj;
        pje pjeVar = this.a;
        int i = ujeVar.h(obj2, pjeVar).c;
        Object obj3 = this.l;
        if (obj3 == null || (iB = ujeVar.b(obj3)) == -1 || ujeVar.g(iB, pjeVar, false).c != i) {
            t88 t88Var = this.h;
            while (true) {
                if (t88Var == null) {
                    t88 t88Var2 = this.h;
                    while (true) {
                        if (t88Var2 != null) {
                            int iB2 = ujeVar.b(t88Var2.b);
                            if (iB2 != -1 && ujeVar.g(iB2, pjeVar, false).c == i) {
                                j2 = t88Var2.f.a.d;
                                break;
                            }
                            t88Var2 = t88Var2.l;
                        } else {
                            j2 = this.e;
                            this.e = 1 + j2;
                            if (this.h == null) {
                                this.l = obj2;
                                this.m = j2;
                            }
                        }
                    }
                } else {
                    if (t88Var.b.equals(obj2)) {
                        j2 = t88Var.f.a.d;
                        break;
                    }
                    t88Var = t88Var.l;
                }
            }
        } else {
            j2 = this.m;
        }
        ujeVar.h(obj2, pjeVar);
        int i2 = pjeVar.c;
        sje sjeVar = this.b;
        ujeVar.o(i2, sjeVar);
        boolean z = false;
        for (int iB3 = ujeVar.b(obj); iB3 >= sjeVar.D0; iB3--) {
            ujeVar.g(iB3, pjeVar, true);
            boolean z2 = pjeVar.Z.a > 0;
            z |= z2;
            if (pjeVar.c(pjeVar.o) != -1) {
                obj2 = pjeVar.b;
                obj2.getClass();
            }
            if (z && (!z2 || pjeVar.o != 0)) {
                break;
            }
        }
        return l(ujeVar, obj2, j, j2, this.b, this.a);
    }

    public final boolean n(uje ujeVar) {
        t88 t88Var;
        t88 t88Var2 = this.h;
        if (t88Var2 == null) {
            return true;
        }
        int iB = ujeVar.b(t88Var2.b);
        while (true) {
            iB = ujeVar.d(iB, this.a, this.b, this.f, this.g);
            while (true) {
                t88Var = t88Var2.l;
                if (t88Var == null || t88Var2.f.g) {
                    break;
                }
                t88Var2 = t88Var;
            }
            if (iB == -1 || t88Var == null || ujeVar.b(t88Var.b) != iB) {
                break;
            }
            t88Var2 = t88Var;
        }
        boolean zK = k(t88Var2);
        t88Var2.f = g(ujeVar, t88Var2.f);
        return !zK;
    }

    public final boolean o(uje ujeVar, long j, long j2) {
        w88 w88VarG;
        t88 t88Var = this.h;
        t88 t88Var2 = null;
        while (t88Var != null) {
            w88 w88Var = t88Var.f;
            if (t88Var2 == null) {
                w88VarG = g(ujeVar, w88Var);
            } else {
                w88 w88VarC = c(ujeVar, t88Var2, j);
                if (w88VarC == null) {
                    return !k(t88Var2);
                }
                if (w88Var.b != w88VarC.b || !w88Var.a.equals(w88VarC.a)) {
                    return !k(t88Var2);
                }
                w88VarG = w88VarC;
            }
            t88Var.f = w88VarG.a(w88Var.c);
            long j3 = w88Var.e;
            if (j3 != -9223372036854775807L) {
                long j4 = w88VarG.e;
                if (j3 != j4) {
                    t88Var.h();
                    return (k(t88Var) || (t88Var == this.i && !t88Var.f.f && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : t88Var.o + j4) ? 1 : (j2 == ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : t88Var.o + j4) ? 0 : -1)) >= 0))) ? false : true;
                }
            }
            t88Var2 = t88Var;
            t88Var = t88Var.l;
        }
        return true;
    }
}
