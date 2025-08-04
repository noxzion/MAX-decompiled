package defpackage;

/* loaded from: classes.dex */
public final class yw9 extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ex9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yw9(ex9 ex9Var, int i) {
        super(0);
        this.a = i;
        this.b = ex9Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                this.b.d();
                break;
            case 1:
                this.b.c();
                break;
            default:
                this.b.d();
                break;
        }
        return jue.a;
    }
}
