package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class bo4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ fo4 b;
    public final /* synthetic */ ho4 c;

    public /* synthetic */ bo4(fo4 fo4Var, ho4 ho4Var, int i) {
        this.a = i;
        this.b = fo4Var;
        this.c = ho4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fo4 fo4Var = this.b;
                this.c.D(fo4Var.a, fo4Var.b);
                break;
            case 1:
                fo4 fo4Var2 = this.b;
                this.c.B(fo4Var2.a, fo4Var2.b);
                break;
            case 2:
                fo4 fo4Var3 = this.b;
                this.c.y(fo4Var3.a, fo4Var3.b);
                break;
            default:
                fo4 fo4Var4 = this.b;
                this.c.C(fo4Var4.a, fo4Var4.b);
                break;
        }
    }
}
