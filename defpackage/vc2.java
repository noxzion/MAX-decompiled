package defpackage;

/* loaded from: classes2.dex */
public final class vc2 implements fh6 {
    public final g15 Y;
    public hu Z;
    public final String a;
    public final jh6 b;
    public final qmc c;
    public final qmc o;
    public final n83 X = new n83();
    public final iu w0 = new iu();
    public final iu x0 = new iu();
    public final iu y0 = new iu();

    public vc2(jh6 jh6Var, zx1 zx1Var, qmc qmcVar, g15 g15Var, String str) {
        this.b = jh6Var;
        jh6Var.j = this;
        this.c = ((nbe) ((mbe) zx1Var.b)).a();
        this.o = qmcVar;
        this.Y = g15Var;
        this.a = str;
    }

    @Override // defpackage.fh6
    public final void k() {
        this.o.b(new cu(this, 1));
    }
}
