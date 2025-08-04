package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class zac implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ abc b;

    public /* synthetic */ zac(abc abcVar, int i) {
        this.a = i;
        this.b = abcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ga0 ga0Var = this.b.c;
                if (((abc) ga0Var.g) != null) {
                    ga0Var.b();
                    break;
                }
                break;
            default:
                ga0 ga0Var2 = this.b.c;
                if (((abc) ga0Var2.g) != null && (ga0Var2.b & 3) != 0) {
                    ga0Var2.b();
                    break;
                }
                break;
        }
    }
}
