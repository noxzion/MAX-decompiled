package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qj5 extends qf6 {
    public int A0;
    public sj0 B0;
    public ghb C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public float O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ArrayList W0;
    public ff3[] X0;
    public ff3[] Y0;
    public int[] Z0;
    public ff3[] a1;
    public int b1;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public boolean y0;
    public int z0;

    @Override // defpackage.qf6
    public final void S() {
        for (int i = 0; i < this.r0; i++) {
            ff3 ff3Var = this.q0[i];
            if (ff3Var != null) {
                ff3Var.F = true;
            }
        }
    }

    public final int T(ff3 ff3Var, int i) {
        if (ff3Var == null) {
            return 0;
        }
        int[] iArr = ff3Var.p0;
        if (iArr[1] == 3) {
            int i2 = ff3Var.s;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (ff3Var.z * i);
                if (i3 != ff3Var.k()) {
                    ff3Var.g = true;
                    W(iArr[0], ff3Var.q(), 1, i3, ff3Var);
                }
                return i3;
            }
            if (i2 == 1) {
                return ff3Var.k();
            }
            if (i2 == 3) {
                return (int) ((ff3Var.q() * ff3Var.W) + 0.5f);
            }
        }
        return ff3Var.k();
    }

    public final int U(ff3 ff3Var, int i) {
        if (ff3Var == null) {
            return 0;
        }
        int[] iArr = ff3Var.p0;
        if (iArr[0] == 3) {
            int i2 = ff3Var.r;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (ff3Var.w * i);
                if (i3 != ff3Var.q()) {
                    ff3Var.g = true;
                    W(1, i3, iArr[1], ff3Var.k(), ff3Var);
                }
                return i3;
            }
            if (i2 == 1) {
                return ff3Var.q();
            }
            if (i2 == 3) {
                return (int) ((ff3Var.k() * ff3Var.W) + 0.5f);
            }
        }
        return ff3Var.q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:282:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V(int r40, int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 1960
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj5.V(int, int, int, int):void");
    }

    public final void W(int i, int i2, int i3, int i4, ff3 ff3Var) {
        ghb ghbVar;
        ff3 ff3Var2;
        while (true) {
            ghbVar = this.C0;
            if (ghbVar != null || (ff3Var2 = this.T) == null) {
                break;
            } else {
                this.C0 = ((gf3) ff3Var2).u0;
            }
        }
        sj0 sj0Var = this.B0;
        sj0Var.b = i;
        sj0Var.d = i3;
        sj0Var.e = i2;
        sj0Var.f = i4;
        ghbVar.c(ff3Var, sj0Var);
        ff3Var.O(sj0Var.g);
        ff3Var.L(sj0Var.h);
        ff3Var.E = sj0Var.c;
        ff3Var.I(sj0Var.i);
    }

    @Override // defpackage.ff3
    public final void b(id7 id7Var, boolean z) {
        ff3 ff3Var;
        float f;
        int i;
        super.b(id7Var, z);
        ff3 ff3Var2 = this.T;
        boolean z2 = ff3Var2 != null && ((gf3) ff3Var2).v0;
        int i2 = this.T0;
        ArrayList arrayList = this.W0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((oj5) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((oj5) arrayList.get(i4)).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.Z0 != null && this.Y0 != null && this.X0 != null) {
                for (int i5 = 0; i5 < this.b1; i5++) {
                    this.a1[i5].D();
                }
                int[] iArr = this.Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.J0;
                ff3 ff3Var3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.J0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    ff3 ff3Var4 = this.Y0[i];
                    if (ff3Var4 != null && ff3Var4.g0 != 8) {
                        me3 me3Var = ff3Var4.I;
                        if (i8 == 0) {
                            ff3Var4.f(me3Var, this.I, this.w0);
                            ff3Var4.i0 = this.D0;
                            ff3Var4.d0 = f;
                        }
                        if (i8 == i6 - 1) {
                            ff3Var4.f(ff3Var4.K, this.K, this.x0);
                        }
                        if (i8 > 0 && ff3Var3 != null) {
                            int i9 = this.P0;
                            me3 me3Var2 = ff3Var3.K;
                            ff3Var4.f(me3Var, me3Var2, i9);
                            ff3Var3.f(me3Var2, me3Var, 0);
                        }
                        ff3Var3 = ff3Var4;
                    }
                    i8++;
                    f2 = f;
                }
                for (int i10 = 0; i10 < i7; i10++) {
                    ff3 ff3Var5 = this.X0[i10];
                    if (ff3Var5 != null && ff3Var5.g0 != 8) {
                        me3 me3Var3 = ff3Var5.J;
                        if (i10 == 0) {
                            ff3Var5.f(me3Var3, this.J, this.s0);
                            ff3Var5.j0 = this.E0;
                            ff3Var5.e0 = this.K0;
                        }
                        if (i10 == i7 - 1) {
                            ff3Var5.f(ff3Var5.L, this.L, this.t0);
                        }
                        if (i10 > 0 && ff3Var3 != null) {
                            int i11 = this.Q0;
                            me3 me3Var4 = ff3Var3.L;
                            ff3Var5.f(me3Var3, me3Var4, i11);
                            ff3Var3.f(me3Var4, me3Var3, 0);
                        }
                        ff3Var3 = ff3Var5;
                    }
                }
                for (int i12 = 0; i12 < i6; i12++) {
                    for (int i13 = 0; i13 < i7; i13++) {
                        int i14 = (i13 * i6) + i12;
                        if (this.V0 == 1) {
                            i14 = (i12 * i7) + i13;
                        }
                        ff3[] ff3VarArr = this.a1;
                        if (i14 < ff3VarArr.length && (ff3Var = ff3VarArr[i14]) != null && ff3Var.g0 != 8) {
                            ff3 ff3Var6 = this.Y0[i12];
                            ff3 ff3Var7 = this.X0[i13];
                            if (ff3Var != ff3Var6) {
                                ff3Var.f(ff3Var.I, ff3Var6.I, 0);
                                ff3Var.f(ff3Var.K, ff3Var6.K, 0);
                            }
                            if (ff3Var != ff3Var7) {
                                ff3Var.f(ff3Var.J, ff3Var7.J, 0);
                                ff3Var.f(ff3Var.L, ff3Var7.L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((oj5) arrayList.get(0)).b(0, z2, true);
        }
        this.y0 = false;
    }
}
