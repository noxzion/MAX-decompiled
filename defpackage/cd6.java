package defpackage;

/* loaded from: classes.dex */
public final class cd6 extends lrf {
    @Override // defpackage.pe4
    public final void a(pe4 pe4Var) {
        se4 se4Var = this.h;
        if (se4Var.c && !se4Var.j) {
            se4Var.d((int) ((((se4) se4Var.l.get(0)).g * ((bd6) this.b).q0) + 0.5f));
        }
    }

    @Override // defpackage.lrf
    public final void d() {
        ff3 ff3Var = this.b;
        bd6 bd6Var = (bd6) ff3Var;
        int i = bd6Var.r0;
        int i2 = bd6Var.s0;
        int i3 = bd6Var.u0;
        se4 se4Var = this.h;
        if (i3 == 1) {
            if (i != -1) {
                se4Var.l.add(ff3Var.T.d.h);
                this.b.T.d.h.k.add(se4Var);
                se4Var.f = i;
            } else if (i2 != -1) {
                se4Var.l.add(ff3Var.T.d.i);
                this.b.T.d.i.k.add(se4Var);
                se4Var.f = -i2;
            } else {
                se4Var.b = true;
                se4Var.l.add(ff3Var.T.d.i);
                this.b.T.d.i.k.add(se4Var);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            se4Var.l.add(ff3Var.T.e.h);
            this.b.T.e.h.k.add(se4Var);
            se4Var.f = i;
        } else if (i2 != -1) {
            se4Var.l.add(ff3Var.T.e.i);
            this.b.T.e.i.k.add(se4Var);
            se4Var.f = -i2;
        } else {
            se4Var.b = true;
            se4Var.l.add(ff3Var.T.e.i);
            this.b.T.e.i.k.add(se4Var);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.lrf
    public final void e() {
        ff3 ff3Var = this.b;
        int i = ((bd6) ff3Var).u0;
        se4 se4Var = this.h;
        if (i == 1) {
            ff3Var.Y = se4Var.g;
        } else {
            ff3Var.Z = se4Var.g;
        }
    }

    @Override // defpackage.lrf
    public final void f() {
        this.h.c();
    }

    @Override // defpackage.lrf
    public final boolean k() {
        return false;
    }

    public final void m(se4 se4Var) {
        se4 se4Var2 = this.h;
        se4Var2.k.add(se4Var);
        se4Var.l.add(se4Var2);
    }
}
