package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class n36 implements tn1, au {
    public final /* synthetic */ int a;
    public final /* synthetic */ ch7 b;

    public /* synthetic */ n36(ch7 ch7Var, int i) {
        this.a = i;
        this.b = ch7Var;
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        switch (this.a) {
            case 2:
                return ((vs1) this.b.get()).a();
            default:
                return ((vs1) this.b.get()).b();
        }
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 0:
                ya4 ya4Var = new ya4(sn1Var, 1);
                mh4 mh4VarJ = pa2.j();
                ch7 ch7Var = this.b;
                ch7Var.c(ya4Var, mh4VarJ);
                return "transformVoidFuture [" + ch7Var + "]";
            default:
                mh4 mh4VarJ2 = pa2.j();
                ch7 ch7Var2 = this.b;
                ct0.D(false, ch7Var2, sn1Var, mh4VarJ2);
                return "nonCancellationPropagating[" + ch7Var2 + "]";
        }
    }
}
