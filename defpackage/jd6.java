package defpackage;

/* loaded from: classes.dex */
public final class jd6 implements xs4, ys4 {
    public static final float[] m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public static final float[] n = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final /* synthetic */ int a;
    public final boolean[] b;
    public long c;
    public String d;
    public boolean e;
    public long f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public Object k;
    public Object l;

    public jd6(v2b v2bVar) {
        this.a = 0;
        this.g = v2bVar;
        this.b = new boolean[4];
        hd6 hd6Var = new hd6(0);
        hd6Var.f = new byte[128];
        this.i = hd6Var;
        this.f = -9223372036854775807L;
        this.j = new sf9(178, 0);
        this.h = new yze(3, false);
    }

    @Override // defpackage.xs4
    public final void a() {
        switch (this.a) {
            case 0:
                kjd.n(this.b);
                hd6 hd6Var = (hd6) this.i;
                hd6Var.b = false;
                hd6Var.d = 0;
                hd6Var.c = 0;
                id6 id6Var = (id6) this.k;
                if (id6Var != null) {
                    id6Var.b = false;
                    id6Var.c = false;
                    id6Var.d = false;
                    id6Var.e = -1;
                }
                sf9 sf9Var = (sf9) this.j;
                if (sf9Var != null) {
                    sf9Var.c();
                }
                this.c = 0L;
                this.f = -9223372036854775807L;
                break;
            default:
                pfa.d(this.b);
                hd6 hd6Var2 = (hd6) this.i;
                hd6Var2.b = false;
                hd6Var2.d = 0;
                hd6Var2.c = 0;
                id6 id6Var2 = (id6) this.k;
                if (id6Var2 != null) {
                    id6Var2.b = false;
                    id6Var2.c = false;
                    id6Var2.d = false;
                    id6Var2.e = -1;
                }
                sf9 sf9Var2 = (sf9) this.j;
                if (sf9Var2 != null) {
                    sf9Var2.c();
                }
                this.c = 0L;
                this.f = -9223372036854775807L;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0254  */
    @Override // defpackage.ys4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(defpackage.ija r20) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd6.f(ija):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0249  */
    @Override // defpackage.xs4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(defpackage.yze r28) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd6.g(yze):void");
    }

    @Override // defpackage.xs4
    public final void h(int i, long j) {
        switch (this.a) {
            case 0:
                if (j != -9223372036854775807L) {
                    this.f = j;
                    break;
                }
                break;
            default:
                this.f = j;
                break;
        }
    }

    @Override // defpackage.xs4
    public void i() {
    }

    @Override // defpackage.ys4
    public void j(boolean z) {
        oyb.l((id6) this.k);
        if (z) {
            ((id6) this.k).b(0, this.c, this.e);
            id6 id6Var = (id6) this.k;
            id6Var.b = false;
            id6Var.c = false;
            id6Var.d = false;
            id6Var.e = -1;
        }
    }

    @Override // defpackage.ys4
    public void k(i75 i75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.d = pseVar.f;
        pseVar.b();
        bpe bpeVarMo130B = i75Var.mo130B(pseVar.e, 2);
        this.l = bpeVarMo130B;
        this.k = new id6(1, bpeVarMo130B);
        j1c j1cVar = (j1c) this.g;
        if (j1cVar != null) {
            j1cVar.g(i75Var, pseVar);
        }
    }

    @Override // defpackage.xs4
    public void l(h75 h75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.d = pseVar.f;
        pseVar.b();
        ape apeVarB = h75Var.B(pseVar.e, 2);
        this.l = apeVarB;
        this.k = new id6(0, apeVarB);
        v2b v2bVar = (v2b) this.g;
        if (v2bVar != null) {
            v2bVar.h(h75Var, pseVar);
        }
    }

    public jd6(j1c j1cVar) {
        this.a = 1;
        this.g = j1cVar;
        this.b = new boolean[4];
        hd6 hd6Var = new hd6(1);
        hd6Var.f = new byte[128];
        this.i = hd6Var;
        this.f = -9223372036854775807L;
        this.j = new sf9(178, 1);
        this.h = new ija();
    }
}
