package defpackage;

/* loaded from: classes.dex */
public final class xna implements qse {
    public final xs4 a;
    public final wx1 b = new wx1(new byte[10], 10, 1, (byte) 0);
    public int c = 0;
    public int d;
    public bke e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    public xna(xs4 xs4Var) {
        this.a = xs4Var;
    }

    @Override // defpackage.qse
    public final void a() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.a();
    }

    @Override // defpackage.qse
    public final void b(bke bkeVar, h75 h75Var, pse pseVar) {
        this.e = bkeVar;
        this.a.l(h75Var, pseVar);
    }

    @Override // defpackage.qse
    public final void c(int i, yze yzeVar) {
        int i2;
        int i3;
        swb.i(this.e);
        int i4 = i & 1;
        xs4 xs4Var = this.a;
        int i5 = 2;
        if (i4 != 0) {
            int i6 = this.c;
            if (i6 != 0 && i6 != 1 && i6 != 2) {
                if (i6 != 3) {
                    throw new IllegalStateException();
                }
                xs4Var.i();
            }
            this.c = 1;
            this.d = 0;
        }
        int i7 = i;
        while (yzeVar.c() > 0) {
            int i8 = this.c;
            if (i8 != 0) {
                wx1 wx1Var = this.b;
                if (i8 != 1) {
                    if (i8 == i5) {
                        if (d(yzeVar, wx1Var.b, Math.min(10, this.i)) && d(yzeVar, null, this.i)) {
                            wx1Var.q(0);
                            this.l = -9223372036854775807L;
                            if (this.f) {
                                wx1Var.t(4);
                                wx1Var.t(1);
                                wx1Var.t(1);
                                long jI = (wx1Var.i(3) << 30) | (wx1Var.i(15) << 15) | wx1Var.i(15);
                                wx1Var.t(1);
                                if (!this.h && this.g) {
                                    wx1Var.t(4);
                                    wx1Var.t(1);
                                    wx1Var.t(1);
                                    wx1Var.t(1);
                                    this.e.b((wx1Var.i(15) << 15) | (wx1Var.i(3) << 30) | wx1Var.i(15));
                                    this.h = true;
                                }
                                this.l = this.e.b(jI);
                            }
                            i7 |= this.k ? 4 : 0;
                            xs4Var.h(i7, this.l);
                            this.c = 3;
                            this.d = 0;
                            i5 = 2;
                        }
                    } else {
                        if (i8 != 3) {
                            throw new IllegalStateException();
                        }
                        int iC = yzeVar.c();
                        int i9 = this.j;
                        int i10 = i9 == -1 ? 0 : iC - i9;
                        if (i10 > 0) {
                            iC -= i10;
                            yzeVar.G(yzeVar.b + iC);
                        }
                        xs4Var.g(yzeVar);
                        int i11 = this.j;
                        if (i11 != -1) {
                            int i12 = i11 - iC;
                            this.j = i12;
                            if (i12 == 0) {
                                xs4Var.i();
                                this.c = 1;
                                this.d = 0;
                            }
                        }
                    }
                    i2 = i5;
                } else if (d(yzeVar, wx1Var.b, 9)) {
                    wx1Var.q(0);
                    if (wx1Var.i(24) != 1) {
                        this.j = -1;
                        i3 = 0;
                        i2 = 2;
                    } else {
                        wx1Var.t(8);
                        int i13 = wx1Var.i(16);
                        wx1Var.t(5);
                        this.k = wx1Var.h();
                        i2 = 2;
                        wx1Var.t(2);
                        this.f = wx1Var.h();
                        this.g = wx1Var.h();
                        wx1Var.t(6);
                        int i14 = wx1Var.i(8);
                        this.i = i14;
                        if (i13 == 0) {
                            this.j = -1;
                        } else {
                            int i15 = (i13 - 3) - i14;
                            this.j = i15;
                            if (i15 < 0) {
                                this.j = -1;
                            }
                        }
                        i3 = 2;
                    }
                    this.c = i3;
                    this.d = 0;
                } else {
                    i2 = 2;
                }
            } else {
                i2 = i5;
                yzeVar.I(yzeVar.c());
            }
            i5 = i2;
        }
    }

    public final boolean d(yze yzeVar, byte[] bArr, int i) {
        int iMin = Math.min(yzeVar.c(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            yzeVar.I(iMin);
        } else {
            yzeVar.g(this.d, bArr, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }
}
