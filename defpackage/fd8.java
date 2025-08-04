package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class fd8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ md8 b;
    public final /* synthetic */ qza c;

    public /* synthetic */ fd8(md8 md8Var, qza qzaVar, int i) {
        this.a = i;
        this.b = md8Var;
        this.c = qzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                md8 md8Var = this.b;
                md8Var.getClass();
                qza qzaVar = this.c;
                md8Var.j.c(qzaVar.j());
                md8Var.h.F(qzaVar.s().a(17) ? qzaVar.x0() : vje.a);
                break;
            default:
                md8 md8Var2 = this.b;
                md8Var2.getClass();
                md8Var2.j.c(this.c.j());
                break;
        }
    }
}
