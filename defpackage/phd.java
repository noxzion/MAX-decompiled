package defpackage;

/* loaded from: classes.dex */
public final class phd extends dhd {
    public final /* synthetic */ int a;
    public final dhd b;
    public final j26 c;

    public /* synthetic */ phd(dhd dhdVar, j26 j26Var, int i) {
        this.a = i;
        this.c = j26Var;
        this.b = dhdVar;
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        switch (this.a) {
            case 0:
                this.b.k(new ohd(0, this.c, zhdVar));
                break;
            case 1:
                this.b.k(new v2b(zhdVar, this.c, false, 7));
                break;
            default:
                this.b.k(new ohd(1, this.c, zhdVar));
                break;
        }
    }
}
