package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class h8f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ d4b b;
    public final /* synthetic */ l24 c;

    public /* synthetic */ h8f(d4b d4bVar, l24 l24Var, int i) {
        this.a = i;
        this.b = d4bVar;
        this.c = l24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d4b d4bVar = this.b;
                l24 l24Var = this.c;
                d4bVar.getClass();
                synchronized (l24Var) {
                }
                g45 g45Var = (g45) d4bVar.c;
                int i = mze.a;
                f44 f44Var = g45Var.a.G0;
                f44Var.Q(f44Var.M((re8) f44Var.o.e), 1020, new t34(10));
                break;
            default:
                d4b d4bVar2 = this.b;
                d4bVar2.getClass();
                int i2 = mze.a;
                m45 m45Var = ((g45) d4bVar2.c).a;
                m45Var.getClass();
                f44 f44Var2 = m45Var.G0;
                fd fdVarP = f44Var2.P();
                f44Var2.Q(fdVarP, 1015, new t34(fdVarP, 6, this.c));
                break;
        }
    }
}
