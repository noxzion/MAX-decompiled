package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class s75 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ v75 b;

    public /* synthetic */ s75(v75 v75Var, int i) {
        this.a = i;
        this.b = v75Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                z11 z11Var = z11.a;
                aka akaVar = (aka) z11Var.getAccessor().c(aka.class);
                vp1 vp1VarB = z11Var.b();
                v75 v75Var = this.b;
                return new nwa(akaVar, (so1) v75Var.e.getValue(), vp1VarB, new mod(15, v75Var), bh1.a.getAccessor().d(xk1.class));
            default:
                return (f5f) this.b.b().Y.getValue();
        }
    }
}
