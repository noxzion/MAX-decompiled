package defpackage;

/* loaded from: classes.dex */
public final class nx7 extends n2 {
    public final /* synthetic */ int b;
    public final j26 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nx7(ay7 ay7Var, j26 j26Var, int i) {
        super(ay7Var);
        this.b = i;
        this.c = j26Var;
    }

    @Override // defpackage.ax7
    public final void g(wx7 wx7Var) {
        switch (this.b) {
            case 0:
                this.a.a(new bx7(wx7Var, this.c));
                break;
            default:
                this.a.a(new i73(wx7Var, 1, this.c));
                break;
        }
    }
}
