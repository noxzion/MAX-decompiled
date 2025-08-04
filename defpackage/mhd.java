package defpackage;

/* loaded from: classes.dex */
public final class mhd extends dhd {
    public final /* synthetic */ int a;
    public final dhd b;
    public final of3 c;

    public /* synthetic */ mhd(dhd dhdVar, of3 of3Var, int i) {
        this.a = i;
        this.b = dhdVar;
        this.c = of3Var;
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        switch (this.a) {
            case 0:
                this.b.k(new i73(zhdVar, 6, this.c));
                break;
            case 1:
                this.b.k(new j1c(this, zhdVar, false, 4));
                break;
            default:
                this.b.k(new v4b(this, zhdVar));
                break;
        }
    }
}
