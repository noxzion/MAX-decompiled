package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class et3 implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pf3 b;

    public /* synthetic */ et3(pf3 pf3Var, int i) {
        this.a = i;
        this.b = pf3Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        int i = this.a;
        pf3 pf3Var = this.b;
        switch (i) {
            case 0:
                pf3Var.accept((String) obj);
                break;
            default:
                pf3Var.accept((Throwable) obj);
                break;
        }
    }
}
