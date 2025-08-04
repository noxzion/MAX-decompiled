package defpackage;

/* loaded from: classes.dex */
public final class lv7 extends u83 {
    public final yh0 k;
    public final boolean l;
    public final sje m;
    public final pje n;
    public hv7 o;
    public fv7 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public lv7(yh0 yh0Var, boolean z) {
        boolean z2;
        this.k = yh0Var;
        if (z) {
            yh0Var.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new sje();
        this.n = new pje();
        yh0Var.getClass();
        this.o = new hv7(new jv7(yh0Var.f()), sje.G0, hv7.X);
    }

    @Override // defpackage.yh0
    public final j68 f() {
        return this.k.f();
    }

    @Override // defpackage.u83, defpackage.yh0
    public final void g() {
    }

    @Override // defpackage.yh0
    public final void i(bqe bqeVar) {
        this.j = bqeVar;
        this.i = mze.m(null);
        if (this.l) {
            return;
        }
        this.q = true;
        r(null, this.k);
    }

    @Override // defpackage.yh0
    public final void k(r88 r88Var) {
        fv7 fv7Var = (fv7) r88Var;
        if (fv7Var.X != null) {
            yh0 yh0Var = fv7Var.o;
            yh0Var.getClass();
            yh0Var.k(fv7Var.X);
        }
        if (r88Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.u83, defpackage.yh0
    public final void m() {
        this.r = false;
        this.q = false;
        super.m();
    }

    @Override // defpackage.u83
    public final re8 p(Object obj, re8 re8Var) {
        Object obj2 = re8Var.a;
        Object obj3 = this.o.o;
        if (obj3 != null && obj3.equals(obj2)) {
            obj2 = hv7.X;
        }
        return re8Var.b(obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u83
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(java.lang.Integer r15, defpackage.yh0 r16, defpackage.uje r17) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv7.q(java.lang.Integer, yh0, uje):void");
    }

    @Override // defpackage.yh0
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final fv7 a(re8 re8Var, l34 l34Var, long j) {
        fv7 fv7Var = new fv7(re8Var, l34Var, j);
        swb.h(fv7Var.o == null);
        yh0 yh0Var = this.k;
        fv7Var.o = yh0Var;
        if (this.r) {
            Object obj = this.o.o;
            Object obj2 = re8Var.a;
            if (obj != null && obj2.equals(hv7.X)) {
                obj2 = this.o.o;
            }
            re8 re8VarB = re8Var.b(obj2);
            long jA = fv7Var.a(j);
            yh0 yh0Var2 = fv7Var.o;
            yh0Var2.getClass();
            r88 r88VarA = yh0Var2.a(re8VarB, l34Var, jA);
            fv7Var.X = r88VarA;
            if (fv7Var.Y != null) {
                r88VarA.L(fv7Var, jA);
            }
        } else {
            this.p = fv7Var;
            if (!this.q) {
                this.q = true;
                r(null, yh0Var);
            }
        }
        return fv7Var;
    }

    public final void t(long j) {
        fv7 fv7Var = this.p;
        int iB = this.o.b(fv7Var.a.a);
        if (iB == -1) {
            return;
        }
        hv7 hv7Var = this.o;
        pje pjeVar = this.n;
        hv7Var.g(iB, pjeVar, false);
        long j2 = pjeVar.o;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        fv7Var.Z = j;
    }
}
