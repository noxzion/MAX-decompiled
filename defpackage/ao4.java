package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ao4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ eo4 b;
    public final /* synthetic */ go4 c;

    public /* synthetic */ ao4(eo4 eo4Var, go4 go4Var, int i) {
        this.a = i;
        this.b = eo4Var;
        this.c = go4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                eo4 eo4Var = this.b;
                this.c.A(eo4Var.a, eo4Var.b);
                break;
            case 1:
                eo4 eo4Var2 = this.b;
                this.c.H(eo4Var2.a, eo4Var2.b);
                break;
            case 2:
                eo4 eo4Var3 = this.b;
                this.c.F(eo4Var3.a, eo4Var3.b);
                break;
            default:
                eo4 eo4Var4 = this.b;
                this.c.v(eo4Var4.a, eo4Var4.b);
                break;
        }
    }
}
