package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class y35 implements lh7, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z78 b;

    public /* synthetic */ y35(z78 z78Var, int i) {
        this.a = i;
        this.b = z78Var;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        ((qza) obj).n0(this.b);
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hya hyaVar = (hya) obj;
        switch (this.a) {
            case 0:
                hyaVar.b0(this.b);
                break;
            default:
                hyaVar.c0(this.b);
                break;
        }
    }
}
