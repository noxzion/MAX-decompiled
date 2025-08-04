package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class qt0 implements i75, ay2 {
    public static final a84 y0;
    public static final le4 z0;
    public boolean X;
    public otf Y;
    public long Z;
    public final e75 a;
    public final int b;
    public final xu5 c;
    public final SparseArray o = new SparseArray();
    public vtc w0;
    public xu5[] x0;

    static {
        a84 a84Var = new a84();
        a84Var.b = new smc(9);
        y0 = a84Var;
        z0 = new le4();
    }

    public qt0(e75 e75Var, int i, xu5 xu5Var) {
        this.a = e75Var;
        this.b = i;
        this.c = xu5Var;
    }

    @Override // defpackage.i75
    /* renamed from: B */
    public final bpe mo130B(int i, int i2) {
        SparseArray sparseArray = this.o;
        ot0 ot0Var = (ot0) sparseArray.get(i);
        if (ot0Var == null) {
            oyb.k(this.x0 == null);
            ot0Var = new ot0(i, i2, i2 == this.b ? this.c : null);
            otf otfVar = this.Y;
            long j = this.Z;
            if (otfVar == null) {
                ot0Var.e = ot0Var.c;
            } else {
                ot0Var.f = j;
                bpe bpeVarN = otfVar.N(i2);
                ot0Var.e = bpeVarN;
                xu5 xu5Var = ot0Var.d;
                if (xu5Var != null) {
                    bpeVarN.e(xu5Var);
                }
            }
            sparseArray.put(i, ot0Var);
        }
        return ot0Var;
    }

    @Override // defpackage.i75
    public final void M(vtc vtcVar) {
        this.w0 = vtcVar;
    }

    public final cy2 a() {
        vtc vtcVar = this.w0;
        if (vtcVar instanceof cy2) {
            return (cy2) vtcVar;
        }
        return null;
    }

    public final void b(otf otfVar, long j, long j2) {
        this.Y = otfVar;
        this.Z = j2;
        boolean z = this.X;
        e75 e75Var = this.a;
        if (!z) {
            e75Var.S(this);
            if (j != -9223372036854775807L) {
                e75Var.d(0L, j);
            }
            this.X = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        e75Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.o;
            if (i >= sparseArray.size()) {
                return;
            }
            ot0 ot0Var = (ot0) sparseArray.valueAt(i);
            if (otfVar == null) {
                ot0Var.e = ot0Var.c;
            } else {
                ot0Var.f = j2;
                bpe bpeVarN = otfVar.N(ot0Var.a);
                ot0Var.e = bpeVarN;
                xu5 xu5Var = ot0Var.d;
                if (xu5Var != null) {
                    bpeVarN.e(xu5Var);
                }
            }
            i++;
        }
    }

    public final void c() {
        this.a.release();
    }

    @Override // defpackage.i75
    public final void w() {
        SparseArray sparseArray = this.o;
        xu5[] xu5VarArr = new xu5[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            xu5 xu5Var = ((ot0) sparseArray.valueAt(i)).d;
            oyb.l(xu5Var);
            xu5VarArr[i] = xu5Var;
        }
        this.x0 = xu5VarArr;
    }
}
