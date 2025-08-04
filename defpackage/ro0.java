package defpackage;

/* loaded from: classes.dex */
public final class ro0 implements e75 {
    public final /* synthetic */ int a;
    public final fid b;

    public ro0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new fid(35152, 2, "image/png");
                break;
            default:
                this.b = new fid(16973, 2, "image/bmp");
                break;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        switch (this.a) {
            case 0:
                this.b.S(i75Var);
                break;
            default:
                this.b.S(i75Var);
                break;
        }
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                this.b.d(j, j2);
                break;
            default:
                this.b.d(j, j2);
                break;
        }
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) {
        switch (this.a) {
        }
        return this.b.g(g75Var, le4Var);
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        switch (this.a) {
        }
        return this.b.n(g75Var);
    }

    @Override // defpackage.e75
    public final void release() {
        int i = this.a;
    }
}
