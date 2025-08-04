package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class zl1 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gm1 b;
    public final /* synthetic */ CharSequence c;

    public /* synthetic */ zl1(gm1 gm1Var, CharSequence charSequence, int i) {
        this.a = i;
        this.b = gm1Var;
        this.c = charSequence;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = this.a;
        ((Boolean) obj).getClass();
        gm1 gm1Var = this.b;
        CharSequence charSequence = this.c;
        switch (i) {
            case 0:
                gm1.I(gm1Var, charSequence);
                break;
            case 1:
                gm1.y(gm1Var, charSequence);
                break;
            default:
                gm1.G(gm1Var, charSequence);
                break;
        }
        return jue.a;
    }
}
