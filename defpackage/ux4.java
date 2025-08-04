package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ux4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ix4 b;

    public /* synthetic */ ux4(ix4 ix4Var, int i) {
        this.a = i;
        this.b = ix4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ix4 ix4Var = this.b;
        switch (i) {
            case 0:
                ix4Var.getClass();
                break;
            default:
                ix4Var.i();
                break;
        }
    }
}
