package defpackage;

/* loaded from: classes.dex */
public abstract class lrf implements pe4 {
    public int a;
    public ff3 b;
    public hic c;
    public int d;
    public final ch4 e = new ch4(this);
    public int f = 0;
    public boolean g = false;
    public final se4 h = new se4(this);
    public final se4 i = new se4(this);
    public int j = 1;

    public lrf(ff3 ff3Var) {
        this.b = ff3Var;
    }

    public static void b(se4 se4Var, se4 se4Var2, int i) {
        se4Var.l.add(se4Var2);
        se4Var.f = i;
        se4Var2.k.add(se4Var);
    }

    public static se4 h(me3 me3Var) {
        me3 me3Var2 = me3Var.f;
        if (me3Var2 == null) {
            return null;
        }
        int iT = hr1.t(me3Var2.e);
        ff3 ff3Var = me3Var2.d;
        if (iT == 1) {
            return ff3Var.d.h;
        }
        if (iT == 2) {
            return ff3Var.e.h;
        }
        if (iT == 3) {
            return ff3Var.d.i;
        }
        if (iT == 4) {
            return ff3Var.e.i;
        }
        if (iT != 5) {
            return null;
        }
        return ff3Var.e.k;
    }

    public static se4 i(me3 me3Var, int i) {
        me3 me3Var2 = me3Var.f;
        if (me3Var2 == null) {
            return null;
        }
        ff3 ff3Var = me3Var2.d;
        lrf lrfVar = i == 0 ? ff3Var.d : ff3Var.e;
        int iT = hr1.t(me3Var2.e);
        if (iT == 1 || iT == 2) {
            return lrfVar.h;
        }
        if (iT == 3 || iT == 4) {
            return lrfVar.i;
        }
        return null;
    }

    public final void c(se4 se4Var, se4 se4Var2, int i, ch4 ch4Var) {
        se4Var.l.add(se4Var2);
        se4Var.l.add(this.e);
        se4Var.h = i;
        se4Var.i = ch4Var;
        se4Var2.k.add(se4Var);
        ch4Var.k.add(se4Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            ff3 ff3Var = this.b;
            int i3 = ff3Var.v;
            iMax = Math.max(ff3Var.u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            ff3 ff3Var2 = this.b;
            int i4 = ff3Var2.y;
            iMax = Math.max(ff3Var2.x, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    public long j() {
        if (this.e.j) {
            return r2.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(defpackage.me3 r12, defpackage.me3 r13, int r14) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lrf.l(me3, me3, int):void");
    }
}
