package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gx0 b;

    public /* synthetic */ mw0(gx0 gx0Var, int i) {
        this.a = i;
        this.b = gx0Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(this.b.t1.a.c.e);
            case 1:
                return this.b.x1.y();
            case 2:
                return this.b.Z;
            case 3:
                return this.b.Z;
            case 4:
                return this.b.x1.y();
            case 5:
                return this.b.W1.j;
            default:
                return this.b.P1;
        }
    }
}
