package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class r50 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ z50 c;

    public /* synthetic */ r50(qe4 qe4Var, z50 z50Var, int i) {
        this.a = i;
        this.b = qe4Var;
        this.c = z50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final z50 z50Var = this.c;
        qe4 qe4Var = this.b;
        int i = this.a;
        qe4Var.getClass();
        switch (i) {
            case 0:
                int i2 = oze.a;
                g44 g44Var = ((h45) qe4Var.c).a.H0;
                final gd gdVarI = g44Var.I();
                final int i3 = 1;
                g44Var.J(gdVarI, 1032, new lh7() { // from class: w34
                    @Override // defpackage.lh7
                    public final void invoke(Object obj) {
                        hd hdVar = (hd) obj;
                        switch (i3) {
                            case 0:
                                hdVar.P(gdVarI, z50Var);
                                break;
                            default:
                                hdVar.h0(gdVarI, z50Var);
                                break;
                        }
                    }
                });
                break;
            default:
                int i4 = oze.a;
                g44 g44Var2 = ((h45) qe4Var.c).a.H0;
                final gd gdVarI2 = g44Var2.I();
                final int i5 = 0;
                g44Var2.J(gdVarI2, 1031, new lh7() { // from class: w34
                    @Override // defpackage.lh7
                    public final void invoke(Object obj) {
                        hd hdVar = (hd) obj;
                        switch (i5) {
                            case 0:
                                hdVar.P(gdVarI2, z50Var);
                                break;
                            default:
                                hdVar.h0(gdVarI2, z50Var);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
