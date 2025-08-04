package defpackage;

/* loaded from: classes.dex */
public final class u68 extends taf {
    public final l05 X;
    public final grd Y;
    public final t0c Z;
    public final nu4 b;
    public final t97 c;
    public final t97 o;

    public u68(f87 f87Var, int i) {
        t77 t77Var = t77.a;
        r7e r7eVarD = t77Var.getAccessor().d(ip.class);
        r7e r7eVarD2 = t77Var.getAccessor().d(gj.class);
        nu4 nu4Var = (nu4) t77Var.getAccessor().c(nu4.class);
        f87Var = (i & 8) != 0 ? null : f87Var;
        this.b = nu4Var;
        this.c = r7eVarD;
        this.o = r7eVarD2;
        this.X = new l05(0);
        grd grdVarA = hrd.a(null);
        this.Y = grdVarA;
        this.Z = new t0c(grdVarA);
        if (f87Var != null) {
            f87Var.a();
        }
    }
}
