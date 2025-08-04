package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class v68 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z68 b;

    public /* synthetic */ v68(z68 z68Var, int i) {
        this.a = i;
        this.b = z68Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                d87 d87Var = (d87) this.b.d.invoke();
                if (d87Var != null) {
                    d87Var.m();
                }
                break;
            default:
                z68 z68Var = this.b;
                z68Var.a();
                z68Var.l = false;
                break;
        }
        return jue.a;
    }
}
