package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class dk1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ik1 b;

    public /* synthetic */ dk1(ik1 ik1Var, int i) {
        this.a = i;
        this.b = ik1Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                ik1.B(this.b);
                return jue.a;
            case 1:
                return this.b.V0;
            case 2:
                return this.b.Y0;
            case 3:
                return this.b.V0;
            case 4:
                raf rafVar = raf.a;
                ik1 ik1Var = this.b;
                return new ed1(rafVar, new hk1(ik1Var), new dk1(ik1Var, 1), new dk1(ik1Var, 2), null, 34);
            default:
                return this.b.V0;
        }
    }
}
