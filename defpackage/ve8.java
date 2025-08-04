package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ve8 implements Runnable {
    public final /* synthetic */ i78 X;
    public final /* synthetic */ int a;
    public final /* synthetic */ af8 b;
    public final /* synthetic */ bf8 c;
    public final /* synthetic */ xi7 o;

    public /* synthetic */ ve8(af8 af8Var, bf8 bf8Var, xi7 xi7Var, i78 i78Var, int i) {
        this.a = i;
        this.b = af8Var;
        this.c = bf8Var;
        this.o = xi7Var;
        this.X = i78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                af8 af8Var = this.b;
                this.c.L(af8Var.b, (re8) af8Var.c, this.o, this.X);
                break;
            case 1:
                af8 af8Var2 = this.b;
                this.c.K(af8Var2.b, (re8) af8Var2.c, this.o, this.X);
                break;
            default:
                af8 af8Var3 = this.b;
                this.c.e(af8Var3.b, (re8) af8Var3.c, this.o, this.X);
                break;
        }
    }
}
