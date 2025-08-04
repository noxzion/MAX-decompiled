package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ed8 implements ld8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ md8 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ed8(md8 md8Var, long j, int i) {
        this.a = i;
        this.b = md8Var;
        this.c = j;
    }

    @Override // defpackage.ld8
    public final void b(ic8 ic8Var) {
        switch (this.a) {
            case 0:
                this.b.f.s.Z((int) this.c);
                break;
            default:
                this.b.f.s.seekTo(this.c);
                break;
        }
    }
}
