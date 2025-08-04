package defpackage;

/* loaded from: classes.dex */
public final class ak6 extends lrf {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0267  */
    @Override // defpackage.pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(defpackage.pe4 r24) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak6.a(pe4):void");
    }

    @Override // defpackage.lrf
    public final void d() {
        ff3 ff3Var;
        ff3 ff3Var2;
        int i;
        ff3 ff3Var3;
        ff3 ff3Var4;
        int i2;
        ff3 ff3Var5 = this.b;
        boolean z = ff3Var5.a;
        ch4 ch4Var = this.e;
        if (z) {
            ch4Var.d(ff3Var5.q());
        }
        boolean z2 = ch4Var.j;
        se4 se4Var = this.i;
        se4 se4Var2 = this.h;
        if (!z2) {
            ff3 ff3Var6 = this.b;
            int i3 = ff3Var6.p0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (ff3Var4 = ff3Var6.T) != null && ((i2 = ff3Var4.p0[0]) == 1 || i2 == 4)) {
                    int iQ = (ff3Var4.q() - this.b.I.e()) - this.b.K.e();
                    lrf.b(se4Var2, ff3Var4.d.h, this.b.I.e());
                    lrf.b(se4Var, ff3Var4.d.i, -this.b.K.e());
                    ch4Var.d(iQ);
                    return;
                }
                if (i3 == 1) {
                    ch4Var.d(ff3Var6.q());
                }
            }
        } else if (this.d == 4 && (ff3Var2 = (ff3Var = this.b).T) != null && ((i = ff3Var2.p0[0]) == 1 || i == 4)) {
            lrf.b(se4Var2, ff3Var2.d.h, ff3Var.I.e());
            lrf.b(se4Var, ff3Var2.d.i, -this.b.K.e());
            return;
        }
        if (ch4Var.j) {
            ff3 ff3Var7 = this.b;
            if (ff3Var7.a) {
                me3[] me3VarArr = ff3Var7.Q;
                me3 me3Var = me3VarArr[0];
                me3 me3Var2 = me3Var.f;
                if (me3Var2 != null && me3VarArr[1].f != null) {
                    if (ff3Var7.x()) {
                        se4Var2.f = this.b.Q[0].e();
                        se4Var.f = -this.b.Q[1].e();
                        return;
                    }
                    se4 se4VarH = lrf.h(this.b.Q[0]);
                    if (se4VarH != null) {
                        lrf.b(se4Var2, se4VarH, this.b.Q[0].e());
                    }
                    se4 se4VarH2 = lrf.h(this.b.Q[1]);
                    if (se4VarH2 != null) {
                        lrf.b(se4Var, se4VarH2, -this.b.Q[1].e());
                    }
                    se4Var2.b = true;
                    se4Var.b = true;
                    return;
                }
                if (me3Var2 != null) {
                    se4 se4VarH3 = lrf.h(me3Var);
                    if (se4VarH3 != null) {
                        lrf.b(se4Var2, se4VarH3, this.b.Q[0].e());
                        lrf.b(se4Var, se4Var2, ch4Var.g);
                        return;
                    }
                    return;
                }
                me3 me3Var3 = me3VarArr[1];
                if (me3Var3.f != null) {
                    se4 se4VarH4 = lrf.h(me3Var3);
                    if (se4VarH4 != null) {
                        lrf.b(se4Var, se4VarH4, -this.b.Q[1].e());
                        lrf.b(se4Var2, se4Var, -ch4Var.g);
                        return;
                    }
                    return;
                }
                if ((ff3Var7 instanceof qf6) || ff3Var7.T == null || ff3Var7.i(7).f != null) {
                    return;
                }
                ff3 ff3Var8 = this.b;
                lrf.b(se4Var2, ff3Var8.T.d.h, ff3Var8.r());
                lrf.b(se4Var, se4Var2, ch4Var.g);
                return;
            }
        }
        if (this.d == 3) {
            ff3 ff3Var9 = this.b;
            int i4 = ff3Var9.r;
            if (i4 == 2) {
                ff3 ff3Var10 = ff3Var9.T;
                if (ff3Var10 != null) {
                    ch4 ch4Var2 = ff3Var10.e.e;
                    ch4Var.l.add(ch4Var2);
                    ch4Var2.k.add(ch4Var);
                    ch4Var.b = true;
                    ch4Var.k.add(se4Var2);
                    ch4Var.k.add(se4Var);
                }
            } else if (i4 == 3) {
                if (ff3Var9.s == 3) {
                    se4Var2.a = this;
                    se4Var.a = this;
                    l1f l1fVar = ff3Var9.e;
                    l1fVar.h.a = this;
                    l1fVar.i.a = this;
                    ch4Var.a = this;
                    if (ff3Var9.y()) {
                        ch4Var.l.add(this.b.e.e);
                        this.b.e.e.k.add(ch4Var);
                        l1f l1fVar2 = this.b.e;
                        l1fVar2.e.a = this;
                        ch4Var.l.add(l1fVar2.h);
                        ch4Var.l.add(this.b.e.i);
                        this.b.e.h.k.add(ch4Var);
                        this.b.e.i.k.add(ch4Var);
                    } else if (this.b.x()) {
                        this.b.e.e.l.add(ch4Var);
                        ch4Var.k.add(this.b.e.e);
                    } else {
                        this.b.e.e.l.add(ch4Var);
                    }
                } else {
                    ch4 ch4Var3 = ff3Var9.e.e;
                    ch4Var.l.add(ch4Var3);
                    ch4Var3.k.add(ch4Var);
                    this.b.e.h.k.add(ch4Var);
                    this.b.e.i.k.add(ch4Var);
                    ch4Var.b = true;
                    ch4Var.k.add(se4Var2);
                    ch4Var.k.add(se4Var);
                    se4Var2.l.add(ch4Var);
                    se4Var.l.add(ch4Var);
                }
            }
        }
        ff3 ff3Var11 = this.b;
        me3[] me3VarArr2 = ff3Var11.Q;
        me3 me3Var4 = me3VarArr2[0];
        me3 me3Var5 = me3Var4.f;
        if (me3Var5 != null && me3VarArr2[1].f != null) {
            if (ff3Var11.x()) {
                se4Var2.f = this.b.Q[0].e();
                se4Var.f = -this.b.Q[1].e();
                return;
            }
            se4 se4VarH5 = lrf.h(this.b.Q[0]);
            se4 se4VarH6 = lrf.h(this.b.Q[1]);
            if (se4VarH5 != null) {
                se4VarH5.b(this);
            }
            if (se4VarH6 != null) {
                se4VarH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (me3Var5 != null) {
            se4 se4VarH7 = lrf.h(me3Var4);
            if (se4VarH7 != null) {
                lrf.b(se4Var2, se4VarH7, this.b.Q[0].e());
                c(se4Var, se4Var2, 1, ch4Var);
                return;
            }
            return;
        }
        me3 me3Var6 = me3VarArr2[1];
        if (me3Var6.f != null) {
            se4 se4VarH8 = lrf.h(me3Var6);
            if (se4VarH8 != null) {
                lrf.b(se4Var, se4VarH8, -this.b.Q[1].e());
                c(se4Var2, se4Var, -1, ch4Var);
                return;
            }
            return;
        }
        if ((ff3Var11 instanceof qf6) || (ff3Var3 = ff3Var11.T) == null) {
            return;
        }
        lrf.b(se4Var2, ff3Var3.d.h, ff3Var11.r());
        c(se4Var, se4Var2, 1, ch4Var);
    }

    @Override // defpackage.lrf
    public final void e() {
        se4 se4Var = this.h;
        if (se4Var.j) {
            this.b.Y = se4Var.g;
        }
    }

    @Override // defpackage.lrf
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.lrf
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        se4 se4Var = this.h;
        se4Var.c();
        se4Var.j = false;
        se4 se4Var2 = this.i;
        se4Var2.c();
        se4Var2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.h0;
    }
}
