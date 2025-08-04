package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class f48 implements lh7, m48 {
    public final /* synthetic */ int a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ f48(o48 o48Var, boolean z, int i) {
        this.a = i;
        this.b = o48Var;
        this.c = z;
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 1:
                nn6Var.E0(this.b.c, i, this.c);
                break;
            case 2:
                nn6Var.w0(this.b.c, i, this.c);
                break;
            default:
                nn6Var.c0(this.b.c, i, this.c);
                break;
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hya hyaVar = (hya) obj;
        switch (this.a) {
            case 0:
                hyaVar.i(this.b.n.r, this.c);
                break;
            default:
                hyaVar.i(this.b.n.r, this.c);
                break;
        }
    }
}
