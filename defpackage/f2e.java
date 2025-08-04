package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class f2e implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pb5 b;

    public /* synthetic */ f2e(pb5 pb5Var, int i) {
        this.a = i;
        this.b = pb5Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        tf3 tf3Var = (tf3) obj;
        switch (this.a) {
            case 0:
                if (!tf3Var.t()) {
                    this.b.getClass();
                }
                return true;
            case 1:
                return this.b.e(tf3Var, "@");
            case 2:
                return this.b.e(tf3Var, "@");
            default:
                if (!tf3Var.t()) {
                    this.b.getClass();
                }
                return true;
        }
    }
}
