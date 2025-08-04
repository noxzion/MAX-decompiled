package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class by0 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ py0 b;

    public /* synthetic */ by0(py0 py0Var, int i) {
        this.a = i;
        this.b = py0Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                py0 py0Var = this.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Low hands for all success.", null);
                }
                py0Var.C0.g(new cb(true));
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                py0 py0Var2 = this.b;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Disable cameras for all once was success", null);
                }
                py0Var2.C0.g(new za(true));
                break;
            default:
                py0 py0Var3 = this.b;
                fn6 fn6Var3 = udd.e;
                if (fn6Var3 != null && fn6Var3.c()) {
                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Disable microphone for all once was success", null);
                }
                py0Var3.C0.g(new bb(true));
                break;
        }
        return jue.a;
    }
}
