package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class i8f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ l24 c;

    public /* synthetic */ i8f(v4b v4bVar, l24 l24Var, int i) {
        this.a = i;
        this.b = v4bVar;
        this.c = l24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v4b v4bVar = this.b;
                v4bVar.getClass();
                int i = oze.a;
                n45 n45Var = ((h45) v4bVar.c).a;
                n45Var.getClass();
                g44 g44Var = n45Var.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1015, new u34(gdVarI, this.c, 1));
                break;
            default:
                v4b v4bVar2 = this.b;
                l24 l24Var = this.c;
                v4bVar2.getClass();
                synchronized (l24Var) {
                }
                h45 h45Var = (h45) v4bVar2.c;
                int i2 = oze.a;
                g44 g44Var2 = h45Var.a.H0;
                gd gdVarE = g44Var2.e((se8) g44Var2.o.e);
                g44Var2.J(gdVarE, 1020, new j9(gdVarE, 27, l24Var));
                break;
        }
    }
}
