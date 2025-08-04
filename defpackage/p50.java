package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class p50 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ l24 c;

    public /* synthetic */ p50(qe4 qe4Var, l24 l24Var, int i) {
        this.a = i;
        this.b = qe4Var;
        this.c = l24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qe4 qe4Var = this.b;
                qe4Var.getClass();
                int i = oze.a;
                n45 n45Var = ((h45) qe4Var.c).a;
                n45Var.getClass();
                g44 g44Var = n45Var.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1007, new u34(gdVarI, this.c, 2));
                break;
            default:
                qe4 qe4Var2 = this.b;
                l24 l24Var = this.c;
                qe4Var2.getClass();
                synchronized (l24Var) {
                }
                h45 h45Var = (h45) qe4Var2.c;
                int i2 = oze.a;
                g44 g44Var2 = h45Var.a.H0;
                gd gdVarE = g44Var2.e((se8) g44Var2.o.e);
                g44Var2.J(gdVarE, 1013, new u34(gdVarE, l24Var, 0));
                break;
        }
    }
}
