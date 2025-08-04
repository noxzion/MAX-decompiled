package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class gd8 implements ld8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ md8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gd8(md8 md8Var, int i, int i2) {
        this.a = i2;
        this.b = md8Var;
        this.c = i;
    }

    @Override // defpackage.ld8
    public final void b(ic8 ic8Var) {
        switch (this.a) {
            case 0:
                this.b.f.s.setRepeatMode(qa7.s(this.c));
                break;
            default:
                this.b.f.s.w(qa7.u(this.c));
                break;
        }
    }
}
