package defpackage;

/* loaded from: classes.dex */
public final class oj5 {
    public int a;
    public me3 d;
    public me3 e;
    public me3 f;
    public me3 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ qj5 r;
    public ff3 b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public oj5(qj5 qj5Var, int i, me3 me3Var, me3 me3Var2, me3 me3Var3, me3 me3Var4, int i2) {
        this.r = qj5Var;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.q = 0;
        this.a = i;
        this.d = me3Var;
        this.e = me3Var2;
        this.f = me3Var3;
        this.g = me3Var4;
        this.h = qj5Var.w0;
        this.i = qj5Var.s0;
        this.j = qj5Var.x0;
        this.k = qj5Var.t0;
        this.q = i2;
    }

    public final void a(ff3 ff3Var) {
        int i = this.a;
        qj5 qj5Var = this.r;
        if (i == 0) {
            int iU = qj5Var.U(ff3Var, this.q);
            if (ff3Var.p0[0] == 3) {
                this.p++;
                iU = 0;
            }
            this.l = iU + (ff3Var.g0 != 8 ? qj5Var.P0 : 0) + this.l;
            int iT = qj5Var.T(ff3Var, this.q);
            if (this.b == null || this.c < iT) {
                this.b = ff3Var;
                this.c = iT;
                this.m = iT;
            }
        } else {
            int iU2 = qj5Var.U(ff3Var, this.q);
            int iT2 = qj5Var.T(ff3Var, this.q);
            if (ff3Var.p0[1] == 3) {
                this.p++;
                iT2 = 0;
            }
            this.m = iT2 + (ff3Var.g0 != 8 ? qj5Var.Q0 : 0) + this.m;
            if (this.b == null || this.c < iU2) {
                this.b = ff3Var;
                this.c = iU2;
                this.l = iU2;
            }
        }
        this.o++;
    }

    public final void b(int i, boolean z, boolean z2) {
        qj5 qj5Var;
        int i2;
        int i3;
        int i4;
        ff3 ff3Var;
        int i5;
        char c;
        int i6;
        float f;
        float f2;
        int i7;
        float f3;
        int i8;
        int i9 = this.o;
        int i10 = 0;
        while (true) {
            qj5Var = this.r;
            if (i10 >= i9 || (i8 = this.n + i10) >= qj5Var.b1) {
                break;
            }
            ff3 ff3Var2 = qj5Var.a1[i8];
            if (ff3Var2 != null) {
                ff3Var2.D();
            }
            i10++;
        }
        if (i9 == 0 || this.b == null) {
            return;
        }
        boolean z3 = z2 && i == 0;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = this.n + (z ? (i9 - 1) - i13 : i13);
            if (i14 >= qj5Var.b1) {
                break;
            }
            ff3 ff3Var3 = qj5Var.a1[i14];
            if (ff3Var3 != null && ff3Var3.g0 == 0) {
                if (i11 == -1) {
                    i11 = i13;
                }
                i12 = i13;
            }
        }
        if (this.a != 0) {
            ff3 ff3Var4 = this.b;
            ff3Var4.i0 = qj5Var.D0;
            int i15 = this.h;
            if (i > 0) {
                i15 += qj5Var.P0;
            }
            me3 me3Var = ff3Var4.I;
            me3 me3Var2 = ff3Var4.K;
            if (z) {
                me3Var2.a(this.f, i15);
                if (z2) {
                    me3Var.a(this.d, this.j);
                }
                if (i > 0) {
                    this.f.d.I.a(me3Var2, 0);
                }
            } else {
                me3Var.a(this.d, i15);
                if (z2) {
                    me3Var2.a(this.f, this.j);
                }
                if (i > 0) {
                    this.d.d.K.a(me3Var, 0);
                }
            }
            ff3 ff3Var5 = null;
            for (int i16 = 0; i16 < i9; i16++) {
                int i17 = this.n + i16;
                if (i17 >= qj5Var.b1) {
                    return;
                }
                ff3 ff3Var6 = qj5Var.a1[i17];
                if (ff3Var6 != null) {
                    me3 me3Var3 = ff3Var6.J;
                    if (i16 == 0) {
                        ff3Var6.f(me3Var3, this.e, this.i);
                        int i18 = qj5Var.E0;
                        float f4 = qj5Var.K0;
                        if (this.n == 0) {
                            i4 = qj5Var.G0;
                            i2 = i18;
                            i3 = -1;
                            if (i4 != -1) {
                                f4 = qj5Var.M0;
                            }
                            ff3Var6.j0 = i4;
                            ff3Var6.e0 = f4;
                        } else {
                            i2 = i18;
                            i3 = -1;
                        }
                        if (!z2 || (i4 = qj5Var.I0) == i3) {
                            i4 = i2;
                        } else {
                            f4 = qj5Var.O0;
                        }
                        ff3Var6.j0 = i4;
                        ff3Var6.e0 = f4;
                    }
                    if (i16 == i9 - 1) {
                        ff3Var6.f(ff3Var6.L, this.g, this.k);
                    }
                    if (ff3Var5 != null) {
                        int i19 = qj5Var.Q0;
                        me3 me3Var4 = ff3Var5.L;
                        me3Var3.a(me3Var4, i19);
                        if (i16 == i11) {
                            int i20 = this.i;
                            if (me3Var3.h()) {
                                me3Var3.h = i20;
                            }
                        }
                        me3Var4.a(me3Var3, 0);
                        if (i16 == i12 + 1) {
                            int i21 = this.k;
                            if (me3Var4.h()) {
                                me3Var4.h = i21;
                            }
                        }
                    }
                    if (ff3Var6 != ff3Var4) {
                        me3 me3Var5 = ff3Var6.K;
                        me3 me3Var6 = ff3Var6.I;
                        if (z) {
                            int i22 = qj5Var.R0;
                            if (i22 == 0) {
                                me3Var5.a(me3Var2, 0);
                            } else if (i22 == 1) {
                                me3Var6.a(me3Var, 0);
                            } else if (i22 == 2) {
                                me3Var6.a(me3Var, 0);
                                me3Var5.a(me3Var2, 0);
                            }
                            ff3Var5 = ff3Var6;
                        } else {
                            int i23 = qj5Var.R0;
                            if (i23 == 0) {
                                me3Var6.a(me3Var, 0);
                            } else if (i23 == 1) {
                                me3Var5.a(me3Var2, 0);
                            } else if (i23 == 2) {
                                if (z3) {
                                    me3Var6.a(this.d, this.h);
                                    me3Var5.a(this.f, this.j);
                                } else {
                                    me3Var6.a(me3Var, 0);
                                    me3Var5.a(me3Var2, 0);
                                }
                            }
                            ff3Var5 = ff3Var6;
                        }
                    } else {
                        ff3Var5 = ff3Var6;
                    }
                }
            }
            return;
        }
        ff3 ff3Var7 = this.b;
        ff3Var7.j0 = qj5Var.E0;
        int i24 = this.i;
        if (i > 0) {
            i24 += qj5Var.Q0;
        }
        me3 me3Var7 = this.e;
        me3 me3Var8 = ff3Var7.J;
        me3Var8.a(me3Var7, i24);
        me3 me3Var9 = ff3Var7.L;
        if (z2) {
            me3Var9.a(this.g, this.k);
        }
        if (i > 0) {
            this.e.d.L.a(me3Var8, 0);
        }
        if (qj5Var.S0 != 3 || ff3Var7.E) {
            ff3Var = ff3Var7;
        } else {
            for (int i25 = 0; i25 < i9; i25++) {
                int i26 = this.n + (z ? (i9 - 1) - i25 : i25);
                if (i26 >= qj5Var.b1) {
                    break;
                }
                ff3Var = qj5Var.a1[i26];
                if (ff3Var.E) {
                    break;
                }
            }
            ff3Var = ff3Var7;
        }
        int i27 = 0;
        ff3 ff3Var8 = null;
        while (i27 < i9) {
            int i28 = z ? (i9 - 1) - i27 : i27;
            int i29 = this.n + i28;
            if (i29 >= qj5Var.b1) {
                return;
            }
            ff3 ff3Var9 = qj5Var.a1[i29];
            if (ff3Var9 == null) {
                i5 = i9;
                c = 3;
            } else {
                me3 me3Var10 = ff3Var9.I;
                if (i27 == 0) {
                    ff3Var9.f(me3Var10, this.d, this.h);
                }
                if (i28 == 0) {
                    int i30 = qj5Var.D0;
                    if (z) {
                        i6 = i30;
                        f = 1.0f - qj5Var.J0;
                    } else {
                        i6 = i30;
                        f = qj5Var.J0;
                    }
                    if (this.n == 0) {
                        int i31 = qj5Var.F0;
                        f2 = f;
                        if (i31 != -1) {
                            f3 = z ? 1.0f - qj5Var.L0 : qj5Var.L0;
                            i7 = i31;
                        }
                        ff3Var9.i0 = i7;
                        ff3Var9.d0 = f3;
                    } else {
                        f2 = f;
                    }
                    if (!z2 || (i7 = qj5Var.H0) == -1) {
                        i7 = i6;
                        f3 = f2;
                    } else {
                        f3 = z ? 1.0f - qj5Var.N0 : qj5Var.N0;
                    }
                    ff3Var9.i0 = i7;
                    ff3Var9.d0 = f3;
                }
                if (i27 == i9 - 1) {
                    i5 = i9;
                    ff3Var9.f(ff3Var9.K, this.f, this.j);
                } else {
                    i5 = i9;
                }
                if (ff3Var8 != null) {
                    int i32 = qj5Var.P0;
                    me3 me3Var11 = ff3Var8.K;
                    me3Var10.a(me3Var11, i32);
                    if (i27 == i11) {
                        int i33 = this.h;
                        if (me3Var10.h()) {
                            me3Var10.h = i33;
                        }
                    }
                    me3Var11.a(me3Var10, 0);
                    if (i27 == i12 + 1) {
                        int i34 = this.j;
                        if (me3Var11.h()) {
                            me3Var11.h = i34;
                        }
                    }
                }
                if (ff3Var9 != ff3Var7) {
                    int i35 = qj5Var.S0;
                    c = 3;
                    if (i35 == 3 && ff3Var.E && ff3Var9 != ff3Var && ff3Var9.E) {
                        ff3Var9.M.a(ff3Var.M, 0);
                    } else {
                        me3 me3Var12 = ff3Var9.J;
                        if (i35 != 0) {
                            me3 me3Var13 = ff3Var9.L;
                            if (i35 == 1) {
                                me3Var13.a(me3Var9, 0);
                            } else if (z3) {
                                me3Var12.a(this.e, this.i);
                                me3Var13.a(this.g, this.k);
                            } else {
                                me3Var12.a(me3Var8, 0);
                                me3Var13.a(me3Var9, 0);
                            }
                        } else {
                            me3Var12.a(me3Var8, 0);
                        }
                    }
                } else {
                    c = 3;
                }
                ff3Var8 = ff3Var9;
            }
            i27++;
            i9 = i5;
        }
    }

    public final int c() {
        return this.a == 1 ? this.m - this.r.Q0 : this.m;
    }

    public final int d() {
        return this.a == 0 ? this.l - this.r.P0 : this.l;
    }

    public final void e(int i) {
        qj5 qj5Var;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            qj5Var = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= qj5Var.b1) {
                break;
            }
            ff3 ff3Var = qj5Var.a1[i2];
            if (this.a == 0) {
                if (ff3Var != null) {
                    int[] iArr = ff3Var.p0;
                    if (iArr[0] == 3 && ff3Var.r == 0) {
                        qj5Var.W(1, i5, iArr[1], ff3Var.k(), ff3Var);
                    }
                }
            } else if (ff3Var != null) {
                int[] iArr2 = ff3Var.p0;
                if (iArr2[1] == 3 && ff3Var.s == 0) {
                    qj5Var.W(iArr2[0], ff3Var.q(), 1, i5, ff3Var);
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i7 = this.o;
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = this.n + i8;
            if (i9 >= qj5Var.b1) {
                return;
            }
            ff3 ff3Var2 = qj5Var.a1[i9];
            if (this.a == 0) {
                int iQ = ff3Var2.q();
                int i10 = qj5Var.P0;
                if (ff3Var2.g0 == 8) {
                    i10 = 0;
                }
                this.l = iQ + i10 + this.l;
                int iT = qj5Var.T(ff3Var2, this.q);
                if (this.b == null || this.c < iT) {
                    this.b = ff3Var2;
                    this.c = iT;
                    this.m = iT;
                }
            } else {
                int iU = qj5Var.U(ff3Var2, this.q);
                int iT2 = qj5Var.T(ff3Var2, this.q);
                int i11 = qj5Var.Q0;
                if (ff3Var2.g0 == 8) {
                    i11 = 0;
                }
                this.m = iT2 + i11 + this.m;
                if (this.b == null || this.c < iU) {
                    this.b = ff3Var2;
                    this.c = iU;
                    this.l = iU;
                }
            }
        }
    }

    public final void f(int i, me3 me3Var, me3 me3Var2, me3 me3Var3, me3 me3Var4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = me3Var;
        this.e = me3Var2;
        this.f = me3Var3;
        this.g = me3Var4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
