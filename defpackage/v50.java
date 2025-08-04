package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class v50 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ v50(qe4 qe4Var, Exception exc, int i) {
        this.a = i;
        this.b = qe4Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception exc = this.c;
        qe4 qe4Var = this.b;
        int i = this.a;
        qe4Var.getClass();
        switch (i) {
            case 0:
                int i2 = oze.a;
                g44 g44Var = ((h45) qe4Var.c).a.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1029, new t34(gdVarI, 19, exc));
                break;
            default:
                int i3 = oze.a;
                g44 g44Var2 = ((h45) qe4Var.c).a.H0;
                gd gdVarI2 = g44Var2.I();
                g44Var2.J(gdVarI2, 1014, new t34(gdVarI2, 23, exc));
                break;
        }
    }
}
