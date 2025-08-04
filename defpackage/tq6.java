package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class tq6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ wq6 b;

    public /* synthetic */ tq6(wq6 wq6Var, int i) {
        this.a = i;
        this.b = wq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        wq6 wq6Var = this.b;
        switch (i) {
            case 0:
                wq6Var.f();
                break;
            default:
                wq6Var.o();
                break;
        }
    }
}
