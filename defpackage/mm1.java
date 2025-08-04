package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class mm1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sm1 b;

    public /* synthetic */ mm1(sm1 sm1Var, int i) {
        this.a = i;
        this.b = sm1Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return sm1.x(this.b);
            case 1:
                s16 s16Var = this.b.U0;
                if (s16Var != null) {
                    return (f5f) s16Var.invoke();
                }
                return null;
            default:
                return sm1.C(this.b);
        }
    }
}
