package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class a48 implements m48, lh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ int c;

    public /* synthetic */ a48(o48 o48Var, int i, int i2) {
        this.a = i2;
        this.b = o48Var;
        this.c = i;
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 0:
                nn6Var.Z(this.b.c, i, this.c);
                break;
            case 1:
            case 3:
            case 5:
            default:
                nn6Var.I(this.b.c, i, this.c);
                break;
            case 2:
                nn6Var.L(this.b.c, i, this.c);
                break;
            case 4:
                nn6Var.F(this.b.c, i, this.c);
                break;
            case 6:
                nn6Var.z0(this.b.c, i, this.c);
                break;
            case 7:
                nn6Var.n0(this.b.c, i, this.c);
                break;
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hya hyaVar = (hya) obj;
        switch (this.a) {
            case 1:
                hyaVar.i(this.c, this.b.n.s);
                break;
            case 2:
            case 4:
            case 6:
            case 7:
            default:
                hyaVar.i(this.c, this.b.n.s);
                break;
            case 3:
                hyaVar.i(this.c, this.b.n.s);
                break;
            case 5:
                hyaVar.i(this.c, this.b.n.s);
                break;
            case 8:
                hyaVar.i(this.c, this.b.n.s);
                break;
            case 9:
                hyaVar.i(this.c, this.b.n.s);
                break;
        }
    }
}
