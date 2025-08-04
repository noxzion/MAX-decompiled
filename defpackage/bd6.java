package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class bd6 extends ff3 {
    public float q0 = -1.0f;
    public int r0 = -1;
    public int s0 = -1;
    public me3 t0 = this.J;
    public int u0 = 0;
    public boolean v0;

    public bd6() {
        this.R.clear();
        this.R.add(this.t0);
        int length = this.Q.length;
        for (int i = 0; i < length; i++) {
            this.Q[i] = this.t0;
        }
    }

    @Override // defpackage.ff3
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.ff3
    public final boolean B() {
        return this.v0;
    }

    @Override // defpackage.ff3
    public final void Q(id7 id7Var, boolean z) {
        if (this.T == null) {
            return;
        }
        me3 me3Var = this.t0;
        id7Var.getClass();
        int iN = id7.n(me3Var);
        if (this.u0 == 1) {
            this.Y = iN;
            this.Z = 0;
            L(this.T.k());
            O(0);
            return;
        }
        this.Y = 0;
        this.Z = iN;
        O(this.T.q());
        L(0);
    }

    public final void R(int i) {
        this.t0.l(i);
        this.v0 = true;
    }

    public final void S(int i) {
        if (this.u0 == i) {
            return;
        }
        this.u0 = i;
        ArrayList arrayList = this.R;
        arrayList.clear();
        if (this.u0 == 1) {
            this.t0 = this.I;
        } else {
            this.t0 = this.J;
        }
        arrayList.add(this.t0);
        me3[] me3VarArr = this.Q;
        int length = me3VarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            me3VarArr[i2] = this.t0;
        }
    }

    @Override // defpackage.ff3
    public final void b(id7 id7Var, boolean z) {
        gf3 gf3Var = (gf3) this.T;
        if (gf3Var == null) {
            return;
        }
        Object objI = gf3Var.i(2);
        Object objI2 = gf3Var.i(4);
        ff3 ff3Var = this.T;
        boolean z2 = ff3Var != null && ff3Var.p0[0] == 2;
        if (this.u0 == 0) {
            objI = gf3Var.i(3);
            objI2 = gf3Var.i(5);
            ff3 ff3Var2 = this.T;
            z2 = ff3Var2 != null && ff3Var2.p0[1] == 2;
        }
        if (this.v0) {
            me3 me3Var = this.t0;
            if (me3Var.c) {
                nld nldVarK = id7Var.k(me3Var);
                id7Var.d(nldVarK, this.t0.d());
                if (this.r0 != -1) {
                    if (z2) {
                        id7Var.f(id7Var.k(objI2), nldVarK, 0, 5);
                    }
                } else if (this.s0 != -1 && z2) {
                    nld nldVarK2 = id7Var.k(objI2);
                    id7Var.f(nldVarK, id7Var.k(objI), 0, 5);
                    id7Var.f(nldVarK2, nldVarK, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            nld nldVarK3 = id7Var.k(this.t0);
            id7Var.e(nldVarK3, id7Var.k(objI), this.r0, 8);
            if (z2) {
                id7Var.f(id7Var.k(objI2), nldVarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.s0 != -1) {
            nld nldVarK4 = id7Var.k(this.t0);
            nld nldVarK5 = id7Var.k(objI2);
            id7Var.e(nldVarK4, nldVarK5, -this.s0, 8);
            if (z2) {
                id7Var.f(nldVarK4, id7Var.k(objI), 0, 5);
                id7Var.f(nldVarK5, nldVarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.q0 != -1.0f) {
            nld nldVarK6 = id7Var.k(this.t0);
            nld nldVarK7 = id7Var.k(objI2);
            float f = this.q0;
            as asVarL = id7Var.l();
            asVarL.d.j(nldVarK6, -1.0f);
            asVarL.d.j(nldVarK7, f);
            id7Var.c(asVarL);
        }
    }

    @Override // defpackage.ff3
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ff3
    public final me3 i(int i) {
        int iT = hr1.t(i);
        if (iT != 1) {
            if (iT != 2) {
                if (iT != 3) {
                    if (iT != 4) {
                        return null;
                    }
                }
            }
            if (this.u0 == 0) {
                return this.t0;
            }
            return null;
        }
        if (this.u0 == 1) {
            return this.t0;
        }
        return null;
    }
}
