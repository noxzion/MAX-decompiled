package defpackage;

import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;

/* loaded from: classes.dex */
public final class t88 {
    public final r88 a;
    public final Object b;
    public final xjc[] c;
    public boolean d;
    public boolean e;
    public w88 f;
    public boolean g;
    public final boolean[] h;
    public final pi0[] i;
    public final du7 j;
    public final pf8 k;
    public t88 l;
    public voe m;
    public ope n;
    public long o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [o03] */
    public t88(pi0[] pi0VarArr, long j, du7 du7Var, l34 l34Var, pf8 pf8Var, w88 w88Var, ope opeVar) {
        this.i = pi0VarArr;
        this.o = j;
        this.j = du7Var;
        this.k = pf8Var;
        re8 re8Var = w88Var.a;
        this.b = re8Var.a;
        this.f = w88Var;
        this.m = voe.o;
        this.n = opeVar;
        this.c = new xjc[pi0VarArr.length];
        this.h = new boolean[pi0VarArr.length];
        pf8Var.getClass();
        Pair pair = (Pair) re8Var.a;
        Object obj = pair.first;
        re8 re8VarB = re8Var.b(pair.second);
        mf8 mf8Var = (mf8) ((HashMap) pf8Var.d).get(obj);
        mf8Var.getClass();
        ((HashSet) pf8Var.f).add(mf8Var);
        kf8 kf8Var = (kf8) ((HashMap) pf8Var.e).get(mf8Var);
        if (kf8Var != null) {
            kf8Var.a.d(kf8Var.b);
        }
        mf8Var.c.add(re8VarB);
        fv7 fv7VarA = mf8Var.a.a(re8VarB, l34Var, w88Var.b);
        ((IdentityHashMap) pf8Var.c).put(fv7VarA, mf8Var);
        pf8Var.g();
        long j2 = w88Var.d;
        this.a = j2 != -9223372036854775807L ? new o03(fv7VarA, true, 0L, j2) : fv7VarA;
    }

    public final long a(ope opeVar, long j, boolean z, boolean[] zArr) {
        pi0[] pi0VarArr;
        xjc[] xjcVarArr;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= opeVar.b) {
                break;
            }
            if (z || !opeVar.F(this.n, i)) {
                z2 = false;
            }
            this.h[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            pi0VarArr = this.i;
            int length = pi0VarArr.length;
            xjcVarArr = this.c;
            if (i2 >= length) {
                break;
            }
            if (pi0VarArr[i2].a == -2) {
                xjcVarArr[i2] = null;
            }
            i2++;
        }
        b();
        this.n = opeVar;
        c();
        long jM = this.a.M((f55[]) opeVar.X, this.h, this.c, zArr, j);
        for (int i3 = 0; i3 < pi0VarArr.length; i3++) {
            if (pi0VarArr[i3].a == -2 && this.n.I(i3)) {
                xjcVarArr[i3] = new lw4();
            }
        }
        this.e = false;
        for (int i4 = 0; i4 < xjcVarArr.length; i4++) {
            if (xjcVarArr[i4] != null) {
                swb.h(opeVar.I(i4));
                if (pi0VarArr[i4].a != -2) {
                    this.e = true;
                }
            } else {
                swb.h(((f55[]) opeVar.X)[i4] == null);
            }
        }
        return jM;
    }

    public final void b() {
        if (this.l != null) {
            return;
        }
        int i = 0;
        while (true) {
            ope opeVar = this.n;
            if (i >= opeVar.b) {
                return;
            }
            boolean zI = opeVar.I(i);
            f55 f55Var = ((f55[]) this.n.X)[i];
            if (zI && f55Var != null) {
                f55Var.h();
            }
            i++;
        }
    }

    public final void c() {
        if (this.l != null) {
            return;
        }
        int i = 0;
        while (true) {
            ope opeVar = this.n;
            if (i >= opeVar.b) {
                return;
            }
            boolean zI = opeVar.I(i);
            f55 f55Var = ((f55[]) this.n.X)[i];
            if (zI && f55Var != null) {
                f55Var.e();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.d) {
            return this.f.b;
        }
        long jR = this.e ? this.a.r() : Long.MIN_VALUE;
        return jR == Long.MIN_VALUE ? this.f.e : jR;
    }

    public final long e() {
        return this.f.b + this.o;
    }

    public final void f() {
        b();
        r88 r88Var = this.a;
        try {
            boolean z = r88Var instanceof o03;
            pf8 pf8Var = this.k;
            if (z) {
                pf8Var.n(((o03) r88Var).a);
            } else {
                pf8Var.n(r88Var);
            }
        } catch (RuntimeException e) {
            oyb.b("Period release failed.", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0403  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ope g(float r25, defpackage.uje r26) {
        /*
            Method dump skipped, instructions count: 1237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t88.g(float, uje):ope");
    }

    public final void h() {
        r88 r88Var = this.a;
        if (r88Var instanceof o03) {
            long j = this.f.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            o03 o03Var = (o03) r88Var;
            o03Var.X = 0L;
            o03Var.Y = j;
        }
    }
}
