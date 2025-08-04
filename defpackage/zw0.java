package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class zw0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ gx0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ zw0(gx0 gx0Var, Runnable runnable, int i) {
        this.a = i;
        this.b = gx0Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gx0 gx0Var = this.b;
                gx0Var.w0.post(new zw0(gx0Var, this.c, 1));
                break;
            default:
                gx0 gx0Var2 = this.b;
                gx0Var2.Z0.log("OKRTCCall", "disabling enhancer");
                if (!gx0Var2.E0) {
                    gx0Var2.e1 = true;
                    gx0Var2.F(new rk9(false, true, true, false, null, null, 0, 0, 0, 0, 0, false, null, 0));
                    Runnable runnable = this.c;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
