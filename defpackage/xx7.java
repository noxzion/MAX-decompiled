package defpackage;

/* loaded from: classes.dex */
public final class xx7 extends n2 {
    public final /* synthetic */ int b = 0;
    public final Object c;

    public xx7(zx7 zx7Var, ox7 ox7Var) {
        super(zx7Var);
        this.c = ox7Var;
    }

    @Override // defpackage.ax7
    public final void g(wx7 wx7Var) {
        switch (this.b) {
            case 0:
                this.a.a(new ix7(wx7Var, (v1b) this.c, 1));
                break;
            default:
                this.a.a(new pn1(wx7Var, 4, (ay7) this.c));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx7(zx7 zx7Var) {
        super(zx7Var);
        s59 s59Var = z3d.l;
        this.c = s59Var;
    }
}
