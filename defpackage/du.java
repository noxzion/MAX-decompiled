package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class du implements h73 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vc2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ du(vc2 vc2Var, long j, int i) {
        this.a = i;
        this.b = vc2Var;
        this.c = j;
    }

    @Override // defpackage.h73
    public final void b(x63 x63Var) {
        switch (this.a) {
            case 0:
                jh6 jh6Var = this.b.b;
                kh6 kh6Var = jh6Var.e;
                long c = this.c;
                if (kh6Var != null) {
                    kh6Var.c("loadPrev: " + kh6.b(c));
                }
                jh6Var.q();
                if (!jh6Var.d().i().isEmpty()) {
                    rg6 rg6VarL = mt0.l(jh6Var.f(c));
                    if (rg6VarL != null) {
                        c = rg6VarL.getC();
                    }
                    long j = c;
                    jh6Var.j(jh6Var.b, j, true, false, false);
                    jh6Var.k(jh6Var.c, j, true, false);
                } else {
                    jh6Var.l(c);
                }
                if (kh6Var != null) {
                    pa2.y(kh6Var, jh6Var.e());
                }
                if (!x63Var.h()) {
                    x63Var.b();
                    break;
                }
                break;
            default:
                jh6 jh6Var2 = this.b.b;
                kh6 kh6Var2 = jh6Var2.e;
                long j2 = this.c;
                if (kh6Var2 != null) {
                    kh6Var2.c("load: " + kh6.b(j2));
                }
                jh6Var2.q();
                if (!jh6Var2.d().i().isEmpty()) {
                    jh6Var2.j(jh6Var2.b, j2, true, true, false);
                    jh6Var2.k(jh6Var2.c, j2, true, true);
                } else {
                    jh6Var2.l(j2);
                }
                if (kh6Var2 != null) {
                    pa2.y(kh6Var2, jh6Var2.e());
                }
                if (!x63Var.h()) {
                    x63Var.b();
                    break;
                }
                break;
        }
    }
}
