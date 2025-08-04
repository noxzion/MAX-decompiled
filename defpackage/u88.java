package defpackage;

import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;

/* loaded from: classes.dex */
public final class u88 {
    public final s88 a;
    public final Object b;
    public final yjc[] c;
    public boolean d;
    public boolean e;
    public x88 f;
    public boolean g;
    public final boolean[] h;
    public final qi0[] i;
    public final eu7 j;
    public final pf8 k;
    public u88 l;
    public woe m;
    public ope n;
    public long o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [p03] */
    public u88(qi0[] qi0VarArr, long j, eu7 eu7Var, l34 l34Var, pf8 pf8Var, x88 x88Var, ope opeVar) {
        this.i = qi0VarArr;
        this.o = j;
        this.j = eu7Var;
        this.k = pf8Var;
        se8 se8Var = x88Var.a;
        this.b = se8Var.a;
        this.f = x88Var;
        this.m = woe.d;
        this.n = opeVar;
        this.c = new yjc[qi0VarArr.length];
        this.h = new boolean[qi0VarArr.length];
        pf8Var.getClass();
        int i = uza.n;
        Pair pair = (Pair) se8Var.a;
        Object obj = pair.first;
        se8 se8VarA = se8Var.a(pair.second);
        nf8 nf8Var = (nf8) ((HashMap) pf8Var.d).get(obj);
        nf8Var.getClass();
        ((HashSet) pf8Var.f).add(nf8Var);
        lf8 lf8Var = (lf8) ((HashMap) pf8Var.e).get(nf8Var);
        if (lf8Var != null) {
            lf8Var.a.f(lf8Var.b);
        }
        nf8Var.c.add(se8VarA);
        gv7 gv7VarC = nf8Var.a.c(se8VarA, l34Var, x88Var.b);
        ((IdentityHashMap) pf8Var.c).put(gv7VarC, nf8Var);
        pf8Var.g();
        long j2 = x88Var.d;
        this.a = j2 != -9223372036854775807L ? new p03(gv7VarC, true, 0L, j2) : gv7VarC;
    }

    public final long a(ope opeVar, long j, boolean z, boolean[] zArr) {
        qi0[] qi0VarArr;
        yjc[] yjcVarArr;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= opeVar.b) {
                break;
            }
            if (z || !opeVar.G(this.n, i)) {
                z2 = false;
            }
            this.h[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            qi0VarArr = this.i;
            int length = qi0VarArr.length;
            yjcVarArr = this.c;
            if (i2 >= length) {
                break;
            }
            if (qi0VarArr[i2].b == -2) {
                yjcVarArr[i2] = null;
            }
            i2++;
        }
        b();
        this.n = opeVar;
        c();
        long jG = this.a.g((g55[]) opeVar.X, this.h, this.c, zArr, j);
        for (int i3 = 0; i3 < qi0VarArr.length; i3++) {
            if (qi0VarArr[i3].b == -2 && this.n.I(i3)) {
                yjcVarArr[i3] = new mw4();
            }
        }
        this.e = false;
        for (int i4 = 0; i4 < yjcVarArr.length; i4++) {
            if (yjcVarArr[i4] != null) {
                oyb.k(opeVar.I(i4));
                if (qi0VarArr[i4].b != -2) {
                    this.e = true;
                }
            } else {
                oyb.k(((g55[]) opeVar.X)[i4] == null);
            }
        }
        return jG;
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
            g55 g55Var = ((g55[]) this.n.X)[i];
            if (zI && g55Var != null) {
                g55Var.h();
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
            g55 g55Var = ((g55[]) this.n.X)[i];
            if (zI && g55Var != null) {
                g55Var.e();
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

    public final boolean f() {
        return this.d && (!this.e || this.a.r() == Long.MIN_VALUE);
    }

    public final void g() {
        b();
        s88 s88Var = this.a;
        try {
            boolean z = s88Var instanceof p03;
            pf8 pf8Var = this.k;
            if (z) {
                pf8Var.o(((p03) s88Var).a);
            } else {
                pf8Var.o(s88Var);
            }
        } catch (RuntimeException e) {
            ez3.B("Period release failed.", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0416  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ope h(float r32, defpackage.vje r33) {
        /*
            Method dump skipped, instructions count: 1667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u88.h(float, vje):ope");
    }

    public final void i() {
        s88 s88Var = this.a;
        if (s88Var instanceof p03) {
            long j = this.f.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            p03 p03Var = (p03) s88Var;
            p03Var.X = 0L;
            p03Var.Y = j;
        }
    }
}
