package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class g8f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object o;

    public /* synthetic */ g8f(Object obj, int i, long j, int i2) {
        this.a = i2;
        this.o = obj;
        this.b = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.c;
        int i = this.b;
        Object obj = this.o;
        switch (this.a) {
            case 0:
                d4b d4bVar = (d4b) obj;
                d4bVar.getClass();
                int i2 = mze.a;
                f44 f44Var = ((g45) d4bVar.c).a.G0;
                fd fdVarM = f44Var.M((re8) f44Var.o.e);
                f44Var.Q(fdVarM, 1018, new x34(fdVarM, i, j));
                break;
            default:
                v4b v4bVar = (v4b) obj;
                v4bVar.getClass();
                int i3 = oze.a;
                g44 g44Var = ((h45) v4bVar.c).a.H0;
                gd gdVarE = g44Var.e((se8) g44Var.o.e);
                g44Var.J(gdVarE, 1018, new p34(gdVarE, i, j));
                break;
        }
    }
}
