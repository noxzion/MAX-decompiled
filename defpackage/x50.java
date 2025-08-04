package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class x50 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ otf b;
    public final /* synthetic */ l24 c;

    public /* synthetic */ x50(otf otfVar, l24 l24Var, int i) {
        this.a = i;
        this.b = otfVar;
        this.c = l24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                otf otfVar = this.b;
                otfVar.getClass();
                int i = mze.a;
                m45 m45Var = ((g45) otfVar.b).a;
                m45Var.getClass();
                f44 f44Var = m45Var.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1007, new z34(fdVarP, this.c, 3));
                break;
            default:
                otf otfVar2 = this.b;
                l24 l24Var = this.c;
                otfVar2.getClass();
                synchronized (l24Var) {
                }
                g45 g45Var = (g45) otfVar2.b;
                int i2 = mze.a;
                f44 f44Var2 = g45Var.a.G0;
                f44Var2.Q(f44Var2.M((re8) f44Var2.o.e), 1013, new t34(11));
                break;
        }
    }
}
