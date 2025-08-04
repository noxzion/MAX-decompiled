package defpackage;

/* loaded from: classes.dex */
public final class yt9 extends v63 implements f36 {
    public final nv9 a;
    public final j26 b;
    public final boolean c = false;

    public yt9(nv9 nv9Var, j26 j26Var) {
        this.a = nv9Var;
        this.b = j26Var;
    }

    @Override // defpackage.f36
    public final ms9 c() {
        return new wt9(this.a, this.b, this.c);
    }

    @Override // defpackage.v63
    public final void j(g73 g73Var) {
        this.a.a(new xt9(g73Var, this.b, this.c));
    }
}
