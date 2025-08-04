package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class nu implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zb9 b;

    public /* synthetic */ nu(zb9 zb9Var, int i) {
        this.a = i;
        this.b = zb9Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(this.b.d(((rg6) obj).getA()));
            case 1:
                return Boolean.valueOf(this.b.d(((rg6) obj).getA()));
            default:
                return Boolean.valueOf(!this.b.a(((ira) obj).a));
        }
    }
}
