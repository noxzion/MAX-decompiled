package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class c48 implements m48 {
    public final /* synthetic */ int a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int o;

    public /* synthetic */ c48(o48 o48Var, int i, int i2, int i3) {
        this.a = i3;
        this.b = o48Var;
        this.c = i;
        this.o = i2;
    }

    @Override // defpackage.m48
    public final void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 0:
                nn6Var.K(this.b.c, i, this.c, this.o);
                break;
            case 1:
                nn6Var.s(this.b.c, i, this.c, this.o);
                break;
            default:
                nn6Var.C0(this.b.c, i, this.c, this.o);
                break;
        }
    }
}
