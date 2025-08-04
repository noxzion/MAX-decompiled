package defpackage;

/* loaded from: classes.dex */
public final class jg0 extends qf6 {
    public int s0;
    public boolean t0;
    public int u0;
    public boolean v0;

    @Override // defpackage.ff3
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.ff3
    public final boolean B() {
        return this.v0;
    }

    public final boolean T() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.r0;
            if (i4 >= i) {
                break;
            }
            ff3 ff3Var = this.q0[i4];
            if ((this.t0 || ff3Var.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && !ff3Var.A()) || (((i3 = this.s0) == 2 || i3 == 3) && !ff3Var.B()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.r0; i5++) {
            ff3 ff3Var2 = this.q0[i5];
            if (this.t0 || ff3Var2.c()) {
                if (!z2) {
                    int i6 = this.s0;
                    if (i6 == 0) {
                        iMax = ff3Var2.i(2).d();
                    } else if (i6 == 1) {
                        iMax = ff3Var2.i(4).d();
                    } else if (i6 == 2) {
                        iMax = ff3Var2.i(3).d();
                    } else if (i6 == 3) {
                        iMax = ff3Var2.i(5).d();
                    }
                    z2 = true;
                }
                int i7 = this.s0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, ff3Var2.i(2).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, ff3Var2.i(4).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, ff3Var2.i(3).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, ff3Var2.i(5).d());
                }
            }
        }
        int i8 = iMax + this.u0;
        int i9 = this.s0;
        if (i9 == 0 || i9 == 1) {
            J(i8, i8);
        } else {
            K(i8, i8);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i = this.s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.ff3
    public final void b(id7 id7Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        me3[] me3VarArr = this.Q;
        me3 me3Var = this.I;
        me3VarArr[0] = me3Var;
        me3 me3Var2 = this.J;
        int i3 = 2;
        me3VarArr[2] = me3Var2;
        me3 me3Var3 = this.K;
        me3VarArr[1] = me3Var3;
        me3 me3Var4 = this.L;
        me3VarArr[3] = me3Var4;
        for (me3 me3Var5 : me3VarArr) {
            me3Var5.i = id7Var.k(me3Var5);
        }
        int i4 = this.s0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        me3 me3Var6 = me3VarArr[i4];
        if (!this.v0) {
            T();
        }
        if (this.v0) {
            this.v0 = false;
            int i5 = this.s0;
            if (i5 == 0 || i5 == 1) {
                id7Var.d(me3Var.i, this.Y);
                id7Var.d(me3Var3.i, this.Y);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    id7Var.d(me3Var2.i, this.Z);
                    id7Var.d(me3Var4.i, this.Z);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.r0; i6++) {
            ff3 ff3Var = this.q0[i6];
            if ((this.t0 || ff3Var.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && ff3Var.p0[0] == 3 && ff3Var.I.f != null && ff3Var.K.f != null) || ((i2 == 2 || i2 == 3) && ff3Var.p0[1] == 3 && ff3Var.J.f != null && ff3Var.L.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = me3Var.g() || me3Var3.g();
        boolean z4 = me3Var2.g() || me3Var4.g();
        int i7 = (z2 || !(((i = this.s0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.r0) {
            ff3 ff3Var2 = this.q0[i8];
            if (this.t0 || ff3Var2.c()) {
                nld nldVarK = id7Var.k(ff3Var2.Q[this.s0]);
                int i9 = this.s0;
                me3 me3Var7 = ff3Var2.Q[i9];
                me3Var7.i = nldVarK;
                me3 me3Var8 = me3Var7.f;
                int i10 = (me3Var8 == null || me3Var8.d != this) ? 0 : me3Var7.g;
                if (i9 == 0 || i9 == i3) {
                    nld nldVar = me3Var6.i;
                    int i11 = this.u0 - i10;
                    as asVarL = id7Var.l();
                    nld nldVarM = id7Var.m();
                    nldVarM.o = 0;
                    asVarL.c(nldVar, nldVarK, nldVarM, i11);
                    id7Var.c(asVarL);
                } else {
                    nld nldVar2 = me3Var6.i;
                    int i12 = this.u0 + i10;
                    as asVarL2 = id7Var.l();
                    nld nldVarM2 = id7Var.m();
                    nldVarM2.o = 0;
                    asVarL2.b(nldVar2, nldVarK, nldVarM2, i12);
                    id7Var.c(asVarL2);
                }
                id7Var.e(me3Var6.i, nldVarK, this.u0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.s0;
        if (i13 == 0) {
            id7Var.e(me3Var3.i, me3Var.i, 0, 8);
            id7Var.e(me3Var.i, this.T.K.i, 0, 4);
            id7Var.e(me3Var.i, this.T.I.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            id7Var.e(me3Var.i, me3Var3.i, 0, 8);
            id7Var.e(me3Var.i, this.T.I.i, 0, 4);
            id7Var.e(me3Var.i, this.T.K.i, 0, 0);
        } else if (i13 == 2) {
            id7Var.e(me3Var4.i, me3Var2.i, 0, 8);
            id7Var.e(me3Var2.i, this.T.L.i, 0, 4);
            id7Var.e(me3Var2.i, this.T.J.i, 0, 0);
        } else if (i13 == 3) {
            id7Var.e(me3Var2.i, me3Var4.i, 0, 8);
            id7Var.e(me3Var2.i, this.T.J.i, 0, 4);
            id7Var.e(me3Var2.i, this.T.L.i, 0, 0);
        }
    }

    @Override // defpackage.ff3
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ff3
    public final String toString() {
        String strL = wn6.l(new StringBuilder("[Barrier] "), this.h0, " {");
        for (int i = 0; i < this.r0; i++) {
            ff3 ff3Var = this.q0[i];
            if (i > 0) {
                strL = hr1.g(strL, ", ");
            }
            StringBuilder sbL = hr1.l(strL);
            sbL.append(ff3Var.h0);
            strL = sbL.toString();
        }
        return hr1.g(strL, "}");
    }
}
