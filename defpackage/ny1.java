package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ny1 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ o96 b;

    public /* synthetic */ ny1(o96 o96Var, int i) {
        this.a = i;
        this.b = o96Var;
    }

    @Override // defpackage.i4f
    public final void run() {
        int i = this.a;
        o96 o96Var = this.b;
        switch (i) {
            case 0:
                o96Var.flush();
                break;
            default:
                o96Var.c();
                break;
        }
    }
}
