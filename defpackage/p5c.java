package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class p5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ y5c b;
    public final /* synthetic */ na0 c;

    public /* synthetic */ p5c(y5c y5cVar, na0 na0Var, int i) {
        this.a = i;
        this.b = y5cVar;
        this.c = na0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.t(this.c);
                break;
            default:
                y5c y5cVar = this.b;
                if (y5cVar.q == this.c && !y5cVar.r) {
                    if (y5cVar.n()) {
                        y5cVar.H.k();
                    }
                    hx4 hx4Var = y5cVar.F;
                    if (hx4Var == null) {
                        y5cVar.d0 = true;
                        break;
                    } else {
                        ((xx4) hx4Var).k();
                        na0 na0Var = y5cVar.q;
                        na0Var.n(new c8f(na0Var.w0, y5cVar.k()));
                        break;
                    }
                }
                break;
        }
    }
}
