package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class w50 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ otf b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ w50(otf otfVar, Exception exc, int i) {
        this.a = i;
        this.b = otfVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception exc = this.c;
        otf otfVar = this.b;
        int i = this.a;
        otfVar.getClass();
        switch (i) {
            case 0:
                int i2 = mze.a;
                f44 f44Var = ((g45) otfVar.b).a.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1029, new z34(fdVarP, exc, 27));
                break;
            default:
                int i3 = mze.a;
                f44 f44Var2 = ((g45) otfVar.b).a.G0;
                fd fdVarP2 = f44Var2.P();
                f44Var2.Q(fdVarP2, 1014, new t34(fdVarP2, 22, exc));
                break;
        }
    }
}
