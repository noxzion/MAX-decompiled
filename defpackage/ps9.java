package defpackage;

/* loaded from: classes.dex */
public final class ps9 extends w2 {
    public final /* synthetic */ int b;
    public final v1b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ps9(nv9 nv9Var, v1b v1bVar, int i) {
        super(nv9Var);
        this.b = i;
        this.c = v1bVar;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        switch (this.b) {
            case 0:
                this.a.a(new os9(bw9Var, this.c, 0));
                break;
            case 1:
                this.a.a(new st9(bw9Var, this.c, 0));
                break;
            case 2:
                this.a.a(new os9(bw9Var, (fee) this.c, 1));
                break;
            default:
                this.a.a(new os9(bw9Var, (iee) this.c, 2));
                break;
        }
    }
}
