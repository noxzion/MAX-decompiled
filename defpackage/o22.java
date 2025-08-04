package defpackage;

/* loaded from: classes2.dex */
public final class o22 extends o94 {
    public final long d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final r7e h;

    public o22(long j, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        super(t97Var3, t97Var4, t97Var5);
        this.d = j;
        this.e = t97Var;
        this.f = t97Var2;
        this.g = t97Var6;
        this.h = new r7e(new nl1(5, this));
    }

    @Override // defpackage.o94
    public final mge c(tf3 tf3Var) {
        String strD;
        i22 i22VarG = g();
        Long lC = i22VarG != null ? i22VarG.c(tf3Var.n()) : null;
        if (tf3Var.Y) {
            return new hge(l8a.n2);
        }
        long jS = ((lqc) b()).s();
        r7e r7eVar = this.h;
        if (lC != null && lC.longValue() == jS) {
            return new hge(((Boolean) r7eVar.getValue()).booleanValue() ? l8a.R : l8a.m2);
        }
        i22 i22VarG2 = g();
        if (i22VarG2 != null && i22VarG2.V(tf3Var.n()) && ((Boolean) r7eVar.getValue()).booleanValue()) {
            i22 i22VarG3 = g();
            return new hge((i22VarG3 == null || !i22VarG3.G()) ? l8a.q2 : l8a.p2);
        }
        if (lC == null || !((Boolean) r7eVar.getValue()).booleanValue()) {
            return super.c(tf3Var);
        }
        tf3 tf3Var2 = (tf3) ((ap3) this.f.getValue()).c(lC.longValue()).a.getValue();
        return (tf3Var2 == null || (strD = tf3Var2.d()) == null) ? super.c(tf3Var) : new jge(l8a.Q, cs.g0(new Object[]{strD}));
    }

    @Override // defpackage.o94
    public final boolean e(tf3 tf3Var) {
        i22 i22VarG;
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
    }

    @Override // defpackage.o94
    public final ei8 f(tf3 tf3Var) {
        ei8 ei8VarF = super.f(tf3Var);
        i22 i22VarG = g();
        boolean z = false;
        if (i22VarG != null && i22VarG.V(tf3Var.n())) {
            z = true;
        }
        return ei8.k(ei8VarF, z);
    }

    public final i22 g() {
        return (i22) ((aw2) ((bv2) this.e.getValue())).m(this.d).a.getValue();
    }
}
