package defpackage;

/* loaded from: classes.dex */
public final class mrc extends taf {
    public final or3 X = new or3(9, this);
    public final t0c Y;
    public final t0c Z;
    public final long b;
    public final s62 c;
    public final hi2 o;
    public final l05 w0;

    public mrc(jrc jrcVar, long j, s62 s62Var, hi2 hi2Var) {
        this.b = j;
        this.c = s62Var;
        this.o = hi2Var;
        this.Y = (t0c) hi2Var.i;
        t0c t0cVar = (t0c) hi2Var.j;
        this.Z = t0cVar;
        this.w0 = new l05(0);
        ez3.N(new ck5(new s0c(jrcVar.a), new krc(this, null), 5), this.a);
        ez3.N(new ck5(new ik5(t0cVar, 2), new lrc(this, null), 5), this.a);
    }

    public final void q() {
        this.X.f(false);
        hi2 hi2Var = this.o;
        ki2 ki2Var = (ki2) hi2Var.a;
        ki2Var.g = null;
        ki2Var.a();
        ki2Var.a();
        ((grd) hi2Var.h).setValue(null);
        ((grd) hi2Var.g).m(null, vrc.a);
    }

    public final void r(boolean z) {
        this.X.f(true);
        hi2 hi2Var = this.o;
        hi2Var.getClass();
        wrc wrcVar = new wrc(z);
        grd grdVar = (grd) hi2Var.g;
        if (hhd.f(grdVar.getValue(), wrcVar)) {
            return;
        }
        grdVar.m(null, wrcVar);
        ki2 ki2Var = (ki2) hi2Var.a;
        xs7.E(ki2Var.e, null, null, new ji2(ki2Var, null), 3);
        ki2Var.g = hi2Var;
    }
}
