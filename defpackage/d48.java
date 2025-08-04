package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class d48 implements m48 {
    public final /* synthetic */ int a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ float c;

    public /* synthetic */ d48(o48 o48Var, float f, int i) {
        this.a = i;
        this.b = o48Var;
        this.c = f;
    }

    @Override // defpackage.m48
    public final void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 0:
                nn6Var.x(this.b.c, i, this.c);
                break;
            default:
                nn6Var.y(this.b.c, i, this.c);
                break;
        }
    }
}
