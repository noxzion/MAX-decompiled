package defpackage;

/* loaded from: classes2.dex */
public final class gl9 {
    public final nj4 a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;
    public final nj4 e;

    public gl9(nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5) {
        this.a = nj4Var;
        this.b = nj4Var2;
        this.c = nj4Var3;
        this.d = nj4Var4;
        this.e = nj4Var5;
    }

    public final void a(hl9 hl9Var) {
        long j = hl9Var.w0;
        if (j != 0) {
            udd.p("gl9", "setFavoritesSync: %d", Long.valueOf(j));
            ((lqc) ((f03) this.c.get())).k("user.favoritesLastSync", Long.valueOf(hl9Var.w0));
        }
    }
}
