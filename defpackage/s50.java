package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class s50 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long o;

    public /* synthetic */ s50(int i, int i2, long j, long j2, Object obj) {
        this.a = i2;
        this.X = obj;
        this.b = i;
        this.c = j;
        this.o = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.X;
        switch (this.a) {
            case 0:
                otf otfVar = (otf) obj;
                otfVar.getClass();
                int i = mze.a;
                f44 f44Var = ((g45) otfVar.b).a.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1011, new no3(fdVarP, this.b, this.c, this.o, 15));
                break;
            case 1:
                qe4 qe4Var = (qe4) obj;
                qe4Var.getClass();
                int i2 = oze.a;
                g44 g44Var = ((h45) qe4Var.c).a.H0;
                final gd gdVarI = g44Var.I();
                final int i3 = this.b;
                final long j = this.c;
                final long j2 = this.o;
                g44Var.J(gdVarI, 1011, new lh7() { // from class: m34
                    @Override // defpackage.lh7
                    public final void invoke(Object obj2) {
                        ((hd) obj2).o0(gdVarI, i3, j, j2);
                    }
                });
                break;
            case 2:
                f44 f44Var2 = ((ze0) obj).b;
                oz2 oz2Var = f44Var2.o;
                fd fdVarM = f44Var2.M(((ws6) oz2Var.a).isEmpty() ? null : (re8) gwf.t((ws6) oz2Var.a));
                f44Var2.Q(fdVarM, 1006, new no3(fdVarM, this.b, this.c, this.o, 26));
                break;
            default:
                g44 g44Var2 = ((af0) obj).b;
                yd3 yd3Var = g44Var2.o;
                gd gdVarE = g44Var2.e(((ws6) yd3Var.b).isEmpty() ? null : (se8) gwf.t((ws6) yd3Var.b));
                g44Var2.J(gdVarE, 1006, new b44(gdVarE, this.b, this.c, this.o));
                break;
        }
    }
}
