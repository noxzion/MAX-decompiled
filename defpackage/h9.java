package defpackage;

/* loaded from: classes2.dex */
public final class h9 extends o94 {
    public final /* synthetic */ int d;
    public final long e;
    public final t97 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h9(long j, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, int i) {
        super(t97Var2, t97Var3, t97Var4);
        this.d = i;
        this.e = j;
        this.f = t97Var;
    }

    @Override // defpackage.o94
    public mge a(tf3 tf3Var) {
        switch (this.d) {
            case 1:
                i22 i22VarG = g();
                if (i22VarG == null) {
                    return null;
                }
                long jN = tf3Var.n();
                String str = (i22VarG.A() && i22VarG.C(jN)) ? ((x52) i22VarG.b.R.get(Long.valueOf(jN))).d : null;
                if (str != null && !h0e.c0(str)) {
                    return new lge(str);
                }
                if (i22VarG.V(tf3Var.n())) {
                    return new hge(l8a.o2);
                }
                if (i22VarG.C(tf3Var.n())) {
                    return new hge(l8a.a2);
                }
                return null;
            default:
                return super.a(tf3Var);
        }
    }

    @Override // defpackage.o94
    public mge c(tf3 tf3Var) {
        switch (this.d) {
            case 0:
                if (!tf3Var.Y) {
                    i22 i22Var = (i22) ((aw2) ((bv2) this.f.getValue())).m(this.e).a.getValue();
                    if (i22Var != null && i22Var.C(tf3Var.n())) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return super.c(tf3Var);
    }

    @Override // defpackage.o94
    public boolean d(tf3 tf3Var) {
        switch (this.d) {
            case 0:
                if (!tf3Var.Y) {
                    i22 i22Var = (i22) ((aw2) ((bv2) this.f.getValue())).m(this.e).a.getValue();
                    if (i22Var == null || !i22Var.C(tf3Var.n())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.d(tf3Var);
        }
    }

    @Override // defpackage.o94
    public boolean e(tf3 tf3Var) {
        i22 i22VarG;
        switch (this.d) {
            case 1:
                boolean z = tf3Var.n() != ((lqc) b()).s();
                i22 i22VarG2 = g();
                boolean z2 = (i22VarG2 == null || i22VarG2.V(tf3Var.n())) ? false : true;
                i22 i22VarG3 = g();
                boolean z3 = i22VarG3 != null && d8.v(i22VarG3.d(((lqc) b()).s()), 4) && (i22VarG = g()) != null && i22VarG.C(tf3Var.n());
                i22 i22VarG4 = g();
                boolean z4 = !(i22VarG4 != null && i22VarG4.C(tf3Var.n()));
                if (z2 && z) {
                    return z3 || z4;
                }
                return false;
            default:
                return super.e(tf3Var);
        }
    }

    @Override // defpackage.o94
    public ei8 f(tf3 tf3Var) {
        switch (this.d) {
            case 1:
                ei8 ei8VarF = super.f(tf3Var);
                i22 i22VarG = g();
                boolean z = false;
                if (i22VarG != null && i22VarG.V(tf3Var.n())) {
                    z = true;
                }
                return ei8.k(ei8VarF, z);
            default:
                return super.f(tf3Var);
        }
    }

    public i22 g() {
        return (i22) ((aw2) ((bv2) this.f.getValue())).m(this.e).a.getValue();
    }
}
