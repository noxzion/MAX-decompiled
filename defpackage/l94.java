package defpackage;

/* loaded from: classes.dex */
public final class l94 implements e75 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public l94(int i) {
        if ((i & 1) != 0) {
            this.b = new fid(65496, 2, "image/jpeg");
        } else {
            this.b = new y47();
        }
    }

    private final void a() {
    }

    private final void b(long j, long j2) {
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        switch (this.a) {
            case 0:
                bpe bpeVarMo130B = i75Var.mo130B(0, 3);
                i75Var.M(new wc0(-9223372036854775807L));
                i75Var.w();
                xu5 xu5Var = (xu5) this.b;
                uu5 uu5VarA = xu5Var.a();
                uu5VarA.m = c49.l("text/x-unknown");
                uu5VarA.i = xu5Var.n;
                bpeVarMo130B.e(new xu5(uu5VarA));
                break;
            default:
                ((e75) this.b).S(i75Var);
                break;
        }
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((e75) this.b).d(j, j2);
                break;
        }
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) {
        switch (this.a) {
            case 0:
                return ((r74) g75Var).f(Integer.MAX_VALUE) == -1 ? -1 : 0;
            default:
                return ((e75) this.b).g(g75Var, le4Var);
        }
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((e75) this.b).n(g75Var);
        }
    }

    @Override // defpackage.e75
    public final void release() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((e75) this.b).release();
                break;
        }
    }

    public l94(xu5 xu5Var) {
        this.b = xu5Var;
    }
}
