package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class e48 implements lh7, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wxa b;

    public /* synthetic */ e48(wxa wxaVar, int i) {
        this.a = i;
        this.b = wxaVar;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        ((qza) obj).f(this.b);
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hya hyaVar = (hya) obj;
        switch (this.a) {
            case 0:
                hyaVar.p0(this.b);
                break;
            default:
                hyaVar.p0(this.b);
                break;
        }
    }
}
