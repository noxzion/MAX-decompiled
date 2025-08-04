package defpackage;

/* loaded from: classes.dex */
public final class it9 extends w2 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ it9(nv9 nv9Var, int i) {
        super(nv9Var);
        this.b = i;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        switch (this.b) {
            case 0:
                this.a.a(new ht9(bw9Var));
                break;
            default:
                this.a.a(new hu9(0, bw9Var));
                break;
        }
    }
}
