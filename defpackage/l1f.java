package defpackage;

/* loaded from: classes.dex */
public final class l1f extends lrf {
    public se4 k;
    public lj0 l;

    @Override // defpackage.pe4
    public final void a(pe4 pe4Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (hr1.t(this.j) == 3) {
            ff3 ff3Var = this.b;
            l(ff3Var.J, ff3Var.L, 1);
            return;
        }
        ch4 ch4Var = this.e;
        if (ch4Var.c && !ch4Var.j && this.d == 3) {
            ff3 ff3Var2 = this.b;
            int i2 = ff3Var2.s;
            if (i2 == 2) {
                ff3 ff3Var3 = ff3Var2.T;
                if (ff3Var3 != null) {
                    if (ff3Var3.e.e.j) {
                        ch4Var.d((int) ((r5.g * ff3Var2.z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                ch4 ch4Var2 = ff3Var2.d.e;
                if (ch4Var2.j) {
                    int i3 = ff3Var2.X;
                    if (i3 == -1) {
                        f = ch4Var2.g;
                        f2 = ff3Var2.W;
                    } else if (i3 == 0) {
                        f3 = ch4Var2.g * ff3Var2.W;
                        i = (int) (f3 + 0.5f);
                        ch4Var.d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        ch4Var.d(i);
                    } else {
                        f = ch4Var2.g;
                        f2 = ff3Var2.W;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    ch4Var.d(i);
                }
            }
        }
        se4 se4Var = this.h;
        if (se4Var.c) {
            se4 se4Var2 = this.i;
            if (se4Var2.c) {
                if (se4Var.j && se4Var2.j && ch4Var.j) {
                    return;
                }
                if (!ch4Var.j && this.d == 3) {
                    ff3 ff3Var4 = this.b;
                    if (ff3Var4.r == 0 && !ff3Var4.y()) {
                        se4 se4Var3 = (se4) se4Var.l.get(0);
                        se4 se4Var4 = (se4) se4Var2.l.get(0);
                        int i4 = se4Var3.g + se4Var.f;
                        int i5 = se4Var4.g + se4Var2.f;
                        se4Var.d(i4);
                        se4Var2.d(i5);
                        ch4Var.d(i5 - i4);
                        return;
                    }
                }
                if (!ch4Var.j && this.d == 3 && this.a == 1 && se4Var.l.size() > 0 && se4Var2.l.size() > 0) {
                    se4 se4Var5 = (se4) se4Var.l.get(0);
                    int i6 = (((se4) se4Var2.l.get(0)).g + se4Var2.f) - (se4Var5.g + se4Var.f);
                    int i7 = ch4Var.m;
                    if (i6 < i7) {
                        ch4Var.d(i6);
                    } else {
                        ch4Var.d(i7);
                    }
                }
                if (ch4Var.j && se4Var.l.size() > 0 && se4Var2.l.size() > 0) {
                    se4 se4Var6 = (se4) se4Var.l.get(0);
                    se4 se4Var7 = (se4) se4Var2.l.get(0);
                    int i8 = se4Var6.g;
                    int i9 = se4Var.f + i8;
                    int i10 = se4Var7.g;
                    int i11 = se4Var2.f + i10;
                    float f4 = this.b.e0;
                    if (se4Var6 == se4Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    se4Var.d((int) ((((i10 - i8) - ch4Var.g) * f4) + i8 + 0.5f));
                    se4Var2.d(se4Var.g + ch4Var.g);
                }
            }
        }
    }

    @Override // defpackage.lrf
    public final void d() {
        ff3 ff3Var;
        ff3 ff3Var2;
        ff3 ff3Var3;
        ff3 ff3Var4;
        ff3 ff3Var5 = this.b;
        boolean z = ff3Var5.a;
        ch4 ch4Var = this.e;
        if (z) {
            ch4Var.d(ff3Var5.k());
        }
        boolean z2 = ch4Var.j;
        se4 se4Var = this.i;
        se4 se4Var2 = this.h;
        if (!z2) {
            ff3 ff3Var6 = this.b;
            this.d = ff3Var6.p0[1];
            if (ff3Var6.E) {
                this.l = new lj0(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (ff3Var4 = this.b.T) != null && ff3Var4.p0[1] == 1) {
                    int iK = (ff3Var4.k() - this.b.J.e()) - this.b.L.e();
                    lrf.b(se4Var2, ff3Var4.e.h, this.b.J.e());
                    lrf.b(se4Var, ff3Var4.e.i, -this.b.L.e());
                    ch4Var.d(iK);
                    return;
                }
                if (i == 1) {
                    ch4Var.d(this.b.k());
                }
            }
        } else if (this.d == 4 && (ff3Var2 = (ff3Var = this.b).T) != null && ff3Var2.p0[1] == 1) {
            lrf.b(se4Var2, ff3Var2.e.h, ff3Var.J.e());
            lrf.b(se4Var, ff3Var2.e.i, -this.b.L.e());
            return;
        }
        boolean z3 = ch4Var.j;
        se4 se4Var3 = this.k;
        if (z3) {
            ff3 ff3Var7 = this.b;
            if (ff3Var7.a) {
                me3[] me3VarArr = ff3Var7.Q;
                me3 me3Var = me3VarArr[2];
                me3 me3Var2 = me3Var.f;
                if (me3Var2 != null && me3VarArr[3].f != null) {
                    if (ff3Var7.y()) {
                        se4Var2.f = this.b.Q[2].e();
                        se4Var.f = -this.b.Q[3].e();
                    } else {
                        se4 se4VarH = lrf.h(this.b.Q[2]);
                        if (se4VarH != null) {
                            lrf.b(se4Var2, se4VarH, this.b.Q[2].e());
                        }
                        se4 se4VarH2 = lrf.h(this.b.Q[3]);
                        if (se4VarH2 != null) {
                            lrf.b(se4Var, se4VarH2, -this.b.Q[3].e());
                        }
                        se4Var2.b = true;
                        se4Var.b = true;
                    }
                    ff3 ff3Var8 = this.b;
                    if (ff3Var8.E) {
                        lrf.b(se4Var3, se4Var2, ff3Var8.a0);
                        return;
                    }
                    return;
                }
                if (me3Var2 != null) {
                    se4 se4VarH3 = lrf.h(me3Var);
                    if (se4VarH3 != null) {
                        lrf.b(se4Var2, se4VarH3, this.b.Q[2].e());
                        lrf.b(se4Var, se4Var2, ch4Var.g);
                        ff3 ff3Var9 = this.b;
                        if (ff3Var9.E) {
                            lrf.b(se4Var3, se4Var2, ff3Var9.a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                me3 me3Var3 = me3VarArr[3];
                if (me3Var3.f != null) {
                    se4 se4VarH4 = lrf.h(me3Var3);
                    if (se4VarH4 != null) {
                        lrf.b(se4Var, se4VarH4, -this.b.Q[3].e());
                        lrf.b(se4Var2, se4Var, -ch4Var.g);
                    }
                    ff3 ff3Var10 = this.b;
                    if (ff3Var10.E) {
                        lrf.b(se4Var3, se4Var2, ff3Var10.a0);
                        return;
                    }
                    return;
                }
                me3 me3Var4 = me3VarArr[4];
                if (me3Var4.f != null) {
                    se4 se4VarH5 = lrf.h(me3Var4);
                    if (se4VarH5 != null) {
                        lrf.b(se4Var3, se4VarH5, 0);
                        lrf.b(se4Var2, se4Var3, -this.b.a0);
                        lrf.b(se4Var, se4Var2, ch4Var.g);
                        return;
                    }
                    return;
                }
                if ((ff3Var7 instanceof qf6) || ff3Var7.T == null || ff3Var7.i(7).f != null) {
                    return;
                }
                ff3 ff3Var11 = this.b;
                lrf.b(se4Var2, ff3Var11.T.e.h, ff3Var11.s());
                lrf.b(se4Var, se4Var2, ch4Var.g);
                ff3 ff3Var12 = this.b;
                if (ff3Var12.E) {
                    lrf.b(se4Var3, se4Var2, ff3Var12.a0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            ch4Var.b(this);
        } else {
            ff3 ff3Var13 = this.b;
            int i2 = ff3Var13.s;
            if (i2 == 2) {
                ff3 ff3Var14 = ff3Var13.T;
                if (ff3Var14 != null) {
                    ch4 ch4Var2 = ff3Var14.e.e;
                    ch4Var.l.add(ch4Var2);
                    ch4Var2.k.add(ch4Var);
                    ch4Var.b = true;
                    ch4Var.k.add(se4Var2);
                    ch4Var.k.add(se4Var);
                }
            } else if (i2 == 3 && !ff3Var13.y()) {
                ff3 ff3Var15 = this.b;
                if (ff3Var15.r != 3) {
                    ch4 ch4Var3 = ff3Var15.d.e;
                    ch4Var.l.add(ch4Var3);
                    ch4Var3.k.add(ch4Var);
                    ch4Var.b = true;
                    ch4Var.k.add(se4Var2);
                    ch4Var.k.add(se4Var);
                }
            }
        }
        ff3 ff3Var16 = this.b;
        me3[] me3VarArr2 = ff3Var16.Q;
        me3 me3Var5 = me3VarArr2[2];
        me3 me3Var6 = me3Var5.f;
        if (me3Var6 != null && me3VarArr2[3].f != null) {
            if (ff3Var16.y()) {
                se4Var2.f = this.b.Q[2].e();
                se4Var.f = -this.b.Q[3].e();
            } else {
                se4 se4VarH6 = lrf.h(this.b.Q[2]);
                se4 se4VarH7 = lrf.h(this.b.Q[3]);
                if (se4VarH6 != null) {
                    se4VarH6.b(this);
                }
                if (se4VarH7 != null) {
                    se4VarH7.b(this);
                }
                this.j = 4;
            }
            if (this.b.E) {
                c(se4Var3, se4Var2, 1, this.l);
            }
        } else if (me3Var6 != null) {
            se4 se4VarH8 = lrf.h(me3Var5);
            if (se4VarH8 != null) {
                lrf.b(se4Var2, se4VarH8, this.b.Q[2].e());
                c(se4Var, se4Var2, 1, ch4Var);
                if (this.b.E) {
                    c(se4Var3, se4Var2, 1, this.l);
                }
                if (this.d == 3) {
                    ff3 ff3Var17 = this.b;
                    if (ff3Var17.W > 0.0f) {
                        ak6 ak6Var = ff3Var17.d;
                        if (ak6Var.d == 3) {
                            ak6Var.e.k.add(ch4Var);
                            ch4Var.l.add(this.b.d.e);
                            ch4Var.a = this;
                        }
                    }
                }
            }
        } else {
            me3 me3Var7 = me3VarArr2[3];
            if (me3Var7.f != null) {
                se4 se4VarH9 = lrf.h(me3Var7);
                if (se4VarH9 != null) {
                    lrf.b(se4Var, se4VarH9, -this.b.Q[3].e());
                    c(se4Var2, se4Var, -1, ch4Var);
                    if (this.b.E) {
                        c(se4Var3, se4Var2, 1, this.l);
                    }
                }
            } else {
                me3 me3Var8 = me3VarArr2[4];
                if (me3Var8.f != null) {
                    se4 se4VarH10 = lrf.h(me3Var8);
                    if (se4VarH10 != null) {
                        lrf.b(se4Var3, se4VarH10, 0);
                        c(se4Var2, se4Var3, -1, this.l);
                        c(se4Var, se4Var2, 1, ch4Var);
                    }
                } else if (!(ff3Var16 instanceof qf6) && (ff3Var3 = ff3Var16.T) != null) {
                    lrf.b(se4Var2, ff3Var3.e.h, ff3Var16.s());
                    c(se4Var, se4Var2, 1, ch4Var);
                    if (this.b.E) {
                        c(se4Var3, se4Var2, 1, this.l);
                    }
                    if (this.d == 3) {
                        ff3 ff3Var18 = this.b;
                        if (ff3Var18.W > 0.0f) {
                            ak6 ak6Var2 = ff3Var18.d;
                            if (ak6Var2.d == 3) {
                                ak6Var2.e.k.add(ch4Var);
                                ch4Var.l.add(this.b.d.e);
                                ch4Var.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (ch4Var.l.size() == 0) {
            ch4Var.c = true;
        }
    }

    @Override // defpackage.lrf
    public final void e() {
        se4 se4Var = this.h;
        if (se4Var.j) {
            this.b.Z = se4Var.g;
        }
    }

    @Override // defpackage.lrf
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.lrf
    public final boolean k() {
        return this.d != 3 || this.b.s == 0;
    }

    public final void m() {
        this.g = false;
        se4 se4Var = this.h;
        se4Var.c();
        se4Var.j = false;
        se4 se4Var2 = this.i;
        se4Var2.c();
        se4Var2.j = false;
        se4 se4Var3 = this.k;
        se4Var3.c();
        se4Var3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.h0;
    }
}
