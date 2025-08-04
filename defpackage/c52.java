package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class c52 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t52 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ c52(t52 t52Var, long j, long j2, int i) {
        this.a = i;
        this.b = t52Var;
        this.c = j;
        this.d = j2;
    }

    @Override // defpackage.j6
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.i0(this.c, this.d);
                break;
            default:
                t52 t52Var = this.b;
                p62 p62VarZ = t52Var.z(this.c);
                t52Var.j0(p62VarZ.b, p62VarZ.c, this.d);
                break;
        }
    }
}
