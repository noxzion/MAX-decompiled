package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class pt0 implements h75 {
    public static final le4 y0 = new le4();
    public boolean X;
    public afc Y;
    public long Z;
    public final d75 a;
    public final int b;
    public final vu5 c;
    public final SparseArray o = new SparseArray();
    public utc w0;
    public vu5[] x0;

    public pt0(d75 d75Var, int i, vu5 vu5Var) {
        this.a = d75Var;
        this.b = i;
        this.c = vu5Var;
    }

    @Override // defpackage.h75
    public final ape B(int i, int i2) {
        ape xp4Var;
        SparseArray sparseArray = this.o;
        nt0 nt0Var = (nt0) sparseArray.get(i);
        if (nt0Var == null) {
            int i3 = 0;
            swb.h(this.x0 == null);
            nt0Var = new nt0(i, i2, i2 == this.b ? this.c : null);
            afc afcVar = this.Y;
            long j = this.Z;
            if (afcVar == null) {
                nt0Var.e = nt0Var.c;
            } else {
                nt0Var.f = j;
                while (true) {
                    int[] iArr = (int[]) afcVar.a;
                    if (i3 >= iArr.length) {
                        xp4Var = new xp4();
                        break;
                    }
                    if (nt0Var.a == iArr[i3]) {
                        xp4Var = ((vjc[]) afcVar.b)[i3];
                        break;
                    }
                    i3++;
                }
                nt0Var.e = xp4Var;
                vu5 vu5Var = nt0Var.d;
                if (vu5Var != null) {
                    xp4Var.d(vu5Var);
                }
            }
            sparseArray.put(i, nt0Var);
        }
        return nt0Var;
    }

    @Override // defpackage.h75
    public final void K(utc utcVar) {
        this.w0 = utcVar;
    }

    public final by2 a() {
        utc utcVar = this.w0;
        if (utcVar instanceof by2) {
            return (by2) utcVar;
        }
        return null;
    }

    public final void b(afc afcVar, long j, long j2) {
        ape xp4Var;
        this.Y = afcVar;
        this.Z = j2;
        boolean z = this.X;
        d75 d75Var = this.a;
        if (!z) {
            d75Var.g(this);
            if (j != -9223372036854775807L) {
                d75Var.d(0L, j);
            }
            this.X = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        d75Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.o;
            if (i >= sparseArray.size()) {
                return;
            }
            nt0 nt0Var = (nt0) sparseArray.valueAt(i);
            if (afcVar == null) {
                nt0Var.e = nt0Var.c;
            } else {
                nt0Var.f = j2;
                int i2 = 0;
                while (true) {
                    int[] iArr = (int[]) afcVar.a;
                    if (i2 >= iArr.length) {
                        xp4Var = new xp4();
                        break;
                    }
                    if (nt0Var.a == iArr[i2]) {
                        xp4Var = ((vjc[]) afcVar.b)[i2];
                        break;
                    }
                    i2++;
                }
                nt0Var.e = xp4Var;
                vu5 vu5Var = nt0Var.d;
                if (vu5Var != null) {
                    xp4Var.d(vu5Var);
                }
            }
            i++;
        }
    }

    public final void c() {
        this.a.release();
    }

    @Override // defpackage.h75
    public final void w() {
        SparseArray sparseArray = this.o;
        vu5[] vu5VarArr = new vu5[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            vu5 vu5Var = ((nt0) sparseArray.valueAt(i)).d;
            swb.i(vu5Var);
            vu5VarArr[i] = vu5Var;
        }
        this.x0 = vu5VarArr;
    }
}
